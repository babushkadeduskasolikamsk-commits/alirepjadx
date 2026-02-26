package com.google.firebase.components;

/* renamed from: com.google.firebase.components.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC11929a0 {
    /* renamed from: a */
    public static void m42955a(boolean z11, String str) {
        if (!z11) {
            throw new IllegalArgumentException(str);
        }
    }

    /* renamed from: b */
    public static Object m42956b(Object obj) {
        obj.getClass();
        return obj;
    }

    /* renamed from: c */
    public static Object m42957c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: d */
    public static void m42958d(boolean z11, String str) {
        if (!z11) {
            throw new IllegalStateException(str);
        }
    }
}
