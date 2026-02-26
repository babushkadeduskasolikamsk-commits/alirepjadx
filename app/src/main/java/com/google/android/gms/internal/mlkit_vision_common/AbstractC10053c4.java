package com.google.android.gms.internal.mlkit_vision_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.c4 */
/* loaded from: classes.dex */
public abstract class AbstractC10053c4 {
    /* renamed from: a */
    public static int m36489a(int i11, int i12, String str) {
        String strM36495a;
        if (i11 >= 0 && i11 < i12) {
            return i11;
        }
        if (i11 < 0) {
            strM36495a = AbstractC10067d5.m36495a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
        } else {
            if (i12 < 0) {
                throw new IllegalArgumentException("negative size: " + i12);
            }
            strM36495a = AbstractC10067d5.m36495a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IndexOutOfBoundsException(strM36495a);
    }

    /* renamed from: b */
    public static int m36490b(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m36492d(i11, i12, "index"));
        }
        return i11;
    }

    /* renamed from: c */
    public static void m36491c(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException((i11 < 0 || i11 > i13) ? m36492d(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m36492d(i12, i13, "end index") : AbstractC10067d5.m36495a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11)));
        }
    }

    /* renamed from: d */
    public static String m36492d(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC10067d5.m36495a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC10067d5.m36495a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }
}
