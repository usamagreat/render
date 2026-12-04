package com.safewatch.child.services;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatchdogService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.safewatch.child.services.WatchdogService$startWatchdogLoop$1", f = "WatchdogService.kt", i = {0, 1}, l = {106, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes.dex */
final class WatchdogService$startWatchdogLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WatchdogService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WatchdogService$startWatchdogLoop$1(WatchdogService watchdogService, Continuation<? super WatchdogService$startWatchdogLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = watchdogService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WatchdogService$startWatchdogLoop$1 watchdogService$startWatchdogLoop$1 = new WatchdogService$startWatchdogLoop$1(this.this$0, continuation);
        watchdogService$startWatchdogLoop$1.L$0 = obj;
        return watchdogService$startWatchdogLoop$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WatchdogService$startWatchdogLoop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00b1 -> B:7:0x0036). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.String r0 = "getApplicationContext(...)"
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r13.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L2d
            if (r2 == r4) goto L20
            if (r2 != r3) goto L18
            java.lang.Object r2 = r13.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r14)
            goto L35
        L18:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L20:
            java.lang.Object r2 = r13.L$0
            kotlinx.coroutines.CoroutineScope r2 = (kotlinx.coroutines.CoroutineScope) r2
            kotlin.ResultKt.throwOnFailure(r14)     // Catch: java.lang.Exception -> L28
            goto L35
        L28:
            r14 = move-exception
            r5 = r2
            r2 = r1
            r1 = r13
            goto L85
        L2d:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.L$0
            kotlinx.coroutines.CoroutineScope r14 = (kotlinx.coroutines.CoroutineScope) r14
            r2 = r14
        L35:
            r14 = r13
        L36:
            boolean r5 = kotlinx.coroutines.CoroutineScopeKt.isActive(r2)
            if (r5 == 0) goto Lb5
            com.safewatch.child.utils.ServiceUtils r5 = com.safewatch.child.utils.ServiceUtils.INSTANCE     // Catch: java.lang.Exception -> L7f
            com.safewatch.child.services.WatchdogService r6 = r14.this$0     // Catch: java.lang.Exception -> L7f
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Exception -> L7f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L7f
            r5.ensureAllServicesRunning(r6)     // Catch: java.lang.Exception -> L7f
            com.safewatch.child.utils.ServiceUtils r5 = com.safewatch.child.utils.ServiceUtils.INSTANCE     // Catch: java.lang.Exception -> L7f
            com.safewatch.child.services.WatchdogService r6 = r14.this$0     // Catch: java.lang.Exception -> L7f
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Exception -> L7f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)     // Catch: java.lang.Exception -> L7f
            java.lang.Class<com.safewatch.child.MonitoringService> r7 = com.safewatch.child.MonitoringService.class
            boolean r5 = r5.isServiceRunning(r6, r7)     // Catch: java.lang.Exception -> L7f
            if (r5 != 0) goto L6f
            com.safewatch.child.utils.ServiceUtils r6 = com.safewatch.child.utils.ServiceUtils.INSTANCE     // Catch: java.lang.Exception -> L7f
            com.safewatch.child.services.WatchdogService r5 = r14.this$0     // Catch: java.lang.Exception -> L7f
            android.content.Context r7 = r5.getApplicationContext()     // Catch: java.lang.Exception -> L7f
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L7f
            r8 = 0
            r10 = 2
            r11 = 0
            com.safewatch.child.utils.ServiceUtils.scheduleHeartbeat$default(r6, r7, r8, r10, r11)     // Catch: java.lang.Exception -> L7f
        L6f:
            r5 = r14
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> L7f
            r14.L$0 = r2     // Catch: java.lang.Exception -> L7f
            r14.label = r4     // Catch: java.lang.Exception -> L7f
            r6 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r5 = kotlinx.coroutines.DelayKt.delay(r6, r5)     // Catch: java.lang.Exception -> L7f
            if (r5 != r1) goto L36
            return r1
        L7f:
            r5 = move-exception
            r12 = r1
            r1 = r14
            r14 = r5
            r5 = r2
            r2 = r12
        L85:
            com.safewatch.child.services.WatchdogService r6 = r1.this$0
            java.lang.String r6 = com.safewatch.child.services.WatchdogService.access$getTAG$p(r6)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "Watchdog loop error: "
            r7.<init>(r8)
            java.lang.String r14 = r14.getMessage()
            java.lang.StringBuilder r14 = r7.append(r14)
            java.lang.String r14 = r14.toString()
            android.util.Log.e(r6, r14)
            r14 = r1
            kotlin.coroutines.Continuation r14 = (kotlin.coroutines.Continuation) r14
            r1.L$0 = r5
            r1.label = r3
            r6 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r14 = kotlinx.coroutines.DelayKt.delay(r6, r14)
            if (r14 != r2) goto Lb1
            return r2
        Lb1:
            r14 = r1
            r1 = r2
            r2 = r5
            goto L36
        Lb5:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safewatch.child.services.WatchdogService$startWatchdogLoop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
