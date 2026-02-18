package com.example.a26100110_emotilog;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.List;

public class EmotionSummaryAdapter extends ArrayAdapter<SummaryActivity.SummaryItem> {
    private Context context;
    private List<SummaryActivity.SummaryItem> summaryItems;

    public EmotionSummaryAdapter(Context context, List<SummaryActivity.SummaryItem> summaryItems) {
        super(context, 0, summaryItems);
        this.context = context;
        this.summaryItems = summaryItems;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        SummaryActivity.SummaryItem item = getItem(position);
        
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item_summary, parent, false);
        }
        
        TextView tvEmotion = convertView.findViewById(R.id.tv_summary_emotion);
        TextView tvCount = convertView.findViewById(R.id.tv_summary_count);
        
        if (item != null) {
            tvEmotion.setText(item.getEmotionType().getFullDisplay());
            tvCount.setText(String.valueOf(item.getCount()));
        }
        
        return convertView;
    }
}
