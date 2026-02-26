package com.google.firebase.sessions;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.b */
/* loaded from: classes5.dex */
public final class C12290b {

    /* renamed from: a */
    public final String f36933a;

    /* renamed from: b */
    public final String f36934b;

    /* renamed from: c */
    public final String f36935c;

    /* renamed from: d */
    public final String f36936d;

    /* renamed from: e */
    public final LogEnvironment f36937e;

    /* renamed from: f */
    public final C12286a f36938f;

    public C12290b(String appId, String deviceModel, String sessionSdkVersion, String osVersion, LogEnvironment logEnvironment, C12286a androidAppInfo) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        Intrinsics.checkNotNullParameter(sessionSdkVersion, "sessionSdkVersion");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(logEnvironment, "logEnvironment");
        Intrinsics.checkNotNullParameter(androidAppInfo, "androidAppInfo");
        this.f36933a = appId;
        this.f36934b = deviceModel;
        this.f36935c = sessionSdkVersion;
        this.f36936d = osVersion;
        this.f36937e = logEnvironment;
        this.f36938f = androidAppInfo;
    }

    /* renamed from: a */
    public final C12286a m44417a() {
        return this.f36938f;
    }

    /* renamed from: b */
    public final String m44418b() {
        return this.f36933a;
    }

    /* renamed from: c */
    public final String m44419c() {
        return this.f36934b;
    }

    /* renamed from: d */
    public final LogEnvironment m44420d() {
        return this.f36937e;
    }

    /* renamed from: e */
    public final String m44421e() {
        return this.f36936d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12290b)) {
            return false;
        }
        C12290b c12290b = (C12290b) obj;
        return Intrinsics.areEqual(this.f36933a, c12290b.f36933a) && Intrinsics.areEqual(this.f36934b, c12290b.f36934b) && Intrinsics.areEqual(this.f36935c, c12290b.f36935c) && Intrinsics.areEqual(this.f36936d, c12290b.f36936d) && this.f36937e == c12290b.f36937e && Intrinsics.areEqual(this.f36938f, c12290b.f36938f);
    }

    /* renamed from: f */
    public final String m44422f() {
        return this.f36935c;
    }

    public int hashCode() {
        return (((((((((this.f36933a.hashCode() * 31) + this.f36934b.hashCode()) * 31) + this.f36935c.hashCode()) * 31) + this.f36936d.hashCode()) * 31) + this.f36937e.hashCode()) * 31) + this.f36938f.hashCode();
    }

    public String toString() {
        return "ApplicationInfo(appId=" + this.f36933a + ", deviceModel=" + this.f36934b + ", sessionSdkVersion=" + this.f36935c + ", osVersion=" + this.f36936d + ", logEnvironment=" + this.f36937e + ", androidAppInfo=" + this.f36938f + ')';
    }
}
