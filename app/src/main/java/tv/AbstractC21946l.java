package tv;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import com.bumptech.glide.load.model.Model;
import com.bumptech.glide.request.AbstractC8442a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import kotlin.UByte;

/* renamed from: tv.l */
/* loaded from: classes.dex */
public abstract class AbstractC21946l {

    /* renamed from: a */
    public static final char[] f65329a = "0123456789abcdef".toCharArray();

    /* renamed from: b */
    public static final char[] f65330b = new char[64];

    /* renamed from: c */
    public static volatile Handler f65331c;

    /* renamed from: tv.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f65332a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f65332a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65332a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65332a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65332a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65332a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public static void m70055a() {
        if (!m70073s()) {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* renamed from: b */
    public static void m70056b() {
        if (!m70074t()) {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    /* renamed from: c */
    public static boolean m70057c(AbstractC8442a abstractC8442a, AbstractC8442a abstractC8442a2) {
        return abstractC8442a == null ? abstractC8442a2 == null : abstractC8442a.m31850N(abstractC8442a2);
    }

    /* renamed from: d */
    public static boolean m70058d(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj instanceof Model ? ((Model) obj).isEquivalentTo(obj2) : obj.equals(obj2);
    }

    /* renamed from: e */
    public static boolean m70059e(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: f */
    public static String m70060f(byte[] bArr, char[] cArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = b11 & UByte.MAX_VALUE;
            int i13 = i11 * 2;
            char[] cArr2 = f65329a;
            cArr[i13] = cArr2[i12 >>> 4];
            cArr[i13 + 1] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* renamed from: g */
    public static Queue m70061g(int i11) {
        return new ArrayDeque(i11);
    }

    /* renamed from: h */
    public static int m70062h(int i11, int i12, Bitmap.Config config) {
        return i11 * i12 * m70064j(config);
    }

    /* renamed from: i */
    public static int m70063i(Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    /* renamed from: j */
    public static int m70064j(Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i11 = a.f65332a[config.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2 && i11 != 3) {
                return i11 != 4 ? 4 : 8;
            }
        }
        return i12;
    }

    /* renamed from: k */
    public static List m70065k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Object obj : collection) {
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public static Handler m70066l() {
        if (f65331c == null) {
            synchronized (AbstractC21946l.class) {
                try {
                    if (f65331c == null) {
                        f65331c = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f65331c;
    }

    /* renamed from: m */
    public static int m70067m(float f11) {
        return m70068n(f11, 17);
    }

    /* renamed from: n */
    public static int m70068n(float f11, int i11) {
        return m70070p(Float.floatToIntBits(f11), i11);
    }

    /* renamed from: o */
    public static int m70069o(int i11) {
        return m70070p(i11, 17);
    }

    /* renamed from: p */
    public static int m70070p(int i11, int i12) {
        return (i12 * 31) + i11;
    }

    /* renamed from: q */
    public static int m70071q(Object obj, int i11) {
        return m70070p(obj == null ? 0 : obj.hashCode(), i11);
    }

    /* renamed from: r */
    public static int m70072r(boolean z11, int i11) {
        return m70070p(z11 ? 1 : 0, i11);
    }

    /* renamed from: s */
    public static boolean m70073s() {
        return !m70074t();
    }

    /* renamed from: t */
    public static boolean m70074t() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* renamed from: u */
    public static boolean m70075u(int i11) {
        return i11 > 0 || i11 == Integer.MIN_VALUE;
    }

    /* renamed from: v */
    public static boolean m70076v(int i11, int i12) {
        return m70075u(i11) && m70075u(i12);
    }

    /* renamed from: w */
    public static void m70077w(Runnable runnable) {
        m70066l().post(runnable);
    }

    /* renamed from: x */
    public static void m70078x(Runnable runnable) {
        m70066l().removeCallbacks(runnable);
    }

    /* renamed from: y */
    public static String m70079y(byte[] bArr) {
        String strM70060f;
        char[] cArr = f65330b;
        synchronized (cArr) {
            strM70060f = m70060f(bArr, cArr);
        }
        return strM70060f;
    }
}
