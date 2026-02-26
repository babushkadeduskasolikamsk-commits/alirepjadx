package com.google.common.base;

import java.util.Arrays;

/* renamed from: com.google.common.base.l */
/* loaded from: classes5.dex */
public abstract class AbstractC11264l extends AbstractC11258f {
    /* renamed from: a */
    public static boolean m40589a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: b */
    public static int m40590b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
