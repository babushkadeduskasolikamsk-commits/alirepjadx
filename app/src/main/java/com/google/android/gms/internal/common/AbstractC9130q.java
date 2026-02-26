package com.google.android.gms.internal.common;

/* renamed from: com.google.android.gms.internal.common.q */
/* loaded from: classes5.dex */
public abstract class AbstractC9130q {
    /* renamed from: a */
    public static void m34634a(boolean z11) {
        if (!z11) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public static int m34635b(int i11, int i12, String str) {
        String strM34639a;
        if (i11 >= 0 && i11 < i12) {
            return i11;
        }
        if (i11 < 0) {
            strM34639a = AbstractC9131r.m34639a("%s (%s) must not be negative", "index", Integer.valueOf(i11));
        } else {
            if (i12 < 0) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 15);
                sb2.append("negative size: ");
                sb2.append(i12);
                throw new IllegalArgumentException(sb2.toString());
            }
            strM34639a = AbstractC9131r.m34639a("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i11), Integer.valueOf(i12));
        }
        throw new IndexOutOfBoundsException(strM34639a);
    }

    /* renamed from: c */
    public static int m34636c(int i11, int i12, String str) {
        if (i11 < 0 || i11 > i12) {
            throw new IndexOutOfBoundsException(m34638e(i11, i12, "index"));
        }
        return i11;
    }

    /* renamed from: d */
    public static void m34637d(int i11, int i12, int i13) {
        if (i11 < 0 || i12 < i11 || i12 > i13) {
            throw new IndexOutOfBoundsException((i11 < 0 || i11 > i13) ? m34638e(i11, i13, "start index") : (i12 < 0 || i12 > i13) ? m34638e(i12, i13, "end index") : AbstractC9131r.m34639a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i12), Integer.valueOf(i11)));
        }
    }

    /* renamed from: e */
    public static String m34638e(int i11, int i12, String str) {
        if (i11 < 0) {
            return AbstractC9131r.m34639a("%s (%s) must not be negative", str, Integer.valueOf(i11));
        }
        if (i12 >= 0) {
            return AbstractC9131r.m34639a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i11), Integer.valueOf(i12));
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 15);
        sb2.append("negative size: ");
        sb2.append(i12);
        throw new IllegalArgumentException(sb2.toString());
    }
}
