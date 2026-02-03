package com.meditrack.model;

import java.time.LocalDateTime;

public class VitalSigns {
    private int heartRate;          // bpm
    private double temperature;     // Celsius
    private int systolicBP;         // mmHg
    private int diastolicBP;        // mmHg
    private int spo2;               // %
    private LocalDateTime timestamp;

    public VitalSigns(int heartRate, double temperature, int systolicBP, int diastolicBP, int spo2) {
        setHeartRate(heartRate);
        setTemperature(temperature);
        setSystolicBP(systolicBP);
        setDiastolicBP(diastolicBP);
        setSpo2(spo2);
        this.timestamp = LocalDateTime.now();
    }

    public int getHeartRate() { return heartRate; }
    public void setHeartRate(int heartRate) {
        if (heartRate < 0) throw new IllegalArgumentException("Heart rate cannot be negative.");
        this.heartRate = heartRate;
    }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) {
        if (temperature < 0) throw new IllegalArgumentException("Temperature cannot be negative.");
        this.temperature = temperature;
    }

    public int getSystolicBP() { return systolicBP; }
    public void setSystolicBP(int systolicBP) {
        if (systolicBP < 0) throw new IllegalArgumentException("Blood pressure cannot be negative.");
        this.systolicBP = systolicBP;
    }

    public int getDiastolicBP() { return diastolicBP; }
    public void setDiastolicBP(int diastolicBP) {
        if (diastolicBP < 0) throw new IllegalArgumentException("Blood pressure cannot be negative.");
        this.diastolicBP = diastolicBP;
    }

    public int getSpo2() { return spo2; }
    public void setSpo2(int spo2) {
        if (spo2 < 0 || spo2 > 100) throw new IllegalArgumentException("SpO2 must be between 0 and 100.");
        this.spo2 = spo2;
    }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    
    @Override
    public String toString() {
        return String.format("Time: %s | HR: %d bpm | Temp: %.1f°C | BP: %d/%d mmHg | SpO2: %d%%",
                timestamp.toString(), heartRate, temperature, systolicBP, diastolicBP, spo2);
    }
}
