package d00;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import n00.AbstractC19289w;
import p315j$.util.Objects;

/* renamed from: d00.m */
/* loaded from: classes.dex */
public abstract class AbstractC13910m {
    /* renamed from: a */
    public static void m49324a(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: b */
    public static void m49325b(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: c */
    public static void m49326c(boolean z11, String str, Object... objArr) {
        if (!z11) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    /* renamed from: d */
    public static void m49327d(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(name2).length() + 35 + String.valueOf(name).length() + 1);
            sb2.append("Must be called on ");
            sb2.append(name2);
            sb2.append(" thread, but got ");
            sb2.append(name);
            sb2.append(".");
            throw new IllegalStateException(sb2.toString());
        }
    }

    /* renamed from: e */
    public static void m49328e(Handler handler, String str) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: f */
    public static String m49329f(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Given String is empty or null");
        }
        return str;
    }

    /* renamed from: g */
    public static String m49330g(String str, Object obj) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
        return str;
    }

    /* renamed from: h */
    public static void m49331h() {
        m49332i("Must not be called on GoogleApiHandler thread.");
    }

    /* renamed from: i */
    public static void m49332i(String str) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null && Objects.equals(looperMyLooper.getThread().getName(), "GoogleApiHandler")) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: j */
    public static void m49333j() {
        m49334k("Must not be called on the main application thread");
    }

    /* renamed from: k */
    public static void m49334k(String str) {
        if (AbstractC19289w.m61955a()) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: l */
    public static Object m49335l(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("null reference");
    }

    /* renamed from: m */
    public static Object m49336m(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* renamed from: n */
    public static int m49337n(int i11) {
        if (i11 != 0) {
            return i11;
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    /* renamed from: o */
    public static long m49338o(long j11) {
        if (j11 != 0) {
            return j11;
        }
        throw new IllegalArgumentException("Given Long is zero");
    }

    /* renamed from: p */
    public static void m49339p(boolean z11) {
        if (!z11) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: q */
    public static void m49340q(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: r */
    public static void m49341r(boolean z11, String str, Object... objArr) {
        if (!z11) {
            throw new IllegalStateException(String.format(str, objArr));
        }
    }
}
