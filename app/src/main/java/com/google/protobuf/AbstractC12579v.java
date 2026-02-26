package com.google.protobuf;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.v */
/* loaded from: classes.dex */
public abstract class AbstractC12579v {

    /* renamed from: a */
    public static final Charset f37713a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f37714b = Charset.forName(Constants.ENCODING);

    /* renamed from: c */
    public static final Charset f37715c = Charset.forName("ISO-8859-1");

    /* renamed from: d */
    public static final byte[] f37716d;

    /* renamed from: e */
    public static final ByteBuffer f37717e;

    /* renamed from: f */
    public static final AbstractC12552i f37718f;

    /* renamed from: com.google.protobuf.v$a */
    public interface a {
        int getNumber();
    }

    /* renamed from: com.google.protobuf.v$b */
    public interface b {
    }

    /* renamed from: com.google.protobuf.v$c */
    public interface c {
        /* renamed from: a */
        boolean mo40530a(int i11);
    }

    /* renamed from: com.google.protobuf.v$d */
    public interface d extends e {
        /* renamed from: Z0 */
        void mo45699Z0(int i11);

        @Override // com.google.protobuf.AbstractC12579v.e
        /* renamed from: a */
        d mo45204a(int i11);

        int getInt(int i11);
    }

    /* renamed from: com.google.protobuf.v$e */
    public interface e extends List, RandomAccess {
        /* renamed from: a */
        e mo45204a(int i11);

        /* renamed from: h */
        void mo45297h();

        /* renamed from: j */
        boolean mo45207j();
    }

    static {
        byte[] bArr = new byte[0];
        f37716d = bArr;
        f37717e = ByteBuffer.wrap(bArr);
        f37718f = AbstractC12552i.m45441g(bArr);
    }

    /* renamed from: a */
    public static Object m45707a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: b */
    public static Object m45708b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: c */
    public static int m45709c(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    /* renamed from: d */
    public static int m45710d(byte[] bArr) {
        return m45711e(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m45711e(byte[] bArr, int i11, int i12) {
        int iM45714h = m45714h(i12, bArr, i11, i12);
        if (iM45714h == 0) {
            return 1;
        }
        return iM45714h;
    }

    /* renamed from: f */
    public static int m45712f(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* renamed from: g */
    public static boolean m45713g(byte[] bArr) {
        return Utf8.m45107s(bArr);
    }

    /* renamed from: h */
    public static int m45714h(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    /* renamed from: i */
    public static String m45715i(byte[] bArr) {
        return new String(bArr, f37714b);
    }
}
