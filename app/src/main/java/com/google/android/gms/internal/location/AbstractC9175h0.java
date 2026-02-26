package com.google.android.gms.internal.location;

/* renamed from: com.google.android.gms.internal.location.h0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9175h0 {
    /* renamed from: a */
    public static int m34671a(int i11, int i12, String str) {
        String strM34675a;
        if (i11 >= 0 && i11 < i12) {
            return i11;
        }
        if (i11 < 0) {
            strM34675a = AbstractC9177i0.m34675a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
        } else {
            if (i12 < 0) {
                throw new IllegalArgumentException("negative size: " + i12);
            }
            strM34675a = AbstractC9177i0.m34675a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IndexOutOfBoundsException(strM34675a);
    }

    /* renamed from: b */
    public static int m34672b(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m34674d(i11, i12, "index"));
        }
        return i11;
    }

    /* renamed from: c */
    public static void m34673c(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException((i11 < 0 || i11 > i13) ? m34674d(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m34674d(i12, i13, "end index") : AbstractC9177i0.m34675a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11)));
        }
    }

    /* renamed from: d */
    public static String m34674d(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC9177i0.m34675a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC9177i0.m34675a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IllegalArgumentException("negative size: " + i12);
    }
}
