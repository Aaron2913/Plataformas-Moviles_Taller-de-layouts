package com.example.myapplication3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Ejercicio1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio1_linearlayout);

        Button btnAction1 = findViewById(R.id.btnAction1);
        Button btnAction2 = findViewById(R.id.btnAction2);
        Button btnShare = findViewById(R.id.btnShare);

        btnAction1.setOnClickListener(v -> 
            Toast.makeText(this, "Enviando mensaje al perfil...", Toast.LENGTH_SHORT).show()
        );

        btnAction2.setOnClickListener(v -> 
            Toast.makeText(this, "¡Ahora sigues a este usuario!", Toast.LENGTH_SHORT).show()
        );

        btnShare.setOnClickListener(v -> 
            Toast.makeText(this, "Compartiendo perfil...", Toast.LENGTH_SHORT).show()
        );

        Button btnRegresar = findViewById(R.id.btnRegresar);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }
    }
}