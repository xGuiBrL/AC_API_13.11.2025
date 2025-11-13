package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.ac_api_13112025.DBHelper;
import com.example.ac_api_13112025.R;

public class CrearRegistroActivity extends AppCompatActivity {

    EditText edtNombre, edtModelo, edtAno, edtCombustible, edtValor, edtReferencia;
    Button btnGuardar;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crear_registro);

        edtNombre = findViewById(R.id.edtNombre);
        edtModelo = findViewById(R.id.edtModelo);
        edtAno = findViewById(R.id.edtAno);
        edtCombustible = findViewById(R.id.edtCombustible);
        edtValor = findViewById(R.id.edtValor);
        edtReferencia = findViewById(R.id.edtReferencia);

        btnGuardar = findViewById(R.id.btnGuardar);
        db = new DBHelper(this);

        btnGuardar.setOnClickListener(v -> {
            db.insertarMiRegistro(
                    edtNombre.getText().toString(),
                    edtModelo.getText().toString(),
                    Integer.parseInt(edtAno.getText().toString()),
                    edtCombustible.getText().toString(),
                    edtValor.getText().toString(),
                    edtReferencia.getText().toString()
            );
            Toast.makeText(this, "Guardado", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
