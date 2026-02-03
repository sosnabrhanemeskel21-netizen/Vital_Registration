package com.meditrack.view;

import com.meditrack.logic.VitalSignsAnalyzer.AnalysisResult;
import com.meditrack.model.Patient;
import com.meditrack.model.VitalSigns;

public class HealthReport {

    public String generateConsoleReport(Patient patient, VitalSigns vitals, AnalysisResult analysis) {
        StringBuilder sb = new StringBuilder();
        sb.append("================ HEALTH REPORT ================\n");
        sb.append(patient.displayProfile()).append("\n");
        sb.append("-----------------------------------------------\n");
        sb.append("Vital Signs Reading:\n");
        sb.append(vitals.toString()).append("\n");
        sb.append("-----------------------------------------------\n");
        sb.append("Analysis Status: ").append(analysis.status).append("\n");
        if (!analysis.warnings.isEmpty()) {
            sb.append("Warnings/Alerts:\n");
            for (String w : analysis.warnings) {
                sb.append(" - ").append(w).append("\n");
            }
        } else {
            sb.append("All vital signs are within normal range.\n");
        }
        sb.append("===============================================\n");
        return sb.toString();
    }

    public String generateHtmlReport(Patient patient, VitalSigns vitals, AnalysisResult analysis) {
        StringBuilder sb = new StringBuilder();
        sb.append("<div class='report'>");
        sb.append("<h2>Health Report</h2>");
        sb.append("<div class='patient-info'>").append(patient.displayProfile().replace("\n", "<br>")).append("</div>");
        sb.append("<hr>");
        sb.append("<div class='vitals'>").append(vitals.toString()).append("</div>");
        sb.append("<hr>");
        
        String color = "green";
        if ("Warning".equals(analysis.status)) color = "orange";
        if ("Critical".equals(analysis.status)) color = "red";
        
        sb.append("<h3 style='color:").append(color).append("'>Status: ").append(analysis.status).append("</h3>");
        
        if (!analysis.warnings.isEmpty()) {
            sb.append("<ul>");
            for (String w : analysis.warnings) {
                sb.append("<li>").append(w).append("</li>");
            }
            sb.append("</ul>");
        } else {
            sb.append("<p>All vital signs are within normal range.</p>");
        }
        sb.append("</div>");
        return sb.toString();
    }
}
