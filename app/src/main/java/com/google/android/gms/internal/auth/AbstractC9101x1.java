package com.google.android.gms.internal.auth;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.auth.x1 */
/* loaded from: classes5.dex */
public abstract class AbstractC9101x1 {

    /* renamed from: a */
    public static final Charset f28754a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f28755b = Charset.forName(Constants.ENCODING);

    /* renamed from: c */
    public static final Charset f28756c = Charset.forName("ISO-8859-1");

    /* renamed from: d */
    public static final byte[] f28757d;

    /* renamed from: e */
    public static final ByteBuffer f28758e;

    /* renamed from: f */
    public static final AbstractC9046m1 f28759f;

    static {
        byte[] bArr = new byte[0];
        f28757d = bArr;
        f28758e = ByteBuffer.wrap(bArr);
        int i11 = AbstractC9046m1.f28671a;
        C9035k1 c9035k1 = new C9035k1(bArr, 0, 0, false, null);
        try {
            c9035k1.m34438c(0);
            f28759f = c9035k1;
        } catch (zzfa e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: a */
    public static int m34592a(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    /* renamed from: b */
    public static int m34593b(byte[] bArr) {
        int length = bArr.length;
        int iM34595d = m34595d(length, bArr, 0, length);
        if (iM34595d == 0) {
            return 1;
        }
        return iM34595d;
    }

    /* renamed from: c */
    public static int m34594c(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* renamed from: d */
    public static int m34595d(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    /* renamed from: e */
    public static Object m34596e(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: f */
    public static Object m34597f(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: g */
    public static Object m34598g(Object obj, Object obj2) {
        return ((InterfaceC9062p2) obj).mo34479d().mo34471Q0((InterfaceC9062p2) obj2).mo34472g();
    }

    /* renamed from: h */
    public static String m34599h(byte[] bArr) {
        return new String(bArr, f28755b);
    }

    /* renamed from: i */
    public static boolean m34600i(byte[] bArr) {
        return AbstractC9088u3.m34583c(bArr);
    }
}
