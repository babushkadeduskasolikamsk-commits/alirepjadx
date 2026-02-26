package com.google.android.gms.internal.fido;

import java.math.RoundingMode;
import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.fido.r */
/* loaded from: classes5.dex */
public final class C9151r {

    /* renamed from: a */
    public final String f28841a;

    /* renamed from: b */
    public final char[] f28842b;

    /* renamed from: c */
    public final int f28843c;

    /* renamed from: d */
    public final int f28844d;

    /* renamed from: e */
    public final int f28845e;

    /* renamed from: f */
    public final int f28846f;

    /* renamed from: g */
    public final byte[] f28847g;

    /* renamed from: h */
    public final boolean f28848h;

    /* JADX WARN: Illegal instructions before constructor call */
    public C9151r(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        for (int i11 = 0; i11 < cArr.length; i11++) {
            char c11 = cArr[i11];
            boolean z11 = true;
            AbstractC9143j.m34648d(c11 < 128, "Non-ASCII character: %s", c11);
            if (bArr[c11] != -1) {
                z11 = false;
            }
            AbstractC9143j.m34648d(z11, "Duplicate character: %s", c11);
            bArr[c11] = (byte) i11;
        }
        this(str, cArr, bArr, false);
    }

    /* renamed from: a */
    public final char m34655a(int i11) {
        return this.f28842b[i11];
    }

    /* renamed from: b */
    public final boolean m34656b(char c11) {
        return this.f28847g[61] != -1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C9151r) && Arrays.equals(this.f28842b, ((C9151r) obj).f28842b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f28842b) + 1237;
    }

    public final String toString() {
        return this.f28841a;
    }

    public C9151r(String str, char[] cArr, byte[] bArr, boolean z11) {
        this.f28841a = str;
        cArr.getClass();
        this.f28842b = cArr;
        try {
            int length = cArr.length;
            int iM34663b = AbstractC9157x.m34663b(length, RoundingMode.UNNECESSARY);
            this.f28844d = iM34663b;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iM34663b);
            int i11 = 1 << (3 - iNumberOfTrailingZeros);
            this.f28845e = i11;
            this.f28846f = iM34663b >> iNumberOfTrailingZeros;
            this.f28843c = length - 1;
            this.f28847g = bArr;
            boolean[] zArr = new boolean[i11];
            for (int i12 = 0; i12 < this.f28846f; i12++) {
                zArr[AbstractC9157x.m34662a(i12 * 8, this.f28844d, RoundingMode.CEILING)] = true;
            }
            this.f28848h = false;
        } catch (ArithmeticException e11) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e11);
        }
    }
}
