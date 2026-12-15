package com.example.casino.activity;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.example.casino.R;
import com.example.casino.dao.HorarioDAO;
import com.example.casino.dao.RegistroCasinoDAO;
import com.example.casino.dao.TipoDAO;
import com.example.casino.model.RegistroCasino;
import com.example.casino.model.Tipo;
import com.example.casino.util.NetworkUtils;

import java.util.ArrayList;


import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;

import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class RegistroActivity extends  AppCompatActivity{

    ImageButton btnVolver;
    TextView txtDocumento;
    TextView txtNombre;
    Spinner spTipo;
    Button btnRegistrar;

    String documento;
    String nombre;
    String lugar;

    ArrayList<Tipo> listaTipos;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        txtDocumento = findViewById(R.id.txtDocumento);
        txtNombre = findViewById(R.id.txtNombre);
        spTipo = findViewById(R.id.spTipo);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnVolver = findViewById(R.id.btnVolver);


        btnVolver.setOnClickListener(v->finish());


        documento = getIntent().getStringExtra("documento");
        nombre = getIntent().getStringExtra("nombre");
        lugar = getIntent().getStringExtra("LugarEntrega");

        txtDocumento.setText(documento);
        txtNombre.setText(nombre);

        cargarTipos();

        btnRegistrar.setOnClickListener(v -> confirmarRegistro());

    }

    private void confirmarRegistro() {

        AlertDialog dialog = new AlertDialog.Builder(
                this,
                android.R.style.Theme_DeviceDefault_Light_Dialog_Alert)
                .setTitle("Confirmar solicitud")
                .setMessage("¿Está seguro de solicitar el servicio de casino?\n\nUna vez registrado no podrá volver a solicitar el mismo tipo de comida durante el día.")
                .setPositiveButton("Aceptar", (d, w) -> registrarComida())
                .setNegativeButton("Cancelar", null)
                .create();

        dialog.show();

        dialog.getButton(AlertDialog.BUTTON_POSITIVE)
                .setTextColor(getResources().getColor(R.color.verde));

        dialog.getButton(AlertDialog.BUTTON_NEGATIVE)
                .setTextColor(getResources().getColor(R.color.dorado));

    }

    private void registrarComida(){

        if (spTipo.getSelectedItem() == null ||
                ((Tipo) spTipo.getSelectedItem()).getTipoNombre().equals("Cargando tipos de comida...")) {

            Toast.makeText(RegistroActivity.this,
                    "Selecciona un tipo de comida antes de registrar",
                    Toast.LENGTH_LONG).show();
            return;
        }

        if(!NetworkUtils.hayInternet(this)){
            Toast.makeText(this,
                    "Necesita conexión a Internet para solicitar el alimento",
                    Toast.LENGTH_LONG).show();
            return;
        }

        btnRegistrar.setEnabled(false);
        btnRegistrar.setText("PROCESANDO...");

        btnRegistrar.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.GRAY));


        Tipo tipoSeleccionado = (Tipo) spTipo.getSelectedItem();

        new Thread(() -> {

                boolean permitido =
                        new HorarioDAO().horarioPermitido(
                                tipoSeleccionado.getTipoId());

                    if (!permitido) {
                        runOnUiThread(() -> {

                            btnRegistrar.setEnabled(true);
                            btnRegistrar.setText("REGISTRAR");
                            btnRegistrar.setBackgroundTintList(
                                    android.content.res.ColorStateList.valueOf(
                                            getResources().getColor(R.color.dorado)));

                            if (!NetworkUtils.hayInternet(this)){
                                Toast.makeText(RegistroActivity.this,
                                        "Parece que te quedaste sin conexión a internet." +
                                        " Por favor, verifica tu red e inténtalo de nuevo.",
                                        Toast.LENGTH_LONG
                                ).show();
                                return;
                            }

                            Toast.makeText(
                                    RegistroActivity.this,
                                    "Fuera del horario permitido",
                                    Toast.LENGTH_LONG).show();
                        });

                        return;
                    }

                boolean yaSolicitado;

                try {

                    yaSolicitado = new RegistroCasinoDAO()
                            .yaSolicitoHoy(
                                    documento,
                                    tipoSeleccionado.getTipoId()
                            );

                } catch (Exception e) {

                    e.printStackTrace();

                    runOnUiThread(() -> {

                        btnRegistrar.setEnabled(true);

                        Toast.makeText(
                                RegistroActivity.this,
                                "No se pudo verificar el registro. Compruebe su conexión a Internet.",
                                Toast.LENGTH_LONG
                        ).show();
                    });

                    return;
                }

                if (yaSolicitado) {
                    runOnUiThread(()-> {

                        btnRegistrar.setEnabled(true);
                        btnRegistrar.setText("REGISTRAR");
                        btnRegistrar.setBackgroundTintList(
                                android.content.res.ColorStateList.valueOf(
                                        getResources().getColor(R.color.dorado)));

                        Toast.makeText(RegistroActivity.this,
                                "Ya solicitó este tipo de " +
                                        tipoSeleccionado.getTipoNombre() + " hoy", Toast.LENGTH_LONG).show();
                    });

                    return;
                }


                guardarRegistro(tipoSeleccionado);


        }).start();

    }

    private void guardarRegistro(Tipo tipoSeleccionado){

        RegistroCasino registro = new RegistroCasino();

        registro.setDocumento(documento);
        registro.setNombre(nombre);
        registro.setLugar(lugar);
        registro.setEstado("SOLICITADO");
        registro.setTipoId(tipoSeleccionado.getTipoId());

        new Thread(() -> {

            boolean respuesta =
                    new RegistroCasinoDAO().registrar(registro);

            runOnUiThread(() -> {

                btnRegistrar.setEnabled(true);
                btnRegistrar.setText("REGISTRAR");

                btnRegistrar.setBackgroundTintList(
                        android.content.res.ColorStateList.valueOf(
                                getResources().getColor(R.color.dorado)));

                if(respuesta){

                    Toast.makeText(
                            RegistroActivity.this,
                            "Registro guardado",
                            Toast.LENGTH_LONG).show();

                }else{

                    Toast.makeText(
                            RegistroActivity.this,
                            "Error al registrar",
                            Toast.LENGTH_LONG).show();
                }
            });

        }).start();

    }
    private void cargarTipos(){

        // Mostrar algo inmediatamente mientras consulta SQL Server
        ArrayList<Tipo> cargando = new ArrayList<>();

        Tipo tipoCargando = new Tipo();
        tipoCargando.setTipoNombre("Cargando tipos de comida...");

        cargando.add(tipoCargando);

        ArrayAdapter<Tipo> adapterCargando =
                new ArrayAdapter<>(
                        RegistroActivity.this,
                        android.R.layout.simple_spinner_item,
                        cargando
                );

        adapterCargando.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spTipo.setAdapter(adapterCargando);

        // Consulta SQL Server en segundo plano
        new Thread(() -> {

            listaTipos = new TipoDAO().listarTipos();

            runOnUiThread(() -> {

                if (!listaTipos.isEmpty()) {

                    ArrayAdapter<Tipo> adapter =
                            new ArrayAdapter<>(
                                    RegistroActivity.this,
                                    android.R.layout.simple_spinner_item,
                                    listaTipos
                            );

                    adapter.setDropDownViewResource(
                            android.R.layout.simple_spinner_dropdown_item
                    );

                    spTipo.setAdapter(adapter);

                } else {

                    ArrayList<Tipo> error = new ArrayList<>();

                    Tipo tipoError = new Tipo();
                    tipoError.setTipoNombre("No se pudieron cargar los tipos");

                    error.add(tipoError);

                    ArrayAdapter<Tipo> adapterError =
                            new ArrayAdapter<>(
                                    RegistroActivity.this,
                                    android.R.layout.simple_spinner_item,
                                    error
                            );

                    adapterError.setDropDownViewResource(
                            android.R.layout.simple_spinner_dropdown_item
                    );

                    spTipo.setAdapter(adapterError);
                }

            });

        }).start();
    }

}
