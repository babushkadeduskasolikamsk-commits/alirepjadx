package com.google.common.collect;

import com.google.common.base.AbstractC11267o;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.common.collect.l0 */
/* loaded from: classes5.dex */
public abstract class AbstractC11608l0 {
    /* renamed from: a */
    public static Object m41451a(Object obj, int i11) {
        if (obj != null) {
            return obj;
        }
        StringBuilder sb2 = new StringBuilder(20);
        sb2.append("at index ");
        sb2.append(i11);
        throw new NullPointerException(sb2.toString());
    }

    /* renamed from: b */
    public static Object[] m41452b(Object... objArr) {
        m41453c(objArr, objArr.length);
        return objArr;
    }

    /* renamed from: c */
    public static Object[] m41453c(Object[] objArr, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            m41451a(objArr[i12], i12);
        }
        return objArr;
    }

    /* renamed from: d */
    public static Object[] m41454d(Iterable iterable, Object[] objArr) {
        Iterator it = iterable.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            objArr[i11] = it.next();
            i11++;
        }
        return objArr;
    }

    /* renamed from: e */
    public static Object[] m41455e(Object[] objArr, int i11) {
        return AbstractC11616p0.m41523b(objArr, i11);
    }

    /* renamed from: f */
    public static Object[] m41456f(Collection collection) {
        return m41454d(collection, new Object[collection.size()]);
    }

    /* renamed from: g */
    public static Object[] m41457g(Collection collection, Object[] objArr) {
        int size = collection.size();
        if (objArr.length < size) {
            objArr = m41455e(objArr, size);
        }
        m41454d(collection, objArr);
        if (objArr.length > size) {
            objArr[size] = null;
        }
        return objArr;
    }

    /* renamed from: h */
    public static Object[] m41458h(Object[] objArr, int i11, int i12, Object[] objArr2) {
        AbstractC11267o.m40619t(i11, i11 + i12, objArr.length);
        if (objArr2.length < i12) {
            objArr2 = m41455e(objArr2, i12);
        } else if (objArr2.length > i12) {
            objArr2[i12] = null;
        }
        System.arraycopy(objArr, i11, objArr2, 0, i12);
        return objArr2;
    }
}
