package androidx.core.view;

import android.view.ViewGroup;

/* renamed from: androidx.core.view.i */
/* loaded from: classes3.dex */
public abstract class AbstractC1682i {

    /* renamed from: androidx.core.view.i$a */
    public static class a {
        /* renamed from: a */
        public static int m7616a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return marginLayoutParams.getMarginEnd();
        }

        /* renamed from: b */
        public static int m7617b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            return marginLayoutParams.getMarginStart();
        }

        /* renamed from: c */
        public static void m7618c(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
            marginLayoutParams.resolveLayoutDirection(i11);
        }

        /* renamed from: d */
        public static void m7619d(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
            marginLayoutParams.setMarginEnd(i11);
        }

        /* renamed from: e */
        public static void m7620e(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
            marginLayoutParams.setMarginStart(i11);
        }
    }

    /* renamed from: a */
    public static int m7611a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return a.m7616a(marginLayoutParams);
    }

    /* renamed from: b */
    public static int m7612b(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return a.m7617b(marginLayoutParams);
    }

    /* renamed from: c */
    public static void m7613c(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
        a.m7618c(marginLayoutParams, i11);
    }

    /* renamed from: d */
    public static void m7614d(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
        a.m7619d(marginLayoutParams, i11);
    }

    /* renamed from: e */
    public static void m7615e(ViewGroup.MarginLayoutParams marginLayoutParams, int i11) {
        a.m7620e(marginLayoutParams, i11);
    }
}
