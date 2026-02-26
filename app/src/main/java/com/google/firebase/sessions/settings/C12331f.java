package com.google.firebase.sessions.settings;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.settings.f */
/* loaded from: classes5.dex */
public final class C12331f {

    /* renamed from: a */
    public final Boolean f37081a;

    /* renamed from: b */
    public final Double f37082b;

    /* renamed from: c */
    public final Integer f37083c;

    /* renamed from: d */
    public final Integer f37084d;

    /* renamed from: e */
    public final Long f37085e;

    public C12331f(Boolean bool, Double d11, Integer num, Integer num2, Long l11) {
        this.f37081a = bool;
        this.f37082b = d11;
        this.f37083c = num;
        this.f37084d = num2;
        this.f37085e = l11;
    }

    /* renamed from: a */
    public final Integer m44533a() {
        return this.f37084d;
    }

    /* renamed from: b */
    public final Long m44534b() {
        return this.f37085e;
    }

    /* renamed from: c */
    public final Boolean m44535c() {
        return this.f37081a;
    }

    /* renamed from: d */
    public final Integer m44536d() {
        return this.f37083c;
    }

    /* renamed from: e */
    public final Double m44537e() {
        return this.f37082b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12331f)) {
            return false;
        }
        C12331f c12331f = (C12331f) obj;
        return Intrinsics.areEqual(this.f37081a, c12331f.f37081a) && Intrinsics.areEqual((Object) this.f37082b, (Object) c12331f.f37082b) && Intrinsics.areEqual(this.f37083c, c12331f.f37083c) && Intrinsics.areEqual(this.f37084d, c12331f.f37084d) && Intrinsics.areEqual(this.f37085e, c12331f.f37085e);
    }

    public int hashCode() {
        Boolean bool = this.f37081a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d11 = this.f37082b;
        int iHashCode2 = (iHashCode + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.f37083c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f37084d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l11 = this.f37085e;
        return iHashCode4 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "SessionConfigs(sessionEnabled=" + this.f37081a + ", sessionSamplingRate=" + this.f37082b + ", sessionRestartTimeout=" + this.f37083c + ", cacheDuration=" + this.f37084d + ", cacheUpdatedTime=" + this.f37085e + ')';
    }
}
