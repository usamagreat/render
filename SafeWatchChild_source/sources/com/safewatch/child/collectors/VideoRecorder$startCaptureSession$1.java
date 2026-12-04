package com.safewatch.child.collectors;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.media.MediaRecorder;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoRecorder.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0007"}, d2 = {"com/safewatch/child/collectors/VideoRecorder$startCaptureSession$1", "Landroid/hardware/camera2/CameraCaptureSession$StateCallback;", "onConfigureFailed", "", "session", "Landroid/hardware/camera2/CameraCaptureSession;", "onConfigured", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class VideoRecorder$startCaptureSession$1 extends CameraCaptureSession.StateCallback {
    final /* synthetic */ CameraDevice $camera;
    final /* synthetic */ long $durationMs;
    final /* synthetic */ Function1<File, Unit> $onComplete;
    final /* synthetic */ Surface $recorderSurface;
    final /* synthetic */ VideoRecorder this$0;

    /* JADX WARN: Multi-variable type inference failed */
    VideoRecorder$startCaptureSession$1(VideoRecorder videoRecorder, CameraDevice cameraDevice, long j, Function1<? super File, Unit> function1, Surface surface) {
        this.this$0 = videoRecorder;
        this.$camera = cameraDevice;
        this.$durationMs = j;
        this.$onComplete = function1;
        this.$recorderSurface = surface;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigured(CameraCaptureSession session) {
        Handler handler;
        MediaRecorder mediaRecorder;
        Handler handler2;
        Intrinsics.checkNotNullParameter(session, "session");
        this.this$0.captureSession = session;
        CaptureRequest.Builder createCaptureRequest = this.$camera.createCaptureRequest(3);
        createCaptureRequest.addTarget(this.$recorderSurface);
        createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
        Intrinsics.checkNotNullExpressionValue(createCaptureRequest, "apply(...)");
        CaptureRequest build = createCaptureRequest.build();
        handler = this.this$0.bgHandler;
        session.setRepeatingRequest(build, null, handler);
        try {
            mediaRecorder = this.this$0.mediaRecorder;
            if (mediaRecorder != null) {
                mediaRecorder.start();
            }
            Log.i("VideoRecorder", "Recording started for " + this.$durationMs + " ms");
            handler2 = this.this$0.bgHandler;
            if (handler2 != null) {
                final VideoRecorder videoRecorder = this.this$0;
                final Function1<File, Unit> function1 = this.$onComplete;
                handler2.postDelayed(new Runnable() { // from class: com.safewatch.child.collectors.VideoRecorder$startCaptureSession$1$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoRecorder$startCaptureSession$1.onConfigured$lambda$1(VideoRecorder.this, function1);
                    }
                }, this.$durationMs);
            }
        } catch (Exception e) {
            Log.e("VideoRecorder", "MediaRecorder start failed: " + e.getMessage());
            this.this$0.stopRecording();
            this.$onComplete.invoke(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onConfigured$lambda$1(VideoRecorder this$0, Function1 onComplete) {
        File file;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onComplete, "$onComplete");
        if (this$0.getIsRecording()) {
            file = this$0.outputFile;
            this$0.stopRecording();
            onComplete.invoke(file);
        }
    }

    @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
    public void onConfigureFailed(CameraCaptureSession session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Log.e("VideoRecorder", "Session config failed");
        this.this$0.stopRecording();
        this.$onComplete.invoke(null);
    }
}
