package com.meditrack;

import com.meditrack.web.WebController;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting Vital Signs Monitoring System...");

        // Start Web Server in background (Spark does this automatically)
        try {
            WebController.startServer();
            System.out.println("Web Interface available at http://localhost:4567");
        } catch (Exception e) {
            System.err.println("Failed to start Web Server: " + e.getMessage());
        }

        // Start Console Interface in main thread
        ConsoleController console = new ConsoleController();
        console.start();
    }
}
