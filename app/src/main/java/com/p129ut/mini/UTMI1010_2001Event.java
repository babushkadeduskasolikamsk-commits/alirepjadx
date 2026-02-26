package com.p129ut.mini;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import com.alibaba.analytics.AnalyticsMgr;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p129ut.mini.module.appstatus.UTAppStatusDelayCallbacks;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23153a;

/* loaded from: classes.dex */
class UTMI1010_2001Event implements UTAppStatusDelayCallbacks {
    private static UTMI1010_2001Event mInstance = new UTMI1010_2001Event();
    private long mToForegroundTimestamp = 0;
    private long mToBackgroundTimestamp = 0;

    private UTMI1010_2001Event() {
    }

    private void _send1010Hit(long j11) throws IllegalAccessException, InstantiationException {
        if (C23153a.m73312c().m73317f()) {
            return;
        }
        if (j11 > 0) {
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder("UT", 1010, "" + j11, "" + (0 != this.mToBackgroundTimestamp ? SystemClock.elapsedRealtime() - this.mToBackgroundTimestamp : 0L), null, null);
            uTOriginalCustomHitBuilder.setProperty("_priority", "5");
            UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker != null) {
                defaultTracker.send(uTOriginalCustomHitBuilder.build());
            } else {
                AbstractC17461k.m57049f("Record app display event error", "Fatal Error,must call setRequestAuthentication method first.");
            }
        }
    }

    public static UTMI1010_2001Event getInstance() {
        return mInstance;
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
        UTPageHitHelper.getInstance().pageDestroyed(activity);
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        UTPageHitHelper.getInstance().pageDisAppearByAuto(activity);
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        UTPageHitHelper.getInstance().pageAppearByAuto(activity);
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
        UTPageHitHelper.getInstance().pageSwitchBackground();
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusDelayCallbacks
    public void onSwitchBackgroundDelay() throws IllegalAccessException, InstantiationException {
        _send1010Hit(SystemClock.elapsedRealtime() - this.mToForegroundTimestamp);
        this.mToBackgroundTimestamp = SystemClock.elapsedRealtime();
        AnalyticsMgr.m17759C();
        C17475y.m57107c().m57108d(null, new Runnable() { // from class: com.ut.mini.UTMI1010_2001Event.1
            @Override // java.lang.Runnable
            public void run() {
                AnalyticsMgr.m17758B();
            }
        }, 2000L);
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        this.mToForegroundTimestamp = SystemClock.elapsedRealtime();
    }
}
