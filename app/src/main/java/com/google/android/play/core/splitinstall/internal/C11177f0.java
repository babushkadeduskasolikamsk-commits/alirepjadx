package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.google.android.play.core.splitinstall.internal.f0 */
/* loaded from: classes5.dex */
public final class C11177f0 extends C11179g0 {
    public C11177f0(Object obj, Field field, Class cls) {
        super(obj, field, Array.newInstance((Class<?>) cls, 0).getClass());
    }

    /* renamed from: d */
    public final void m40457d(Collection collection) throws IllegalAccessException, IllegalArgumentException {
        Object[] objArr = (Object[]) m40465a();
        int length = objArr == null ? 0 : objArr.length;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) m40459f(), collection.size() + length);
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[length] = it.next();
            length++;
        }
        m40467c(objArr2);
    }

    /* renamed from: e */
    public final void m40458e(Collection collection) throws IllegalAccessException, IllegalArgumentException {
        Object[] objArr = (Object[]) m40465a();
        int i11 = 0;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) m40459f(), (objArr == null ? 0 : objArr.length) + collection.size());
        if (objArr != null) {
            System.arraycopy(objArr, 0, objArr2, collection.size(), objArr.length);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArr2[i11] = it.next();
            i11++;
        }
        m40467c(objArr2);
    }

    /* renamed from: f */
    public final Class m40459f() {
        return m40466b().getType().getComponentType();
    }
}
