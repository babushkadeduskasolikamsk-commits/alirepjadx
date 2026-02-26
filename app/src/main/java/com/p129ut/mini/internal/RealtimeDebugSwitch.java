package com.p129ut.mini.internal;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.alibaba.p065ut.abtest.internal.debug.DebugDO;
import com.p129ut.mini.module.appstatus.UTAppStatusCallbacks;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
public class RealtimeDebugSwitch implements UTAppStatusCallbacks {

    /* renamed from: i */
    static int f39589i;

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (f39589i == 0) {
            Intent intent = activity.getIntent();
            if (intent == null) {
                AbstractC17461k.m57063t(null, "i ", intent);
                return;
            }
            Uri data = intent.getData();
            if (data == null) {
                AbstractC17461k.m57063t(null, "uri", data);
                return;
            }
            String scheme = data.getScheme();
            if (scheme == null || !scheme.startsWith("ut.")) {
                return;
            }
            String queryParameter = data.getQueryParameter("debugkey");
            String queryParameter2 = data.getQueryParameter("from");
            if (!scheme.startsWith("ut.")) {
                AbstractC17461k.m57063t(null, "scheme", scheme);
                return;
            }
            HashMap map = new HashMap();
            map.put("debug_api_url", "http://muvp.alibaba-inc.com/online/UploadRecords.do");
            map.put(DebugDO.COLUMN_DEBUG_KEY, queryParameter);
            map.put("from", queryParameter2);
            map.put("debug_sampling_option", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            UTTeamWork.getInstance().turnOnRealTimeDebug(map);
        }
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityPaused(Activity activity) {
        f39589i--;
    }

    @Override // com.p129ut.mini.module.appstatus.UTAppStatusCallbacks
    public void onActivityResumed(Activity activity) {
        f39589i++;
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
    }
}
