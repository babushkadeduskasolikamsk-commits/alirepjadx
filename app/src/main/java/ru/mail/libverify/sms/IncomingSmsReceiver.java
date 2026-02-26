package ru.mail.libverify.sms;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import hh0.AbstractC15131a;

/* loaded from: classes6.dex */
public class IncomingSmsReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        AbstractC15131a.m52861j("IncomingSmsReceiver", "received sms broadcast");
        SmsHandlingService.m68307h(context.getApplicationContext(), intent);
    }
}
