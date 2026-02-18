package com.example.a26100110_emotilog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class EmotionLogAdapter extends ArrayAdapter<EmotionLog> {
    private Context context;
    private List<EmotionLog> emotionLogs;

    public EmotionLogAdapter(Context context, List<EmotionLog> emotionLogs) {
        super(context, 0, emotionLogs);
        this.context = context;
        this.emotionLogs = emotionLogs;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        EmotionLog log = getItem(position);
        
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_event, parent, false);
        }
        
        TextView tvEmotion = convertView.findViewById(R.id.tv_emotion);
        TextView tvTimestamp = convertView.findViewById(R.id.tv_timestamp);
        
        if (log != null) {
            tvEmotion.setText(log.getEmotionType().getFullDisplay());
            tvTimestamp.setText(log.getFormattedTimestamp());
        }
        
        return convertView;
    }
}
