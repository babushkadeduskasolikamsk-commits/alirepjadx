package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* renamed from: io.appmetrica.analytics.impl.m7 */
/* loaded from: classes6.dex */
public final class C16425m7 {

    /* renamed from: a */
    public final String f48137a;

    /* renamed from: b */
    public final String f48138b;

    /* renamed from: c */
    public final String f48139c;

    /* renamed from: d */
    public final String f48140d;

    /* renamed from: e */
    public final String f48141e;

    /* renamed from: f */
    public final String f48142f;

    /* renamed from: g */
    public final String f48143g;

    /* renamed from: h */
    public final String f48144h;

    /* renamed from: i */
    public final String f48145i;

    /* renamed from: j */
    public final String f48146j;

    /* renamed from: k */
    public final String f48147k;

    /* renamed from: l */
    public final String f48148l;

    /* renamed from: m */
    public final String f48149m;

    /* renamed from: n */
    public final String f48150n;

    public C16425m7(C16031Wa c16031Wa) {
        this.f48137a = c16031Wa.m54384b("dId");
        this.f48138b = c16031Wa.m54384b("uId");
        this.f48139c = c16031Wa.m54384b("analyticsSdkVersionName");
        this.f48140d = c16031Wa.m54384b("kitBuildNumber");
        this.f48141e = c16031Wa.m54384b("kitBuildType");
        this.f48142f = c16031Wa.m54384b("appVer");
        this.f48143g = c16031Wa.optString("app_debuggable", "0");
        this.f48144h = c16031Wa.m54384b("appBuild");
        this.f48145i = c16031Wa.m54384b("osVer");
        this.f48147k = c16031Wa.m54384b("lang");
        this.f48148l = c16031Wa.m54384b("root");
        this.f48149m = c16031Wa.optString(CommonUrlParts.APP_FRAMEWORK, FrameworkDetector.framework());
        int iOptInt = c16031Wa.optInt("osApiLev", -1);
        this.f48146j = iOptInt == -1 ? null : String.valueOf(iOptInt);
        int iOptInt2 = c16031Wa.optInt("attribution_id", 0);
        this.f48150n = iOptInt2 > 0 ? String.valueOf(iOptInt2) : null;
    }

    public final String toString() {
        return "DbNetworkTaskConfig{deviceId='" + this.f48137a + "', uuid='" + this.f48138b + "', analyticsSdkVersionName='" + this.f48139c + "', kitBuildNumber='" + this.f48140d + "', kitBuildType='" + this.f48141e + "', appVersion='" + this.f48142f + "', appDebuggable='" + this.f48143g + "', appBuildNumber='" + this.f48144h + "', osVersion='" + this.f48145i + "', osApiLevel='" + this.f48146j + "', locale='" + this.f48147k + "', deviceRootStatus='" + this.f48148l + "', appFramework='" + this.f48149m + "', attributionId='" + this.f48150n + "'}";
    }

    public C16425m7() {
        this.f48137a = null;
        this.f48138b = null;
        this.f48139c = null;
        this.f48140d = null;
        this.f48141e = null;
        this.f48142f = null;
        this.f48143g = null;
        this.f48144h = null;
        this.f48145i = null;
        this.f48146j = null;
        this.f48147k = null;
        this.f48148l = null;
        this.f48149m = null;
        this.f48150n = null;
    }
}
