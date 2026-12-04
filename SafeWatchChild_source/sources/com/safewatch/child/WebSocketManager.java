package com.safewatch.child;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.safewatch.child.accessibility.TouchLoggerService;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONObject;

/* compiled from: WebSocketManager.kt */
@Metadata(d1 = {"\u0000]\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0013\u0018\u0000 &2\u00020\u0001:\u0001&BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\u000bJ\u0006\u0010\u001b\u001a\u00020\bJ\b\u0010\u001c\u001a\u00020\bH\u0002J\u0006\u0010\u001d\u001a\u00020\nJ\b\u0010\u001e\u001a\u00020\bH\u0002J\u000e\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\bR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/safewatch/child/WebSocketManager;", "", "serverUrl", "", "token", "deviceId", "onCommandReceived", "Lkotlin/Function1;", "", "onConnectionChanged", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "client", "Lokhttp3/OkHttpClient;", "connected", "Ljava/util/concurrent/atomic/AtomicBoolean;", "connecting", "destroyed", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "com/safewatch/child/WebSocketManager$listener$1", "Lcom/safewatch/child/WebSocketManager$listener$1;", "reconnectThread", "Ljava/lang/Thread;", "retryCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "ws", "Lokhttp3/WebSocket;", "connect", "handleDisconnect", "isConnected", "scheduleReconnect", "sendBinary", "bytes", "", "sendJson", TouchLoggerService.EXTRA_JSON, "Lorg/json/JSONObject;", "shutdown", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class WebSocketManager {
    private static final String TAG = "WSManager";
    private final OkHttpClient client;
    private final AtomicBoolean connected;
    private final AtomicBoolean connecting;
    private final AtomicBoolean destroyed;
    private final String deviceId;
    private final WebSocketManager$listener$1 listener;
    private final Function1<String, Unit> onCommandReceived;
    private final Function1<Boolean, Unit> onConnectionChanged;
    private Thread reconnectThread;
    private final AtomicInteger retryCount;
    private final String serverUrl;
    private final String token;
    private volatile WebSocket ws;
    private static final long[] BACKOFF_STEPS = {5000};

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [com.safewatch.child.WebSocketManager$listener$1] */
    public WebSocketManager(String serverUrl, String token, String deviceId, Function1<? super String, Unit> onCommandReceived, Function1<? super Boolean, Unit> onConnectionChanged) {
        Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(onCommandReceived, "onCommandReceived");
        Intrinsics.checkNotNullParameter(onConnectionChanged, "onConnectionChanged");
        this.serverUrl = serverUrl;
        this.token = token;
        this.deviceId = deviceId;
        this.onCommandReceived = onCommandReceived;
        this.onConnectionChanged = onConnectionChanged;
        this.client = new OkHttpClient.Builder().pingInterval(25L, TimeUnit.SECONDS).connectTimeout(20L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MILLISECONDS).build();
        this.connected = new AtomicBoolean(false);
        this.connecting = new AtomicBoolean(false);
        this.destroyed = new AtomicBoolean(false);
        this.retryCount = new AtomicInteger(0);
        this.listener = new WebSocketListener() { // from class: com.safewatch.child.WebSocketManager$listener$1
            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, ByteString bytes) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(bytes, "bytes");
            }

            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                AtomicBoolean atomicBoolean;
                AtomicBoolean atomicBoolean2;
                AtomicInteger atomicInteger;
                Function1 function1;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                atomicBoolean = WebSocketManager.this.connecting;
                atomicBoolean.set(false);
                atomicBoolean2 = WebSocketManager.this.connected;
                atomicBoolean2.set(true);
                atomicInteger = WebSocketManager.this.retryCount;
                atomicInteger.set(0);
                Log.i("WSManager", "Connected ✓");
                function1 = WebSocketManager.this.onConnectionChanged;
                function1.invoke(true);
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Function1 function1;
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                function1 = WebSocketManager.this.onCommandReceived;
                function1.invoke(text);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosing(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Log.i("WSManager", "Closing: " + code + ' ' + reason);
                webSocket.close(1000, null);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int code, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                Log.i("WSManager", "Closed: " + code);
                WebSocketManager.this.handleDisconnect();
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                Log.w("WSManager", "Failure: " + t.getMessage());
                WebSocketManager.this.handleDisconnect();
            }
        };
    }

    public final void connect() {
        if (this.destroyed.get() || this.connecting.getAndSet(true)) {
            return;
        }
        String str = StringsKt.contains$default((CharSequence) this.serverUrl, (CharSequence) "?", false, 2, (Object) null) ? this.serverUrl + "&token=" + this.token + "&device_id=" + this.deviceId : this.serverUrl + "?token=" + this.token + "&device_id=" + this.deviceId;
        Log.i(TAG, "Connecting → " + str);
        this.ws = this.client.newWebSocket(new Request.Builder().url(str).build(), this.listener);
    }

    public final boolean sendJson(JSONObject json) {
        WebSocket webSocket;
        Intrinsics.checkNotNullParameter(json, "json");
        if (!this.connected.get() || (webSocket = this.ws) == null) {
            return false;
        }
        String jSONObject = json.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject, "toString(...)");
        return webSocket.send(jSONObject);
    }

    public final boolean sendBinary(byte[] bytes) {
        WebSocket webSocket;
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return this.connected.get() && (webSocket = this.ws) != null && webSocket.send(ByteString.INSTANCE.of(Arrays.copyOf(bytes, bytes.length)));
    }

    public final boolean isConnected() {
        return this.connected.get();
    }

    public final void shutdown() {
        this.destroyed.set(true);
        Thread thread = this.reconnectThread;
        if (thread != null) {
            thread.interrupt();
        }
        WebSocket webSocket = this.ws;
        if (webSocket != null) {
            webSocket.close(1000, "shutdown");
        }
        this.ws = null;
        this.client.dispatcher().cancelAll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDisconnect() {
        if (this.connected.getAndSet(false)) {
            this.onConnectionChanged.invoke(false);
        }
        this.connecting.set(false);
        this.ws = null;
        scheduleReconnect();
    }

    private final void scheduleReconnect() {
        if (this.destroyed.get()) {
            return;
        }
        Thread thread = this.reconnectThread;
        if (thread != null) {
            thread.interrupt();
        }
        Thread thread2 = new Thread(new Runnable() { // from class: com.safewatch.child.WebSocketManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WebSocketManager.scheduleReconnect$lambda$0(WebSocketManager.this);
            }
        });
        thread2.setDaemon(true);
        thread2.start();
        this.reconnectThread = thread2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void scheduleReconnect$lambda$0(WebSocketManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        long j = BACKOFF_STEPS[RangesKt.coerceAtMost(this$0.retryCount.get(), r0.length - 1)];
        this$0.retryCount.incrementAndGet();
        Log.i(TAG, "Retry #" + this$0.retryCount.get() + " in " + j + "ms");
        try {
            Thread.sleep(j);
            if (this$0.destroyed.get()) {
                return;
            }
            this$0.connect();
        } catch (InterruptedException unused) {
            Log.d(TAG, "Reconnect interrupted");
        }
    }
}
