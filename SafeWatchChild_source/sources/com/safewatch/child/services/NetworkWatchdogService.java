package com.safewatch.child.services;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.IBinder;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.safewatch.child.ServerConfig;
import com.safewatch.child.receivers.AlarmReceiver;
import com.safewatch.child.utils.NotificationHelper;
import com.safewatch.child.utils.ServiceUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* compiled from: NetworkWatchdogService.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0004H\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\"\u0010\u0018\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0016J\u0012\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001e\u001a\u00020\u000eH\u0002J\b\u0010\u001f\u001a\u00020\u000eH\u0002J\b\u0010 \u001a\u00020\u0010H\u0002J\b\u0010!\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/safewatch/child/services/NetworkWatchdogService;", "Landroid/app/Service;", "()V", "TAG", "", "connectivityManager", "Landroid/net/ConnectivityManager;", "networkCallback", "Landroid/net/ConnectivityManager$NetworkCallback;", "serviceJob", "Lkotlinx/coroutines/CompletableJob;", "serviceScope", "Lkotlinx/coroutines/CoroutineScope;", "broadcastStatus", "", "connected", "", "message", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "", "flags", "startId", "onTaskRemoved", "rootIntent", "setupNetworkCallback", "startWatchdogLoop", "tryConnect", "tryConnectAndUpdateState", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class NetworkWatchdogService extends Service {
    private static volatile boolean isConnected;
    private static volatile int reconnectAttempts;
    private final String TAG = "NetworkWatchdog";
    private ConnectivityManager connectivityManager;
    private ConnectivityManager.NetworkCallback networkCallback;
    private final CompletableJob serviceJob;
    private final CoroutineScope serviceScope;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile String lastStatusMessage = "Not started";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    public NetworkWatchdogService() {
        CompletableJob Job$default;
        Job$default = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
        this.serviceJob = Job$default;
        this.serviceScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO().plus(Job$default));
    }

    /* compiled from: NetworkWatchdogService.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0003\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/safewatch/child/services/NetworkWatchdogService$Companion;", "", "()V", "isConnected", "", "()Z", "setConnected", "(Z)V", "lastStatusMessage", "", "getLastStatusMessage", "()Ljava/lang/String;", "setLastStatusMessage", "(Ljava/lang/String;)V", "reconnectAttempts", "", "getReconnectAttempts", "()I", "setReconnectAttempts", "(I)V", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isConnected() {
            return NetworkWatchdogService.isConnected;
        }

        public final void setConnected(boolean z) {
            NetworkWatchdogService.isConnected = z;
        }

        public final String getLastStatusMessage() {
            return NetworkWatchdogService.lastStatusMessage;
        }

        public final void setLastStatusMessage(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            NetworkWatchdogService.lastStatusMessage = str;
        }

        public final int getReconnectAttempts() {
            return NetworkWatchdogService.reconnectAttempts;
        }

        public final void setReconnectAttempts(int i) {
            NetworkWatchdogService.reconnectAttempts = i;
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d(this.TAG, "NetworkWatchdogService created");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(this.TAG, "NetworkWatchdogService starting");
        NetworkWatchdogService networkWatchdogService = this;
        NotificationHelper.INSTANCE.createChannels(networkWatchdogService);
        startForeground(1001, NotificationHelper.INSTANCE.buildWatchdogNotification(networkWatchdogService));
        setupNetworkCallback();
        startWatchdogLoop();
        return 1;
    }

    private final void setupNetworkCallback() {
        try {
            Object systemService = getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            this.connectivityManager = (ConnectivityManager) systemService;
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).build();
            ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.safewatch.child.services.NetworkWatchdogService$setupNetworkCallback$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    String str;
                    CoroutineScope coroutineScope;
                    Intrinsics.checkNotNullParameter(network, "network");
                    str = NetworkWatchdogService.this.TAG;
                    Log.d(str, "Network available, triggering immediate ping check");
                    if (NetworkWatchdogService.INSTANCE.isConnected()) {
                        return;
                    }
                    coroutineScope = NetworkWatchdogService.this.serviceScope;
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new NetworkWatchdogService$setupNetworkCallback$1$onAvailable$1(NetworkWatchdogService.this, null), 3, null);
                }
            };
            this.networkCallback = networkCallback;
            ConnectivityManager connectivityManager = this.connectivityManager;
            if (connectivityManager != null) {
                Intrinsics.checkNotNull(networkCallback);
                connectivityManager.registerNetworkCallback(build, networkCallback);
            }
        } catch (Exception e) {
            Log.e(this.TAG, "setupNetworkCallback error: " + e.getMessage());
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
        Log.w(this.TAG, "onTaskRemoved called - app swiped from recents. Restarting services immediately.");
        ServiceUtils serviceUtils = ServiceUtils.INSTANCE;
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        ServiceUtils.scheduleHeartbeat$default(serviceUtils, applicationContext, 0L, 2, null);
        Intent intent = new Intent(getApplicationContext(), (Class<?>) AlarmReceiver.class);
        intent.setAction(ServiceUtils.HEARTBEAT_ACTION);
        sendBroadcast(intent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        ConnectivityManager connectivityManager;
        super.onDestroy();
        try {
            ConnectivityManager.NetworkCallback networkCallback = this.networkCallback;
            if (networkCallback != null && (connectivityManager = this.connectivityManager) != null) {
                connectivityManager.unregisterNetworkCallback(networkCallback);
            }
        } catch (Exception unused) {
        }
        Job.DefaultImpls.cancel$default((Job) this.serviceJob, (CancellationException) null, 1, (Object) null);
        Log.w(this.TAG, "NetworkWatchdogService destroyed — will be restarted by watchdog");
    }

    private final void startWatchdogLoop() {
        BuildersKt__Builders_commonKt.launch$default(this.serviceScope, null, null, new NetworkWatchdogService$startWatchdogLoop$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void tryConnectAndUpdateState() {
        if (tryConnect()) {
            isConnected = true;
            reconnectAttempts = 0;
            lastStatusMessage = "✓ Connected to server";
            broadcastStatus(true, "Connected to " + ServerConfig.INSTANCE.getHTTP_URL());
            Log.d(this.TAG, "Connected. Checking again in 30s");
            return;
        }
        isConnected = false;
        reconnectAttempts++;
        lastStatusMessage = "✗ Disconnected (attempt #" + reconnectAttempts + ')';
        broadcastStatus(false, "Connection failed. Retry #" + reconnectAttempts + " in 10s…");
        Log.w(this.TAG, "Not connected. Retry #" + reconnectAttempts + " in 10s");
    }

    private final boolean tryConnect() {
        try {
            Log.d(this.TAG, "Attempting to ping " + ServerConfig.INSTANCE.getHTTP_URL() + Typography.ellipsis);
            URLConnection openConnection = new URL(ServerConfig.INSTANCE.getHTTP_URL() + "/health").openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setReadTimeout(5000);
            int responseCode = httpURLConnection.getResponseCode();
            return 200 <= responseCode && responseCode < 300;
        } catch (Exception e) {
            Log.e(this.TAG, "Connection attempt threw: " + e.getMessage());
            return false;
        }
    }

    private final void broadcastStatus(boolean connected, String message) {
        Intent intent = new Intent("com.safewatch.child.CONNECTION_STATUS");
        intent.putExtra("connected", connected);
        intent.putExtra("message", message);
        sendBroadcast(intent);
    }
}
