package com.safewatch.child.services;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.WorkRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

/* compiled from: NetworkWatchdogService.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.safewatch.child.services.NetworkWatchdogService$startWatchdogLoop$1", f = "NetworkWatchdogService.kt", i = {0, 1}, l = {121, 123}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"})
/* loaded from: classes.dex */
final class NetworkWatchdogService$startWatchdogLoop$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NetworkWatchdogService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    NetworkWatchdogService$startWatchdogLoop$1(NetworkWatchdogService networkWatchdogService, Continuation<? super NetworkWatchdogService$startWatchdogLoop$1> continuation) {
        super(2, continuation);
        this.this$0 = networkWatchdogService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NetworkWatchdogService$startWatchdogLoop$1 networkWatchdogService$startWatchdogLoop$1 = new NetworkWatchdogService$startWatchdogLoop$1(this.this$0, continuation);
        networkWatchdogService$startWatchdogLoop$1.L$0 = obj;
        return networkWatchdogService$startWatchdogLoop$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((NetworkWatchdogService$startWatchdogLoop$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            this.this$0.tryConnectAndUpdateState();
            if (NetworkWatchdogService.INSTANCE.isConnected()) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                this.L$0 = coroutineScope;
                this.label = 2;
                if (DelayKt.delay(10000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
