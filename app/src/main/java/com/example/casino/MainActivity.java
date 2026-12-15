package com.example.casino;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.CheckBox;

import androidx.appcompat.app.AppCompatActivity;

import com.example.casino.activity.MenuActivity;
import com.example.casino.dao.EmpleadoDAO;
import com.example.casino.model.Empleado;
import com.example.casino.util.NetworkUtils;

public class MainActivity extends AppCompatActivity {

    EditText txtDocumento;
    EditText txtPassword;
    Button btnIngresar;
    CheckBox chkRecordar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtDocumento = findViewById(R.id.txtDocumento);
        txtPassword = findViewById(R.id.txtPassword);
        btnIngresar = findViewById(R.id.btnIngresar);
        chkRecordar = findViewById(R.id.chkRecordar);

        btnIngresar.setOnClickListener(v -> {

            String documento = txtDocumento.getText().toString().trim();
            String password = txtPassword.getText().toString().trim();

            if(documento.isEmpty() || password.isEmpty()){

                Toast.makeText(this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT).show();

                return;

            }

            if(!NetworkUtils.hayInternet(this)){
                Toast.makeText(this,
                        "Necesita conexión a Internet para ingresar.",
                        Toast.LENGTH_LONG).show();
                return;
            }

            btnIngresar.setEnabled(false);
            btnIngresar.setText("Ingresando...");

            new Thread(() -> {

                Empleado empleado =
                        new EmpleadoDAO().login(documento,password);

                runOnUiThread(() -> {

                    btnIngresar.setEnabled(true);
                    btnIngresar.setText("Ingresar");

                    if(empleado != null){

                        SharedPreferences preferencias =
                                getSharedPreferences("LOGIN", MODE_PRIVATE);

                        SharedPreferences.Editor editor = preferencias.edit();

                        if(chkRecordar.isChecked()){

                            editor.putString("documento", documento);
                            editor.putString("password", password);
                            editor.putBoolean("recordar", true);

                        }else{

                            editor.clear();

                        }

                        editor.apply();

                        Intent intent = new Intent(MainActivity.this, MenuActivity.class);
                        intent.putExtra("documento", empleado.getDocumento());
                        intent.putExtra("nombre", empleado.getNombre());
                        intent.putExtra("LugarEntrega", empleado.getLugar() );
                        startActivity(intent);
                        finish();

                    }else{

                        Toast.makeText(this,
                                "Documento o contraseña incorrectos",
                                Toast.LENGTH_LONG).show();

                    }

                });

            }).start();

        });


        SharedPreferences preferencias = getSharedPreferences("LOGIN", MODE_PRIVATE);

        boolean recordar = preferencias.getBoolean("recordar", false);

        chkRecordar.setChecked(recordar);

        if (recordar) {
            txtDocumento.setText(preferencias.getString("documento", ""));
            txtPassword.setText(preferencias.getString("password", ""));
        }

    }
}