package com.example.ac_api_13112025;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.ac_api_13112025.activities.MarcasActivity;
import com.example.ac_api_13112025.activities.HistorialActivity;
import com.example.ac_api_13112025.activities.MisRegistrosActivity;

public class MainActivity extends AppCompatActivity {

    Button btnBuscarVehiculo, btnHistorial, btnMisRegistros;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnBuscarVehiculo = findViewById(R.id.btnBuscarVehiculo);
        btnHistorial = findViewById(R.id.btnHistorial);

        btnBuscarVehiculo.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MarcasActivity.class))
        );

        btnHistorial.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, HistorialActivity.class))
        );

        btnMisRegistros = findViewById(R.id.btnMisRegistros);

        btnMisRegistros.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, MisRegistrosActivity.class))
        );
    }
}
