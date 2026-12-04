package com.safewatch.child;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MonitoringService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "connected", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
final class MonitoringService$connectWebSocket$2 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MonitoringService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MonitoringService$connectWebSocket$2(MonitoringService monitoringService) {
        super(1);
        this.this$0 = monitoringService;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        ScheduledExecutorService scheduledExecutorService;
        Log.i("MonitoringService", "WebSocket connected=" + z);
        if (z) {
            scheduledExecutorService = this.this$0.executor;
            if (scheduledExecutorService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                scheduledExecutorService = null;
            }
            final MonitoringService monitoringService = this.this$0;
            scheduledExecutorService.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$connectWebSocket$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MonitoringService$connectWebSocket$2.invoke$lambda$0(MonitoringService.this);
                }
            });
            this.this$0.startPeriodicPush();
            return;
        }
        this.this$0.stopPeriodicPush();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.pushFullSnapshot();
    }
}
