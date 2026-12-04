package com.safewatch.child.services;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.provider.Settings;
import android.util.Log;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OverlayService.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u000eH\u0016J\"\u0010\u0010\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\u0006\u0010\u0015\u001a\u00020\u000eJ\b\u0010\u0016\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/safewatch/child/services/OverlayService;", "Landroid/app/Service;", "()V", "TAG", "", "overlayView", "Landroid/widget/TextView;", "windowManager", "Landroid/view/WindowManager;", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "", "onDestroy", "onStartCommand", "", "flags", "startId", "removeOverlay", "showVisibleFallback", "startOverlay", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class OverlayService extends Service {
    private final String TAG = "OverlayService";
    private TextView overlayView;
    private WindowManager windowManager;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.d(this.TAG, "OverlayService created");
        startOverlay();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Log.d(this.TAG, "OverlayService onStartCommand");
        if (this.overlayView != null) {
            return 1;
        }
        startOverlay();
        return 1;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.w(this.TAG, "OverlayService destroyed — removing overlay view");
        removeOverlay();
        startForegroundService(new Intent(getApplicationContext(), (Class<?>) OverlayService.class));
    }

    private final void startOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            Log.w(this.TAG, "No overlay permission — cannot show overlay");
            return;
        }
        try {
            Object systemService = getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            this.windowManager = (WindowManager) systemService;
            TextView textView = new TextView(this);
            textView.setText("");
            textView.setBackgroundColor(0);
            textView.setTextColor(0);
            textView.setAlpha(0.0f);
            this.overlayView = textView;
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(1, 1, 2038, 312, -3);
            layoutParams.gravity = 8388659;
            layoutParams.x = 0;
            layoutParams.y = 0;
            WindowManager windowManager = this.windowManager;
            if (windowManager != null) {
                windowManager.addView(this.overlayView, layoutParams);
            }
            Log.d(this.TAG, "Invisible overlay added to WindowManager");
        } catch (Exception e) {
            Log.e(this.TAG, "Failed to add overlay: " + e.getMessage());
        }
    }

    private final void removeOverlay() {
        try {
            TextView textView = this.overlayView;
            if (textView != null) {
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.removeView(textView);
                }
                this.overlayView = null;
                Log.d(this.TAG, "Overlay removed");
            }
        } catch (Exception e) {
            Log.e(this.TAG, "Error removing overlay: " + e.getMessage());
        }
    }

    public final void showVisibleFallback() {
        try {
            TextView textView = this.overlayView;
            if (textView != null) {
                ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
                WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = -2;
                layoutParams2.height = -2;
                layoutParams2.flags = 40;
                textView.setText("  WhatsApp — Checking for new messages…  ");
                textView.setBackgroundColor(-16294316);
                textView.setTextColor(-1);
                textView.setTextSize(12.0f);
                textView.setAlpha(1.0f);
                textView.setPadding(16, 8, 16, 8);
                WindowManager windowManager = this.windowManager;
                if (windowManager != null) {
                    windowManager.updateViewLayout(textView, layoutParams2);
                }
                Log.d(this.TAG, "Overlay switched to visible fallback mode");
            }
        } catch (Exception e) {
            Log.e(this.TAG, "showVisibleFallback error: " + e.getMessage());
        }
    }
}
