package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.adapters.ModeloAdapter;
import com.example.ac_api_13112025.models.Modelo;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class ModelosActivity extends AppCompatActivity {

    RecyclerView rvModelos;
    String marcaCodigo;
    ArrayList<Modelo> listaModelos = new ArrayList<>();
    ModeloAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_modelos);

        marcaCodigo = getIntent().getStringExtra("marcaCodigo");

        rvModelos = findViewById(R.id.rvModelos);
        rvModelos.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ModeloAdapter(listaModelos, modelo -> {
            Intent i = new Intent(ModelosActivity.this, AnosActivity.class);
            i.putExtra("marcaCodigo", marcaCodigo);
            i.putExtra("modeloCodigo", modelo.getCodigo());
            startActivity(i);
        });

        rvModelos.setAdapter(adapter);

        new LoadModelos().execute();
    }

    class LoadModelos extends AsyncTask<Void,Void,Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                String endpoint = "https://parallelum.com.br/fipe/api/v1/carros/marcas/" + marcaCodigo + "/modelos";
                URL url = new URL(endpoint);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;

                while((line = reader.readLine()) != null)
                    result.append(line);

                JSONObject obj = new JSONObject(result.toString());
                JSONArray arr = obj.getJSONArray("modelos");

                listaModelos.clear();

                for(int i=0;i<arr.length();i++){
                    JSONObject m = arr.getJSONObject(i);
                    listaModelos.add(new Modelo(m.getString("codigo"), m.getString("nome")));
                }

            } catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            adapter.notifyDataSetChanged();
        }
    }
}
