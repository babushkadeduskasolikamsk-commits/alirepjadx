package com.google.crypto.tink.shaded.protobuf;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.crypto.tink.shaded.protobuf.w */
/* loaded from: classes.dex */
public abstract class AbstractC11909w {

    /* renamed from: a */
    public static final Charset f36014a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f36015b = Charset.forName(Constants.ENCODING);

    /* renamed from: c */
    public static final Charset f36016c = Charset.forName("ISO-8859-1");

    /* renamed from: d */
    public static final byte[] f36017d;

    /* renamed from: e */
    public static final ByteBuffer f36018e;

    /* renamed from: f */
    public static final AbstractC11881i f36019f;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.w$a */
    public interface a {
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.w$b */
    public interface b {
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.w$c */
    /* loaded from: classes5.dex */
    public interface c {
        /* renamed from: a */
        boolean mo41999a(int i11);
    }

    /* renamed from: com.google.crypto.tink.shaded.protobuf.w$d */
    public interface d extends List, RandomAccess {
        /* renamed from: a */
        d mo42827a(int i11);

        /* renamed from: h */
        void mo42336h();

        /* renamed from: j */
        boolean mo42337j();
    }

    static {
        byte[] bArr = new byte[0];
        f36017d = bArr;
        f36018e = ByteBuffer.wrap(bArr);
        f36019f = AbstractC11881i.m42555j(bArr);
    }

    /* renamed from: a */
    public static Object m42832a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: b */
    public static Object m42833b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: c */
    public static int m42834c(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    /* renamed from: d */
    public static int m42835d(byte[] bArr) {
        return m42836e(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m42836e(byte[] bArr, int i11, int i12) {
        int iM42840i = m42840i(i12, bArr, i11, i12);
        if (iM42840i == 0) {
            return 1;
        }
        return iM42840i;
    }

    /* renamed from: f */
    public static int m42837f(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* renamed from: g */
    public static boolean m42838g(byte[] bArr) {
        return Utf8.m42224s(bArr);
    }

    /* renamed from: h */
    public static Object m42839h(Object obj, Object obj2) {
        return ((InterfaceC11884j0) obj).toBuilder().mo42320u1((InterfaceC11884j0) obj2).mo42180i();
    }

    /* renamed from: i */
    public static int m42840i(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    /* renamed from: j */
    public static String m42841j(byte[] bArr) {
        return new String(bArr, f36015b);
    }
}
