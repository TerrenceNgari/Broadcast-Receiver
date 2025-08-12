package com.example.br1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class MyBroadcastReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent.getAction() != null) {
                if (intent.getAction().equals(Intent.ACTION_AIRPLANE_MODE_CHANGED)) {
                Log.d("MyBroadcastReceiver", "Boot Completed");

            } else if (intent.getAction().equals(Intent.ACTION_AIRPLANE_MODE_CHANGED)) {
                boolean isAirplaneModeOn = intent.getBooleanExtra("state", false);
                if (isAirplaneModeOn) {
                    Log.d("MyBroadcastReceiver", "Static Airplane mode turned on");
                } else {
                    Log.d("MyBroadcastReceiver", "Static Airplane mode turned off");
                  }
            }
        }
    }
}



