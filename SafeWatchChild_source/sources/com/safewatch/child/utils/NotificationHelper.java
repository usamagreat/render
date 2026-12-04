package com.safewatch.child.utils;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import com.safewatch.child.MainActivity;
import com.safewatch.child.R;
import com.safewatch.child.receivers.NotificationDismissedReceiver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NotificationHelper.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/safewatch/child/utils/NotificationHelper;", "", "()V", "WATCHDOG_CHANNEL_ID", "", "WATCHDOG_NOTIFICATION_ID", "", "WHATSAPP_CHANNEL_ID", "WHATSAPP_NOTIFICATION_ID", "buildWatchdogNotification", "Landroid/app/Notification;", "context", "Landroid/content/Context;", "buildWhatsAppNotification", "createChannels", "", "postWhatsAppNotification", "app_release"}, k = 1, mv = {1, 9, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes.dex */
public final class NotificationHelper {
    public static final NotificationHelper INSTANCE = new NotificationHelper();
    public static final String WATCHDOG_CHANNEL_ID = "whatsapp_persistent";
    public static final int WATCHDOG_NOTIFICATION_ID = 1001;
    public static final String WHATSAPP_CHANNEL_ID = "whatsapp_persistent";
    public static final int WHATSAPP_NOTIFICATION_ID = 1001;

    private NotificationHelper() {
    }

    public final void createChannels(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationChannel notificationChannel = new NotificationChannel("whatsapp_persistent", "WhatsApp", 2);
        notificationChannel.setDescription("WhatsApp message sync");
        notificationChannel.setSound(null, null);
        notificationChannel.enableVibration(false);
        notificationChannel.enableLights(false);
        notificationChannel.setLockscreenVisibility(-1);
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    public final Notification buildWhatsAppNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        createChannels(context);
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.whatsapp");
        if (launchIntentForPackage == null) {
            launchIntentForPackage = new Intent(context, (Class<?>) MainActivity.class);
            launchIntentForPackage.setFlags(536870912);
        }
        PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, 201326592);
        Notification build = new NotificationCompat.Builder(context, "whatsapp_persistent").setSmallIcon(R.drawable.logo).setContentTitle("WhatsApp").setContentText("Checking for new messages...").setContentIntent(activity).setDeleteIntent(PendingIntent.getBroadcast(context, 2, new Intent(context, (Class<?>) NotificationDismissedReceiver.class), 201326592)).setOngoing(true).setAutoCancel(false).setSilent(true).setVisibility(-1).setPriority(-2).setForegroundServiceBehavior(1).setCategory(NotificationCompat.CATEGORY_SERVICE).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    public final Notification buildWatchdogNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return buildWhatsAppNotification(context);
    }

    public final void postWhatsAppNotification(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).notify(1001, buildWhatsAppNotification(context));
    }
}
