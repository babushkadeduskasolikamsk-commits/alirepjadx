package com.google.gson.internal;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: com.google.gson.internal.j */
/* loaded from: classes.dex */
public abstract class AbstractC12439j {

    /* renamed from: a */
    public static final AbstractC12439j f37391a = m44836c();

    /* renamed from: com.google.gson.internal.j$a */
    public class a extends AbstractC12439j {

        /* renamed from: b */
        public final /* synthetic */ Method f37392b;

        /* renamed from: c */
        public final /* synthetic */ Object f37393c;

        public a(Method method, Object obj) {
            this.f37392b = method;
            this.f37393c = obj;
        }

        @Override // com.google.gson.internal.AbstractC12439j
        /* renamed from: d */
        public Object mo44837d(Class cls) {
            AbstractC12439j.m44835b(cls);
            return this.f37392b.invoke(this.f37393c, cls);
        }
    }

    /* renamed from: com.google.gson.internal.j$b */
    /* loaded from: classes5.dex */
    public class b extends AbstractC12439j {

        /* renamed from: b */
        public final /* synthetic */ Method f37394b;

        /* renamed from: c */
        public final /* synthetic */ int f37395c;

        public b(Method method, int i11) {
            this.f37394b = method;
            this.f37395c = i11;
        }

        @Override // com.google.gson.internal.AbstractC12439j
        /* renamed from: d */
        public Object mo44837d(Class cls) {
            AbstractC12439j.m44835b(cls);
            return this.f37394b.invoke(null, cls, Integer.valueOf(this.f37395c));
        }
    }

    /* renamed from: com.google.gson.internal.j$c */
    /* loaded from: classes5.dex */
    public class c extends AbstractC12439j {

        /* renamed from: b */
        public final /* synthetic */ Method f37396b;

        public c(Method method) {
            this.f37396b = method;
        }

        @Override // com.google.gson.internal.AbstractC12439j
        /* renamed from: d */
        public Object mo44837d(Class cls) {
            AbstractC12439j.m44835b(cls);
            return this.f37396b.invoke(null, cls, Object.class);
        }
    }

    /* renamed from: com.google.gson.internal.j$d */
    /* loaded from: classes5.dex */
    public class d extends AbstractC12439j {
        @Override // com.google.gson.internal.AbstractC12439j
        /* renamed from: d */
        public Object mo44837d(Class cls) {
            throw new UnsupportedOperationException("Cannot allocate " + cls + ". Usage of JDK sun.misc.Unsafe is enabled, but it could not be used. Make sure your runtime is configured correctly.");
        }
    }

    /* renamed from: b */
    public static void m44835b(Class cls) {
        String strM44689a = C12381b.m44689a(cls);
        if (strM44689a == null) {
            return;
        }
        throw new AssertionError("UnsafeAllocator is used for non-instantiable type: " + strM44689a);
    }

    /* renamed from: c */
    public static AbstractC12439j m44836c() throws NoSuchFieldException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return new a(cls.getMethod("allocateInstance", Class.class), declaredField.get(null));
        } catch (Exception unused) {
            try {
                try {
                    Method declaredMethod = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
                    declaredMethod.setAccessible(true);
                    int iIntValue = ((Integer) declaredMethod.invoke(null, Object.class)).intValue();
                    Method declaredMethod2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
                    declaredMethod2.setAccessible(true);
                    return new b(declaredMethod2, iIntValue);
                } catch (Exception unused2) {
                    return new d();
                }
            } catch (Exception unused3) {
                Method declaredMethod3 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                declaredMethod3.setAccessible(true);
                return new c(declaredMethod3);
            }
        }
    }

    /* renamed from: d */
    public abstract Object mo44837d(Class cls);
}
