package com.example.myapplication3;

import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Ejercicio4Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ejercicio4_framelayout);

        FrameLayout frameBadge = findViewById(R.id.frameNotificationBadge);

        frameBadge.setOnClickListener(v -> 
            Toast.makeText(this, "Tienes 3 notificaciones pendientes", Toast.LENGTH_SHORT).show()
        );

        android.widget.Button btnRegresar = findViewById(R.id.btnRegresar);
        if (btnRegresar != null) {
            btnRegresar.setOnClickListener(v -> finish());
        }
    }
}