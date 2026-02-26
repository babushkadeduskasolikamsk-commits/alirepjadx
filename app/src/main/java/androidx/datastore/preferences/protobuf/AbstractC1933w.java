package androidx.datastore.preferences.protobuf;

import com.adjust.sdk.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: androidx.datastore.preferences.protobuf.w */
/* loaded from: classes3.dex */
public abstract class AbstractC1933w {

    /* renamed from: a */
    public static final Charset f6882a = Charset.forName("US-ASCII");

    /* renamed from: b */
    public static final Charset f6883b = Charset.forName(Constants.ENCODING);

    /* renamed from: c */
    public static final Charset f6884c = Charset.forName("ISO-8859-1");

    /* renamed from: d */
    public static final byte[] f6885d;

    /* renamed from: e */
    public static final ByteBuffer f6886e;

    /* renamed from: f */
    public static final AbstractC1903i f6887f;

    /* renamed from: androidx.datastore.preferences.protobuf.w$a */
    public interface a {
        int getNumber();
    }

    /* renamed from: androidx.datastore.preferences.protobuf.w$b */
    public interface b {
    }

    /* renamed from: androidx.datastore.preferences.protobuf.w$c */
    public interface c {
        /* renamed from: a */
        boolean mo8265a(int i11);
    }

    /* renamed from: androidx.datastore.preferences.protobuf.w$d */
    public interface d extends List, RandomAccess {
        /* renamed from: a */
        d mo9083a(int i11);

        /* renamed from: h */
        void mo8456h();

        /* renamed from: j */
        boolean mo8457j();
    }

    static {
        byte[] bArr = new byte[0];
        f6885d = bArr;
        f6886e = ByteBuffer.wrap(bArr);
        f6887f = AbstractC1903i.m8669k(bArr);
    }

    /* renamed from: a */
    public static Object m9076a(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: b */
    public static Object m9077b(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: c */
    public static int m9078c(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    /* renamed from: d */
    public static int m9079d(byte[] bArr) {
        return m9080e(bArr, 0, bArr.length);
    }

    /* renamed from: e */
    public static int m9080e(byte[] bArr, int i11, int i12) {
        int iM9082g = m9082g(i12, bArr, i11, i12);
        if (iM9082g == 0) {
            return 1;
        }
        return iM9082g;
    }

    /* renamed from: f */
    public static int m9081f(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    /* renamed from: g */
    public static int m9082g(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }
}
