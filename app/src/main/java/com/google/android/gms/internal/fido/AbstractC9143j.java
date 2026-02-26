package com.google.android.gms.internal.fido;

/* renamed from: com.google.android.gms.internal.fido.j */
/* loaded from: classes5.dex */
public abstract class AbstractC9143j {
    /* renamed from: a */
    public static int m34645a(int i11, int i12, String str) {
        String strM34651a;
        if (i11 >= 0 && i11 < i12) {
            return i11;
        }
        if (i11 < 0) {
            strM34651a = AbstractC9144k.m34651a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
        } else {
            if (i12 < 0) {
                throw new IllegalArgumentException("negative size: " + i12);
            }
            strM34651a = AbstractC9144k.m34651a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IndexOutOfBoundsException(strM34651a);
    }

    /* renamed from: b */
    public static int m34646b(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m34650f(i11, i12, "index"));
        }
        return i11;
    }

    /* renamed from: c */
    public static void m34647c(boolean z11) {
        if (!z11) {
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: d */
    public static void m34648d(boolean z11, String str, char c11) {
        if (!z11) {
            throw new IllegalArgumentException(AbstractC9144k.m34651a(str, Character.valueOf(c11)));
        }
    }

    /* renamed from: e */
    public static void m34649e(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException((i11 < 0 || i11 > i13) ? m34650f(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m34650f(i12, i13, "end index") : AbstractC9144k.m34651a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11)));
        }
    }

    /* renamed from: f */
    public static String m34650f(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC9144k.m34651a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC9144k.m34651a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }
}
