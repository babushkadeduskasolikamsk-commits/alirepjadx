package com.google.android.gms.internal.auth;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.auth.d3 */
/* loaded from: classes5.dex */
public abstract class AbstractC8995d3 {

    /* renamed from: a */
    public static final Class f28623a;

    /* renamed from: b */
    public static final AbstractC9007f3 f28624b;

    /* renamed from: c */
    public static final AbstractC9007f3 f28625c;

    /* renamed from: d */
    public static final AbstractC9007f3 f28626d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f28623a = cls;
        f28624b = m34411j(false);
        f28625c = m34411j(true);
        f28626d = new C9025i3();
    }

    /* renamed from: a */
    public static AbstractC9007f3 m34402a() {
        return f28624b;
    }

    /* renamed from: b */
    public static AbstractC9007f3 m34403b() {
        return f28625c;
    }

    /* renamed from: c */
    public static AbstractC9007f3 m34404c() {
        return f28626d;
    }

    /* renamed from: d */
    public static Object m34405d(int i11, List list, InterfaceC9091v1 interfaceC9091v1, Object obj, AbstractC9007f3 abstractC9007f3) {
        if (interfaceC9091v1 == null) {
            return obj;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!interfaceC9091v1.zza()) {
                    obj = m34406e(i11, iIntValue, obj, abstractC9007f3);
                    it.remove();
                }
            }
            return obj;
        }
        int size = list.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            Integer num = (Integer) list.get(i13);
            int iIntValue2 = num.intValue();
            if (interfaceC9091v1.zza()) {
                if (i13 != i12) {
                    list.set(i12, num);
                }
                i12++;
            } else {
                obj = m34406e(i11, iIntValue2, obj, abstractC9007f3);
            }
        }
        if (i12 == size) {
            return obj;
        }
        list.subList(i12, size).clear();
        return obj;
    }

    /* renamed from: e */
    public static Object m34406e(int i11, int i12, Object obj, AbstractC9007f3 abstractC9007f3) {
        if (obj == null) {
            obj = abstractC9007f3.mo34417c();
        }
        abstractC9007f3.mo34418d(obj, i11, i12);
        return obj;
    }

    /* renamed from: f */
    public static void m34407f(AbstractC9007f3 abstractC9007f3, Object obj, Object obj2) {
        abstractC9007f3.mo34420f(obj, abstractC9007f3.mo34416b(abstractC9007f3.mo34415a(obj), abstractC9007f3.mo34415a(obj2)));
    }

    /* renamed from: g */
    public static void m34408g(Class cls) {
        Class cls2;
        if (!AbstractC9086u1.class.isAssignableFrom(cls) && (cls2 = f28623a) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    /* renamed from: h */
    public static boolean m34409h(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    /* renamed from: i */
    public static void m34410i(C9036k2 c9036k2, Object obj, Object obj2, long j11) {
        AbstractC9068q3.m34509p(obj, j11, C9036k2.m34439a(AbstractC9068q3.m34499f(obj, j11), AbstractC9068q3.m34499f(obj2, j11)));
    }

    /* renamed from: j */
    public static AbstractC9007f3 m34411j(boolean z11) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (AbstractC9007f3) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z11));
        } catch (Throwable unused2) {
            return null;
        }
    }
}
