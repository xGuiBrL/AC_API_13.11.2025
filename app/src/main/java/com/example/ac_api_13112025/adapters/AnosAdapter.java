package com.example.ac_api_13112025.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.models.Ano;

import java.util.ArrayList;

public class AnosAdapter extends RecyclerView.Adapter<com.example.ac_api_13112025.adapters.AnosAdapter.ViewHolder> {

    public interface OnItemClickListener { void onClick(Ano ano); }

    ArrayList<Ano> lista;
    OnItemClickListener listener;

    public AnosAdapter(ArrayList<Ano> lista, OnItemClickListener listener){
        this.lista = lista;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_lista, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int i) {
        Ano a = lista.get(i);
        holder.txt.setText(a.getNome());
        holder.itemView.setOnClickListener(v -> listener.onClick(a));
    }

    @Override
    public int getItemCount() { return lista.size(); }

    class ViewHolder extends RecyclerView.ViewHolder{
        TextView txt;
        ViewHolder(@NonNull View v){
            super(v);
            txt = v.findViewById(R.id.txtItem);
        }
    }
}
