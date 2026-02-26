package com.google.android.gms.internal.common;

/* renamed from: com.google.android.gms.internal.common.g */
/* loaded from: classes5.dex */
public abstract class AbstractC9120g {
    /* renamed from: a */
    public static Object[] m34624a(Object[] objArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (objArr[i12] == null) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 9);
                sb2.append("at index ");
                sb2.append(i12);
                throw new NullPointerException(sb2.toString());
            }
        }
        return objArr;
    }
}
