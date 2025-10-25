package com.datalog;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogAnalyzer {
    private final ConcurrentLinkedQueue<String> recentLogs = new ConcurrentLinkedQueue<>();
    private final Map<String, Integer> userActivity = new HashMap<>();
    private final Map<String, Integer> logLevels = new HashMap<>();
    private final Map<String, Integer> actionCounts = new HashMap<>();
    private static final int MAX_RECENT_LOGS = 100;
    private int totalLogsProcessed = 0;

    public synchronized void processLog(String logEntry) {
        // Add to recent logs
        recentLogs.add(logEntry);
        if (recentLogs.size() > MAX_RECENT_LOGS) {
            recentLogs.poll();
        }

        totalLogsProcessed++;

        // Extract and update user activity
        String user = extractUser(logEntry);
        if (user != null) {
            userActivity.put(user, userActivity.getOrDefault(user, 0) + 1);
        }

        // Extract and update log level
        String level = extractLogLevel(logEntry);
        if (level != null) {
            logLevels.put(level, logLevels.getOrDefault(level, 0) + 1);
        }

        // Extract and update action
        String action = extractAction(logEntry);
        if (action != null) {
            actionCounts.put(action, actionCounts.getOrDefault(action, 0) + 1);
        }
    }

    private String extractUser(String logEntry) {
        Pattern pattern = Pattern.compile("User (\\d+)");
        Matcher matcher = pattern.matcher(logEntry);
        if (matcher.find()) {
            return "User " + matcher.group(1);
        }
        return null;
    }

    private String extractLogLevel(String logEntry) {
        Pattern pattern = Pattern.compile("\\[(INFO|WARN|ERROR|DEBUG)\\]");
        Matcher matcher = pattern.matcher(logEntry);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    private String extractAction(String logEntry) {
        Pattern pattern = Pattern.compile("performed (\\w+)");
        Matcher matcher = pattern.matcher(logEntry);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public synchronized Map<String, Object> getAnalysis() {
        Map<String, Object> result = new HashMap<>();
        
        // Get last 20 logs for display
        List<String> logsList = new ArrayList<>(recentLogs);
        int startIndex = Math.max(0, logsList.size() - 20);
        List<String> lastLogs = logsList.subList(startIndex, logsList.size());
        
        result.put("recentLogs", lastLogs);
        result.put("userActivity", new HashMap<>(userActivity));
        result.put("logLevels", new HashMap<>(logLevels));
        result.put("actionCounts", new HashMap<>(actionCounts));
        result.put("totalLogsProcessed", totalLogsProcessed);
        result.put("uniqueUsers", userActivity.size());
        
        return result;
    }
}
