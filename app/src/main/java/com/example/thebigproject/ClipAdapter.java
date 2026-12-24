// נוצר בעזרת AI (Claude)
package com.example.thebigproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

// Shows the clips in the grid of the import screen
public class ClipAdapter extends RecyclerView.Adapter<ClipAdapter.ClipViewHolder> {

    public interface OnClipClickListener {
        void onClipClick(ClipModel clip);
    }

    private final List<ClipModel> clipList;
    private final OnClipClickListener listener;

    public ClipAdapter(List<ClipModel> clipList, OnClipClickListener listener) {
        this.clipList = clipList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ClipViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_clip, parent, false);
        return new ClipViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClipViewHolder holder, int position) {
        ClipModel clip = clipList.get(position);
        holder.tvName.setText(clip.getName());
        holder.tvDuration.setText(clip.getDuration());
        holder.itemView.setOnClickListener(v -> listener.onClipClick(clip));
    }

    @Override
    public int getItemCount() {
        return clipList.size();
    }

    public static class ClipViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDuration;

        public ClipViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvClipName);
            tvDuration = itemView.findViewById(R.id.tvClipDuration);
        }
    }
}
