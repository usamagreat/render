package com.safewatch.child;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DiscoveryManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.safewatch.child.DiscoveryManager$startDiscovery$3", f = "DiscoveryManager.kt", i = {}, l = {46, ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
final class DiscoveryManager$startDiscovery$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<String, Continuation<? super Unit>, Object> $onError;
    final /* synthetic */ Function3<String, String, Continuation<? super Unit>, Object> $onFound;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DiscoveryManager$startDiscovery$3(Function2<? super String, ? super Continuation<? super Unit>, ? extends Object> function2, Function3<? super String, ? super String, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super DiscoveryManager$startDiscovery$3> continuation) {
        super(2, continuation);
        this.$onError = function2;
        this.$onFound = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoveryManager$startDiscovery$3(this.$onError, this.$onFound, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DiscoveryManager$startDiscovery$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        String ws_url = ServerConfig.INSTANCE.getWS_URL();
        if (StringsKt.contains$default((CharSequence) ws_url, (CharSequence) "YOUR_RENDER_URL", false, 2, (Object) null)) {
            Log.e("DiscoveryManager", "ServerConfig.WS_URL has not been set. Replace YOUR_RENDER_URL in ServerConfig.kt with your Render hostname.");
            Function2<String, Continuation<? super Unit>, Object> function2 = this.$onError;
            this.label = 1;
            if (function2.invoke("ServerConfig.WS_URL has not been set. Replace YOUR_RENDER_URL in ServerConfig.kt with your Render hostname.", this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
        Log.i("DiscoveryManager", "Using cloud server → " + ws_url);
        Function3<String, String, Continuation<? super Unit>, Object> function3 = this.$onFound;
        this.label = 2;
        if (function3.invoke(ws_url, ServerConfig.TOKEN, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }
}
