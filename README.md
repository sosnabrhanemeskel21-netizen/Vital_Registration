# Vital Signs Monitoring System

A Java-based application for monitoring patient vital signs, designed for educational purposes.
It features both a **Console-based Interface** and a **Web-based Interface**.

## Features

- **Patient Management**: Register patients with ID, Name, Age, Gender.
- **Persistent Storage**: Uses SQLite database (`meditrack.db`) to save patient and vital records.
- **Vital Signs Recording**: Input Heart Rate, Temperature, Blood Pressure, SpO2.
- **Analysis**: Automatic detection of conditions like Hypertension, Fever, Bradycardia, etc.
- **Reporting**: Clear "Normal", "Warning", or "Critical" status with detailed messages.
- **Dual Interface**:
  - Console: Menu-driven for text interaction.
  - Web: HTML form at `http://localhost:4567` for graphical interaction.

## Prerequisites

- Java JDK 8 or higher
- Maven

## How to Run

1.  Open a terminal in this folder.
2.  Run the provided script:
    ```
    run.bat
    ```
    Or manually:
    ```bash
    mvn clean install
    mvn exec:java -Dexec.mainClass="com.meditrack.Main"
    ```

3.  **Using the Web Interface**:
    - Open your browser and go to: [http://localhost:4567](http://localhost:4567)
    - Register a patient first (e.g., ID: P001).
    - Then record vitals for that patient ID.

4.  **Using the Console Interface**:
    - Follow the on-screen menu prompts.

## Project Structure

- `com.meditrack.model`: Data classes (Patient, VitalSigns)
- `com.meditrack.logic`: Analysis logic (VitalSignsAnalyzer)
- `com.meditrack.view`: Presentation formatting (HealthReport)
- `com.meditrack.web`: Web server handling (WebController)
- `com.meditrack`: Entry point (Main, ConsoleController)

## Medical Reference Ranges (Simplified)

- **Heart Rate**: 60-100 bpm
- **Temperature**: 36.5-37.5 °C
- **Blood Pressure**: <120/80 mmHg
- **SpO2**: >= 95%
