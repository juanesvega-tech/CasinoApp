package com.example.casino.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.casino.MainActivity;
import com.example.casino.R;

public class MenuActivity extends AppCompatActivity {


    Button btnRegistrar;
    Button btnHistorial;
    Button btnCerrarSesion;

    String documento;
    String nombre;
    String lugar;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnHistorial = findViewById(R.id.btnHistorial);
        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        documento = getIntent().getStringExtra("documento");
        nombre = getIntent().getStringExtra("nombre");
        lugar = getIntent().getStringExtra("LugarEntrega");



        btnRegistrar.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, RegistroActivity.class);
            intent.putExtra("documento", documento);
            intent.putExtra("nombre", nombre);
            intent.putExtra("LugarEntrega", lugar);
            startActivity(intent);
        });


         btnHistorial.setOnClickListener(v -> {
             Intent intent = new Intent(MenuActivity.this, HistorialActivity.class);
             intent.putExtra("documento", documento);
             startActivity(intent);
         });

        btnCerrarSesion.setOnClickListener(v -> {
            Intent intent = new Intent(MenuActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });


    }
}