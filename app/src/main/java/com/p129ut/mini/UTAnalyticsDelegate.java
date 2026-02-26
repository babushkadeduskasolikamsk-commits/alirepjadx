package com.p129ut.mini;

import android.app.Application;
import android.os.RemoteException;
import com.p129ut.mini.core.UTLogTransferMain;
import com.p129ut.mini.internal.UTTeamWork;
import java.util.HashMap;
import java.util.Map;
import p182e9.C14192g;
import p262h9.C15069d;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* loaded from: classes5.dex */
public final class UTAnalyticsDelegate {
    private static UTAnalyticsDelegate s_instance;
    private Application mApplication;
    private UTTracker mDefaultTracker;
    private Map<String, UTTracker> mTrackerMap = new HashMap();

    private UTAnalyticsDelegate() {
    }

    public static synchronized UTAnalyticsDelegate getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTAnalyticsDelegate();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return s_instance;
    }

    public void initUT(Application application) {
        this.mApplication = application;
        UTTeamWork.getInstance().initialized();
    }

    public void saveCacheDataToLocal() throws RemoteException {
        C15069d.m52635o().m52646q();
    }

    public void sessionTimeout() {
        C14192g.m50190a().m50194e();
    }

    public void setAppVersion(String str) {
        C23156d.m73331o().m73347Q(str);
    }

    public void setChannel(String str) {
        AbstractC17461k.m57049f(null, "channel", str);
        C23156d.m73331o().m73348R(str);
    }

    public void setSessionProperties(Map map) {
        C23156d.m73331o().m73358b0(map);
    }

    public void transferLog(Map<String, String> map) {
        UTLogTransferMain.getInstance().transferLog(map);
    }

    public void turnOffRealTimeDebug() throws RemoteException {
        C23156d.m73331o().m73378m0();
    }

    public void turnOnDebug() {
        C23156d.m73331o().m73381o0();
    }

    public void turnOnRealTimeDebug(Map map) throws RemoteException {
        C23156d.m73331o().m73383p0(map);
    }

    public void updateSessionProperties(Map map) {
        Map mapM73394x = C23156d.m73331o().m73394x();
        HashMap map2 = new HashMap();
        if (mapM73394x != null) {
            map2.putAll(mapM73394x);
        }
        if (map != null) {
            map2.putAll(map);
        }
        C23156d.m73331o().m73358b0(map2);
    }

    public void updateUserAccount(String str, String str2, String str3) {
        C23156d.m73331o().m73387r0(str, str2, str3);
    }
}
