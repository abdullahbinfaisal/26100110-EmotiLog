package com.example.a26100110_emotilog;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    
    private EmotionLogManager logManager;
    private Button btnHappy, btnSad, btnExcited, btnAngry, btnGrateful, btnAnxious, btnCalm, btnTired;
    private Button btnViewLogs, btnViewSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        logManager = EmotionLogManager.getInstance(this);
        
        btnHappy = findViewById(R.id.btn_happy);
        btnSad = findViewById(R.id.btn_sad);
        btnExcited = findViewById(R.id.btn_excited);
        btnAngry = findViewById(R.id.btn_angry);
        btnGrateful = findViewById(R.id.btn_grateful);
        btnAnxious = findViewById(R.id.btn_anxious);
        btnCalm = findViewById(R.id.btn_calm);
        btnTired = findViewById(R.id.btn_tired);
        
        btnViewLogs = findViewById(R.id.btn_view_logs);
        btnViewSummary = findViewById(R.id.btn_view_summary);
        
        setupEmotionButton(btnHappy, EmotionType.HAPPY);
        setupEmotionButton(btnSad, EmotionType.SAD);
        setupEmotionButton(btnExcited, EmotionType.EXCITED);
        setupEmotionButton(btnAngry, EmotionType.ANGRY);
        setupEmotionButton(btnGrateful, EmotionType.GRATEFUL);
        setupEmotionButton(btnAnxious, EmotionType.ANXIOUS);
        setupEmotionButton(btnCalm, EmotionType.CALM);
        setupEmotionButton(btnTired, EmotionType.TIRED);
        
        btnViewLogs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, EventListActivity.class);
                startActivity(intent);
            }
        });
        
        btnViewSummary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SummaryActivity.class);
                startActivity(intent);
            }
        });
    }

    private void setupEmotionButton(Button button, final EmotionType emotionType) {
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logManager.logEmotion(emotionType);
                Toast.makeText(MainActivity.this, 
                    emotionType.getFullDisplay() + " logged!", 
                    Toast.LENGTH_SHORT).show();
            }
        });
    }
}