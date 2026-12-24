// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Shows the captions in the list of the captions screen
public class CaptionAdapter extends RecyclerView.Adapter<CaptionAdapter.CaptionViewHolder> {

    public interface OnCaptionClickListener {
        void onCaptionClick(CaptionModel caption);
    }

    private final List<CaptionModel> captionList;
    private final OnCaptionClickListener listener;

    public CaptionAdapter(List<CaptionModel> captionList, OnCaptionClickListener listener) {
        this.captionList = captionList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CaptionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_caption, parent, false);
        return new CaptionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CaptionViewHolder holder, int position) {
        CaptionModel caption = captionList.get(position);
        holder.tvText.setText(caption.getText());
        holder.tvStart.setText(caption.getStartTime());
        holder.tvEnd.setText(caption.getEndTime());
        holder.itemView.setOnClickListener(v -> listener.onCaptionClick(caption));
    }

    @Override
    public int getItemCount() {
        return captionList.size();
    }

    public static class CaptionViewHolder extends RecyclerView.ViewHolder {
        TextView tvText, tvStart, tvEnd;

        public CaptionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvText = itemView.findViewById(R.id.tvCaptionText);
            tvStart = itemView.findViewById(R.id.tvCaptionStart);
            tvEnd = itemView.findViewById(R.id.tvCaptionEnd);
        }
    }
}
