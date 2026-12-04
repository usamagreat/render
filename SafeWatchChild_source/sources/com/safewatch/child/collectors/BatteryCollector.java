package com.safewatch.child.collectors;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* compiled from: BatteryCollector.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/safewatch/child/collectors/BatteryCollector;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "collect", "Lorg/json/JSONObject;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class BatteryCollector {
    private final Context context;

    public BatteryCollector(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final JSONObject collect() {
        Intent registerReceiver = this.context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = registerReceiver != null ? registerReceiver.getIntExtra("level", -1) : -1;
        int intExtra2 = registerReceiver != null ? registerReceiver.getIntExtra("scale", 100) : 100;
        int intExtra3 = registerReceiver != null ? registerReceiver.getIntExtra(NotificationCompat.CATEGORY_STATUS, -1) : -1;
        int intExtra4 = registerReceiver != null ? registerReceiver.getIntExtra("plugged", -1) : -1;
        int intExtra5 = registerReceiver != null ? registerReceiver.getIntExtra("health", -1) : -1;
        double intExtra6 = (registerReceiver != null ? registerReceiver.getIntExtra("temperature", 0) : 0) / 10.0d;
        int intExtra7 = registerReceiver != null ? registerReceiver.getIntExtra("voltage", 0) : 0;
        int i = intExtra2 > 0 ? (intExtra * 100) / intExtra2 : -1;
        String str = "Unknown";
        String str2 = intExtra3 != 2 ? intExtra3 != 3 ? intExtra3 != 4 ? intExtra3 != 5 ? "Unknown" : "Full" : "Not Charging" : "Discharging" : "Charging";
        String str3 = intExtra4 != 1 ? intExtra4 != 2 ? intExtra4 != 4 ? "Unplugged" : "Wireless" : "USB" : "AC";
        if (intExtra5 == 2) {
            str = "Good";
        } else if (intExtra5 == 3) {
            str = "Overheat";
        } else if (intExtra5 == 4) {
            str = "Dead";
        } else if (intExtra5 == 5) {
            str = "Over Voltage";
        } else if (intExtra5 == 7) {
            str = "Cold";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "battery");
        jSONObject.put("percentage", i);
        jSONObject.put(NotificationCompat.CATEGORY_STATUS, str2);
        jSONObject.put("chargeSource", str3);
        jSONObject.put("health", str);
        jSONObject.put("temperatureC", intExtra6);
        jSONObject.put("voltageV", intExtra7 / 1000.0d);
        jSONObject.put("ts", System.currentTimeMillis());
        return jSONObject;
    }
}
