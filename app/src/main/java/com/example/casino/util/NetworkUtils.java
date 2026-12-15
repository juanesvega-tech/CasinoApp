package com.example.casino.util;


import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;

public class NetworkUtils {

    //clase para averiguar si tiene internet el usuario
    //el context recibe accder servicio del sistema

    public static boolean hayInternet(Context context) {



        //ConnectivityManager un servico que consulta el estado de la red
        ConnectivityManager cm =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);

        if (cm == null) return false;

        //getNetworkCapabilities obtiene la velocidad, tipo de conexion
        NetworkCapabilities capabilities =
                cm.getNetworkCapabilities(cm.getActiveNetwork());


        // y devuelven false si no llegan a detectar el sistema
        if (capabilities == null) return false;

        //NET_CAPABILITY_VALIDATED es el que verifica real si tiene internet
        // luego verifica por cual medio de esta conectado

        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
                && (
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                        || capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
                        || capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
        );
    }

}