package com.aliexpress.module.traffic;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.aliexpress.service.utils.AbstractC8190i;

/* renamed from: com.aliexpress.module.traffic.r */
/* loaded from: classes.dex */
public class C8122r {
    /* renamed from: a */
    public long m30562a() {
        try {
            Context contextM30547g = C8117m.m30545h().m30547g();
            PackageInfo packageInfo = contextM30547g.getPackageManager().getPackageInfo(contextM30547g.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.firstInstallTime;
            }
            return 0L;
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("Traffic.Traffic", th2, new Object[0]);
            return 0L;
        }
    }

    /* renamed from: b */
    public long m30563b() {
        try {
            Context contextM30547g = C8117m.m30545h().m30547g();
            PackageInfo packageInfo = contextM30547g.getPackageManager().getPackageInfo(contextM30547g.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.lastUpdateTime;
            }
            return 0L;
        } catch (Throwable th2) {
            AbstractC8190i.m30866d("Traffic.Traffic", th2, new Object[0]);
            return 0L;
        }
    }
}
