package ru.mail.libverify.utils.network;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import hh0.AbstractC15131a;

/* loaded from: classes6.dex */
public class NetworkStateReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        try {
            AbstractC15131a.m52853b("OldNetworkStateReceiver", "pass an intent to a new receiver");
            new ru.mail.verify.core.utils.network.NetworkStateReceiver().onReceive(context, intent);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("OldNetworkStateReceiver", "an error raised during an old request processing", th2);
        }
    }
}
