package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.x0 */
/* loaded from: classes6.dex */
public final class C16693x0 {

    /* renamed from: a */
    public final String f48836a;

    /* renamed from: b */
    public final String f48837b;

    /* renamed from: c */
    public final EnumC15906R5 f48838c;

    /* renamed from: d */
    public final int f48839d;

    /* renamed from: e */
    public final String f48840e;

    /* renamed from: f */
    public final String f48841f;

    public C16693x0(String str, String str2, EnumC15906R5 enumC15906R5, int i11, String str3, String str4) {
        this.f48836a = str;
        this.f48837b = str2;
        this.f48838c = enumC15906R5;
        this.f48839d = i11;
        this.f48840e = str3;
        this.f48841f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16693x0)) {
            return false;
        }
        C16693x0 c16693x0 = (C16693x0) obj;
        return Intrinsics.areEqual(this.f48836a, c16693x0.f48836a) && Intrinsics.areEqual(this.f48837b, c16693x0.f48837b) && this.f48838c == c16693x0.f48838c && this.f48839d == c16693x0.f48839d && Intrinsics.areEqual(this.f48840e, c16693x0.f48840e) && Intrinsics.areEqual(this.f48841f, c16693x0.f48841f);
    }

    public final int hashCode() {
        int iHashCode = (this.f48840e.hashCode() + ((((this.f48838c.hashCode() + ((this.f48837b.hashCode() + (this.f48836a.hashCode() * 31)) * 31)) * 31) + this.f48839d) * 31)) * 31;
        String str = this.f48841f;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AppMetricaNativeCrashMetadata(apiKey=" + this.f48836a + ", packageName=" + this.f48837b + ", reporterType=" + this.f48838c + ", processID=" + this.f48839d + ", processSessionID=" + this.f48840e + ", errorEnvironment=" + this.f48841f + ')';
    }
}
