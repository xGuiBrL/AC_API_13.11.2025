package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.models.Ano;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class AnosActivity extends AppCompatActivity {

    RecyclerView rvAnos;
    String marcaCodigo, modeloCodigo;
    ArrayList<Ano> listaAnos = new ArrayList<>();
    com.example.ac_api_13112025.adapters.AnosAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_anos);

        marcaCodigo = getIntent().getStringExtra("marcaCodigo");
        modeloCodigo = getIntent().getStringExtra("modeloCodigo");

        rvAnos = findViewById(R.id.rvAnos);
        rvAnos.setLayoutManager(new LinearLayoutManager(this));

        adapter = new com.example.ac_api_13112025.adapters.AnosAdapter(listaAnos, ano -> {
            Intent i = new Intent(AnosActivity.this, PrecioActivity.class);
            i.putExtra("marcaCodigo", marcaCodigo);
            i.putExtra("modeloCodigo", modeloCodigo);
            i.putExtra("anoCodigo", ano.getCodigo());
            startActivity(i);
        });

        rvAnos.setAdapter(adapter);

        new LoadAnos().execute();
    }

    class LoadAnos extends AsyncTask<Void,Void,Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                String endpoint = "https://parallelum.com.br/fipe/api/v1/carros/marcas/" +
                        marcaCodigo + "/modelos/" + modeloCodigo + "/anos";

                URL url = new URL(endpoint);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;

                while((line = reader.readLine()) != null)
                    result.append(line);

                JSONArray arr = new JSONArray(result.toString());

                listaAnos.clear();

                for(int i=0;i<arr.length();i++){
                    JSONObject obj = arr.getJSONObject(i);
                    listaAnos.add(new Ano(obj.getString("codigo"), obj.getString("nome")));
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
