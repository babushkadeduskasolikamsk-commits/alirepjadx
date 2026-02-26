package l30;

import java.util.Arrays;
import k30.AbstractC17665k;

/* renamed from: l30.a */
/* loaded from: classes.dex */
public final class C18849a {

    /* renamed from: a */
    public final byte[] f54974a;

    public C18849a(byte[] bArr, int i11, int i12) {
        byte[] bArr2 = new byte[i12];
        this.f54974a = bArr2;
        System.arraycopy(bArr, i11, bArr2, 0, i12);
    }

    /* renamed from: a */
    public static C18849a m60574a(byte[] bArr) {
        if (bArr != null) {
            return m60575b(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* renamed from: b */
    public static C18849a m60575b(byte[] bArr, int i11, int i12) {
        if (bArr != null) {
            return new C18849a(bArr, i11, i12);
        }
        throw new NullPointerException("data must be non-null");
    }

    /* renamed from: c */
    public int m60576c() {
        return this.f54974a.length;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C18849a) {
            return Arrays.equals(((C18849a) obj).f54974a, this.f54974a);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f54974a);
    }

    public String toString() {
        return "Bytes(" + AbstractC17665k.m57566b(this.f54974a) + ")";
    }
}
