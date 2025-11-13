package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.DBHelper;
import com.example.ac_api_13112025.models.Precio;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class PrecioActivity extends AppCompatActivity {

    String marcaCodigo, modeloCodigo, anoCodigo;
    TextView txtResultado;
    Button btnGuardar;

    Precio precioObtenido = null;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_precio);

        marcaCodigo = getIntent().getStringExtra("marcaCodigo");
        modeloCodigo = getIntent().getStringExtra("modeloCodigo");
        anoCodigo = getIntent().getStringExtra("anoCodigo");

        txtResultado = findViewById(R.id.txtResultado);
        btnGuardar = findViewById(R.id.btnGuardar);
        db = new DBHelper(this);

        btnGuardar.setOnClickListener(v -> {
            if(precioObtenido != null){
                db.insertarHistorial(precioObtenido);
                Toast.makeText(this, "Guardado en historial", Toast.LENGTH_SHORT).show();
            }
        });

        new LoadPrecio().execute();
    }

    class LoadPrecio extends AsyncTask<Void,Void,Void> {

        @Override
        protected Void doInBackground(Void... voids) {
            try {
                String endpoint = "https://parallelum.com.br/fipe/api/v1/carros/marcas/" +
                        marcaCodigo + "/modelos/" + modeloCodigo + "/anos/" + anoCodigo;

                URL url = new URL(endpoint);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.setRequestMethod("GET");

                BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                StringBuilder result = new StringBuilder();
                String line;

                while((line = reader.readLine()) != null)
                    result.append(line);

                JSONObject obj = new JSONObject(result.toString());

                precioObtenido = new Precio(
                        obj.getString("Marca"),
                        obj.getString("Modelo"),
                        obj.getInt("AnoModelo"),
                        obj.getString("Combustivel"),
                        obj.getString("Valor"),
                        obj.getString("MesReferencia")
                );

            } catch (Exception e){
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(Void unused) {
            if(precioObtenido == null){
                txtResultado.setText("Error al obtener datos");
                return;
            }

            txtResultado.setText(
                    "Marca: " + precioObtenido.getMarca() +
                            "\nModelo: " + precioObtenido.getModelo() +
                            "\nAño: " + precioObtenido.getAno() +
                            "\nCombustible: " + precioObtenido.getCombustivel() +
                            "\nValor: " + precioObtenido.getValor() +
                            "\nReferencia: " + precioObtenido.getReferencia()
            );
        }
    }
}
