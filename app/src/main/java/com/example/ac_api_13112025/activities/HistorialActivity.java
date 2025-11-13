package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.adapters.HistorialAdapter;
import com.example.ac_api_13112025.DBHelper;
import com.example.ac_api_13112025.models.HistorialItem;

import java.util.ArrayList;

public class HistorialActivity extends AppCompatActivity {

    RecyclerView rvHistorial;
    DBHelper db;
    ArrayList<HistorialItem> lista;
    HistorialAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        rvHistorial = findViewById(R.id.rvHistorial);
        rvHistorial.setLayoutManager(new LinearLayoutManager(this));

        db = new DBHelper(this);
        lista = db.obtenerHistorial();

        adapter = new HistorialAdapter(lista);
        rvHistorial.setAdapter(adapter);
    }
}
