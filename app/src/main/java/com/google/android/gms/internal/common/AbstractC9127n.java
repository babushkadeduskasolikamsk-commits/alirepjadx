package com.google.android.gms.internal.common;

/* renamed from: com.google.android.gms.internal.common.n */
/* loaded from: classes5.dex */
public abstract class AbstractC9127n {
    /* renamed from: a */
    public static Object m34631a(Class cls, String str, AbstractC9126m... abstractC9126mArr) {
        return m34632b(cls, "isIsolated", null, false, abstractC9126mArr);
    }

    /* renamed from: b */
    public static Object m34632b(Class cls, String str, Object obj, boolean z11, AbstractC9126m... abstractC9126mArr) {
        int length = abstractC9126mArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (abstractC9126mArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        AbstractC9126m abstractC9126m = abstractC9126mArr[0];
        obj2.getClass();
        throw null;
    }
}
