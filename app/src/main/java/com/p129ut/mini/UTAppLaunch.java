package com.p129ut.mini;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.p129ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p129ut.mini.module.appstatus.UTAppStatusCallbacks;
import com.taobao.accs.data.Message;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p773y8.C23153a;

/* loaded from: classes.dex */
public class UTAppLaunch implements UTAppStatusCallbacks {
    private static final String IS_FIRST_TIME_LAUNCH = "_is_ft";
    private static final String IS_HOT_LAUNCH = "_is_hl";
    private static final String TAG = "UTAppLaunch";
    private static final String UT_DATABASE_NAME = "ut.db";
    private static boolean bCheckedFirstAppLaunch = false;
    private static boolean bEnable = true;
    private static boolean bFirstAppLaunch = false;
    private static UTAppLaunch mInstance = new UTAppLaunch();
    private boolean bFirstSend = true;
    private boolean bMainProcess = false;

    private UTAppLaunch() {
    }

    public static void checkFirstLaunch(Context context) {
        if (!bEnable || bCheckedFirstAppLaunch) {
            return;
        }
        boolean z11 = true;
        bCheckedFirstAppLaunch = true;
        File databasePath = context.getDatabasePath(UT_DATABASE_NAME);
        if (databasePath != null && databasePath.exists()) {
            z11 = false;
        }
        bFirstAppLaunch = z11;
    }

    public static UTAppLaunch getInstance() {
        return mInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void send(Map<String, String> map) {
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder("UT", Message.EXT_HEADER_VALUE_MAX_LEN, "/tracking.init.rdy", null, null, map).build());
    }

    private void sendFirstLaunch(final Context context) {
        C17475y.m57107c().m57110f(new Runnable() { // from class: com.ut.mini.UTAppLaunch.1
            @Override // java.lang.Runnable
            public void run() {
                if (context != null) {
                    HashMap map = new HashMap();
                    if (UTAppLaunch.bFirstAppLaunch) {
                        map.put(UTAppLaunch.IS_FIRST_TIME_LAUNCH, "1");
                    } else {
                        map.put(UTAppLaunch.IS_FIRST_TIME_LAUNCH, "0");
                    }
                    map.put(UTAppLaunch.IS_HOT_LAUNCH, "0");
                    UTAppLaunch.this.send(map);
                    AbstractC17461k.m57049f(UTAppLaunch.TAG, "sendAppLaunch _is_ft", Boolean.valueOf(UTAppLaunch.bFirstAppLaunch));
                }
            }
        });
    }

    private void sendHotLaunch() {
        HashMap map = new HashMap();
        map.put(IS_HOT_LAUNCH, "1");
        send(map);
        AbstractC17461k.m57049f(TAG, "sendHotLaunch _is_hl", 1);
    }

    private void sendLaunch(Context context) {
        if (!bEnable || context == null) {
            return;
        }
        if (this.bFirstSend) {
            this.bMainProcess = AbstractC17449a.m56996h(context);
            sendFirstLaunch(context);
            this.bFirstSend = false;
        } else if (this.bMainProcess) {
            sendHotLaunch();
        }
    }

    public static void setEnable(boolean z11) {
        bEnable = z11;
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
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
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onSwitchForeground() {
        sendLaunch(C23153a.m73312c().m73314b());
    }
}
