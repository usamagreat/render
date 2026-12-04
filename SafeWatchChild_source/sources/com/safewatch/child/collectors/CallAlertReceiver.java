package com.safewatch.child.collectors;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.telephony.TelephonyManager;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.safewatch.child.MonitoringService;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: CallAlertReceiver.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/safewatch/child/collectors/CallAlertReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "checkAndAlert", "", "context", "Landroid/content/Context;", "number", "", "state", "onReceive", "intent", "Landroid/content/Intent;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class CallAlertReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        try {
            String str2 = null;
            if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.PHONE_STATE")) {
                str = intent.getStringExtra("state");
                if (Intrinsics.areEqual(str, TelephonyManager.EXTRA_STATE_RINGING)) {
                    str2 = intent.getStringExtra("incoming_number");
                }
            } else if (Intrinsics.areEqual(intent.getAction(), "android.intent.action.NEW_OUTGOING_CALL")) {
                str2 = intent.getStringExtra("android.intent.extra.PHONE_NUMBER");
                str = "OUTGOING";
            } else {
                str = null;
            }
            String str3 = str2;
            if (str3 != null && str3.length() != 0) {
                Log.i("CallAlertReceiver", "Call detected: " + str2 + ", State: " + str);
                if (str == null) {
                    str = "UNKNOWN";
                }
                checkAndAlert(context, str2, str);
            }
        } catch (Exception e) {
            Log.e("CallAlertReceiver", "Error: " + e.getMessage());
        }
    }

    private final void checkAndAlert(Context context, String number, String state) {
        String string = context.getSharedPreferences("safewatch_prefs", 0).getString("alert_numbers", "");
        if (string == null) {
            string = "";
        }
        String str = string;
        if (str.length() == 0) {
            return;
        }
        List split$default = StringsKt.split$default((CharSequence) str, new String[]{","}, false, 0, 6, (Object) null);
        String replace = new Regex("[^0-9+]").replace(number, "");
        Iterator it = split$default.iterator();
        while (it.hasNext()) {
            String replace2 = new Regex("[^0-9+]").replace((String) it.next(), "");
            if (replace2.length() > 0) {
                String str2 = replace;
                if (StringsKt.contains$default((CharSequence) str2, (CharSequence) replace2, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) replace2, (CharSequence) str2, false, 2, (Object) null)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", "call_alert");
                    jSONObject.put("number", number);
                    jSONObject.put("state", state);
                    jSONObject.put("ts", System.currentTimeMillis());
                    MonitoringService.INSTANCE.handleTouchEvent(jSONObject);
                    return;
                }
            }
        }
    }
}
