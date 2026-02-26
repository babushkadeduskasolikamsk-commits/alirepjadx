package ru.mail.libverify.notifications;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.RequiresApi;
import hh0.AbstractC15135e;
import kotlin.Metadata;

@RequiresApi
@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m57991d2 = {"Lru/mail/libverify/notifications/ChangePushPermissionsReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "libverify_release"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
/* loaded from: classes6.dex */
public final class ChangePushPermissionsReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null || intent.getExtras() == null) {
            return;
        }
        Intent intent2 = new Intent("SERVICE_SETTINGS_CHECK");
        intent2.putExtra("settings_action_type", "NOTIFICATION_SETTINGS_CHANGE");
        AbstractC15135e.m52864a(context, intent2);
    }
}
