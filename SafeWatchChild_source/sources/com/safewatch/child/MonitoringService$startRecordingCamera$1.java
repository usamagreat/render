package com.safewatch.child;

import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.File;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: MonitoringService.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
final class MonitoringService$startRecordingCamera$1 extends Lambda implements Function1<File, Unit> {
    final /* synthetic */ boolean $wasLive;
    final /* synthetic */ MonitoringService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MonitoringService$startRecordingCamera$1(MonitoringService monitoringService, boolean z) {
        super(1);
        this.this$0 = monitoringService;
        this.$wasLive = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(File file) {
        invoke2(file);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(File file) {
        ScheduledExecutorService scheduledExecutorService;
        if (file != null && file.exists()) {
            this.this$0.uploadFile(file);
        }
        if (this.$wasLive) {
            scheduledExecutorService = this.this$0.executor;
            if (scheduledExecutorService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                scheduledExecutorService = null;
            }
            final MonitoringService monitoringService = this.this$0;
            scheduledExecutorService.execute(new Runnable() { // from class: com.safewatch.child.MonitoringService$startRecordingCamera$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    MonitoringService$startRecordingCamera$1.invoke$lambda$0(MonitoringService.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(MonitoringService this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        MonitoringService.startCamera$default(this$0, null, 1, null);
    }
}
