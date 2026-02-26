package com.alibaba.wireless.security.framework.utils;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/* renamed from: com.alibaba.wireless.security.framework.utils.c */
/* loaded from: classes4.dex */
public class C4550c {

    /* renamed from: a */
    private final Object f16496a;

    /* renamed from: b */
    private final boolean f16497b = false;

    /* renamed from: com.alibaba.wireless.security.framework.utils.c$a */
    public static class a {
        private a() {
        }
    }

    private C4550c(Object obj) {
        this.f16496a = obj;
    }

    /* renamed from: a */
    public static C4550c m19093a(Object obj) {
        return new C4550c(obj);
    }

    /* renamed from: b */
    public Class<?> m19104b() {
        return this.f16497b ? (Class) this.f16496a : this.f16496a.getClass();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C4550c) {
            return this.f16496a.equals(((C4550c) obj).m19103a());
        }
        return false;
    }

    public int hashCode() {
        return this.f16496a.hashCode();
    }

    public String toString() {
        return this.f16496a.toString();
    }

    /* renamed from: b */
    private Method m19101b(String str, Class<?>[] clsArr) throws NoSuchMethodException, SecurityException {
        Class<?> clsM19104b = m19104b();
        for (Method method : clsM19104b.getMethods()) {
            if (m19098a(method, str, clsArr)) {
                return method;
            }
        }
        do {
            for (Method method2 : clsM19104b.getDeclaredMethods()) {
                if (m19098a(method2, str, clsArr)) {
                    return method2;
                }
            }
            clsM19104b = clsM19104b.getSuperclass();
        } while (clsM19104b != null);
        throw new NoSuchMethodException("No similar method " + str + " with params " + Arrays.toString(clsArr) + " could be found on type " + m19104b() + ".");
    }

    /* renamed from: a */
    public C4550c m19102a(String str, Object... objArr) throws C4551d {
        Class<?>[] clsArrM19100a = m19100a(objArr);
        try {
            try {
                return m19094a(m19097a(str, clsArrM19100a), this.f16496a, objArr);
            } catch (NoSuchMethodException unused) {
                return m19094a(m19101b(str, clsArrM19100a), this.f16496a, objArr);
            }
        } catch (NoSuchMethodException e11) {
            throw new C4551d(e11);
        }
    }

    /* renamed from: a */
    private static C4550c m19094a(Method method, Object obj, Object... objArr) throws C4551d, IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            m19096a(method);
            if (method.getReturnType() != Void.TYPE) {
                return m19093a(method.invoke(obj, objArr));
            }
            method.invoke(obj, objArr);
            return m19093a(obj);
        } catch (Exception e11) {
            throw new C4551d(e11);
        }
    }

    /* renamed from: a */
    public static Class<?> m19095a(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return cls.isPrimitive() ? Boolean.TYPE == cls ? Boolean.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : Byte.TYPE == cls ? Byte.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Character.TYPE == cls ? Character.class : Void.TYPE == cls ? Void.class : cls : cls;
    }

    /* renamed from: a */
    public <T> T m19103a() {
        return (T) this.f16496a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static <T extends java.lang.reflect.AccessibleObject> T m19096a(T r2) throws java.lang.SecurityException {
        /*
            if (r2 != 0) goto L4
            r2 = 0
            return r2
        L4:
            boolean r0 = r2 instanceof java.lang.reflect.Member
            if (r0 == 0) goto L24
            r0 = r2
            java.lang.reflect.Member r0 = (java.lang.reflect.Member) r0
            int r1 = r0.getModifiers()
            boolean r1 = java.lang.reflect.Modifier.isPublic(r1)
            if (r1 == 0) goto L24
            java.lang.Class r0 = r0.getDeclaringClass()
            int r0 = r0.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isPublic(r0)
            if (r0 == 0) goto L24
            goto L2e
        L24:
            boolean r0 = r2.isAccessible()
            if (r0 != 0) goto L2e
            r0 = 1
            r2.setAccessible(r0)
        L2e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.wireless.security.framework.utils.C4550c.m19096a(java.lang.reflect.AccessibleObject):java.lang.reflect.AccessibleObject");
    }

    /* renamed from: a */
    private Method m19097a(String str, Class<?>[] clsArr) throws NoSuchMethodException {
        Class<?> clsM19104b = m19104b();
        try {
            return clsM19104b.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            do {
                try {
                    return clsM19104b.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException unused2) {
                    clsM19104b = clsM19104b.getSuperclass();
                }
            } while (clsM19104b != null);
            throw new NoSuchMethodException();
        }
    }

    /* renamed from: a */
    private boolean m19098a(Method method, String str, Class<?>[] clsArr) {
        return method.getName().equals(str) && m19099a(method.getParameterTypes(), clsArr);
    }

    /* renamed from: a */
    private boolean m19099a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        for (int i11 = 0; i11 < clsArr2.length; i11++) {
            if (clsArr2[i11] != a.class && !m19095a(clsArr[i11]).isAssignableFrom(m19095a(clsArr2[i11]))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    private static Class<?>[] m19100a(Object... objArr) {
        if (objArr == null) {
            return new Class[0];
        }
        Class<?>[] clsArr = new Class[objArr.length];
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            clsArr[i11] = obj == null ? a.class : obj.getClass();
        }
        return clsArr;
    }
}
