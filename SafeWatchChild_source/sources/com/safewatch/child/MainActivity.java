package com.safewatch.child;

import android.app.AppOpsManager;
import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.os.Process;
import android.provider.Settings;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.material.button.MaterialButton;
import com.safewatch.child.admin.AdminReceiver;
import com.safewatch.child.utils.ServiceUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: MainActivity.kt */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0017H\u0002J\b\u0010!\u001a\u00020\u0017H\u0002J\b\u0010\"\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020\u0017H\u0002J\b\u0010$\u001a\u00020\u001cH\u0002J\u0012\u0010%\u001a\u00020\u001c2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\b\u0010(\u001a\u00020\u001cH\u0014J-\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+2\u000e\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0-2\u0006\u0010.\u001a\u00020/H\u0016¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\u001cH\u0014J\b\u00102\u001a\u00020\u001cH\u0002J\b\u00103\u001a\u00020\u001cH\u0002J\b\u00104\u001a\u00020\u001cH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/safewatch/child/MainActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adminComponent", "Landroid/content/ComponentName;", "btnConnect", "Lcom/google/android/material/button/MaterialButton;", "btnGrantPerms", "devicePolicyManager", "Landroid/app/admin/DevicePolicyManager;", "discoveryManager", "Lcom/safewatch/child/DiscoveryManager;", "permAccessibility", "Landroid/widget/TextView;", "permAdmin", "permCamera", "permLocation", "permMic", "permOverlay", "permPhone", "permStorageAll", "permUsage", "serviceStarted", "", "tvLog", "tvStatus", "allCorePermissionsGranted", "appendLog", "", "message", "", "emoji", "ok", "hasUsageStatsPermission", "hideAppIcon", "isAccessibilityEnabled", "launchMonitoringService", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", "", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onResume", "requestAllPermissions", "startMonitoring", "updatePermissionStatuses", "Companion", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class MainActivity extends AppCompatActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int PERM_REQUEST_CODE = 1001;
    private ComponentName adminComponent;
    private MaterialButton btnConnect;
    private MaterialButton btnGrantPerms;
    private DevicePolicyManager devicePolicyManager;
    private DiscoveryManager discoveryManager;
    private TextView permAccessibility;
    private TextView permAdmin;
    private TextView permCamera;
    private TextView permLocation;
    private TextView permMic;
    private TextView permOverlay;
    private TextView permPhone;
    private TextView permStorageAll;
    private TextView permUsage;
    private boolean serviceStarted;
    private TextView tvLog;
    private TextView tvStatus;

    private final String emoji(boolean ok) {
        return ok ? "✅" : "❌";
    }

    /* compiled from: MainActivity.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/safewatch/child/MainActivity$Companion;", "", "()V", "PERM_REQUEST_CODE", "", "REQUIRED_PERMISSIONS", "", "", "getREQUIRED_PERMISSIONS", "()[Ljava/lang/String;", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String[] getREQUIRED_PERMISSIONS() {
            List createListBuilder = CollectionsKt.createListBuilder();
            createListBuilder.add("android.permission.ACCESS_FINE_LOCATION");
            createListBuilder.add("android.permission.ACCESS_COARSE_LOCATION");
            createListBuilder.add("android.permission.READ_CALL_LOG");
            createListBuilder.add("android.permission.READ_SMS");
            createListBuilder.add("android.permission.READ_CONTACTS");
            createListBuilder.add("android.permission.READ_PHONE_STATE");
            createListBuilder.add("android.permission.CAMERA");
            createListBuilder.add("android.permission.RECORD_AUDIO");
            if (Build.VERSION.SDK_INT >= 33) {
                createListBuilder.add("android.permission.POST_NOTIFICATIONS");
                createListBuilder.add("android.permission.READ_MEDIA_IMAGES");
            } else {
                createListBuilder.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            return (String[]) CollectionsKt.build(createListBuilder).toArray(new String[0]);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Object systemService = getSystemService("device_policy");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.admin.DevicePolicyManager");
        this.devicePolicyManager = (DevicePolicyManager) systemService;
        this.adminComponent = new ComponentName(this, (Class<?>) AdminReceiver.class);
        this.discoveryManager = new DiscoveryManager();
        View findViewById = findViewById(R.id.tvConnectionStatus);
        Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
        this.tvStatus = (TextView) findViewById;
        View findViewById2 = findViewById(R.id.tvLog);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
        this.tvLog = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.btnGrantPermissions);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
        this.btnGrantPerms = (MaterialButton) findViewById3;
        View findViewById4 = findViewById(R.id.permStatusLocation);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
        this.permLocation = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.permStatusPhone);
        Intrinsics.checkNotNullExpressionValue(findViewById5, "findViewById(...)");
        this.permPhone = (TextView) findViewById5;
        View findViewById6 = findViewById(R.id.permStatusCamera);
        Intrinsics.checkNotNullExpressionValue(findViewById6, "findViewById(...)");
        this.permCamera = (TextView) findViewById6;
        View findViewById7 = findViewById(R.id.permStatusMic);
        Intrinsics.checkNotNullExpressionValue(findViewById7, "findViewById(...)");
        this.permMic = (TextView) findViewById7;
        View findViewById8 = findViewById(R.id.permStatusUsage);
        Intrinsics.checkNotNullExpressionValue(findViewById8, "findViewById(...)");
        this.permUsage = (TextView) findViewById8;
        View findViewById9 = findViewById(R.id.permStatusAdmin);
        Intrinsics.checkNotNullExpressionValue(findViewById9, "findViewById(...)");
        this.permAdmin = (TextView) findViewById9;
        View findViewById10 = findViewById(R.id.permStatusAccessibility);
        Intrinsics.checkNotNullExpressionValue(findViewById10, "findViewById(...)");
        this.permAccessibility = (TextView) findViewById10;
        View findViewById11 = findViewById(R.id.permStatusOverlay);
        Intrinsics.checkNotNullExpressionValue(findViewById11, "findViewById(...)");
        this.permOverlay = (TextView) findViewById11;
        View findViewById12 = findViewById(R.id.permStatusStorageAll);
        Intrinsics.checkNotNullExpressionValue(findViewById12, "findViewById(...)");
        this.permStorageAll = (TextView) findViewById12;
        MaterialButton materialButton = this.btnGrantPerms;
        if (materialButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnGrantPerms");
            materialButton = null;
        }
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.safewatch.child.MainActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MainActivity.onCreate$lambda$0(MainActivity.this, view);
            }
        });
        updatePermissionStatuses();
        appendLog("SafeWatch v4 — Cloud Mode");
        appendLog("Server: " + ServerConfig.INSTANCE.getWS_URL());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MainActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.requestAllPermissions();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        updatePermissionStatuses();
        if (this.serviceStarted || !allCorePermissionsGranted()) {
            return;
        }
        appendLog("✅ All permissions OK — auto-starting monitoring...");
        startMonitoring();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        DiscoveryManager discoveryManager = this.discoveryManager;
        if (discoveryManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("discoveryManager");
            discoveryManager = null;
        }
        discoveryManager.stop();
    }

    private final void startMonitoring() {
        DiscoveryManager discoveryManager;
        TextView textView = null;
        if (StringsKt.contains$default((CharSequence) ServerConfig.INSTANCE.getWS_URL(), (CharSequence) "YOUR_RENDER_URL", false, 2, (Object) null)) {
            TextView textView2 = this.tvStatus;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            } else {
                textView = textView2;
            }
            textView.setText("⚠️ ServerConfig.kt not configured — update RENDER_HOST and rebuild");
            appendLog("❌ RENDER_HOST placeholder not replaced in ServerConfig.kt");
            return;
        }
        TextView textView3 = this.tvStatus;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            textView3 = null;
        }
        textView3.setText("🔗 Connecting to SafeWatch cloud...");
        appendLog("Connecting → " + ServerConfig.INSTANCE.getWS_URL());
        DiscoveryManager discoveryManager2 = this.discoveryManager;
        if (discoveryManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("discoveryManager");
            discoveryManager2 = null;
        }
        discoveryManager2.stop();
        DiscoveryManager discoveryManager3 = this.discoveryManager;
        if (discoveryManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("discoveryManager");
            discoveryManager = null;
        } else {
            discoveryManager = discoveryManager3;
        }
        DiscoveryManager.startDiscovery$default(discoveryManager, new MainActivity$startMonitoring$1(this, null), null, new MainActivity$startMonitoring$2(this, null), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchMonitoringService() {
        TextView textView = null;
        try {
            ServiceUtils.INSTANCE.startAllServices(this);
            ServiceUtils.scheduleHeartbeat$default(ServiceUtils.INSTANCE, this, 0L, 2, null);
            ServiceUtils.INSTANCE.scheduleRevivalWorker(this);
            this.serviceStarted = true;
            TextView textView2 = this.tvStatus;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
                textView2 = null;
            }
            textView2.setText("✅ Monitoring active — connected to SafeWatch cloud");
            appendLog("🚀 Monitoring service started!");
            hideAppIcon();
        } catch (Exception e) {
            appendLog("❌ Service start failed: " + e.getMessage());
            TextView textView3 = this.tvStatus;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            } else {
                textView = textView3;
            }
            textView.setText("❌ Failed to start service");
        }
    }

    private final void hideAppIcon() {
        try {
            getPackageManager().setComponentEnabledSetting(new ComponentName(this, (Class<?>) MainActivity.class), 2, 1);
            appendLog("Ghost Mode: App icon hidden from launcher");
        } catch (Exception e) {
            appendLog("Failed to hide icon: " + e.getMessage());
        }
    }

    private final boolean allCorePermissionsGranted() {
        boolean z;
        String[] strArr = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.READ_CALL_LOG", "android.permission.READ_SMS", "android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        int i = 0;
        while (true) {
            if (i >= 5) {
                z = true;
                break;
            }
            if (ContextCompat.checkSelfPermission(this, strArr[i]) != 0) {
                z = false;
                break;
            }
            i++;
        }
        return z && hasUsageStatsPermission() && Settings.canDrawOverlays(this) && (Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : true);
    }

    private final void requestAllPermissions() {
        String[] required_permissions = INSTANCE.getREQUIRED_PERMISSIONS();
        ArrayList arrayList = new ArrayList();
        for (String str : required_permissions) {
            if (ContextCompat.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        ArrayList arrayList2 = arrayList;
        if (!arrayList2.isEmpty()) {
            ActivityCompat.requestPermissions(this, (String[]) arrayList2.toArray(new String[0]), 1001);
        }
        if (!hasUsageStatsPermission()) {
            appendLog("→ Opening Usage Access settings...");
            startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
        }
        DevicePolicyManager devicePolicyManager = this.devicePolicyManager;
        ComponentName componentName = null;
        if (devicePolicyManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePolicyManager");
            devicePolicyManager = null;
        }
        ComponentName componentName2 = this.adminComponent;
        if (componentName2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminComponent");
            componentName2 = null;
        }
        if (!devicePolicyManager.isAdminActive(componentName2)) {
            appendLog("→ Requesting Device Admin...");
            Intent intent = new Intent("android.app.action.ADD_DEVICE_ADMIN");
            ComponentName componentName3 = this.adminComponent;
            if (componentName3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adminComponent");
            } else {
                componentName = componentName3;
            }
            intent.putExtra("android.app.extra.DEVICE_ADMIN", componentName);
            intent.putExtra("android.app.extra.ADD_EXPLANATION", "SafeWatch needs Device Admin to lock the screen remotely.");
            startActivity(intent);
        }
        if (!isAccessibilityEnabled()) {
            appendLog("→ Opening Accessibility settings...");
            startActivity(new Intent("android.settings.ACCESSIBILITY_SETTINGS"));
        }
        MainActivity mainActivity = this;
        if (!Settings.canDrawOverlays(mainActivity)) {
            appendLog("→ Requesting Display Over Other Apps...");
            Intent intent2 = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
            intent2.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent2);
        }
        if (Build.VERSION.SDK_INT >= 30 && !Environment.isExternalStorageManager()) {
            appendLog("→ Requesting All Files Access...");
            Intent intent3 = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent3.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent3);
        }
        Object systemService = getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        if (!((PowerManager) systemService).isIgnoringBatteryOptimizations(getPackageName())) {
            try {
                Intent intent4 = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                intent4.setData(Uri.parse("package:" + getPackageName()));
                startActivity(intent4);
            } catch (Exception unused) {
                appendLog("→ Open Battery settings manually and disable optimization for SafeWatch");
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            boolean z = ContextCompat.checkSelfPermission(mainActivity, "android.permission.ACCESS_FINE_LOCATION") == 0;
            boolean z2 = ContextCompat.checkSelfPermission(mainActivity, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0;
            if (!z || z2) {
                return;
            }
            appendLog("→ Requesting background location (separate step)...");
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 1002);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        updatePermissionStatuses();
        if (this.serviceStarted || !allCorePermissionsGranted()) {
            return;
        }
        appendLog("✅ Permissions granted — auto-starting...");
        startMonitoring();
    }

    private static final boolean updatePermissionStatuses$granted(MainActivity mainActivity, String str) {
        return ContextCompat.checkSelfPermission(mainActivity, str) == 0;
    }

    private final void updatePermissionStatuses() {
        TextView textView = this.permLocation;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permLocation");
            textView = null;
        }
        textView.setText(emoji(updatePermissionStatuses$granted(this, "android.permission.ACCESS_FINE_LOCATION")));
        TextView textView3 = this.permPhone;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permPhone");
            textView3 = null;
        }
        textView3.setText(emoji(updatePermissionStatuses$granted(this, "android.permission.READ_CALL_LOG") && updatePermissionStatuses$granted(this, "android.permission.READ_SMS")));
        TextView textView4 = this.permCamera;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permCamera");
            textView4 = null;
        }
        textView4.setText(emoji(updatePermissionStatuses$granted(this, "android.permission.CAMERA")));
        TextView textView5 = this.permMic;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permMic");
            textView5 = null;
        }
        textView5.setText(emoji(updatePermissionStatuses$granted(this, "android.permission.RECORD_AUDIO")));
        TextView textView6 = this.permUsage;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permUsage");
            textView6 = null;
        }
        textView6.setText(emoji(hasUsageStatsPermission()));
        TextView textView7 = this.permAdmin;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permAdmin");
            textView7 = null;
        }
        DevicePolicyManager devicePolicyManager = this.devicePolicyManager;
        if (devicePolicyManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("devicePolicyManager");
            devicePolicyManager = null;
        }
        ComponentName componentName = this.adminComponent;
        if (componentName == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminComponent");
            componentName = null;
        }
        textView7.setText(emoji(devicePolicyManager.isAdminActive(componentName)));
        TextView textView8 = this.permAccessibility;
        if (textView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permAccessibility");
            textView8 = null;
        }
        textView8.setText(emoji(isAccessibilityEnabled()));
        TextView textView9 = this.permOverlay;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permOverlay");
            textView9 = null;
        }
        textView9.setText(emoji(Settings.canDrawOverlays(this)));
        TextView textView10 = this.permStorageAll;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("permStorageAll");
        } else {
            textView2 = textView10;
        }
        textView2.setText(emoji(Build.VERSION.SDK_INT >= 30 ? Environment.isExternalStorageManager() : true));
    }

    private final boolean hasUsageStatsPermission() {
        try {
            Object systemService = getSystemService("appops");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.AppOpsManager");
            return ((AppOpsManager) systemService).checkOpNoThrow("android:get_usage_stats", Process.myUid(), getPackageName()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private final boolean isAccessibilityEnabled() {
        String string = Settings.Secure.getString(getContentResolver(), "enabled_accessibility_services");
        if (string == null) {
            return false;
        }
        return StringsKt.contains$default((CharSequence) string, (CharSequence) (getPackageName() + "/.accessibility.TouchLoggerService"), false, 2, (Object) null);
    }

    public final void appendLog(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        TextView textView = this.tvLog;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLog");
            textView = null;
        }
        List takeLast = CollectionsKt.takeLast(StringsKt.split$default((CharSequence) textView.getText().toString(), new String[]{"\n"}, false, 0, 6, (Object) null), 12);
        TextView textView3 = this.tvLog;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLog");
        } else {
            textView2 = textView3;
        }
        textView2.setText(CollectionsKt.joinToString$default(CollectionsKt.plus((Collection<? extends String>) takeLast, message), "\n", null, null, 0, null, null, 62, null));
    }
}
