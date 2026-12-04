package com.safewatch.child.collectors;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Surface;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;

/* compiled from: VideoRecorder.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 #2\u00020\u0001:\u0001#B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0002J.\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\n2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00170\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J.\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001d2\u0014\u0010\u001a\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u00170\u001bH\u0007J\b\u0010!\u001a\u00020\u0017H\u0002J\u0006\u0010\"\u001a\u00020\u0017R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/safewatch/child/collectors/VideoRecorder;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bgHandler", "Landroid/os/Handler;", "bgThread", "Landroid/os/HandlerThread;", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "captureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "isRecording", "", "()Z", "setRecording", "(Z)V", "mediaRecorder", "Landroid/media/MediaRecorder;", "outputFile", "Ljava/io/File;", "startBgThread", "", "startCaptureSession", "camera", "onComplete", "Lkotlin/Function1;", "durationMs", "", "startRecording", "lensFacing", "", "stopBgThread", "stopRecording", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class VideoRecorder {
    private static final String TAG = "VideoRecorder";
    private Handler bgHandler;
    private HandlerThread bgThread;
    private CameraDevice cameraDevice;
    private CameraCaptureSession captureSession;
    private final Context context;
    private volatile boolean isRecording;
    private MediaRecorder mediaRecorder;
    private File outputFile;

    /* renamed from: isRecording, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    public final void setRecording(boolean z) {
        this.isRecording = z;
    }

    public VideoRecorder(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void startRecording(int lensFacing, final long durationMs, final Function1<? super File, Unit> onComplete) {
        String str;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (this.isRecording) {
            return;
        }
        this.isRecording = true;
        startBgThread();
        this.outputFile = new File(this.context.getCacheDir(), "record_" + System.currentTimeMillis() + ".mp4");
        try {
            MediaRecorder mediaRecorder = new MediaRecorder();
            mediaRecorder.setAudioSource(1);
            mediaRecorder.setVideoSource(2);
            mediaRecorder.setOutputFormat(2);
            File file = this.outputFile;
            Intrinsics.checkNotNull(file);
            mediaRecorder.setOutputFile(file.getAbsolutePath());
            mediaRecorder.setVideoEncodingBitRate(DurationKt.NANOS_IN_MILLIS);
            mediaRecorder.setVideoFrameRate(15);
            mediaRecorder.setVideoSize(640, 480);
            mediaRecorder.setVideoEncoder(2);
            mediaRecorder.setAudioEncoder(3);
            mediaRecorder.prepare();
            this.mediaRecorder = mediaRecorder;
            Object systemService = this.context.getSystemService("camera");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
            CameraManager cameraManager = (CameraManager) systemService;
            try {
                String[] cameraIdList = cameraManager.getCameraIdList();
                Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
                String[] strArr = cameraIdList;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        str = null;
                        break;
                    }
                    str = strArr[i];
                    Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                    if (num != null && num.intValue() == lensFacing) {
                        break;
                    }
                    i++;
                }
                String str2 = str;
                if (str2 == null) {
                    String[] cameraIdList2 = cameraManager.getCameraIdList();
                    Intrinsics.checkNotNullExpressionValue(cameraIdList2, "getCameraIdList(...)");
                    str2 = (String) ArraysKt.firstOrNull(cameraIdList2);
                    if (str2 == null) {
                        return;
                    }
                }
                cameraManager.openCamera(str2, new CameraDevice.StateCallback() { // from class: com.safewatch.child.collectors.VideoRecorder$startRecording$2
                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onOpened(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        VideoRecorder.this.cameraDevice = camera;
                        VideoRecorder.this.startCaptureSession(camera, onComplete, durationMs);
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onDisconnected(CameraDevice camera) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        camera.close();
                        VideoRecorder.this.stopRecording();
                    }

                    @Override // android.hardware.camera2.CameraDevice.StateCallback
                    public void onError(CameraDevice camera, int error) {
                        Intrinsics.checkNotNullParameter(camera, "camera");
                        camera.close();
                        VideoRecorder.this.stopRecording();
                    }
                }, this.bgHandler);
            } catch (Exception e) {
                Log.e(TAG, "Camera open failed: " + e.getMessage());
                stopRecording();
                onComplete.invoke(null);
            }
        } catch (Exception e2) {
            Log.e(TAG, "MediaRecorder prepare failed: " + e2.getMessage());
            stopRecording();
            onComplete.invoke(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCaptureSession(CameraDevice camera, Function1<? super File, Unit> onComplete, long durationMs) {
        try {
            MediaRecorder mediaRecorder = this.mediaRecorder;
            Intrinsics.checkNotNull(mediaRecorder);
            Surface surface = mediaRecorder.getSurface();
            camera.createCaptureSession(CollectionsKt.listOf(surface), new VideoRecorder$startCaptureSession$1(this, camera, durationMs, onComplete, surface), this.bgHandler);
        } catch (Exception e) {
            Log.e(TAG, "Capture session failed: " + e.getMessage());
            stopRecording();
            onComplete.invoke(null);
        }
    }

    public final void stopRecording() {
        if (this.isRecording) {
            this.isRecording = false;
            try {
                CameraCaptureSession cameraCaptureSession = this.captureSession;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.stopRepeating();
                }
            } catch (Exception unused) {
            }
            try {
                CameraCaptureSession cameraCaptureSession2 = this.captureSession;
                if (cameraCaptureSession2 != null) {
                    cameraCaptureSession2.close();
                }
            } catch (Exception unused2) {
            }
            try {
                CameraDevice cameraDevice = this.cameraDevice;
                if (cameraDevice != null) {
                    cameraDevice.close();
                }
            } catch (Exception unused3) {
            }
            try {
                MediaRecorder mediaRecorder = this.mediaRecorder;
                if (mediaRecorder != null) {
                    mediaRecorder.stop();
                }
            } catch (Exception unused4) {
            }
            try {
                MediaRecorder mediaRecorder2 = this.mediaRecorder;
                if (mediaRecorder2 != null) {
                    mediaRecorder2.reset();
                }
            } catch (Exception unused5) {
            }
            try {
                MediaRecorder mediaRecorder3 = this.mediaRecorder;
                if (mediaRecorder3 != null) {
                    mediaRecorder3.release();
                }
            } catch (Exception unused6) {
            }
            this.captureSession = null;
            this.cameraDevice = null;
            this.mediaRecorder = null;
            stopBgThread();
            Log.i(TAG, "Recording stopped");
        }
    }

    private final void startBgThread() {
        HandlerThread handlerThread = new HandlerThread("VideoRecorderBg");
        handlerThread.start();
        this.bgThread = handlerThread;
        HandlerThread handlerThread2 = this.bgThread;
        Intrinsics.checkNotNull(handlerThread2);
        this.bgHandler = new Handler(handlerThread2.getLooper());
    }

    private final void stopBgThread() {
        HandlerThread handlerThread = this.bgThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        try {
            HandlerThread handlerThread2 = this.bgThread;
            if (handlerThread2 != null) {
                handlerThread2.join(1000L);
            }
        } catch (Exception unused) {
        }
        this.bgThread = null;
        this.bgHandler = null;
    }
}
