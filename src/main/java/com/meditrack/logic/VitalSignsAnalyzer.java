package com.meditrack.logic;

import com.meditrack.model.VitalSigns;
import java.util.ArrayList;
import java.util.List;

public class VitalSignsAnalyzer {

    public static class AnalysisResult {
        public String status; // Normal, Warning, Critical
        public List<String> warnings;

        public AnalysisResult(String status, List<String> warnings) {
            this.status = status;
            this.warnings = warnings;
        }
    }

    public AnalysisResult analyze(VitalSigns vitals) {
        List<String> warnings = new ArrayList<>();
        boolean isCritical = false;
        boolean isWarning = false;

        // Heart Rate Analysis (60-100)
        if (vitals.getHeartRate() < 60) {
            warnings.add("Bradycardia: Heart Rate is low (" + vitals.getHeartRate() + " bpm)");
            isWarning = true;
        } else if (vitals.getHeartRate() > 100) {
            warnings.add("Tachycardia: Heart Rate is high (" + vitals.getHeartRate() + " bpm)");
            isWarning = true;
            if (vitals.getHeartRate() > 140) isCritical = true; // Simplified critical threshold
        }

        // Temperature Analysis (36.5 - 37.5)
        if (vitals.getTemperature() < 36.5) {
            warnings.add("Hypothermia: Body temperature is low (" + vitals.getTemperature() + " °C)");
            isWarning = true;
        } else if (vitals.getTemperature() > 37.5) {
            warnings.add("Fever: Body temperature is high (" + vitals.getTemperature() + " °C)");
            isWarning = true;
            if (vitals.getTemperature() > 39.5) isCritical = true;
        }

        // Blood Pressure (Systolic < 120, Diastolic < 80)
        // Hypertension >= 130/80 (Simplified logic)
        if (vitals.getSystolicBP() >= 130 || vitals.getDiastolicBP() >= 80) {
            warnings.add("Hypertension: Blood Pressure is high (" + vitals.getSystolicBP() + "/" + vitals.getDiastolicBP() + " mmHg)");
            isWarning = true;
            if (vitals.getSystolicBP() > 180 || vitals.getDiastolicBP() > 120) isCritical = true;
        } else if (vitals.getSystolicBP() < 90 || vitals.getDiastolicBP() < 60) {
             warnings.add("Hypotension: Blood Pressure is low (" + vitals.getSystolicBP() + "/" + vitals.getDiastolicBP() + " mmHg)");
             isWarning = true;
        }

        // SpO2 (>= 95)
        if (vitals.getSpo2() < 95) {
            warnings.add("Hypoxia: Oxygen Saturation is low (" + vitals.getSpo2() + "%)");
            isWarning = true;
            if (vitals.getSpo2() < 90) isCritical = true;
        }

        String overallStatus = "Normal";
        if (isCritical) overallStatus = "Critical";
        else if (isWarning) overallStatus = "Warning";

        return new AnalysisResult(overallStatus, warnings);
    }
}
