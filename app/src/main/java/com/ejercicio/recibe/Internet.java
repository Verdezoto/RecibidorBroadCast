package com.ejercicio.recibe;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.widget.Toast;

public class Internet extends BroadcastReceiver {

    @Override
    public void onReceive(Context contexto, Intent intento)
    {
        if (ConnectivityManager.CONNECTIVITY_ACTION.equals(intento.getAction())){

            boolean noHayConexion = intento.getBooleanExtra
                    (ConnectivityManager.EXTRA_NO_CONNECTIVITY, false);

            if(noHayConexion){
                Toast.makeText(contexto, "Sin conexion a internet", Toast.LENGTH_LONG).show();
            }else{
                Toast.makeText(contexto, "Conexion a internet", Toast.LENGTH_LONG).show();
            }
        }
    }
}
