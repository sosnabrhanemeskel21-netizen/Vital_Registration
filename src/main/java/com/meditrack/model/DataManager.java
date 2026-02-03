package com.meditrack.model;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private Connection connection;
    private static final String DB_URL = "jdbc:sqlite:meditrack.db";

    private DataManager() {
        connect();
        initializeDatabase();
    }

    public static synchronized DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    private void connect() {
        try {
            connection = DriverManager.getConnection(DB_URL);
            System.out.println("Connected to SQLite database.");
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Database connection failed: " + e.getMessage());
        }
    }

    private void initializeDatabase() {
        String createPatientsTable = "CREATE TABLE IF NOT EXISTS patients (" +
                "id TEXT PRIMARY KEY, " +
                "name TEXT NOT NULL, " +
                "age INTEGER, " +
                "gender TEXT)";

        String createVitalsTable = "CREATE TABLE IF NOT EXISTS vitals (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "patient_id TEXT, " +
                "heart_rate INTEGER, " +
                "temperature REAL, " +
                "sys_bp INTEGER, " +
                "dia_bp INTEGER, " +
                "spo2 INTEGER, " +
                "timestamp TEXT, " +
                "FOREIGN KEY(patient_id) REFERENCES patients(id))"; // Added foreign key

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(createPatientsTable);
            stmt.execute(createVitalsTable);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void addPatient(Patient patient) {
        String sql = "INSERT INTO patients(id, name, age, gender) VALUES(?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, patient.getId());
            pstmt.setString(2, patient.getName());
            pstmt.setInt(3, patient.getAge());
            pstmt.setString(4, patient.getGender());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding patient: " + e.getMessage());
        }
    }

    public void addVital(String patientId, VitalSigns vital) {
        String sql = "INSERT INTO vitals(patient_id, heart_rate, temperature, sys_bp, dia_bp, spo2, timestamp) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, patientId);
            pstmt.setInt(2, vital.getHeartRate());
            pstmt.setDouble(3, vital.getTemperature());
            pstmt.setInt(4, vital.getSystolicBP());
            pstmt.setInt(5, vital.getDiastolicBP());
            pstmt.setInt(6, vital.getSpo2());
            pstmt.setString(7, vital.getTimestamp().toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error adding vital signs: " + e.getMessage());
        }
    }

    public Patient getPatient(String id) {
        String sql = "SELECT * FROM patients WHERE id = ?";
        Patient patient = null;

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                patient = new Patient(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender")
                );
                // Load vital history
                loadVitalsForPatient(patient);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patient;
    }

    private void loadVitalsForPatient(Patient patient) {
        String sql = "SELECT * FROM vitals WHERE patient_id = ? ORDER BY timestamp DESC";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, patient.getId());
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                VitalSigns v = new VitalSigns(
                        rs.getInt("heart_rate"),
                        rs.getDouble("temperature"),
                        rs.getInt("sys_bp"),
                        rs.getInt("dia_bp"),
                        rs.getInt("spo2")
                );
                v.setTimestamp(LocalDateTime.parse(rs.getString("timestamp")));
                patient.addVitalRecord(v);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public List<Patient> getAllPatients() {
        List<Patient> patients = new ArrayList<>();
        String sql = "SELECT * FROM patients";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Patient p = new Patient(
                        rs.getString("id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender")
                );
                loadVitalsForPatient(p);
                patients.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return patients;
    }
}
