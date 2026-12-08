//package com.example.iglesiago.ui.Noticias;
//
//import android.content.Context;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.bumptech.glide.Glide;
//import com.bumptech.glide.load.engine.DiskCacheStrategy;
//import com.example.iglesiago.R;
//import com.example.iglesiago.model.Noticia;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class NoticiaAdapter extends RecyclerView.Adapter<NoticiaAdapter.ViewHolder> {
//
//    public interface OnNoticiaClickListener {
//        void onNoticiaClick(Noticia noticia);
//    }
//
//    private List<Noticia> noticias;
//    private final Context context;
//    private final LayoutInflater inflater;
//    private final OnNoticiaClickListener listener;
//
//    public NoticiaAdapter(List<Noticia> noticias, Context context, OnNoticiaClickListener listener) {
//        this.noticias = noticias != null ? noticias : new ArrayList<>();
//        this.context = context;
//        this.inflater = LayoutInflater.from(context);
//        this.listener = listener;
//    }
//
//    public void actualizarLista(List<Noticia> nuevasNoticias) {
//        if (nuevasNoticias == null) {
//            this.noticias = new ArrayList<>();
//            notifyDataSetChanged();
//            return;
//        }
//
//        int cantidadAnterior = this.noticias.size();
//        int cantidadNueva = nuevasNoticias.size();
//
//        if (cantidadNueva > cantidadAnterior && cantidadAnterior > 0) {
//            this.noticias = new ArrayList<>(nuevasNoticias);
//            notifyItemRangeInserted(cantidadAnterior, cantidadNueva - cantidadAnterior);
//        } else {
//            this.noticias = new ArrayList<>(nuevasNoticias);
//            notifyDataSetChanged();
//        }
//    }
//
//    @NonNull
//    @Override
//    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View view = inflater.inflate(R.layout.item_noticia, parent, false);
//        return new ViewHolder(view);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
//        Noticia noticia = noticias.get(position);
//
//        holder.tvTitulo.setText(noticia.getTitulo());
//        holder.tvContenido.setText(noticia.getContenido());
//
//        Glide.with(context)
//                .load(noticia.getImagenUrl())
//                .placeholder(R.drawable.ic_launcher_background)
//                .error(android.R.drawable.stat_notify_error)
//                .diskCacheStrategy(DiskCacheStrategy.ALL)
//                .into(holder.imgNoticia);
//
//        holder.itemView.setOnClickListener(v -> {
//            if (listener != null) {
//                listener.onNoticiaClick(noticia);
//            }
//        });
//    }
//
//    @Override
//    public int getItemCount() {
//        return noticias != null ? noticias.size() : 0;
//    }
//
//    public static class ViewHolder extends RecyclerView.ViewHolder {
//        TextView tvTitulo, tvContenido;
//        ImageView imgNoticia;
//
//        public ViewHolder(@NonNull View itemView) {
//            super(itemView);
//            tvTitulo = itemView.findViewById(R.id.tvTitulo);
//            tvContenido = itemView.findViewById(R.id.tvDescripcion);
//            imgNoticia = itemView.findViewById(R.id.imgNoticia);
//        }
//    }
//}




package com.example.iglesiago.ui.Noticias;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.example.iglesiago.R;
import com.example.iglesiago.model.Noticia;
import com.example.iglesiago.request.ApiClient;

import java.util.ArrayList;
import java.util.List;

public class NoticiaAdapter extends RecyclerView.Adapter<NoticiaAdapter.ViewHolder> {

    public interface OnNoticiaClickListener {
        void onNoticiaClick(Noticia noticia);
    }

    private List<Noticia> noticias;
    private final Context context;
    private final LayoutInflater inflater;
    private final OnNoticiaClickListener listener;

    public NoticiaAdapter(List<Noticia> noticias, Context context, OnNoticiaClickListener listener) {
        this.noticias = noticias != null ? noticias : new ArrayList<>();
        this.context = context;
        this.inflater = LayoutInflater.from(context);
        this.listener = listener;
    }

    public void actualizarLista(List<Noticia> nuevasNoticias) {
        if (nuevasNoticias == null) {
            this.noticias = new ArrayList<>();
            notifyDataSetChanged();
            return;
        }

        int cantidadAnterior = this.noticias.size();
        int cantidadNueva = nuevasNoticias.size();

        if (cantidadNueva > cantidadAnterior && cantidadAnterior > 0) {
            this.noticias = new ArrayList<>(nuevasNoticias);
            notifyItemRangeInserted(cantidadAnterior, cantidadNueva - cantidadAnterior);
        } else {
            this.noticias = new ArrayList<>(nuevasNoticias);
            notifyDataSetChanged();
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_noticia, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Noticia noticia = noticias.get(position);

        holder.tvTitulo.setText(noticia.getTitulo());
        holder.tvContenido.setText(noticia.getContenido());

        String urlFinal = resolverUrlImagen(noticia.getImagenUrl());

        if (urlFinal != null && !urlFinal.isEmpty()) {
            Glide.with(context)
                    .load(urlFinal)
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(android.R.drawable.stat_notify_error)
                    .diskCacheStrategy(DiskCacheStrategy.ALL)
                    .into(holder.imgNoticia);
        } else {
            Glide.with(context).clear(holder.imgNoticia);
            holder.imgNoticia.setImageResource(R.drawable.ic_launcher_background);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onNoticiaClick(noticia);
            }
        });
    }

    private String resolverUrlImagen(String rawUrl) {
        if (rawUrl == null) {
            return null;
        }

        String limpia = rawUrl.trim();
        if (limpia.isEmpty()) {
            return null;
        }

        String baseSinBarra = ApiClient.URL_BASE.endsWith("/")
                ? ApiClient.URL_BASE.substring(0, ApiClient.URL_BASE.length() - 1)
                : ApiClient.URL_BASE;

        if (limpia.startsWith("http://localhost:5207") || limpia.startsWith("https://localhost:5207")) {
            return limpia.replaceFirst("^https?://localhost:5207", baseSinBarra);
        }

        if (limpia.startsWith("http://127.0.0.1:5207") || limpia.startsWith("https://127.0.0.1:5207")) {
            return limpia.replaceFirst("^https?://127\\.0\\.0\\.1:5207", baseSinBarra);
        }

        if (limpia.startsWith("http://") || limpia.startsWith("https://")) {
            return limpia;
        }

        if (limpia.startsWith("/")) {
            return baseSinBarra + limpia;
        }

        return baseSinBarra + "/" + limpia;
    }

    @Override
    public int getItemCount() {
        return noticias != null ? noticias.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvContenido;
        ImageView imgNoticia;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvContenido = itemView.findViewById(R.id.tvDescripcion);
            imgNoticia = itemView.findViewById(R.id.imgNoticia);
        }
    }
}
