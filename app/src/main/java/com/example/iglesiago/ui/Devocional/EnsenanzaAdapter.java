package com.example.iglesiago.ui.Devocional;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.iglesiago.R;
import com.example.iglesiago.model.Ensenanza;

import java.util.List;

public class EnsenanzaAdapter extends RecyclerView.Adapter<EnsenanzaAdapter.ViewHolder> {

    public interface OnEnsenanzaClickListener {
        void onEnsenanzaClick(Ensenanza ensenanza);
    }

    private final List<Ensenanza> lista;
    private final Context context;
    private final OnEnsenanzaClickListener listener;

    public EnsenanzaAdapter(List<Ensenanza> lista, Context context, OnEnsenanzaClickListener listener) {
        this.lista = lista;
        this.context = context;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ensenanza, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Ensenanza e = lista.get(position);
        holder.tvTitulo.setText(e.getTitulo());
        holder.tvContenido.setText(e.getContenido());

        holder.imgVideo.setImageResource(R.drawable.ic_launcher_background);

        String videoUrl = e.getVideoUrl();
        if (videoUrl != null && !videoUrl.isEmpty()) {
            String videoId = extraerVideoId(videoUrl);
            if (videoId != null && !videoId.isEmpty()) {
                String thumbUrl = "https://img.youtube.com/vi/" + videoId + "/0.jpg";
                Glide.with(context)
                        .load(thumbUrl)
                        .placeholder(R.drawable.ic_launcher_background)
                        .error(R.drawable.ic_launcher_background)
                        .into(holder.imgVideo);
            }
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEnsenanzaClick(e);
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    private String extraerVideoId(String url) {
        if (url.contains("embed/")) {
            String[] parts = url.split("embed/");
            if (parts.length > 1) {
                return parts[1].split("[?&]")[0];
            }
        } else if (url.contains("v=")) {
            String[] parts = url.split("v=");
            if (parts.length > 1) {
                return parts[1].split("&")[0];
            }
        } else if (url.contains("youtu.be/")) {
            String[] parts = url.split("youtu.be/");
            if (parts.length > 1) {
                return parts[1].split("[?&]")[0];
            }
        }
        return null;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvContenido;
        ImageView imgVideo;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTituloEnsenanza);
            tvContenido = itemView.findViewById(R.id.tvContenidoEnsenanza);
            imgVideo = itemView.findViewById(R.id.imgVideoEnsenanza);
        }
    }
}
