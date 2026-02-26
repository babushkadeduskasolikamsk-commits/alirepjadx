package com.p129ut.mini;

import android.content.Context;
import android.os.SystemClock;
import com.alibaba.analytics.AnalyticsMgr;
import com.p129ut.mini.UTHitBuilders;
import p326j9.AbstractC17449a;
import p326j9.C17475y;

/* loaded from: classes.dex */
class UTSystemLaunch {
    private static volatile boolean bSend = false;

    /* JADX INFO: Access modifiers changed from: private */
    public static void send() {
        long jCurrentTimeMillis = System.currentTimeMillis() - SystemClock.elapsedRealtime();
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder("BootTime");
        uTCustomHitBuilder.setProperty("bootTime", "" + jCurrentTimeMillis);
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
    }

    public static void sendBootTime(final Context context) {
        synchronized (UTSystemLaunch.class) {
            try {
                if (bSend) {
                    return;
                }
                bSend = true;
                C17475y.m57107c().m57110f(new Runnable() { // from class: com.ut.mini.UTSystemLaunch.1
                    @Override // java.lang.Runnable
                    public void run() throws InterruptedException {
                        Context context2 = context;
                        if (context2 == null || !AbstractC17449a.m56996h(context2)) {
                            return;
                        }
                        UTSystemLaunch.send();
                        try {
                            Thread.sleep(1000L);
                            AnalyticsMgr.m17759C();
                            Thread.sleep(2000L);
                            AnalyticsMgr.m17758B();
                        } catch (Exception unused) {
                        }
                    }
                });
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
