package com.example.a26100110_emotilog;

public enum EmotionType {
    HAPPY("Happy", "😊"),
    SAD("Sad", "😢"),
    EXCITED("Excited", "🤩"),
    ANGRY("Angry", "😠"),
    GRATEFUL("Grateful", "🙏"),
    ANXIOUS("Anxious", "😰"),
    CALM("Calm", "😌"),
    TIRED("Tired", "😴");

    private final String displayName;
    private final String emoji;

    EmotionType(String displayName, String emoji) {
        this.displayName = displayName;
        this.emoji = emoji;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getFullDisplay() {
        return emoji + " " + displayName;
    }
}
