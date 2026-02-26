package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* renamed from: io.appmetrica.analytics.impl.Mf */
/* loaded from: classes6.dex */
public final class C15797Mf {

    /* renamed from: a */
    public final String f46517a;

    /* renamed from: b */
    public final long f46518b;

    /* renamed from: c */
    public final long f46519c;

    /* renamed from: d */
    public final EnumC15773Lf f46520d;

    public C15797Mf(byte[] bArr) throws InvalidProtocolBufferNanoException {
        C15821Nf c15821NfM54103a = C15821Nf.m54103a(bArr);
        this.f46517a = c15821NfM54103a.f46595a;
        this.f46518b = c15821NfM54103a.f46597c;
        this.f46519c = c15821NfM54103a.f46596b;
        this.f46520d = m54018a(c15821NfM54103a.f46598d);
    }

    /* renamed from: a */
    public final byte[] m54019a() {
        C15821Nf c15821Nf = new C15821Nf();
        c15821Nf.f46595a = this.f46517a;
        c15821Nf.f46597c = this.f46518b;
        c15821Nf.f46596b = this.f46519c;
        int iOrdinal = this.f46520d.ordinal();
        int i11 = 1;
        if (iOrdinal != 1) {
            i11 = 2;
            if (iOrdinal != 2) {
                i11 = 0;
            }
        }
        c15821Nf.f46598d = i11;
        return MessageNano.toByteArray(c15821Nf);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C15797Mf.class == obj.getClass()) {
            C15797Mf c15797Mf = (C15797Mf) obj;
            if (this.f46518b == c15797Mf.f46518b && this.f46519c == c15797Mf.f46519c && this.f46517a.equals(c15797Mf.f46517a) && this.f46520d == c15797Mf.f46520d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f46517a.hashCode() * 31;
        long j11 = this.f46518b;
        int i11 = (iHashCode + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f46519c;
        return this.f46520d.hashCode() + ((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31);
    }

    public final String toString() {
        return "ReferrerInfo{installReferrer='" + this.f46517a + "', referrerClickTimestampSeconds=" + this.f46518b + ", installBeginTimestampSeconds=" + this.f46519c + ", source=" + this.f46520d + '}';
    }

    public C15797Mf(String str, long j11, long j12, EnumC15773Lf enumC15773Lf) {
        this.f46517a = str;
        this.f46518b = j11;
        this.f46519c = j12;
        this.f46520d = enumC15773Lf;
    }

    /* renamed from: a */
    public static EnumC15773Lf m54018a(int i11) {
        if (i11 == 1) {
            return EnumC15773Lf.f46456c;
        }
        if (i11 != 2) {
            return EnumC15773Lf.f46455b;
        }
        return EnumC15773Lf.f46457d;
    }
}
