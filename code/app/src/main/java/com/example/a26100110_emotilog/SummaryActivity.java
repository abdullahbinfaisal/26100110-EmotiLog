package com.example.a26100110_emotilog;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SummaryActivity extends AppCompatActivity {
    
    private ListView listView;
    private TextView tvTotalLogs;
    private EmotionLogManager logManager;
    private EmotionSummaryAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Emotion Summary");
        }
        
        listView = findViewById(R.id.lv_emotion_summary);
        tvTotalLogs = findViewById(R.id.tv_total_summary);
        
        logManager = EmotionLogManager.getInstance(this);
        
        loadSummary();
    }

    private void loadSummary() {
        Map<EmotionType, Integer> summary = logManager.getEmotionSummary();
        int totalLogs = logManager.getTotalLogCount();
        
        tvTotalLogs.setText("Total Logs: " + totalLogs);
        
        List<SummaryItem> summaryItems = new ArrayList<>();
        for (EmotionType type : EmotionType.values()) {
            int count = summary.get(type);
            summaryItems.add(new SummaryItem(type, count));
        }
        
        adapter = new EmotionSummaryAdapter(this, summaryItems);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadSummary();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    public static class SummaryItem {
        private EmotionType emotionType;
        private int count;

        public SummaryItem(EmotionType emotionType, int count) {
            this.emotionType = emotionType;
            this.count = count;
        }

        public EmotionType getEmotionType() {
            return emotionType;
        }

        public int getCount() {
            return count;
        }
    }
}
