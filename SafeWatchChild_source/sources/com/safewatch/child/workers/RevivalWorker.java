package com.safewatch.child.workers;

import android.content.Context;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.safewatch.child.MonitoringService;
import com.safewatch.child.services.NetworkWatchdogService;
import com.safewatch.child.services.WatchdogService;
import com.safewatch.child.utils.ServiceUtils;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RevivalWorker.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/safewatch/child/workers/RevivalWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "TAG", "", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class RevivalWorker extends CoroutineWorker {
    private final String TAG;
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevivalWorker(Context context, WorkerParameters params) {
        super(context, params);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.context = context;
        this.TAG = "RevivalWorker";
    }

    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        boolean z;
        Log.d(this.TAG, "RevivalWorker running — deep health check");
        boolean z2 = true;
        if (ServiceUtils.INSTANCE.isServiceRunning(this.context, MonitoringService.class)) {
            z = false;
        } else {
            Log.w(this.TAG, "MonitoringService dead — reviving!");
            ServiceUtils.INSTANCE.startMonitoringService(this.context);
            z = true;
        }
        if (!ServiceUtils.INSTANCE.isServiceRunning(this.context, WatchdogService.class)) {
            Log.w(this.TAG, "WatchdogService dead — reviving!");
            ServiceUtils.INSTANCE.startWatchdogService(this.context);
            z = true;
        }
        if (ServiceUtils.INSTANCE.isServiceRunning(this.context, NetworkWatchdogService.class)) {
            z2 = z;
        } else {
            Log.w(this.TAG, "NetworkWatchdogService dead — reviving!");
            ServiceUtils.INSTANCE.startNetworkWatchdogService(this.context);
        }
        ServiceUtils.INSTANCE.startOverlayService(this.context);
        ServiceUtils.scheduleHeartbeat$default(ServiceUtils.INSTANCE, this.context, 0L, 2, null);
        Log.d(this.TAG, z2 ? "Successfully revived dead services!" : "All services healthy ✓");
        ListenableWorker.Result success = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(success, "success(...)");
        return success;
    }
}
