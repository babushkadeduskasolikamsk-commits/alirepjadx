package n50;

import com.google.gson.JsonIOException;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* renamed from: n50.a */
/* loaded from: classes.dex */
public abstract class AbstractC19390a {

    /* renamed from: a */
    public static final b f56886a;

    /* renamed from: n50.a$b */
    public static abstract class b {
        public b() {
        }

        /* renamed from: a */
        public abstract Method mo62142a(Class cls, Field field);

        /* renamed from: b */
        public abstract Constructor mo62143b(Class cls);

        /* renamed from: c */
        public abstract String[] mo62144c(Class cls);

        /* renamed from: d */
        public abstract boolean mo62145d(Class cls);
    }

    /* renamed from: n50.a$c */
    /* loaded from: classes5.dex */
    public static class c extends b {
        public c() {
            super();
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: a */
        public Method mo62142a(Class cls, Field field) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: b */
        public Constructor mo62143b(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: c */
        public String[] mo62144c(Class cls) {
            throw new UnsupportedOperationException("Records are not supported on this JVM, this method should not be called");
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: d */
        public boolean mo62145d(Class cls) {
            return false;
        }
    }

    /* renamed from: n50.a$d */
    public static class d extends b {

        /* renamed from: a */
        public final Method f56887a;

        /* renamed from: b */
        public final Method f56888b;

        /* renamed from: c */
        public final Method f56889c;

        /* renamed from: d */
        public final Method f56890d;

        @Override // n50.AbstractC19390a.b
        /* renamed from: a */
        public Method mo62142a(Class cls, Field field) {
            try {
                return cls.getMethod(field.getName(), null);
            } catch (ReflectiveOperationException e11) {
                throw AbstractC19390a.m62132d(e11);
            }
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: b */
        public Constructor mo62143b(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f56888b.invoke(cls, null);
                Class<?>[] clsArr = new Class[objArr.length];
                for (int i11 = 0; i11 < objArr.length; i11++) {
                    clsArr[i11] = (Class) this.f56890d.invoke(objArr[i11], null);
                }
                return cls.getDeclaredConstructor(clsArr);
            } catch (ReflectiveOperationException e11) {
                throw AbstractC19390a.m62132d(e11);
            }
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: c */
        public String[] mo62144c(Class cls) {
            try {
                Object[] objArr = (Object[]) this.f56888b.invoke(cls, null);
                String[] strArr = new String[objArr.length];
                for (int i11 = 0; i11 < objArr.length; i11++) {
                    strArr[i11] = (String) this.f56889c.invoke(objArr[i11], null);
                }
                return strArr;
            } catch (ReflectiveOperationException e11) {
                throw AbstractC19390a.m62132d(e11);
            }
        }

        @Override // n50.AbstractC19390a.b
        /* renamed from: d */
        public boolean mo62145d(Class cls) {
            try {
                return ((Boolean) this.f56887a.invoke(cls, null)).booleanValue();
            } catch (ReflectiveOperationException e11) {
                throw AbstractC19390a.m62132d(e11);
            }
        }

        public d() throws NoSuchMethodException, SecurityException {
            super();
            this.f56887a = Class.class.getMethod("isRecord", null);
            Method method = Class.class.getMethod("getRecordComponents", null);
            this.f56888b = method;
            Class<?> componentType = method.getReturnType().getComponentType();
            this.f56889c = componentType.getMethod("getName", null);
            this.f56890d = componentType.getMethod("getType", null);
        }
    }

    static {
        b cVar;
        try {
            cVar = new d();
        } catch (NoSuchMethodException unused) {
            cVar = new c();
        }
        f56886a = cVar;
    }

    /* renamed from: b */
    public static void m62130b(AccessibleObject accessibleObject, StringBuilder sb2) {
        sb2.append('(');
        Class<?>[] parameterTypes = accessibleObject instanceof Method ? ((Method) accessibleObject).getParameterTypes() : ((Constructor) accessibleObject).getParameterTypes();
        for (int i11 = 0; i11 < parameterTypes.length; i11++) {
            if (i11 > 0) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
            sb2.append(parameterTypes[i11].getSimpleName());
        }
        sb2.append(')');
    }

    /* renamed from: c */
    public static String m62131c(Constructor constructor) {
        StringBuilder sb2 = new StringBuilder(constructor.getDeclaringClass().getName());
        m62130b(constructor, sb2);
        return sb2.toString();
    }

    /* renamed from: d */
    public static RuntimeException m62132d(ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException("Unexpected ReflectiveOperationException occurred (Gson 2.10.1). To support Java records, reflection is utilized to read out information about records. All these invocations happens after it is established that records exist in the JVM. This exception is unexpected behavior.", reflectiveOperationException);
    }

    /* renamed from: e */
    public static RuntimeException m62133e(IllegalAccessException illegalAccessException) {
        throw new RuntimeException("Unexpected IllegalAccessException occurred (Gson 2.10.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", illegalAccessException);
    }

    /* renamed from: f */
    public static String m62134f(Field field) {
        return field.getDeclaringClass().getName() + "#" + field.getName();
    }

    /* renamed from: g */
    public static String m62135g(AccessibleObject accessibleObject, boolean z11) {
        String str;
        if (accessibleObject instanceof Field) {
            str = "field '" + m62134f((Field) accessibleObject) + "'";
        } else if (accessibleObject instanceof Method) {
            Method method = (Method) accessibleObject;
            StringBuilder sb2 = new StringBuilder(method.getName());
            m62130b(method, sb2);
            str = "method '" + method.getDeclaringClass().getName() + "#" + sb2.toString() + "'";
        } else if (accessibleObject instanceof Constructor) {
            str = "constructor '" + m62131c((Constructor) accessibleObject) + "'";
        } else {
            str = "<unknown AccessibleObject> " + accessibleObject.toString();
        }
        if (!z11 || !Character.isLowerCase(str.charAt(0))) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    /* renamed from: h */
    public static Method m62136h(Class cls, Field field) {
        return f56886a.mo62142a(cls, field);
    }

    /* renamed from: i */
    public static Constructor m62137i(Class cls) {
        return f56886a.mo62143b(cls);
    }

    /* renamed from: j */
    public static String[] m62138j(Class cls) {
        return f56886a.mo62144c(cls);
    }

    /* renamed from: k */
    public static boolean m62139k(Class cls) {
        return f56886a.mo62145d(cls);
    }

    /* renamed from: l */
    public static void m62140l(AccessibleObject accessibleObject) throws SecurityException {
        try {
            accessibleObject.setAccessible(true);
        } catch (Exception e11) {
            throw new JsonIOException("Failed making " + m62135g(accessibleObject, false) + " accessible; either increase its visibility or write a custom TypeAdapter for its declaring type.", e11);
        }
    }

    /* renamed from: m */
    public static String m62141m(Constructor constructor) throws SecurityException {
        try {
            constructor.setAccessible(true);
            return null;
        } catch (Exception e11) {
            return "Failed making constructor '" + m62131c(constructor) + "' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + e11.getMessage();
        }
    }
}
