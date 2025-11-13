package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.adapters.MarcaAdapter;
import com.example.ac_api_13112025.models.Marca;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

public class MarcasActivity extends AppCompatActivity {

    RecyclerView rvMarcas;
    ArrayList<Marca> listaMarcas = new ArrayList<>();
    MarcaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marcas);

        rvMarcas = findViewById(R.id.rvMarcas);
        rvMarcas.setLayoutManager(new LinearLayoutManager(this));

        adapter = new MarcaAdapter(listaMarcas, marca -> {
            Intent i = new Intent(MarcasActivity.this, ModelosActivity.class);
            i.putExtra("marcaCodigo", marca.getCodigo());
            startActivity(i);
        });

        rvMarcas.setAdapter(adapter);

        new LoadMarcas().execute();
    }

    class LoadMarcas extends AsyncTask<Void,Void,Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                URL url = new URL("https://parallelum.com.br/fipe/api/v1/carros/marcas");
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;

                while((line = reader.readLine()) != null)
                    result.append(line);

                JSONArray arr = new JSONArray(result.toString());

                listaMarcas.clear();

                for(int i=0;i<arr.length();i++){
                    JSONObject obj = arr.getJSONObject(i);
                    listaMarcas.add(new Marca(obj.getString("codigo"), obj.getString("nome")));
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
