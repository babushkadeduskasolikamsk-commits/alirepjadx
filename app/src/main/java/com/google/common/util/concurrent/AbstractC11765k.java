package com.google.common.util.concurrent;

import com.google.common.base.AbstractC11267o;
import com.google.common.base.InterfaceC11259g;
import com.google.common.collect.Ordering;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.common.util.concurrent.k */
/* loaded from: classes5.dex */
public abstract class AbstractC11765k {

    /* renamed from: a */
    public static final Ordering f35753a = Ordering.natural().onResultOf(new a()).reverse();

    /* renamed from: com.google.common.util.concurrent.k$a */
    public class a implements InterfaceC11259g {
        @Override // com.google.common.base.InterfaceC11259g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean apply(Constructor constructor) {
            return Boolean.valueOf(Arrays.asList(constructor.getParameterTypes()).contains(String.class));
        }
    }

    /* renamed from: a */
    public static void m41917a(Class cls) {
        AbstractC11267o.m40610k(m41919c(cls), "Futures.getChecked exception type (%s) must not be a RuntimeException", cls);
        AbstractC11267o.m40610k(m41918b(cls), "Futures.getChecked exception type (%s) must be an accessible class with an accessible constructor whose parameters (if any) must be of type String and/or Throwable", cls);
    }

    /* renamed from: b */
    public static boolean m41918b(Class cls) {
        try {
            m41921e(cls, new Exception());
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static boolean m41919c(Class cls) {
        return !RuntimeException.class.isAssignableFrom(cls);
    }

    /* renamed from: d */
    public static Object m41920d(Constructor constructor, Throwable th2) {
        Class<?>[] parameterTypes = constructor.getParameterTypes();
        Object[] objArr = new Object[parameterTypes.length];
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            Class<?> cls = parameterTypes[i11];
            if (cls.equals(String.class)) {
                objArr[i11] = th2.toString();
            } else {
                if (!cls.equals(Throwable.class)) {
                    return null;
                }
                objArr[i11] = th2;
            }
        }
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static Exception m41921e(Class cls, Throwable th2) {
        Iterator it = m41922f(Arrays.asList(cls.getConstructors())).iterator();
        while (it.hasNext()) {
            Exception exc = (Exception) m41920d((Constructor) it.next(), th2);
            if (exc != null) {
                if (exc.getCause() == null) {
                    exc.initCause(th2);
                }
                return exc;
            }
        }
        String strValueOf = String.valueOf(cls);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 82);
        sb2.append("No appropriate constructor for exception of type ");
        sb2.append(strValueOf);
        sb2.append(" in response to chained exception");
        throw new IllegalArgumentException(sb2.toString(), th2);
    }

    /* renamed from: f */
    public static List m41922f(List list) {
        return f35753a.sortedCopy(list);
    }
}
