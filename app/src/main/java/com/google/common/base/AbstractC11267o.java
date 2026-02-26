package com.google.common.base;

/* renamed from: com.google.common.base.o */
/* loaded from: classes5.dex */
public abstract class AbstractC11267o {
    /* renamed from: a */
    public static String m40600a(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC11270r.m40635c("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC11270r.m40635c("%s (%s) must be less than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("negative size: ");
        sb2.append(i12);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: b */
    public static String m40601b(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC11270r.m40635c("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC11270r.m40635c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("negative size: ");
        sb2.append(i12);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: c */
    public static String m40602c(int i11, int i12, int i13) {
        return (i11 < 0 || i11 > i13) ? m40601b(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m40601b(i12, i13, "end index") : AbstractC11270r.m40635c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11));
    }

    /* renamed from: d */
    public static void m40603d(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: e */
    public static void m40604e(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* renamed from: f */
    public static void m40605f(boolean z11, String str, int i11) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, Integer.valueOf(i11)));
        }
    }

    /* renamed from: g */
    public static void m40606g(boolean z11, String str, int i11, int i12) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, Integer.valueOf(i11), Integer.valueOf(i12)));
        }
    }

    /* renamed from: h */
    public static void m40607h(boolean z11, String str, long j11) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, Long.valueOf(j11)));
        }
    }

    /* renamed from: i */
    public static void m40608i(boolean z11, String str, long j11, long j12) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, Long.valueOf(j11), Long.valueOf(j12)));
        }
    }

    /* renamed from: j */
    public static void m40609j(boolean z11, String str, long j11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, Long.valueOf(j11), obj));
        }
    }

    /* renamed from: k */
    public static void m40610k(boolean z11, String str, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, obj));
        }
    }

    /* renamed from: l */
    public static void m40611l(boolean z11, String str, Object obj, Object obj2) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, obj, obj2));
        }
    }

    /* renamed from: m */
    public static void m40612m(boolean z11, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC11270r.m40635c(str, obj, obj2, obj3, obj4));
        }
    }

    /* renamed from: n */
    public static int m40613n(int i11, int i12) {
        return m40614o(i11, i12, "index");
    }

    /* renamed from: o */
    public static int m40614o(int i11, int i12, String str) {
        if (i11 < 0 || i11 >= i12) {
            throw new IndexOutOfBoundsException(m40600a(i11, i12, str));
        }
        return i11;
    }

    /* renamed from: p */
    public static Object m40615p(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: q */
    public static Object m40616q(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* renamed from: r */
    public static int m40617r(int i11, int i12) {
        return m40618s(i11, i12, "index");
    }

    /* renamed from: s */
    public static int m40618s(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m40601b(i11, i12, str));
        }
        return i11;
    }

    /* renamed from: t */
    public static void m40619t(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException(m40602c(i11, i12, i13));
        }
    }

    /* renamed from: u */
    public static void m40620u(boolean z11) {
        if (!z11) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: v */
    public static void m40621v(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* renamed from: w */
    public static void m40622w(boolean z11, String str, int i11) {
        if (!z11) {
            throw new IllegalStateException(AbstractC11270r.m40635c(str, Integer.valueOf(i11)));
        }
    }

    /* renamed from: x */
    public static void m40623x(boolean z11, String str, long j11) {
        if (!z11) {
            throw new IllegalStateException(AbstractC11270r.m40635c(str, Long.valueOf(j11)));
        }
    }

    /* renamed from: y */
    public static void m40624y(boolean z11, String str, Object obj) {
        if (!z11) {
            throw new IllegalStateException(AbstractC11270r.m40635c(str, obj));
        }
    }
}
