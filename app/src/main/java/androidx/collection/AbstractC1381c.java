package androidx.collection;

import java.lang.reflect.Array;

/* renamed from: androidx.collection.c */
/* loaded from: classes3.dex */
public abstract class AbstractC1381c {
    /* renamed from: a */
    public static Object[] m5490a(Object[] objArr, int i11) {
        if (objArr.length < i11) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i11);
        }
        if (objArr.length > i11) {
            objArr[i11] = null;
        }
        return objArr;
    }
}
