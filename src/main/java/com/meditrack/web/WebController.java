package com.meditrack.web;

import com.meditrack.model.DataManager;
import com.meditrack.model.Patient;
import com.meditrack.model.VitalSigns;
import com.meditrack.logic.VitalSignsAnalyzer;
import com.meditrack.view.HealthReport;
import spark.Request;
import spark.Response;
import spark.Spark;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.InputStream;
import java.util.Scanner;

public class WebController {

    public static void main(String[] args) {
        startServer();
    }

    public static void startServer() {
        Spark.port(4567);
        Spark.staticFiles.location("/public"); // If we had static assets

        Spark.get("/", (req, res) -> renderIndex(""));

        Spark.post("/register", (req, res) -> {
            try {
                String id = req.queryParams("id");
                String name = req.queryParams("name");
                int age = Integer.parseInt(req.queryParams("age"));
                String gender = req.queryParams("gender");

                Patient p = new Patient(id, name, age, gender);
                DataManager.getInstance().addPatient(p);
                
                return renderIndex("<div class='report' style='border-left-color: blue;'>Patient " + name + " registered successfully!</div>");
            } catch (Exception e) {
                return renderIndex("<div class='error'>Error: " + e.getMessage() + "</div>");
            }
        });

        Spark.post("/analyze", (req, res) -> {
            try {
                String id = req.queryParams("patientId");
                Patient p = DataManager.getInstance().getPatient(id);
                if (p == null) {
                    return renderIndex("<div class='error'>Patient with ID " + id + " not found. Please register first.</div>");
                }

                int hr = Integer.parseInt(req.queryParams("hr"));
                double temp = Double.parseDouble(req.queryParams("temp"));
                int sys = Integer.parseInt(req.queryParams("sys"));
                int dia = Integer.parseInt(req.queryParams("dia"));
                int spo2 = Integer.parseInt(req.queryParams("spo2"));

                VitalSigns v = new VitalSigns(hr, temp, sys, dia, spo2);
                DataManager.getInstance().addVital(id, v);
                p.addVitalRecord(v);

                VitalSignsAnalyzer analyzer = new VitalSignsAnalyzer();
                VitalSignsAnalyzer.AnalysisResult result = analyzer.analyze(v);

                HealthReport reporter = new HealthReport();
                String reportHtml = reporter.generateHtmlReport(p, v, result);
                
                return renderIndex(reportHtml);

            } catch (Exception e) {
                 return renderIndex("<div class='error'>Error processing vitals: " + e.getMessage() + "</div>");
            }
        });
        
        System.out.println("Web Server running at http://localhost:4567/");
    }

    private static String renderIndex(String resultFragment) {
        try {
            // Read from classpath
            InputStream is = WebController.class.getResourceAsStream("/index.html");
            if (is == null) return "Error: index.html not found";
            Scanner s = new Scanner(is).useDelimiter("\\A");
            String html = s.hasNext() ? s.next() : "";
            is.close();
            
            return html.replace("<!-- RESULTS_PLACEHOLDER -->", resultFragment);
        } catch (Exception e) {
            e.printStackTrace();
            return "Internal Server Error";
        }
    }
}
