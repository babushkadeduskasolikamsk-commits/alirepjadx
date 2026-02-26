package com.p129ut.mini.anti_cheat;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.UTHitBuilders;
import com.p129ut.mini.UTPageHitHelper;
import com.p129ut.mini.anti_cheat.ScreenshotDetector;
import com.p129ut.mini.extend.UTExtendSwitch;
import com.p129ut.mini.module.appstatus.UTAppStatusDelayCallbacks;
import com.p129ut.mini.module.appstatus.UTAppStatusRegHelper;
import p326j9.AbstractC17454d;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
public class AntiCheatTracker implements UTAppStatusDelayCallbacks, ScreenshotDetector.ScreenshotListener {
    private static AntiCheatTracker instance = new AntiCheatTracker();
    private Activity mActivity = null;
    private boolean init = false;
    private ScreenshotDetector mDetector = null;

    public static AntiCheatTracker getInstance() {
        return instance;
    }

    public void init(Application application) {
        if (UTExtendSwitch.bAntiCheat && !AbstractC17454d.m57028a()) {
            AbstractC17461k.m57055l();
            if (this.init) {
                return;
            }
            this.init = true;
            this.mDetector = new ScreenshotDetector(application.getBaseContext());
            UTAppStatusRegHelper.registerAppStatusCallbacks(this);
        }
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        this.mActivity = null;
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        this.mActivity = activity;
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

    @Override // com.ut.mini.anti_cheat.ScreenshotDetector.ScreenshotListener
    public void onScreenCaptured(String str) {
        AbstractC17461k.m57055l();
        try {
            String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
            Activity activity = this.mActivity;
            String canonicalName = activity != null ? activity.getClass().getCanonicalName() : "";
            String str2 = System.currentTimeMillis() + "";
            UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder("screen_capture");
            uTCustomHitBuilder.setEventPage("anti_cheat");
            uTCustomHitBuilder.setProperty("page_name", currentPageName);
            uTCustomHitBuilder.setProperty("contain_name", canonicalName);
            uTCustomHitBuilder.setProperty("current_time", str2);
            UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
        } catch (Throwable unused) {
        }
    }

    @Override // com.ut.mini.anti_cheat.ScreenshotDetector.ScreenshotListener
    public void onScreenCapturedWithDeniedPermission() {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchBackground() {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusDelayCallbacks
    public void onSwitchBackgroundDelay() {
        ScreenshotDetector screenshotDetector = this.mDetector;
        if (screenshotDetector != null) {
            screenshotDetector.stop();
        }
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        ScreenshotDetector screenshotDetector = this.mDetector;
        if (screenshotDetector != null) {
            screenshotDetector.start(this);
        }
    }
}
