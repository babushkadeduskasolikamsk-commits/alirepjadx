package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.SharedPreferences;
import com.taobao.accs.common.Constants;

/* renamed from: com.my.tracker.obfuscated.l0 */
/* loaded from: classes.dex */
public final class C12688l0 {

    /* renamed from: b */
    private static volatile C12688l0 f38067b;

    /* renamed from: a */
    private final SharedPreferences f38068a;

    private C12688l0(SharedPreferences sharedPreferences) {
        this.f38068a = sharedPreferences;
    }

    /* renamed from: a */
    public static C12688l0 m46097a(Context context) {
        C12688l0 c12688l0;
        C12688l0 c12688l02 = f38067b;
        if (c12688l02 != null) {
            return c12688l02;
        }
        synchronized (C12688l0.class) {
            try {
                c12688l0 = f38067b;
                if (c12688l0 == null) {
                    c12688l0 = new C12688l0(context.getSharedPreferences("mytracker_prefs", 0));
                    f38067b = c12688l0;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c12688l0;
    }

    /* renamed from: b */
    public long m46105b(String str) {
        try {
            return this.f38068a.getLong(str, 0L);
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* renamed from: c */
    public String m46108c() {
        return m46109c("appSetId");
    }

    /* renamed from: d */
    public String m46111d() {
        return m46109c(Constants.KEY_APP_VERSION_NAME);
    }

    /* renamed from: e */
    public String m46113e() {
        return m46109c("appsHash");
    }

    /* renamed from: f */
    public String m46115f() {
        return m46109c("attribution");
    }

    /* renamed from: g */
    public String m46117g() {
        return m46109c("firebaseAppInstanceId");
    }

    /* renamed from: h */
    public long m46119h() {
        return m46105b("installTimestamp");
    }

    /* renamed from: i */
    public String m46121i() {
        return m46109c("instanceId");
    }

    /* renamed from: j */
    public long m46123j() {
        return m46105b("lastUpdateTimestamp");
    }

    /* renamed from: k */
    public String m46125k() {
        return m46109c(com.adjust.sdk.Constants.REFERRER);
    }

    /* renamed from: l */
    public long m46127l() {
        long jM46105b = m46105b("lastStopTimeStampSec");
        m46101a("lastStopTimeStampSec", 0L);
        return jM46105b;
    }

    /* renamed from: m */
    public boolean m46129m() {
        return m46104a("apiReferrerSent");
    }

    /* renamed from: n */
    public boolean m46130n() {
        return m46104a("huaweiApiReferrerSent");
    }

    /* renamed from: o */
    public boolean m46131o() {
        return m46104a("preinstallRead");
    }

    /* renamed from: p */
    public boolean m46132p() {
        return m46104a("referrerSent");
    }

    /* renamed from: q */
    public void m46133q() {
        m46103a("apiReferrerSent", true);
    }

    /* renamed from: r */
    public void m46134r() {
        m46103a("huaweiApiReferrerSent", true);
    }

    /* renamed from: s */
    public void m46135s() {
        m46103a("preinstallRead", true);
    }

    /* renamed from: t */
    public void m46136t() {
        m46103a("referrerSent", true);
    }

    /* renamed from: a */
    public String m46098a() {
        return m46109c("appVersion");
    }

    /* renamed from: b */
    public String m46106b() {
        return m46109c("appId");
    }

    /* renamed from: c */
    public String m46109c(String str) {
        try {
            return this.f38068a.getString(str, "");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: d */
    public void m46112d(String str) {
        m46102a("appVersion", str);
    }

    /* renamed from: e */
    public void m46114e(String str) {
        m46102a("appId", str);
    }

    /* renamed from: f */
    public void m46116f(String str) {
        m46102a("appSetId", str);
    }

    /* renamed from: g */
    public void m46118g(String str) {
        m46102a(Constants.KEY_APP_VERSION_NAME, str);
    }

    /* renamed from: h */
    public void m46120h(String str) {
        m46102a("appsHash", str);
    }

    /* renamed from: i */
    public void m46122i(String str) {
        m46102a("attribution", str);
    }

    /* renamed from: j */
    public void m46124j(String str) {
        m46102a("firebaseAppInstanceId", str);
    }

    /* renamed from: k */
    public void m46126k(String str) {
        m46102a("instanceId", str);
    }

    /* renamed from: l */
    public void m46128l(String str) {
        m46102a(com.adjust.sdk.Constants.REFERRER, str);
    }

    /* renamed from: a */
    public void m46099a(int i11) {
        m46101a("appSetIdScope", i11);
    }

    /* renamed from: b */
    public void m46107b(long j11) {
        m46101a("lastUpdateTimestamp", j11);
    }

    /* renamed from: c */
    public void m46110c(long j11) {
        m46101a("lastStopTimeStampSec", j11);
    }

    /* renamed from: a */
    public void m46100a(long j11) {
        m46101a("installTimestamp", j11);
    }

    /* renamed from: a */
    public void m46101a(String str, long j11) {
        try {
            this.f38068a.edit().putLong(str, j11).commit();
        } catch (Throwable th2) {
            C12728v0.m46440a("PrefsCache error: ", th2);
        }
    }

    /* renamed from: a */
    public void m46102a(String str, String str2) {
        try {
            this.f38068a.edit().putString(str, str2).commit();
        } catch (Throwable th2) {
            C12728v0.m46440a("PrefsCache error: ", th2);
        }
    }

    /* renamed from: a */
    public void m46103a(String str, boolean z11) {
        try {
            this.f38068a.edit().putBoolean(str, z11).commit();
        } catch (Throwable th2) {
            C12728v0.m46440a("PrefsCache error: ", th2);
        }
    }

    /* renamed from: a */
    public boolean m46104a(String str) {
        try {
            return this.f38068a.getBoolean(str, false);
        } catch (Throwable unused) {
            return false;
        }
    }
}
