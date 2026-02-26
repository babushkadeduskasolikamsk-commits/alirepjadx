package p194eo;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: eo.a */
/* loaded from: classes4.dex */
public final class C14276a {

    /* renamed from: a */
    public final String f42178a;

    /* renamed from: b */
    public final String f42179b;

    /* renamed from: c */
    public final String f42180c;

    /* renamed from: d */
    public final String f42181d;

    /* renamed from: e */
    public final String f42182e;

    public C14276a(String networkType, String appVersionName, String appVersionCode, String deviceId, String deviceModel) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        Intrinsics.checkNotNullParameter(appVersionName, "appVersionName");
        Intrinsics.checkNotNullParameter(appVersionCode, "appVersionCode");
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(deviceModel, "deviceModel");
        this.f42178a = networkType;
        this.f42179b = appVersionName;
        this.f42180c = appVersionCode;
        this.f42181d = deviceId;
        this.f42182e = deviceModel;
    }

    /* renamed from: a */
    public final String m50408a() {
        return this.f42180c;
    }

    /* renamed from: b */
    public final String m50409b() {
        return this.f42179b;
    }

    /* renamed from: c */
    public final String m50410c() {
        return this.f42181d;
    }

    /* renamed from: d */
    public final String m50411d() {
        return this.f42182e;
    }

    /* renamed from: e */
    public final String m50412e() {
        return this.f42178a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14276a)) {
            return false;
        }
        C14276a c14276a = (C14276a) obj;
        return Intrinsics.areEqual(this.f42178a, c14276a.f42178a) && Intrinsics.areEqual(this.f42179b, c14276a.f42179b) && Intrinsics.areEqual(this.f42180c, c14276a.f42180c) && Intrinsics.areEqual(this.f42181d, c14276a.f42181d) && Intrinsics.areEqual(this.f42182e, c14276a.f42182e);
    }

    public int hashCode() {
        return (((((((this.f42178a.hashCode() * 31) + this.f42179b.hashCode()) * 31) + this.f42180c.hashCode()) * 31) + this.f42181d.hashCode()) * 31) + this.f42182e.hashCode();
    }

    public String toString() {
        return "AppInfo(networkType=" + this.f42178a + ", appVersionName=" + this.f42179b + ", appVersionCode=" + this.f42180c + ", deviceId=" + this.f42181d + ", deviceModel=" + this.f42182e + ")";
    }
}
