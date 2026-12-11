package com.example.myapplication3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Ejercicio2Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio2_relativelayout);

        Button btnLeerMas = findViewById(R.id.btnLeerMas);

        btnLeerMas.setOnClickListener(v -> 
            Toast.makeText(this, "Abriendo artículo completo de noticia...", Toast.LENGTH_SHORT).show()
        );

        Button btnRegresar = findViewById(R.id.btnRegresar);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }
    }
}