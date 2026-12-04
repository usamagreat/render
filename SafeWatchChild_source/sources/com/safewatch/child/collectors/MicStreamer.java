package com.safewatch.child.collectors;

import android.media.AudioRecord;
import android.util.Base64;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: MicStreamer.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\n0\fJ\u0006\u0010\u000e\u001a\u00020\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/safewatch/child/collectors/MicStreamer;", "", "()V", "audioRecord", "Landroid/media/AudioRecord;", "recordThread", "Ljava/lang/Thread;", "running", "", "start", "", "onChunk", "Lkotlin/Function1;", "", "stop", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class MicStreamer {
    private static final int CHUNK_MS = 500;
    public static final int SAMPLE_RATE = 16000;
    private static final String TAG = "MicStreamer";
    private AudioRecord audioRecord;
    private Thread recordThread;
    private volatile boolean running;
    private static final int CHANNEL = 16;
    private static final int ENCODING = 2;

    public final void start(final Function1<? super String, Unit> onChunk) {
        Intrinsics.checkNotNullParameter(onChunk, "onChunk");
        if (this.running) {
            return;
        }
        this.running = true;
        Thread thread = new Thread(new Runnable() { // from class: com.safewatch.child.collectors.MicStreamer$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                MicStreamer.start$lambda$0(MicStreamer.this, onChunk);
            }
        });
        thread.setName("MicRecorder");
        thread.setDaemon(true);
        thread.start();
        this.recordThread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$0(MicStreamer this$0, Function1 onChunk) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onChunk, "$onChunk");
        int i = CHANNEL;
        int i2 = ENCODING;
        int minBufferSize = AudioRecord.getMinBufferSize(SAMPLE_RATE, i, i2);
        if (minBufferSize == -2 || minBufferSize == -1) {
            Log.e(TAG, "Bad buffer size: " + minBufferSize);
            this$0.running = false;
            return;
        }
        int coerceAtLeast = RangesKt.coerceAtLeast(SAMPLE_RATE, minBufferSize);
        AudioRecord audioRecord = new AudioRecord(6, SAMPLE_RATE, i, i2, coerceAtLeast * 2);
        if (audioRecord.getState() != 1) {
            Log.e(TAG, "AudioRecord failed to initialize");
            audioRecord.release();
            this$0.running = false;
            return;
        }
        this$0.audioRecord = audioRecord;
        audioRecord.startRecording();
        Log.i(TAG, "Mic recording started");
        byte[] bArr = new byte[coerceAtLeast];
        while (this$0.running) {
            int read = audioRecord.read(bArr, 0, coerceAtLeast);
            if (read > 0) {
                byte[] copyOf = Arrays.copyOf(bArr, read);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                String encodeToString = Base64.encodeToString(copyOf, 2);
                Intrinsics.checkNotNull(encodeToString);
                onChunk.invoke(encodeToString);
            } else if (read < 0) {
                Log.e(TAG, "AudioRecord read error: " + read);
                break;
            }
        }
        try {
            audioRecord.stop();
        } catch (Exception unused) {
        }
        audioRecord.release();
        this$0.audioRecord = null;
        Log.i(TAG, "Mic stopped");
    }

    public final void stop() {
        this.running = false;
        Thread thread = this.recordThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.recordThread = null;
    }
}
