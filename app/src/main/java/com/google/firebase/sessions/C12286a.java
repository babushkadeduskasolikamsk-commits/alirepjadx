package com.google.firebase.sessions;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.a */
/* loaded from: classes5.dex */
public final class C12286a {

    /* renamed from: a */
    public final String f36920a;

    /* renamed from: b */
    public final String f36921b;

    /* renamed from: c */
    public final String f36922c;

    /* renamed from: d */
    public final String f36923d;

    /* renamed from: e */
    public final C12335t f36924e;

    /* renamed from: f */
    public final List f36925f;

    public C12286a(String packageName, String versionName, String appBuildVersion, String deviceManufacturer, C12335t currentProcessDetails, List appProcessDetails) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(appBuildVersion, "appBuildVersion");
        Intrinsics.checkNotNullParameter(deviceManufacturer, "deviceManufacturer");
        Intrinsics.checkNotNullParameter(currentProcessDetails, "currentProcessDetails");
        Intrinsics.checkNotNullParameter(appProcessDetails, "appProcessDetails");
        this.f36920a = packageName;
        this.f36921b = versionName;
        this.f36922c = appBuildVersion;
        this.f36923d = deviceManufacturer;
        this.f36924e = currentProcessDetails;
        this.f36925f = appProcessDetails;
    }

    /* renamed from: a */
    public final String m44398a() {
        return this.f36922c;
    }

    /* renamed from: b */
    public final List m44399b() {
        return this.f36925f;
    }

    /* renamed from: c */
    public final C12335t m44400c() {
        return this.f36924e;
    }

    /* renamed from: d */
    public final String m44401d() {
        return this.f36923d;
    }

    /* renamed from: e */
    public final String m44402e() {
        return this.f36920a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12286a)) {
            return false;
        }
        C12286a c12286a = (C12286a) obj;
        return Intrinsics.areEqual(this.f36920a, c12286a.f36920a) && Intrinsics.areEqual(this.f36921b, c12286a.f36921b) && Intrinsics.areEqual(this.f36922c, c12286a.f36922c) && Intrinsics.areEqual(this.f36923d, c12286a.f36923d) && Intrinsics.areEqual(this.f36924e, c12286a.f36924e) && Intrinsics.areEqual(this.f36925f, c12286a.f36925f);
    }

    /* renamed from: f */
    public final String m44403f() {
        return this.f36921b;
    }

    public int hashCode() {
        return (((((((((this.f36920a.hashCode() * 31) + this.f36921b.hashCode()) * 31) + this.f36922c.hashCode()) * 31) + this.f36923d.hashCode()) * 31) + this.f36924e.hashCode()) * 31) + this.f36925f.hashCode();
    }

    public String toString() {
        return "AndroidApplicationInfo(packageName=" + this.f36920a + ", versionName=" + this.f36921b + ", appBuildVersion=" + this.f36922c + ", deviceManufacturer=" + this.f36923d + ", currentProcessDetails=" + this.f36924e + ", appProcessDetails=" + this.f36925f + ')';
    }
}
