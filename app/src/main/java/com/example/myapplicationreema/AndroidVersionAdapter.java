
package com.example.myapplicationreema;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private List<AndroidVersion> versionList;
    private OnItemClickListener listener;

    // Interface for Item Click
    public interface OnItemClickListener {
        void onItemClick(AndroidVersion item);
    }

    // Constructor
    public AndroidVersionAdapter(
            List<AndroidVersion> versionList,
            OnItemClickListener listener) {

        this.versionList = versionList;
        this.listener = listener;
    }

    // ViewHolder
    public static class VersionViewHolder extends RecyclerView.ViewHolder {

        ImageView imgAndroid;
        TextView txtCodeName;
        TextView txtVersion;
        CardView cardView;

        public VersionViewHolder(@NonNull View itemView) {
            super(itemView);

            imgAndroid = itemView.findViewById(R.id.imgAndroid);
            txtCodeName = itemView.findViewById(R.id.txtCodeName);
            txtVersion = itemView.findViewById(R.id.txtVersion);
            cardView = (CardView) itemView;
        }
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);

        return new VersionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull VersionViewHolder holder, int position) {

        AndroidVersion item = versionList.get(position);

        // Set Image
        holder.imgAndroid.setImageResource(item.getImageResId());

        // Set Name
        holder.txtCodeName.setText(item.getCodeName());

        // Set Version
        holder.txtVersion.setText(item.getVersion());

        // Alternate Row Colors
        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(
                    android.graphics.Color.WHITE);
        } else {
            holder.cardView.setCardBackgroundColor(
                    android.graphics.Color.rgb(230, 240, 255));
        }

        // Item Click
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }
}
