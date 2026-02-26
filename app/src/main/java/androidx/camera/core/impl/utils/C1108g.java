package androidx.camera.core.impl.utils;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* renamed from: androidx.camera.core.impl.utils.g */
/* loaded from: classes3.dex */
public final class C1108g {

    /* renamed from: e */
    public static final Charset f3905e = StandardCharsets.US_ASCII;

    /* renamed from: f */
    public static final String[] f3906f = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* renamed from: g */
    public static final int[] f3907g = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};

    /* renamed from: h */
    public static final byte[] f3908h = {65, 83, 67, 73, 73, 0, 0, 0};

    /* renamed from: a */
    public final int f3909a;

    /* renamed from: b */
    public final int f3910b;

    /* renamed from: c */
    public final long f3911c;

    /* renamed from: d */
    public final byte[] f3912d;

    public C1108g(int i11, int i12, byte[] bArr) {
        this(i11, i12, -1L, bArr);
    }

    /* renamed from: a */
    public static C1108g m4378a(String str) {
        if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
            return new C1108g(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
        }
        byte[] bytes = str.getBytes(f3905e);
        return new C1108g(1, bytes.length, bytes);
    }

    /* renamed from: b */
    public static C1108g m4379b(double[] dArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f3907g[12] * dArr.length]);
        byteBufferWrap.order(byteOrder);
        for (double d11 : dArr) {
            byteBufferWrap.putDouble(d11);
        }
        return new C1108g(12, dArr.length, byteBufferWrap.array());
    }

    /* renamed from: c */
    public static C1108g m4380c(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f3907g[9] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i11 : iArr) {
            byteBufferWrap.putInt(i11);
        }
        return new C1108g(9, iArr.length, byteBufferWrap.array());
    }

    /* renamed from: d */
    public static C1108g m4381d(C1111j[] c1111jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f3907g[10] * c1111jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C1111j c1111j : c1111jArr) {
            byteBufferWrap.putInt((int) c1111j.m4392b());
            byteBufferWrap.putInt((int) c1111j.m4391a());
        }
        return new C1108g(10, c1111jArr.length, byteBufferWrap.array());
    }

    /* renamed from: e */
    public static C1108g m4382e(String str) {
        byte[] bytes = (str + (char) 0).getBytes(f3905e);
        return new C1108g(2, bytes.length, bytes);
    }

    /* renamed from: f */
    public static C1108g m4383f(long j11, ByteOrder byteOrder) {
        return m4384g(new long[]{j11}, byteOrder);
    }

    /* renamed from: g */
    public static C1108g m4384g(long[] jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f3907g[4] * jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (long j11 : jArr) {
            byteBufferWrap.putInt((int) j11);
        }
        return new C1108g(4, jArr.length, byteBufferWrap.array());
    }

    /* renamed from: h */
    public static C1108g m4385h(C1111j[] c1111jArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f3907g[5] * c1111jArr.length]);
        byteBufferWrap.order(byteOrder);
        for (C1111j c1111j : c1111jArr) {
            byteBufferWrap.putInt((int) c1111j.m4392b());
            byteBufferWrap.putInt((int) c1111j.m4391a());
        }
        return new C1108g(5, c1111jArr.length, byteBufferWrap.array());
    }

    /* renamed from: i */
    public static C1108g m4386i(int[] iArr, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[f3907g[3] * iArr.length]);
        byteBufferWrap.order(byteOrder);
        for (int i11 : iArr) {
            byteBufferWrap.putShort((short) i11);
        }
        return new C1108g(3, iArr.length, byteBufferWrap.array());
    }

    /* renamed from: j */
    public int m4387j() {
        return f3907g[this.f3909a] * this.f3910b;
    }

    public String toString() {
        return "(" + f3906f[this.f3909a] + ", data length:" + this.f3912d.length + ")";
    }

    public C1108g(int i11, int i12, long j11, byte[] bArr) {
        this.f3909a = i11;
        this.f3910b = i12;
        this.f3911c = j11;
        this.f3912d = bArr;
    }
}
