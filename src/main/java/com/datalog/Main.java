package com.datalog;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    private static final LogAnalyzer logAnalyzer = new LogAnalyzer();
    private static WebServer webServer;

    public static void main(String[] args) {
        System.out.println("Starting Data Log Analyzer...");
        
        // Start the web server
        webServer = new WebServer(8080, logAnalyzer);
        webServer.start();
        System.out.println("Web server started on port 8080");
        System.out.println("Open your browser and navigate to: http://localhost:8080");
        
        // Simulate log generation (for testing)
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(() -> {
            String[] actions = {"login", "logout", "upload", "download", "delete", "update", "view", "search", "create", "edit"};
            String[] levels = {"INFO", "WARN", "ERROR", "DEBUG"};
            
            String level = levels[(int)(Math.random() * levels.length)];
            String action = actions[(int)(Math.random() * actions.length)];
            int userId = (int)(Math.random() * 50) + 1;
            
            String logEntry = "[" + java.time.LocalDateTime.now() + "] [" + level + "] User " + userId + " performed " + action;
            logAnalyzer.processLog(logEntry);
        }, 0, 1, TimeUnit.SECONDS);
    }
}
