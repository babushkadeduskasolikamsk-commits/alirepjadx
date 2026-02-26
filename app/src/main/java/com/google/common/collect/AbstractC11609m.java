package com.google.common.collect;

import com.google.common.base.AbstractC11267o;

/* renamed from: com.google.common.collect.m */
/* loaded from: classes5.dex */
public abstract class AbstractC11609m {
    /* renamed from: a */
    public static void m41459a(Object obj, Object obj2) {
        if (obj == null) {
            String strValueOf = String.valueOf(obj2);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 24);
            sb2.append("null key in entry: null=");
            sb2.append(strValueOf);
            throw new NullPointerException(sb2.toString());
        }
        if (obj2 != null) {
            return;
        }
        String strValueOf2 = String.valueOf(obj);
        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 26);
        sb3.append("null value in entry: ");
        sb3.append(strValueOf2);
        sb3.append("=null");
        throw new NullPointerException(sb3.toString());
    }

    /* renamed from: b */
    public static int m41460b(int i11, String str) {
        if (i11 >= 0) {
            return i11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 40);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: c */
    public static long m41461c(long j11, String str) {
        if (j11 >= 0) {
            return j11;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 49);
        sb2.append(str);
        sb2.append(" cannot be negative but was: ");
        sb2.append(j11);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: d */
    public static void m41462d(int i11, String str) {
        if (i11 > 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 38);
        sb2.append(str);
        sb2.append(" must be positive but was: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* renamed from: e */
    public static void m41463e(boolean z11) {
        AbstractC11267o.m40621v(z11, "no calls to next() since the last call to remove()");
    }
}
