package com.p129ut.mini.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.analytics.AnalyticsMgr;
import com.p118ta.utdid2.device.UTDevice;
import com.p129ut.mini.UTAnalytics;
import com.p129ut.mini.exposure.ExposureUtils;
import com.p129ut.mini.exposure.TrackerManager;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17471u;
import p326j9.AbstractC17472v;
import p773y8.C23153a;

/* loaded from: classes5.dex */
public class UTTeamWork {
    private static final String TAG = "UTTeamWork";
    private static UTTeamWork s_instance;
    private List<H5JSCallback> callbacks = new ArrayList();

    public interface H5JSCallback {
        void onH5JSCall(Object obj, Map<String, String> map);
    }

    public static synchronized UTTeamWork getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTTeamWork();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return s_instance;
    }

    public void clearHost4Https(Context context) {
        if (context == null) {
            return;
        }
        AbstractC17471u.m57092b(context, "utanalytics_https_host", null);
    }

    public void clearHost4TimeAdjustService(Context context) {
        if (context == null) {
            return;
        }
        AbstractC17471u.m57092b(context, "time_adjust_host", null);
    }

    public void clearHostPort4Http(Context context) {
        if (context == null) {
            return;
        }
        AbstractC17471u.m57092b(context, "http_host", null);
    }

    public void clearHostPort4Tnet(Context context) {
        if (context == null) {
            return;
        }
        AbstractC17471u.m57092b(context, "utanalytics_tnet_host_port", null);
    }

    public void clearHostPort4TnetIpv6(Context context) {
        if (context == null) {
            return;
        }
        AbstractC17471u.m57092b(context, "utanalytics_tnet_host_port_ipv6", null);
    }

    public void clearIgnoreTagForExposureView(View view) {
        ExposureUtils.clearIgnoreTagForExposureView(view);
    }

    public void closeAuto1010Track() {
        C23153a.m73312c().m73319h();
    }

    public void dispatchH5JSCall(Object obj, Map<String, String> map) {
        int size = this.callbacks.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.callbacks.get(i11).onH5JSCall(obj, map);
        }
    }

    public void dispatchLocalHits() {
        UTAnalytics.getInstance().dispatchLocalHits();
    }

    public ExposureViewHandle getExposureViewHandler(Activity activity) {
        return TrackerManager.getInstance().getExposureViewHandle();
    }

    public String getUtsid() throws NumberFormatException {
        Context contextM73314b = C23153a.m73312c().m73314b();
        if (contextM73314b == null) {
            return null;
        }
        try {
            String strM73313a = C23153a.m73312c().m73313a();
            String utdid = UTDevice.getUtdid(contextM73314b);
            long j11 = Long.parseLong(AnalyticsMgr.m17761E("session_timestamp"));
            if (!AbstractC17472v.m57098f(strM73313a) && !AbstractC17472v.m57098f(utdid)) {
                return utdid + "_" + strM73313a + "_" + j11;
            }
        } catch (Exception e11) {
            AbstractC17461k.m57062s("", e11, new Object[0]);
        }
        return null;
    }

    public void initialized() {
    }

    public void registerExposureViewHandler(ExposureViewHandle exposureViewHandle) {
        TrackerManager.getInstance().registerExposureViewHandler(exposureViewHandle);
    }

    public void registerH5JSCallback(H5JSCallback h5JSCallback) {
        if (h5JSCallback == null || this.callbacks.contains(h5JSCallback)) {
            return;
        }
        this.callbacks.add(h5JSCallback);
    }

    public void saveCacheDataToLocal() {
        UTAnalytics.getInstance().saveCacheDataToLocal();
    }

    public void setExposureTagForWeex(View view) {
        ExposureUtils.setExposureForWeex(view);
    }

    public void setHost4Https(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC17471u.m57092b(context, "utanalytics_https_host", str);
    }

    public void setHost4TimeAdjustService(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC17471u.m57092b(context, "time_adjust_host", str);
    }

    public void setHostPort4Http(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC17471u.m57092b(context, "http_host", str);
    }

    public void setHostPort4Tnet(Context context, String str, int i11) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC17471u.m57092b(context, "utanalytics_tnet_host_port", str + StringUtils.PROCESS_POSTFIX_DELIMITER + i11);
    }

    public void setHostPort4TnetIpv6(Context context, String str, int i11) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC17471u.m57092b(context, "utanalytics_tnet_host_port_ipv6", str + StringUtils.PROCESS_POSTFIX_DELIMITER + i11);
    }

    public void setIgnoreTagForExposureView(View view) {
        ExposureUtils.setIgnoreTagForExposureView(view);
    }

    public void setToAliyunOsPlatform() {
        UTAnalytics.getInstance().setToAliyunOsPlatform();
    }

    public boolean startExpoTrack(Activity activity) {
        return TrackerManager.getInstance().addToTrack(activity);
    }

    public boolean stopExpoTrack(Activity activity) {
        return TrackerManager.getInstance().removeToTrack(activity);
    }

    public void turnOffRealTimeDebug() {
        AbstractC17461k.m57050g();
        UTAnalytics.getInstance().turnOffRealTimeDebug();
    }

    public void turnOnRealTimeDebug(Map<String, String> map) {
        AbstractC17461k.m57049f(TAG, "", map.entrySet().toArray());
        UTAnalytics.getInstance().turnOnRealTimeDebug(map);
    }

    public void unRegisterExposureViewHandler(ExposureViewHandle exposureViewHandle) {
        TrackerManager.getInstance().unRegisterExposureViewHandler(exposureViewHandle);
    }

    public void unRegisterH5JSCallback(H5JSCallback h5JSCallback) {
        if (h5JSCallback == null) {
            return;
        }
        this.callbacks.remove(h5JSCallback);
    }
}
