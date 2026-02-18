package com.example.a26100110_emotilog;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class EmotionLog {
    private final EmotionType emotionType;
    private final Date timestamp;

    public EmotionLog(EmotionType emotionType) {
        this.emotionType = emotionType;
        this.timestamp = new Date();
    }

    public EmotionLog(EmotionType emotionType, Date timestamp) {
        this.emotionType = emotionType;
        this.timestamp = timestamp;
    }

    public EmotionType getEmotionType() {
        return emotionType;
    }

    public Date getTimestamp() {
        return timestamp;
    }

    public String getFormattedTimestamp() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy hh:mm:ss a", Locale.getDefault());
        return sdf.format(timestamp);
    }

    public String getDateOnly() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault());
        return sdf.format(timestamp);
    }

    public String getTimeOnly() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a", Locale.getDefault());
        return sdf.format(timestamp);
    }

    @Override
    public String toString() {
        return emotionType.getFullDisplay() + " - " + getFormattedTimestamp();
    }
}
