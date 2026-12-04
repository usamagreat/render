package com.safewatch.child.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.work.Constraints;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ListenableWorker;
import androidx.work.NetworkType;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;
import com.safewatch.child.MonitoringService;
import com.safewatch.child.receivers.AlarmReceiver;
import com.safewatch.child.services.NetworkWatchdogService;
import com.safewatch.child.services.OverlayService;
import com.safewatch.child.services.WatchdogService;
import com.safewatch.child.workers.RevivalWorker;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ServiceUtils.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0002J\u001a\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\r2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0012J\u0018\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/safewatch/child/utils/ServiceUtils;", "", "()V", "HEARTBEAT_ACTION", "", "HEARTBEAT_INTERVAL_MS", "", "HEARTBEAT_REQUEST_CODE", "", "TAG", "ensureAllServicesRunning", "", "context", "Landroid/content/Context;", "hasBasicPermissions", "", "isServiceRunning", "serviceClass", "Ljava/lang/Class;", "scheduleHeartbeat", "delayMs", "scheduleRevivalWorker", "startAllServices", "startMonitoringService", "startNetworkWatchdogService", "startOverlayService", "startWatchdogService", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class ServiceUtils {
    public static final String HEARTBEAT_ACTION = "com.safewatch.child.HEARTBEAT";
    private static final long HEARTBEAT_INTERVAL_MS = 60000;
    public static final int HEARTBEAT_REQUEST_CODE = 9001;
    public static final ServiceUtils INSTANCE = new ServiceUtils();
    private static final String TAG = "ServiceUtils";

    private ServiceUtils() {
    }

    public final boolean isServiceRunning(Context context, Class<?> serviceClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningServiceInfo> runningServices = ((ActivityManager) systemService).getRunningServices(Integer.MAX_VALUE);
            Intrinsics.checkNotNullExpressionValue(runningServices, "getRunningServices(...)");
            List<ActivityManager.RunningServiceInfo> list = runningServices;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((ActivityManager.RunningServiceInfo) it.next()).service.getClassName(), serviceClass.getName())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            Log.e(TAG, "isServiceRunning error: " + e.getMessage());
            return false;
        }
    }

    public final void startMonitoringService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.startForegroundService(new Intent(context, (Class<?>) MonitoringService.class));
            Log.d(TAG, "MonitoringService start requested");
        } catch (Exception e) {
            Log.e(TAG, "Failed to start MonitoringService: " + e.getMessage());
        }
    }

    public final void startWatchdogService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.startForegroundService(new Intent(context, (Class<?>) WatchdogService.class));
            Log.d(TAG, "WatchdogService start requested");
        } catch (Exception e) {
            Log.e(TAG, "Failed to start WatchdogService: " + e.getMessage());
        }
    }

    public final void startOverlayService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.startService(new Intent(context, (Class<?>) OverlayService.class));
            Log.d(TAG, "OverlayService start requested");
        } catch (Exception e) {
            Log.e(TAG, "Failed to start OverlayService: " + e.getMessage());
        }
    }

    public final void startNetworkWatchdogService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            context.startForegroundService(new Intent(context, (Class<?>) NetworkWatchdogService.class));
            Log.d(TAG, "NetworkWatchdogService start requested");
        } catch (Exception e) {
            Log.e(TAG, "Failed to start NetworkWatchdogService: " + e.getMessage());
        }
    }

    public final void startAllServices(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        startMonitoringService(context);
        startWatchdogService(context);
        startNetworkWatchdogService(context);
        startOverlayService(context);
    }

    private final boolean hasBasicPermissions(Context context) {
        return Build.VERSION.SDK_INT < 33 || context.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == 0;
    }

    public final void ensureAllServicesRunning(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (!isServiceRunning(context, MonitoringService.class)) {
                startMonitoringService(context);
            }
            if (!isServiceRunning(context, WatchdogService.class)) {
                startWatchdogService(context);
            }
            if (!isServiceRunning(context, NetworkWatchdogService.class)) {
                startNetworkWatchdogService(context);
            }
            if (!isServiceRunning(context, OverlayService.class)) {
                startOverlayService(context);
            }
            Log.d(TAG, "ensureAllServicesRunning completed");
        } catch (Exception e) {
            Log.e(TAG, "ensureAllServicesRunning error: " + e.getMessage());
        }
    }

    public static /* synthetic */ void scheduleHeartbeat$default(ServiceUtils serviceUtils, Context context, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = HEARTBEAT_INTERVAL_MS;
        }
        serviceUtils.scheduleHeartbeat(context, j);
    }

    public final void scheduleHeartbeat(Context context, long delayMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            AlarmManager alarmManager = (AlarmManager) systemService;
            Intent intent = new Intent(context, (Class<?>) AlarmReceiver.class);
            intent.setAction(HEARTBEAT_ACTION);
            PendingIntent broadcast = PendingIntent.getBroadcast(context, HEARTBEAT_REQUEST_CODE, intent, 201326592);
            long currentTimeMillis = System.currentTimeMillis() + delayMs;
            if (Build.VERSION.SDK_INT >= 31) {
                if (alarmManager.canScheduleExactAlarms()) {
                    alarmManager.setExactAndAllowWhileIdle(0, currentTimeMillis, broadcast);
                } else {
                    alarmManager.setAndAllowWhileIdle(0, currentTimeMillis, broadcast);
                }
            } else {
                alarmManager.setExactAndAllowWhileIdle(0, currentTimeMillis, broadcast);
            }
            Log.d(TAG, "Heartbeat alarm scheduled");
        } catch (Exception e) {
            Log.e(TAG, "scheduleHeartbeat error: " + e.getMessage());
        }
    }

    public final void scheduleRevivalWorker(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            WorkManager.getInstance(context).enqueueUniquePeriodicWork("revival_worker", ExistingPeriodicWorkPolicy.KEEP, new PeriodicWorkRequest.Builder((Class<? extends ListenableWorker>) RevivalWorker.class, 15L, TimeUnit.MINUTES).setConstraints(new Constraints.Builder().setRequiredNetworkType(NetworkType.NOT_REQUIRED).build()).build());
            Log.d(TAG, "RevivalWorker scheduled");
        } catch (Exception e) {
            Log.e(TAG, "scheduleRevivalWorker error: " + e.getMessage());
        }
    }
}
