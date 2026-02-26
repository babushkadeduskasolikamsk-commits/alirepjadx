package com.google.android.gms.internal.measurement;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.measurement.va */
/* loaded from: classes5.dex */
public abstract class AbstractC9576va {

    /* renamed from: a */
    public static final Charset f29355a;

    /* renamed from: b */
    public static final byte[] f29356b;

    static {
        Charset.forName("US-ASCII");
        f29355a = Charset.forName(Constants.ENCODING);
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        f29356b = bArr;
        ByteBuffer.wrap(bArr);
        int i11 = AbstractC9575v9.f29354a;
        try {
            new C9559u9(bArr, 0, 0, false, null).m35637c(0);
        } catch (zzmq e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    /* renamed from: a */
    public static Object m35841a(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("messageType");
    }

    /* renamed from: b */
    public static int m35842b(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    /* renamed from: c */
    public static int m35843c(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = 0; i14 < i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    /* renamed from: d */
    public static boolean m35844d(InterfaceC9408lb interfaceC9408lb) {
        return false;
    }
}
