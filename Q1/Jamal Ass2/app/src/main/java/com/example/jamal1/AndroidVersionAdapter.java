package com.example.jamal1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.ViewHolder> {

    private final Context context;
    private final List<AndroidVersion> versionList;

    public AndroidVersionAdapter(Context context, List<AndroidVersion> versionList) {
        this.context = context;
        this.versionList = versionList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_android_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion current = versionList.get(position);
        holder.ivLogo.setImageResource(current.getImageResId());
        holder.tvCodeName.setText(current.getCodeName());
        holder.tvVersion.setText("Version " + current.getVersion());

        int colorRes = (position % 2 == 0) ? R.color.ver_card_even : R.color.ver_card_odd;
        holder.cardView.setCardBackgroundColor(ContextCompat.getColor(context, colorRes));

        holder.cardView.setOnClickListener(v ->
                Toast.makeText(
                        context,
                        "You selected: " + current.getCodeName() + " (" + current.getVersion() + ")",
                        Toast.LENGTH_SHORT
                ).show()
        );
    }

    @Override
    public int getItemCount() {
        return versionList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView ivLogo;
        TextView tvCodeName;
        TextView tvVersion;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            ivLogo = itemView.findViewById(R.id.ivLogo);
            tvCodeName = itemView.findViewById(R.id.tvCodeName);
            tvVersion = itemView.findViewById(R.id.tvVersion);
        }
    }
}