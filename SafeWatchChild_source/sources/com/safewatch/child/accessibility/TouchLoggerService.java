package com.safewatch.child.accessibility;

import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ImagesContract;
import com.safewatch.child.MonitoringService;
import com.safewatch.child.utils.ServiceUtils;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* compiled from: TouchLoggerService.kt */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0004\u0018\u0000 )2\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\bH\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\bH\u0002J\u0012\u0010\"\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\u0011H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u0011H\u0014J\b\u0010(\u001a\u00020\u0011H\u0002R\u0010\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0005R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/safewatch/child/accessibility/TouchLoggerService;", "Landroid/accessibilityservice/AccessibilityService;", "()V", "blockReceiver", "com/safewatch/child/accessibility/TouchLoggerService$blockReceiver$1", "Lcom/safewatch/child/accessibility/TouchLoggerService$blockReceiver$1;", "blockedPackages", "", "", "checkIntervalMs", "", "currentPackage", "expectedInstallAppName", "lastCheckTime", "recentPackages", "", "broadcast", "", "action", "pkg", "description", "broadcastCurrentApp", "className", "broadcastUrl", "browser", ImagesContract.URL, "clickNodeWithTextIgnoreCase", "", "node", "Landroid/view/accessibility/AccessibilityNodeInfo;", "targetText", "ensureServicesRunning", "isTextPresent", "text", "onAccessibilityEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/accessibility/AccessibilityEvent;", "onDestroy", "onInterrupt", "onServiceConnected", "periodicHealthCheck", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class TouchLoggerService extends AccessibilityService {
    public static final String ACTION_SOCIAL_EVENT = "com.safewatch.child.SOCIAL_EVENT";
    public static final String ACTION_WEBSITE_VISIT = "com.safewatch.child.WEBSITE_VISIT";
    public static final String EXTRA_JSON = "json";
    private static final String TAG = "TouchLogger";
    private long lastCheckTime;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Set<String> BROWSER_PACKAGES = SetsKt.setOf((Object[]) new String[]{"com.android.chrome", "org.mozilla.firefox", "com.opera.browser", "com.microsoft.emmx", "com.brave.browser", "com.duckduckgo.mobile.android", "com.sec.android.app.sbrowser"});
    private static final Set<String> URL_CLASSES = SetsKt.setOf((Object[]) new String[]{"android.widget.EditText", "androidx.appcompat.widget.AppCompatEditText"});
    private static final Set<String> SOCIAL_PACKAGES = SetsKt.setOf((Object[]) new String[]{"com.whatsapp", "com.whatsapp.w4b", "com.instagram.android", "org.telegram.messenger", "com.snapchat.android", "com.facebook.orca", "com.zhiliaoapp.musically"});
    private final Set<String> blockedPackages = new LinkedHashSet();
    private String currentPackage = "";
    private String expectedInstallAppName = "";
    private final Set<String> recentPackages = SetsKt.setOf((Object[]) new String[]{"com.android.systemui", "com.google.android.apps.nexuslauncher", "com.samsung.android.app.taskedge", "com.miui.recents", "com.oneplus.launcher", "com.oppo.launcher", "com.vivo.launcher"});
    private final long checkIntervalMs = 15000;
    private final TouchLoggerService$blockReceiver$1 blockReceiver = new BroadcastReceiver() { // from class: com.safewatch.child.accessibility.TouchLoggerService$blockReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context ctx, Intent intent) {
            Set set;
            Set set2;
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String stringExtra = intent.getStringExtra("package");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String action = intent.getAction();
            if (action != null) {
                int hashCode = action.hashCode();
                if (hashCode == -1522750869) {
                    if (action.equals("com.safewatch.child.UNBLOCK_APP") && stringExtra.length() > 0) {
                        set = TouchLoggerService.this.blockedPackages;
                        set.remove(stringExtra);
                        return;
                    }
                    return;
                }
                if (hashCode == 1099088420) {
                    if (action.equals("com.safewatch.child.BLOCK_APP") && stringExtra.length() > 0) {
                        set2 = TouchLoggerService.this.blockedPackages;
                        set2.add(stringExtra);
                        return;
                    }
                    return;
                }
                if (hashCode == 1756895680 && action.equals("com.safewatch.child.EXPECT_INSTALL")) {
                    TouchLoggerService touchLoggerService = TouchLoggerService.this;
                    String stringExtra2 = intent.getStringExtra("appName");
                    touchLoggerService.expectedInstallAppName = stringExtra2 != null ? stringExtra2 : "";
                }
            }
        }
    };

    /* compiled from: TouchLoggerService.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/safewatch/child/accessibility/TouchLoggerService$Companion;", "", "()V", "ACTION_SOCIAL_EVENT", "", "ACTION_WEBSITE_VISIT", "BROWSER_PACKAGES", "", "EXTRA_JSON", "SOCIAL_PACKAGES", "TAG", "URL_CLASSES", "notifyScreenState", "", "isScreenOn", "", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void notifyScreenState(boolean isScreenOn) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "social_chats");
                jSONObject.put("package", "system");
                jSONObject.put("description", isScreenOn ? "Screen turned ON" : "Screen turned OFF");
                jSONObject.put("ts", System.currentTimeMillis());
                MonitoringService.INSTANCE.handleTouchEvent(jSONObject);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    protected void onServiceConnected() {
        AccessibilityServiceInfo serviceInfo = getServiceInfo();
        if (serviceInfo == null) {
            serviceInfo = new AccessibilityServiceInfo();
        }
        serviceInfo.eventTypes = -1;
        serviceInfo.feedbackType = 16;
        serviceInfo.notificationTimeout = 50L;
        serviceInfo.flags = 80;
        setServiceInfo(serviceInfo);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.safewatch.child.BLOCK_APP");
        intentFilter.addAction("com.safewatch.child.UNBLOCK_APP");
        intentFilter.addAction("com.safewatch.child.EXPECT_INSTALL");
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.blockReceiver, intentFilter, 4);
        } else {
            registerReceiver(this.blockReceiver, intentFilter);
        }
        Log.i(TAG, "Accessibility service connected");
        ensureServicesRunning();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        if (r2 != 2048) goto L89;
     */
    @Override // android.accessibilityservice.AccessibilityService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onAccessibilityEvent(android.view.accessibility.AccessibilityEvent r21) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.safewatch.child.accessibility.TouchLoggerService.onAccessibilityEvent(android.view.accessibility.AccessibilityEvent):void");
    }

    private final void broadcast(String action, String pkg, String description) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", Intrinsics.areEqual(action, ACTION_SOCIAL_EVENT) ? "social_chats" : "website_visit");
            jSONObject.put("package", pkg);
            jSONObject.put("description", description);
            jSONObject.put("ts", System.currentTimeMillis());
            MonitoringService.INSTANCE.handleTouchEvent(jSONObject);
        } catch (Exception e) {
            Log.e(TAG, "Broadcast error: " + e.getMessage());
        }
    }

    private final void broadcastCurrentApp(String pkg, String className) {
        String str;
        try {
            PackageManager packageManager = getPackageManager();
            try {
                ApplicationInfo applicationInfo = packageManager.getApplicationInfo(pkg, 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                str = packageManager.getApplicationLabel(applicationInfo).toString();
            } catch (Exception unused) {
                str = pkg;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "current_app");
            jSONObject.put("package", pkg);
            jSONObject.put("appName", str);
            jSONObject.put("className", className);
            jSONObject.put("ts", System.currentTimeMillis());
            MonitoringService.INSTANCE.handleTouchEvent(jSONObject);
        } catch (Exception e) {
            Log.e(TAG, "Current app broadcast error: " + e.getMessage());
        }
    }

    private final void broadcastUrl(String browser, String url) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "website_visit");
            jSONObject.put("browser", browser);
            jSONObject.put(ImagesContract.URL, url);
            jSONObject.put("ts", System.currentTimeMillis());
            MonitoringService.INSTANCE.handleTouchEvent(jSONObject);
        } catch (Exception e) {
            Log.e(TAG, "URL broadcast error: " + e.getMessage());
        }
    }

    @Override // android.accessibilityservice.AccessibilityService
    public void onInterrupt() {
        Log.w(TAG, "TouchLoggerService interrupted");
        ensureServicesRunning();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Log.w(TAG, "TouchLoggerService destroyed");
        ensureServicesRunning();
        try {
            unregisterReceiver(this.blockReceiver);
        } catch (Exception unused) {
        }
    }

    private final void ensureServicesRunning() {
        Log.d(TAG, "Ensuring all services are running");
        try {
            ServiceUtils serviceUtils = ServiceUtils.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            serviceUtils.ensureAllServicesRunning(applicationContext);
        } catch (Exception unused) {
        }
    }

    private final void periodicHealthCheck() {
        ensureServicesRunning();
        try {
            ServiceUtils serviceUtils = ServiceUtils.INSTANCE;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            ServiceUtils.scheduleHeartbeat$default(serviceUtils, applicationContext, 0L, 2, null);
        } catch (Exception unused) {
        }
    }

    private final boolean isTextPresent(AccessibilityNodeInfo node, String text) {
        String obj;
        CharSequence text2 = node.getText();
        if (text2 != null && (obj = text2.toString()) != null && StringsKt.contains((CharSequence) obj, (CharSequence) text, true)) {
            return true;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null && isTextPresent(child, text)) {
                child.recycle();
                return true;
            }
            if (child != null) {
                child.recycle();
            }
        }
        return false;
    }

    private final boolean clickNodeWithTextIgnoreCase(AccessibilityNodeInfo node, String targetText) {
        CharSequence text = node.getText();
        String obj = text != null ? text.toString() : null;
        if (obj != null && StringsKt.equals(obj, targetText, true) && node.isClickable()) {
            node.performAction(16);
            return true;
        }
        int childCount = node.getChildCount();
        for (int i = 0; i < childCount; i++) {
            AccessibilityNodeInfo child = node.getChild(i);
            if (child != null) {
                boolean clickNodeWithTextIgnoreCase = clickNodeWithTextIgnoreCase(child, targetText);
                child.recycle();
                if (clickNodeWithTextIgnoreCase) {
                    return true;
                }
            }
        }
        return false;
    }
}
