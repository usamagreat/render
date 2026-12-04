package com.safewatch.child.collectors;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.YuvImage;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Base64;
import android.util.Log;
import android.view.Surface;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CameraStreamer.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 (2\u00020\u0001:\u0001(B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0011J\u0006\u0010\u0018\u001a\u00020\u0015J\u0012\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\u0018\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020!H\u0002J\u0006\u0010\"\u001a\u00020\u001aJ\b\u0010#\u001a\u00020\u001aH\u0002J\u0012\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020'H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/safewatch/child/collectors/CameraStreamer;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "bgHandler", "Landroid/os/Handler;", "bgThread", "Landroid/os/HandlerThread;", "cameraDevice", "Landroid/hardware/camera2/CameraDevice;", "captureSession", "Landroid/hardware/camera2/CameraCaptureSession;", "dummyTexture", "Landroid/graphics/SurfaceTexture;", "frameQueue", "Ljava/util/concurrent/ArrayBlockingQueue;", "", "imageReader", "Landroid/media/ImageReader;", "running", "", "sessionReady", "captureFrame", "isReady", "open", "", "lensFacing", "", "startBgThread", "startPreview", "camera", "surface", "Landroid/view/Surface;", "stop", "stopBgThread", "yuv420ToJpeg", "", "image", "Landroid/media/Image;", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class CameraStreamer {
    private static final int HEIGHT = 240;
    private static final int QUALITY = 50;
    private static final String TAG = "CameraStreamer";
    private static final int WIDTH = 320;
    private Handler bgHandler;
    private HandlerThread bgThread;
    private CameraDevice cameraDevice;
    private CameraCaptureSession captureSession;
    private final Context context;
    private SurfaceTexture dummyTexture;
    private final ArrayBlockingQueue<String> frameQueue;
    private ImageReader imageReader;
    private volatile boolean running;
    private volatile boolean sessionReady;

    public final boolean isReady() {
        return this.sessionReady && this.running;
    }

    public CameraStreamer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.frameQueue = new ArrayBlockingQueue<>(2);
    }

    public static /* synthetic */ void open$default(CameraStreamer cameraStreamer, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        cameraStreamer.open(i);
    }

    public final void open(int lensFacing) {
        String str;
        if (this.running) {
            return;
        }
        this.running = true;
        startBgThread();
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
                    CameraStreamer cameraStreamer = this;
                    Log.e(TAG, "No cameras found");
                    return;
                }
            }
            final ImageReader newInstance = ImageReader.newInstance(WIDTH, HEIGHT, 35, 3);
            Intrinsics.checkNotNullExpressionValue(newInstance, "newInstance(...)");
            this.imageReader = newInstance;
            newInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: com.safewatch.child.collectors.CameraStreamer$$ExternalSyntheticLambda0
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    CameraStreamer.open$lambda$2(CameraStreamer.this, imageReader);
                }
            }, this.bgHandler);
            cameraManager.openCamera(str2, new CameraDevice.StateCallback() { // from class: com.safewatch.child.collectors.CameraStreamer$open$2
                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onOpened(CameraDevice camera) {
                    Intrinsics.checkNotNullParameter(camera, "camera");
                    CameraStreamer.this.cameraDevice = camera;
                    CameraStreamer cameraStreamer2 = CameraStreamer.this;
                    Surface surface = newInstance.getSurface();
                    Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                    cameraStreamer2.startPreview(camera, surface);
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onDisconnected(CameraDevice camera) {
                    Intrinsics.checkNotNullParameter(camera, "camera");
                    camera.close();
                    CameraStreamer.this.cameraDevice = null;
                }

                @Override // android.hardware.camera2.CameraDevice.StateCallback
                public void onError(CameraDevice camera, int error) {
                    Intrinsics.checkNotNullParameter(camera, "camera");
                    camera.close();
                    CameraStreamer.this.cameraDevice = null;
                    Log.e("CameraStreamer", "Camera error: " + error);
                }
            }, this.bgHandler);
        } catch (Exception e) {
            Log.e(TAG, "Open error: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$2(CameraStreamer this$0, ImageReader imageReader) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Image acquireLatestImage = imageReader.acquireLatestImage();
        if (acquireLatestImage == null) {
            return;
        }
        try {
            byte[] yuv420ToJpeg = this$0.yuv420ToJpeg(acquireLatestImage);
            if (yuv420ToJpeg != null) {
                this$0.frameQueue.offer(Base64.encodeToString(yuv420ToJpeg, 2));
            }
        } finally {
            acquireLatestImage.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPreview(final CameraDevice camera, final Surface surface) {
        try {
            SurfaceTexture surfaceTexture = new SurfaceTexture(1);
            surfaceTexture.setDefaultBufferSize(WIDTH, HEIGHT);
            this.dummyTexture = surfaceTexture;
            final Surface surface2 = new Surface(surfaceTexture);
            camera.createCaptureSession(CollectionsKt.listOf((Object[]) new Surface[]{surface2, surface}), new CameraCaptureSession.StateCallback() { // from class: com.safewatch.child.collectors.CameraStreamer$startPreview$1
                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigured(CameraCaptureSession session) {
                    Handler handler;
                    Intrinsics.checkNotNullParameter(session, "session");
                    CameraStreamer.this.captureSession = session;
                    CaptureRequest.Builder createCaptureRequest = camera.createCaptureRequest(1);
                    Surface surface3 = surface2;
                    Surface surface4 = surface;
                    createCaptureRequest.addTarget(surface3);
                    createCaptureRequest.addTarget(surface4);
                    createCaptureRequest.set(CaptureRequest.CONTROL_MODE, 1);
                    createCaptureRequest.set(CaptureRequest.CONTROL_AF_MODE, 3);
                    Intrinsics.checkNotNullExpressionValue(createCaptureRequest, "apply(...)");
                    CaptureRequest build = createCaptureRequest.build();
                    handler = CameraStreamer.this.bgHandler;
                    session.setRepeatingRequest(build, null, handler);
                    CameraStreamer.this.sessionReady = true;
                    Log.i("CameraStreamer", "Preview started — camera ready for frame capture");
                }

                @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
                public void onConfigureFailed(CameraCaptureSession session) {
                    Intrinsics.checkNotNullParameter(session, "session");
                    Log.e("CameraStreamer", "Session config failed");
                    CameraStreamer.this.sessionReady = false;
                }
            }, this.bgHandler);
        } catch (Exception e) {
            Log.e(TAG, "Preview start error: " + e.getMessage());
        }
    }

    public final String captureFrame() {
        return this.frameQueue.poll(200L, TimeUnit.MILLISECONDS);
    }

    public final void stop() {
        this.running = false;
        this.sessionReady = false;
        this.frameQueue.clear();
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
            ImageReader imageReader = this.imageReader;
            if (imageReader != null) {
                imageReader.close();
            }
        } catch (Exception unused4) {
        }
        try {
            SurfaceTexture surfaceTexture = this.dummyTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        } catch (Exception unused5) {
        }
        this.captureSession = null;
        this.cameraDevice = null;
        this.imageReader = null;
        this.dummyTexture = null;
        stopBgThread();
        Log.i(TAG, "Camera stopped");
    }

    private final byte[] yuv420ToJpeg(Image image) {
        try {
            Image.Plane plane = image.getPlanes()[0];
            Image.Plane plane2 = image.getPlanes()[1];
            Image.Plane plane3 = image.getPlanes()[2];
            int remaining = plane.getBuffer().remaining();
            int remaining2 = plane2.getBuffer().remaining();
            int remaining3 = plane3.getBuffer().remaining();
            byte[] bArr = new byte[remaining + remaining2 + remaining3];
            plane.getBuffer().get(bArr, 0, remaining);
            plane3.getBuffer().get(bArr, remaining, remaining3);
            plane2.getBuffer().get(bArr, remaining + remaining3, remaining2);
            YuvImage yuvImage = new YuvImage(bArr, 17, image.getWidth(), image.getHeight(), null);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            yuvImage.compressToJpeg(new Rect(0, 0, image.getWidth(), image.getHeight()), 50, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            Log.e(TAG, "YUV→JPEG error: " + e.getMessage());
            return null;
        }
    }

    private final void startBgThread() {
        HandlerThread handlerThread = new HandlerThread("CameraBg");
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
