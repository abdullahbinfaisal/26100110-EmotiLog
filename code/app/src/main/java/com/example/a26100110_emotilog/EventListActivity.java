package com.example.a26100110_emotilog;

import android.os.Bundle;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class EventListActivity extends AppCompatActivity {
    
    private ListView listView;
    private TextView tvTotalLogs;
    private EmotionLogManager logManager;
    private EmotionLogAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_list);
        
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Emotion Logs");
        }
        
        listView = findViewById(R.id.lv_emotion_logs);
        tvTotalLogs = findViewById(R.id.tv_total_logs);
        
        logManager = EmotionLogManager.getInstance(this);
        
        loadLogs();
    }

    private void loadLogs() {
        List<EmotionLog> logs = logManager.getAllLogs();
        
        tvTotalLogs.setText("Total Logs: " + logs.size());
        
        adapter = new EmotionLogAdapter(this, logs);
        listView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadLogs();
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
