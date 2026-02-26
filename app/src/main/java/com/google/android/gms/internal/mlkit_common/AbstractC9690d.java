package com.google.android.gms.internal.mlkit_common;

/* renamed from: com.google.android.gms.internal.mlkit_common.d */
/* loaded from: classes.dex */
public abstract class AbstractC9690d {
    /* renamed from: a */
    public static int m36302a(int i11, int i12, String str) {
        String strM36328a;
        if (i11 >= 0 && i11 < i12) {
            return i11;
        }
        if (i11 < 0) {
            strM36328a = AbstractC9705e.m36328a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
        } else {
            if (i12 < 0) {
                throw new IllegalArgumentException("negative size: " + i12);
            }
            strM36328a = AbstractC9705e.m36328a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IndexOutOfBoundsException(strM36328a);
    }

    /* renamed from: b */
    public static int m36303b(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m36306e(i11, i12, "index"));
        }
        return i11;
    }

    /* renamed from: c */
    public static void m36304c(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException((i11 < 0 || i11 > i13) ? m36306e(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m36306e(i12, i13, "end index") : AbstractC9705e.m36328a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11)));
        }
    }

    /* renamed from: d */
    public static void m36305d(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalStateException("A SourcePolicy can only set internal() or external() once.");
        }
    }

    /* renamed from: e */
    public static String m36306e(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC9705e.m36328a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC9705e.m36328a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }
}
