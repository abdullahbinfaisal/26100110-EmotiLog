package com.example.a26100110_emotilog;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

public class EmotionLogManager {
    private static EmotionLogManager instance;
    private List<EmotionLog> emotionLogs;
    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "EmotiLogPrefs";
    private static final String KEY_LOGS = "emotion_logs";
    private static final String DELIMITER = "|||";
    private static final SimpleDateFormat ISO_FORMAT = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.getDefault());

    private EmotionLogManager(Context context) {
        emotionLogs = new ArrayList<>();
        sharedPreferences = context.getApplicationContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        loadLogs();
    }

    public static synchronized EmotionLogManager getInstance(Context context) {
        if (instance == null) {
            instance = new EmotionLogManager(context);
        }
        return instance;
    }

    public void logEmotion(EmotionType emotionType) {
        EmotionLog log = new EmotionLog(emotionType);
        emotionLogs.add(log);
        saveLogs();
    }

    public List<EmotionLog> getAllLogs() {
        List<EmotionLog> sortedLogs = new ArrayList<>(emotionLogs);
        Collections.sort(sortedLogs, new Comparator<EmotionLog>() {
            @Override
            public int compare(EmotionLog log1, EmotionLog log2) {
                return log2.getTimestamp().compareTo(log1.getTimestamp());
            }
        });
        return sortedLogs;
    }

    public List<EmotionLog> getLogsByDate(Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String targetDate = dateFormat.format(date);
        
        List<EmotionLog> filteredLogs = new ArrayList<>();
        for (EmotionLog log : emotionLogs) {
            String logDate = dateFormat.format(log.getTimestamp());
            if (logDate.equals(targetDate)) {
                filteredLogs.add(log);
            }
        }
        return filteredLogs;
    }

    public Map<EmotionType, Integer> getEmotionSummary() {
        Map<EmotionType, Integer> summary = new HashMap<>();
        for (EmotionType type : EmotionType.values()) {
            summary.put(type, 0);
        }
        
        for (EmotionLog log : emotionLogs) {
            EmotionType type = log.getEmotionType();
            summary.put(type, summary.get(type) + 1);
        }
        
        return summary;
    }

    public Map<EmotionType, Integer> getEmotionSummaryByDate(Date date) {
        Map<EmotionType, Integer> summary = new HashMap<>();
        for (EmotionType type : EmotionType.values()) {
            summary.put(type, 0);
        }
        
        List<EmotionLog> logsForDate = getLogsByDate(date);
        for (EmotionLog log : logsForDate) {
            EmotionType type = log.getEmotionType();
            summary.put(type, summary.get(type) + 1);
        }
        
        return summary;
    }

    public int getTotalLogCount() {
        return emotionLogs.size();
    }

    public void clearAllLogs() {
        emotionLogs.clear();
        saveLogs();
    }

    private void saveLogs() {
        Set<String> logStrings = new HashSet<>();
        for (EmotionLog log : emotionLogs) {
            String logString = log.getEmotionType().name() + DELIMITER + ISO_FORMAT.format(log.getTimestamp());
            logStrings.add(logString);
        }
        sharedPreferences.edit().putStringSet(KEY_LOGS, logStrings).apply();
    }

    private void loadLogs() {
        Set<String> logStrings = sharedPreferences.getStringSet(KEY_LOGS, new HashSet<String>());
        emotionLogs.clear();
        
        for (String logString : logStrings) {
            try {
                String[] parts = logString.split("\\" + DELIMITER);
                if (parts.length == 2) {
                    EmotionType type = EmotionType.valueOf(parts[0]);
                    Date timestamp = ISO_FORMAT.parse(parts[1]);
                    emotionLogs.add(new EmotionLog(type, timestamp));
                }
            } catch (IllegalArgumentException | ParseException e) {
                e.printStackTrace();
            }
        }
    }
}
