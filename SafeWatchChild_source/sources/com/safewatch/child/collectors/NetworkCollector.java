package com.safewatch.child.collectors;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: NetworkCollector.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\b\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/safewatch/child/collectors/NetworkCollector;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "collect", "Lorg/json/JSONObject;", "getAllNetworkInterfaces", "", "getNetworkType", "cm", "Landroid/net/ConnectivityManager;", "intToIp", "i", "", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class NetworkCollector {
    private final Context context;

    public NetworkCollector(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final JSONObject collect() {
        String str;
        Object systemService = this.context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Object systemService2 = this.context.getSystemService("wifi");
        Intrinsics.checkNotNull(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        Object systemService3 = this.context.getSystemService("phone");
        Intrinsics.checkNotNull(systemService3, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService3;
        WifiInfo connectionInfo = ((WifiManager) systemService2).getConnectionInfo();
        String intToIp = intToIp(connectionInfo.getIpAddress());
        String ssid = connectionInfo.getSSID();
        if (ssid == null || (str = StringsKt.removeSurrounding(ssid, (CharSequence) "\"")) == null) {
            str = "Unknown";
        }
        String allNetworkInterfaces = getAllNetworkInterfaces();
        String networkType = getNetworkType(connectivityManager);
        String networkOperatorName = telephonyManager.getNetworkOperatorName();
        if (networkOperatorName == null) {
            networkOperatorName = "N/A";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "network");
        jSONObject.put("wifiIp", intToIp);
        jSONObject.put("ssid", str);
        jSONObject.put("carrierName", networkOperatorName);
        jSONObject.put("networkType", networkType);
        jSONObject.put("allIps", allNetworkInterfaces);
        jSONObject.put("ts", System.currentTimeMillis());
        return jSONObject;
    }

    private final String intToIp(int i) {
        return i == 0 ? "N/A" : new StringBuilder().append(i & 255).append('.').append((i >> 8) & 255).append('.').append((i >> 16) & 255).append('.').append((i >> 24) & 255).toString();
    }

    private final String getAllNetworkInterfaces() {
        try {
            StringBuilder sb = new StringBuilder();
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces != null) {
                ArrayList list = Collections.list(networkInterfaces);
                Intrinsics.checkNotNullExpressionValue(list, "list(...)");
                ArrayList<NetworkInterface> arrayList = list;
                if (arrayList != null) {
                    for (NetworkInterface networkInterface : arrayList) {
                        Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
                        if (inetAddresses != null) {
                            ArrayList list2 = Collections.list(inetAddresses);
                            Intrinsics.checkNotNullExpressionValue(list2, "list(...)");
                            ArrayList arrayList2 = list2;
                            if (arrayList2 != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (Object obj : arrayList2) {
                                    if (!((InetAddress) obj).isLoopbackAddress()) {
                                        arrayList3.add(obj);
                                    }
                                }
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    sb.append(networkInterface.getName() + ": " + ((InetAddress) it.next()).getHostAddress() + ", ");
                                }
                            }
                        }
                    }
                }
            }
            String sb2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
            return StringsKt.trimEnd(sb2, ',', ' ');
        } catch (Exception unused) {
            return "N/A";
        }
    }

    private final String getNetworkType(ConnectivityManager cm) {
        NetworkCapabilities networkCapabilities;
        Network activeNetwork = cm.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = cm.getNetworkCapabilities(activeNetwork)) == null) ? "None" : networkCapabilities.hasTransport(1) ? "WiFi" : networkCapabilities.hasTransport(0) ? "Cellular" : networkCapabilities.hasTransport(3) ? "Ethernet" : "Other";
    }
}
