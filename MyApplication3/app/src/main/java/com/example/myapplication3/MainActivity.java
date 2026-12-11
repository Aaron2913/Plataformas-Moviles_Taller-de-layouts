package com.example.myapplication3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnHome = findViewById(R.id.btnHome);
        Button btnEx1 = findViewById(R.id.btnEx1);
        Button btnEx2 = findViewById(R.id.btnEx2);
        Button btnEx3 = findViewById(R.id.btnEx3);
        Button btnEx4 = findViewById(R.id.btnEx4);
        Button btnEx5 = findViewById(R.id.btnEx5);

        if (btnHome != null) {
            btnHome.setOnClickListener(v -> startActivity(new Intent(this, HomeActivity.class)));
        }
        if (btnEx1 != null) {
            btnEx1.setOnClickListener(v -> startActivity(new Intent(this, Ejercicio1Activity.class)));
        }
        if (btnEx2 != null) {
            btnEx2.setOnClickListener(v -> startActivity(new Intent(this, Ejercicio2Activity.class)));
        }
        if (btnEx3 != null) {
            btnEx3.setOnClickListener(v -> startActivity(new Intent(this, Ejercicio3Activity.class)));
        }
        if (btnEx4 != null) {
            btnEx4.setOnClickListener(v -> startActivity(new Intent(this, Ejercicio4Activity.class)));
        }
        if (btnEx5 != null) {
            btnEx5.setOnClickListener(v -> startActivity(new Intent(this, Ejercicio5Activity.class)));
        }
    }
}