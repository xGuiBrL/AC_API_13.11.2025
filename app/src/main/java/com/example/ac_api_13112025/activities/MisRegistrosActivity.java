package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.adapters.MisRegistrosAdapter;
import com.example.ac_api_13112025.DBHelper;
import com.example.ac_api_13112025.models.MisRegistro;

import java.util.ArrayList;

public class MisRegistrosActivity extends AppCompatActivity {

    RecyclerView rv;
    Button btnNuevo;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mis_registros);

        rv = findViewById(R.id.rvRegistros);
        btnNuevo = findViewById(R.id.btnNuevo);
        db = new DBHelper(this);

        btnNuevo.setOnClickListener(v ->
                startActivity(new Intent(this, CrearRegistroActivity.class))
        );

        cargarLista();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista(){
        ArrayList<MisRegistro> lista = db.obtenerMisRegistros();
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new MisRegistrosAdapter(lista, registro -> {
            Intent i = new Intent(this, EditarRegistroActivity.class);
            i.putExtra("id", registro.getId());
            startActivity(i);
        }));
    }
}
