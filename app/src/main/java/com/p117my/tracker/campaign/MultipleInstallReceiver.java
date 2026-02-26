package com.p117my.tracker.campaign;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.p117my.tracker.obfuscated.C12728v0;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes5.dex */
public class MultipleInstallReceiver extends BroadcastReceiver {

    /* renamed from: a */
    private static final String f37851a = CampaignReceiver.class.getName();

    /* renamed from: b */
    private static final String f37852b = MultipleInstallReceiver.class.getName();

    /* renamed from: c */
    private static final AtomicBoolean f37853c = new AtomicBoolean();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || !"com.android.vending.INSTALL_REFERRER".equals(intent.getAction())) {
            return;
        }
        if (!f37853c.compareAndSet(false, true)) {
            C12728v0.m46439a("MultipleInstallReceiver: attempt to call, but it was called before");
            return;
        }
        C12728v0.m46439a("MultipleInstallReceiver called");
        CampaignReceiver.m45891a(context, intent);
        Iterator<ResolveInfo> it = context.getPackageManager().queryBroadcastReceivers(new Intent("com.android.vending.INSTALL_REFERRER").setPackage(context.getPackageName()), 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null) {
                String str = activityInfo.name;
                if (!f37851a.equals(str) && !f37852b.equals(str)) {
                    C12728v0.m46439a("MultipleInstallReceiver: trigger onReceive class " + str);
                    try {
                        ((BroadcastReceiver) Class.forName(str).newInstance()).onReceive(context, intent);
                    } catch (Throwable th2) {
                        C12728v0.m46439a("MultipleInstallReceiver: error in BroadcastReceiver " + str + " : " + th2.getMessage());
                    }
                }
            }
        }
    }
}
