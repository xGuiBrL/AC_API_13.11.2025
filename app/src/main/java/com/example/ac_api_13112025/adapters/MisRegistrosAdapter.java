package com.example.ac_api_13112025.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.models.MisRegistro;

import java.util.ArrayList;

public class MisRegistrosAdapter extends RecyclerView.Adapter<MisRegistrosAdapter.ViewHolder> {

    public interface OnClick { void onItemClick(MisRegistro r); }

    ArrayList<MisRegistro> lista;
    OnClick listener;

    public MisRegistrosAdapter(ArrayList<MisRegistro> lista, OnClick listener){
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mis_registro, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int i) {
        MisRegistro r = lista.get(i);

        holder.txtNombre.setText("Nombre: " + r.getNombre());
        holder.txtModelo.setText("Modelo: " + r.getModelo());
        holder.txtAno.setText("Año: " + r.getAno());
        holder.txtCombustible.setText("Combustible: " + r.getCombustible());
        holder.txtValor.setText("Valor: " + r.getValor());
        holder.txtReferencia.setText("Referencia: " + r.getReferencia());

        holder.itemView.setOnClickListener(v -> listener.onItemClick(r));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    class ViewHolder extends RecyclerView.ViewHolder{
        TextView txtNombre, txtModelo, txtAno, txtCombustible, txtValor, txtReferencia;

        ViewHolder(View v){
            super(v);
            txtNombre = v.findViewById(R.id.txtNombre);
            txtModelo = v.findViewById(R.id.txtModelo);
            txtAno = v.findViewById(R.id.txtAno);
            txtCombustible = v.findViewById(R.id.txtCombustible);
            txtValor = v.findViewById(R.id.txtValor);
            txtReferencia = v.findViewById(R.id.txtReferencia);
        }
    }
}
