package io.appmetrica.analytics.identifiers.impl;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.identifiers.impl.a */
/* loaded from: classes5.dex */
public final class C15463a {

    /* renamed from: a */
    public final String f45829a;

    /* renamed from: b */
    public final String f45830b;

    /* renamed from: c */
    public final Boolean f45831c;

    public C15463a(String str, String str2, Boolean bool) {
        this.f45829a = str;
        this.f45830b = str2;
        this.f45831c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15463a)) {
            return false;
        }
        C15463a c15463a = (C15463a) obj;
        return Intrinsics.areEqual(this.f45829a, c15463a.f45829a) && Intrinsics.areEqual(this.f45830b, c15463a.f45830b) && Intrinsics.areEqual(this.f45831c, c15463a.f45831c);
    }

    public final int hashCode() {
        int iHashCode = this.f45829a.hashCode() * 31;
        String str = this.f45830b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f45831c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "AdvIdInfo(provider=" + this.f45829a + ", advId=" + this.f45830b + ", limitedAdTracking=" + this.f45831c + ')';
    }
}
