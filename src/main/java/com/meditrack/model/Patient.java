package com.meditrack.model;

import java.util.ArrayList;
import java.util.List;

public class Patient {
    private String id;
    private String name;
    private int age;
    private String gender; // Optional
    private List<VitalSigns> vitalHistory;

    public Patient(String id, String name, int age, String gender) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID cannot be empty.");
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty.");
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative.");
        
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.vitalHistory = new ArrayList<>();
    }

    public void addVitalRecord(VitalSigns record) {
        vitalHistory.add(record);
    }

    public List<VitalSigns> getVitalHistory() {
        return vitalHistory;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGender() { return gender; }

    public String displayProfile() {
        return String.format("Patient Profile:\nID: %s\nName: %s\nAge: %d\nGender: %s\nTotal Records: %d",
                id, name, age, gender != null ? gender : "N/A", vitalHistory.size());
    }
}
