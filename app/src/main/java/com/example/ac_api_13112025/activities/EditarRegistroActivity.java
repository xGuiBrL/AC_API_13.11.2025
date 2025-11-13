package com.example.ac_api_13112025.activities;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.ac_api_13112025.DBHelper;
import com.example.ac_api_13112025.R;
import com.example.ac_api_13112025.models.MisRegistro;

public class EditarRegistroActivity extends AppCompatActivity {

    EditText edtNombre, edtModelo, edtAno, edtCombustible, edtValor, edtReferencia;
    Button btnActualizar, btnEliminar;
    DBHelper db;
    MisRegistro registro;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_crear_registro); // Reutilizamos el mismo layout

        edtNombre = findViewById(R.id.edtNombre);
        edtModelo = findViewById(R.id.edtModelo);
        edtAno = findViewById(R.id.edtAno);
        edtCombustible = findViewById(R.id.edtCombustible);
        edtValor = findViewById(R.id.edtValor);
        edtReferencia = findViewById(R.id.edtReferencia);

        btnActualizar = findViewById(R.id.btnGuardar);
        btnActualizar.setText("Actualizar");

        btnEliminar = new Button(this);
        btnEliminar.setText("Eliminar");
        ((LinearLayout) edtReferencia.getParent()).addView(btnEliminar);

        db = new DBHelper(this);

        id = getIntent().getIntExtra("id", -1);
        registro = db.obtenerRegistroPorId(id);

        edtNombre.setText(registro.getNombre());
        edtModelo.setText(registro.getModelo());
        edtAno.setText(String.valueOf(registro.getAno()));
        edtCombustible.setText(registro.getCombustible());
        edtValor.setText(registro.getValor());
        edtReferencia.setText(registro.getReferencia());

        btnActualizar.setOnClickListener(v -> {
            db.actualizarRegistro(
                    id,
                    edtNombre.getText().toString(),
                    edtModelo.getText().toString(),
                    Integer.parseInt(edtAno.getText().toString()),
                    edtCombustible.getText().toString(),
                    edtValor.getText().toString(),
                    edtReferencia.getText().toString()
            );
            Toast.makeText(this, "Actualizado", Toast.LENGTH_SHORT).show();
            finish();
        });

        btnEliminar.setOnClickListener(v -> {
            db.eliminarRegistro(id);
            Toast.makeText(this, "Eliminado", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
