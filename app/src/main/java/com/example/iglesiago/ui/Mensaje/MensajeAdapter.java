package com.example.iglesiago.ui.Mensaje;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.example.iglesiago.R;
import com.example.iglesiago.model.Consulta;
import java.util.List;

public class MensajeAdapter extends RecyclerView.Adapter<MensajeAdapter.MyViewHolder> {
    private List<Consulta> lista;

    public MensajeAdapter(List<Consulta> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_mensaje_card, parent, false);
        return new MyViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Consulta c = lista.get(position);

        // Seteo de textos usando los getters correctos de la clase Consulta
        holder.nombre.setText(c.getNombreRemitente());
        holder.correo.setText(c.getMail());
        holder.texto.setText(c.getMensaje());

        // Evento para abrir el detalle y responder
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Preparamos los datos para la siguiente pantalla
                Bundle bundle = new Bundle();

                // Agregamos el ID (fundamental para que el backend no reciba 0)
                bundle.putInt("id", c.getId());

                bundle.putString("nombre", c.getNombreRemitente());
                bundle.putString("email", c.getMail());
                bundle.putString("mensaje", c.getMensaje());

                // Navegamos al fragmento de detalle
                Navigation.findNavController(v).navigate(R.id.nav_detalle_mensaje, bundle);
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista != null ? lista.size() : 0;
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        TextView nombre, correo, texto;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);
            nombre = itemView.findViewById(R.id.tvNombreItem);
            correo = itemView.findViewById(R.id.tvCorreoItem);
            texto = itemView.findViewById(R.id.tvMensajeItem);
        }
    }
}