package com.example.casino.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.casino.R;
import com.example.casino.adapter.HistorialAdapter;
import com.example.casino.dao.RegistroCasinoDAO;
import com.example.casino.model.RegistroCasino;
import com.example.casino.util.NetworkUtils;

import java.util.ArrayList;

public class HistorialActivity extends AppCompatActivity {

    RecyclerView rvHistorial;
    ImageButton btnVolver;
    TextView txtSinRegistros;
    ProgressBar progreso;

    ArrayList<RegistroCasino> lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_historial);

        rvHistorial = findViewById(R.id.rvHistorial);
        btnVolver = findViewById(R.id.btnVolver);
        txtSinRegistros = findViewById(R.id.txtSinRegistros);
        progreso = findViewById(R.id.progreso);

        rvHistorial.setLayoutManager(new LinearLayoutManager(this));

        btnVolver.setOnClickListener(v -> finish());

        String documento = getIntent().getStringExtra("documento");

        cargarHistorial(documento);

    }

    private void cargarHistorial(String documento){

        progreso.setVisibility(View.VISIBLE);
        rvHistorial.setVisibility(View.GONE);

        if(!NetworkUtils.hayInternet(this)){

            progreso.setVisibility(View.GONE);

            Toast.makeText(this,
                    "Necesita conexión a Internet para ver tu historial"
                    ,Toast.LENGTH_LONG).show();
            return;
        }

        new Thread(() -> {

            lista = new RegistroCasinoDAO().historialMes(documento);


            runOnUiThread(() -> {
                progreso.setVisibility(View.GONE);

                if(lista.isEmpty()){

                    txtSinRegistros.setVisibility(View.VISIBLE);
                    rvHistorial.setVisibility(View.GONE);

                }else{

                    txtSinRegistros.setVisibility(View.GONE);
                    rvHistorial.setVisibility(View.VISIBLE);

                    HistorialAdapter adapter =
                            new HistorialAdapter(lista);

                    rvHistorial.setAdapter(adapter);

                }

            });

        }).start();

    }

}