package com.example.ac_api_13112025.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.models.HistorialItem;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class HistorialAdapter extends RecyclerView.Adapter<HistorialAdapter.ViewHolder> {

    ArrayList<HistorialItem> lista;

    public HistorialAdapter(ArrayList<HistorialItem> lista){
        this.lista = lista;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_historial, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int i) {
        HistorialItem h = lista.get(i);

        long fecha = Long.parseLong(h.getFecha());
        String fechaFormateada = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
                .format(new Date(fecha));

        holder.txtTitulo.setText(h.getMarca() + " " + h.getModelo() + " (" + h.getAno() + ")");
        holder.txtValor.setText("Valor: " + h.getValor());
        holder.txtFecha.setText("Consultado: " + fechaFormateada);
    }

    @Override
    public int getItemCount() { return lista.size(); }

    class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtTitulo, txtValor, txtFecha;
        ViewHolder(@NonNull View v){
            super(v);
            txtTitulo = v.findViewById(R.id.txtTituloHistorial);
            txtValor = v.findViewById(R.id.txtValorHistorial);
            txtFecha = v.findViewById(R.id.txtFechaHistorial);
        }
    }
}
