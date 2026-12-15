package com.example.casino.conexion;
import android.util.Log;
import java.sql.Connection;
import java.sql.DriverManager;
import com.example.casino.BuildConfig;
public class ConexionSQL {


    private static final String IP = BuildConfig.DB_IP;
    private static final String PUERTO = BuildConfig.DB_PORT;
    private static final String BASE = BuildConfig.DB_BASE;
    private static final String USUARIO = BuildConfig.DB_USER;
    private static final String PASSWORD = BuildConfig.DB_PASSWORD;

    public static Connection getConnection() {

        Connection conexion = null;

        try {

            Class.forName("net.sourceforge.jtds.jdbc.Driver");

            String url =
                    "jdbc:jtds:sqlserver://" +
                            IP + ":" +
                            PUERTO +
                            "/" +
                            BASE +
                            ";instance=SQLEXPRESS";

            conexion = DriverManager.getConnection(
                    url,
                    USUARIO,
                    PASSWORD
            );
            Log.d("CONEXION", "Conexión exitosa." + conexion);


        } catch (Exception e) {

            Log.d("CONEXION", "Conexión fallida." + e);
            e.printStackTrace();

        }

        return conexion;
    }


}
