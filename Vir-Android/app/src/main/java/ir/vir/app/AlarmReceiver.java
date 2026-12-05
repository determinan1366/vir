package ir.vir.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class AlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        String j = i.getStringExtra("json");
        if (j != null) Alarms.fire(c, j);
    }
}
