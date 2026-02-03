package com.meditrack;

import com.meditrack.logic.VitalSignsAnalyzer;
import com.meditrack.model.DataManager;
import com.meditrack.model.Patient;
import com.meditrack.model.VitalSigns;
import com.meditrack.view.HealthReport;
import java.util.Scanner;

public class ConsoleController {
    private Scanner scanner;
    private VitalSignsAnalyzer analyzer;
    private HealthReport reporter;

    public ConsoleController() {
        scanner = new Scanner(System.in);
        analyzer = new VitalSignsAnalyzer();
        reporter = new HealthReport();
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Vital Signs Monitoring System ===");
            System.out.println("1. Register Patient");
            System.out.println("2. Record & Analyze Vital Signs");
            System.out.println("3. View Patient History");
            System.out.println("4. Exit");
            System.out.print("Select Option: ");

            String input = scanner.nextLine();
            switch (input) {
                case "1": registerPatient(); break;
                case "2": recordVitals(); break;
                case "3": viewHistory(); break; // Added feature
                case "4": 
                    System.out.println("Exiting Console...");
                    System.exit(0);
                    break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void registerPatient() {
        System.out.println("\n--- Register Patient ---");
        try {
            System.out.print("Enter ID: ");
            String id = scanner.nextLine();
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine());
            System.out.print("Enter Gender (Optional): ");
            String gender = scanner.nextLine();

            Patient p = new Patient(id, name, age, gender);
            DataManager.getInstance().addPatient(p);
            System.out.println("Patient registered successfully.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void recordVitals() {
        System.out.println("\n--- Record Vitals ---");
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        Patient p = DataManager.getInstance().getPatient(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }

        try {
            System.out.print("Heart Rate (bpm): ");
            int hr = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Temperature (C): ");
            double temp = Double.parseDouble(scanner.nextLine());
            
            System.out.print("Systolic BP: ");
            int sys = Integer.parseInt(scanner.nextLine());
            
            System.out.print("Diastolic BP: ");
            int dia = Integer.parseInt(scanner.nextLine());
            
            System.out.print("SpO2 (%): ");
            int spo2 = Integer.parseInt(scanner.nextLine());

            VitalSigns v = new VitalSigns(hr, temp, sys, dia, spo2);
            DataManager.getInstance().addVital(id, v);
            p.addVitalRecord(v); // Update local object for report display

            VitalSignsAnalyzer.AnalysisResult result = analyzer.analyze(v);
            System.out.println(reporter.generateConsoleReport(p, v, result));

        } catch (Exception e) {
            System.out.println("Error invalid input: " + e.getMessage());
        }
    }

    private void viewHistory() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        Patient p = DataManager.getInstance().getPatient(id);
        if (p == null) {
            System.out.println("Patient not found.");
            return;
        }
        System.out.println(p.displayProfile());
        System.out.println("History records: " + p.getVitalHistory().size());
        for (VitalSigns v : p.getVitalHistory()) {
            System.out.println(v);
        }
    }
}
