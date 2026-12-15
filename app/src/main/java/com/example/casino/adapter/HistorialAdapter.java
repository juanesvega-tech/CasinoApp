package com.example.casino.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.casino.R;
import com.example.casino.model.RegistroCasino;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder>{

    private ArrayList<RegistroCasino> lista;

    public HistorialAdapter(ArrayList<RegistroCasino> lista){
        this.lista = lista;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{

        TextView txtFecha;
        TextView txtTipo;
        TextView txtHora;

        public ViewHolder(View itemView){

            super(itemView);

            txtFecha=itemView.findViewById(R.id.txtFecha);
            txtTipo=itemView.findViewById(R.id.txtTipo);
            txtHora=itemView.findViewById(R.id.txtHora);

        }

    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){

        View view= LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historial,parent,false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder,int position){

        RegistroCasino registro=lista.get(position);

        SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());

        holder.txtFecha.setText(sdf.format(registro.getFecha()));
        String tipo = registro.getTipoNombre();

        switch (tipo.toUpperCase()) {

            case "DESAYUNO":
                holder.txtTipo.setText("🍳  " + tipo);
                break;

            case "ALMUERZO":
                holder.txtTipo.setText("🍛  " + tipo);
                break;

            case "CENA":
                holder.txtTipo.setText("🌙  " + tipo);
                break;

            default:
                holder.txtTipo.setText(tipo);

        }
        holder.txtHora.setText(registro.getHora());

    }

    @Override
    public int getItemCount(){

        return lista.size();

    }

}