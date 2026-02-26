package com.p117my.tracker.campaign;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.p117my.tracker.obfuscated.C12728v0;

/* loaded from: classes5.dex */
public class CampaignReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public static void m45891a(Context context, Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString(Constants.REFERRER);
        if (TextUtils.isEmpty(string)) {
            C12728v0.m46439a("CampaignReceiver: referrer is null or empty");
            return;
        }
        C12728v0.m46439a("CampaignReceiver: got referrer " + string);
        try {
            context.startService(new Intent(context, (Class<?>) CampaignService.class).putExtra(Constants.REFERRER, string));
        } catch (Throwable th2) {
            C12728v0.m46443b("CampaignReceiver error: " + th2.toString());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m45891a(context, intent);
    }
}
