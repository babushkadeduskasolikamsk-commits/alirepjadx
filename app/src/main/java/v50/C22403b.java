package v50;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: v50.b */
/* loaded from: classes5.dex */
public final class C22403b {

    /* renamed from: a */
    public final byte[][] f66572a;

    /* renamed from: b */
    public final int f66573b;

    /* renamed from: c */
    public final int f66574c;

    public C22403b(int i11, int i12) {
        this.f66572a = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i12, i11);
        this.f66573b = i11;
        this.f66574c = i12;
    }

    /* renamed from: a */
    public void m71402a(byte b11) {
        for (byte[] bArr : this.f66572a) {
            Arrays.fill(bArr, b11);
        }
    }

    /* renamed from: b */
    public byte m71403b(int i11, int i12) {
        return this.f66572a[i12][i11];
    }

    /* renamed from: c */
    public byte[][] m71404c() {
        return this.f66572a;
    }

    /* renamed from: d */
    public int m71405d() {
        return this.f66574c;
    }

    /* renamed from: e */
    public int m71406e() {
        return this.f66573b;
    }

    /* renamed from: f */
    public void m71407f(int i11, int i12, int i13) {
        this.f66572a[i12][i11] = (byte) i13;
    }

    /* renamed from: g */
    public void m71408g(int i11, int i12, boolean z11) {
        this.f66572a[i12][i11] = z11 ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((this.f66573b * 2 * this.f66574c) + 2);
        for (int i11 = 0; i11 < this.f66574c; i11++) {
            byte[] bArr = this.f66572a[i11];
            for (int i12 = 0; i12 < this.f66573b; i12++) {
                byte b11 = bArr[i12];
                if (b11 == 0) {
                    sb2.append(" 0");
                } else if (b11 != 1) {
                    sb2.append("  ");
                } else {
                    sb2.append(" 1");
                }
            }
            sb2.append('\n');
        }
        return sb2.toString();
    }
}
