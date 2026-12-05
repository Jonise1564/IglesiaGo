//package com.example.iglesiago.ui.Mensaje;
//
//import android.os.Bundle;
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.TextView;
//import androidx.annotation.NonNull;
//import androidx.navigation.Navigation;
//import androidx.recyclerview.widget.RecyclerView;
//import com.example.iglesiago.R;
//import com.example.iglesiago.model.MensajeConsulta; // Usamos el nuevo modelo
//import java.util.List;
//
//public class MensajeEnviadoAdapter extends RecyclerView.Adapter<MensajeEnviadoAdapter.MyViewHolder> {
//    private List<MensajeConsulta> lista;
//
//    public MensajeEnviadoAdapter(List<MensajeConsulta> lista) {
//        this.lista = lista;
//    }
//
//    @NonNull
//    @Override
//    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mensaje_card, parent, false);
//        return new MyViewHolder(v);
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
//        MensajeConsulta m = lista.get(position);
//
//        // Adaptamos los textos a los campos de la tabla mensajes_consulta
//        holder.nombre.setText("Respuesta enviada");
//        holder.correo.setText("Fecha: " + m.getFechaEnvio()); // Usamos FechaEnvio
//        holder.texto.setText(m.getCuerpoMensaje()); // Usamos CuerpoMensaje
//
//        holder.itemView.setOnClickListener(v -> {
//            Bundle bundle = new Bundle();
//            // Muy importante: mandamos el ID de la consulta original para ver el hilo
//            bundle.putInt("id", m.getConsultaId());
//            Navigation.findNavController(v).navigate(R.id.nav_detalle_mensaje, bundle);
//        });
//    }
//
//    @Override
//    public int getItemCount() {
//        return lista != null ? lista.size() : 0;
//    }
//
//    public class MyViewHolder extends RecyclerView.ViewHolder {
//        TextView nombre, correo, texto;
//        public MyViewHolder(@NonNull View itemView) {
//            super(itemView);
//            nombre = itemView.findViewById(R.id.tvNombreItem);
//            correo = itemView.findViewById(R.id.tvCorreoItem);
//            texto = itemView.findViewById(R.id.tvMensajeItem);
//        }
//    }
//}