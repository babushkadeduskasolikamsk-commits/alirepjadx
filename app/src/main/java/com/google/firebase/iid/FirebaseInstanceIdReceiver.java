package com.google.firebase.iid;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.cloudmessaging.CloudMessagingReceiver;
import com.google.firebase.messaging.Constants;
import com.google.firebase.messaging.FcmBroadcastProcessor;
import com.google.firebase.messaging.MessagingAnalytics;
import i10.AbstractC15274l;
import java.util.concurrent.ExecutionException;

/* loaded from: classes5.dex */
public final class FirebaseInstanceIdReceiver extends CloudMessagingReceiver {
    /* renamed from: f */
    public static Intent m43520f(Context context, String str, Bundle bundle) {
        return new Intent(str).putExtras(bundle);
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    /* renamed from: b */
    public int mo33978b(Context context, CloudMessage cloudMessage) {
        try {
            return ((Integer) AbstractC15274l.m53182a(new FcmBroadcastProcessor(context).process(cloudMessage.m33975i()))).intValue();
        } catch (InterruptedException | ExecutionException e11) {
            Log.e(Constants.TAG, "Failed to send message to service.", e11);
            return 500;
        }
    }

    @Override // com.google.android.gms.cloudmessaging.CloudMessagingReceiver
    /* renamed from: c */
    public void mo33979c(Context context, Bundle bundle) {
        Intent intentM43520f = m43520f(context, "com.google.firebase.messaging.NOTIFICATION_DISMISS", bundle);
        if (MessagingAnalytics.shouldUploadScionMetrics(intentM43520f)) {
            MessagingAnalytics.logNotificationDismiss(intentM43520f);
        }
    }
}
