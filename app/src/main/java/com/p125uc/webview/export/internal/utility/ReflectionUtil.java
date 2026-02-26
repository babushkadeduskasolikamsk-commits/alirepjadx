package com.p125uc.webview.export.internal.utility;

import com.p125uc.webview.export.annotations.Interface;
import com.p125uc.webview.export.internal.SDKFactory;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@Interface
/* loaded from: classes5.dex */
public class ReflectionUtil {

    @Interface
    public static final class BindingMethod<T> {

        /* renamed from: a */
        private Class<?> f39453a;

        /* renamed from: b */
        private Method f39454b;

        /* renamed from: c */
        private T f39455c;

        public BindingMethod(Class<?> cls, String str) {
            this(cls, str, null);
        }

        /* renamed from: a */
        private synchronized T m47249a() {
            try {
                if (this.f39455c == null) {
                    this.f39455c = invoke();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this.f39455c;
        }

        public final T getInstance() {
            if (this.f39455c == null) {
                this.f39455c = m47249a();
            }
            return this.f39455c;
        }

        public final T invoke() {
            return invoke(null, null);
        }

        public BindingMethod(Class<?> cls, String str, Class<?>[] clsArr) {
            this.f39454b = null;
            this.f39455c = null;
            this.f39453a = cls;
            try {
                try {
                    this.f39454b = cls.getDeclaredMethod(str, clsArr);
                } catch (NoSuchMethodException e11) {
                    throw new NoSuchMethodError(e11.getMessage());
                }
            } catch (Throwable unused) {
                this.f39454b = this.f39453a.getMethod(str, clsArr);
            }
        }

        public final T invoke(Object[] objArr) {
            return invoke(null, objArr);
        }

        public final T invoke(Object obj) {
            return invoke(obj, null);
        }

        public final T invoke(Object obj, Object[] objArr) {
            try {
                return (T) this.f39454b.invoke(obj, objArr);
            } catch (RuntimeException e11) {
                throw e11;
            } catch (InvocationTargetException e12) {
                Throwable targetException = e12.getTargetException();
                if (!(targetException instanceof RuntimeException)) {
                    if (targetException instanceof Error) {
                        throw ((Error) targetException);
                    }
                    throw new RuntimeException(targetException);
                }
                throw ((RuntimeException) targetException);
            } catch (Exception e13) {
                throw new RuntimeException(e13);
            }
        }
    }

    public static ClassLoader getCoreClassLoader() {
        return SDKFactory.f38979c;
    }

    public static Method getMethod(Class<?> cls, String str) {
        return getMethod(cls, str, null);
    }

    public static Object getStaticField(String str, String str2) throws Exception {
        try {
            return Class.forName(str, true, SDKFactory.f38979c).getField(str2).get(null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Object invoke(String str, String str2) throws Exception {
        return invoke(str, str2, (Class[]) null, (Object[]) null);
    }

    public static Object invokeNoThrow(String str, String str2) {
        try {
            return invoke(str, str2);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Object newInstance(String str) throws Exception {
        return newInstance(str, null, null);
    }

    public static Object newInstanceNoThrow(String str) {
        try {
            return newInstance(str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>... clsArr) throws SecurityException {
        Method declaredMethod = null;
        if (cls == null) {
            return null;
        }
        if (clsArr != null) {
            try {
                try {
                    declaredMethod = cls.getMethod(str, clsArr);
                } catch (Throwable unused) {
                    declaredMethod = cls.getDeclaredMethod(str, clsArr);
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        } else {
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                Method method = methods[i12];
                if (method.getName().equals(str)) {
                    declaredMethod = method;
                    break;
                }
                i12++;
            }
            if (declaredMethod == null) {
                Method[] declaredMethods = cls.getDeclaredMethods();
                int length2 = declaredMethods.length;
                while (true) {
                    if (i11 >= length2) {
                        break;
                    }
                    Method method2 = declaredMethods[i11];
                    if (method2.getName().equals(str)) {
                        declaredMethod = method2;
                        break;
                    }
                    i11++;
                }
            }
        }
        if (declaredMethod != null) {
            declaredMethod.setAccessible(true);
        }
        return declaredMethod;
    }

    public static Object invoke(String str, String str2, Class[] clsArr) throws Exception {
        return invoke(str, str2, clsArr, (Object[]) null);
    }

    public static Object newInstance(String str, Class[] clsArr, Object[] objArr) throws Exception {
        try {
            Constructor<?> constructor = Class.forName(str, true, SDKFactory.f38979c).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (InvocationTargetException e11) {
            Throwable targetException = e11.getTargetException();
            if (targetException instanceof Exception) {
                throw ((Exception) targetException);
            }
            if (targetException instanceof Error) {
                throw ((Error) targetException);
            }
            throw new RuntimeException(targetException);
        }
    }

    public static Object invoke(String str, String str2, Object[] objArr) throws Exception {
        Class[] clsArr;
        if (objArr != null) {
            clsArr = new Class[objArr.length];
            int length = objArr.length;
            for (int i11 = 0; i11 < length; i11++) {
                clsArr[i11] = objArr[i11].getClass();
            }
        } else {
            clsArr = null;
        }
        return invoke(str, str2, clsArr, objArr);
    }

    public static Object invokeNoThrow(Class<?> cls, String str) {
        try {
            return invoke(cls, str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Object invokeNoThrow(Object obj, String str) {
        try {
            return invoke(obj, str);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Object invoke(String str, String str2, Class[] clsArr, Object[] objArr) throws Exception {
        return invoke(Class.forName(str, true, SDKFactory.f38979c), str2, clsArr, objArr);
    }

    public static Object invokeNoThrow(Object obj, String str, Class[] clsArr, Object[] objArr) {
        try {
            return invoke(obj, str, clsArr, objArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Object invoke(Object obj, String str) throws Exception {
        return invoke(obj, str, (Class[]) null, new Object[0]);
    }

    public static Object invokeNoThrow(String str, String str2, Class[] clsArr, Object[] objArr) {
        try {
            return invoke(Class.forName(str, true, SDKFactory.f38979c), str2, clsArr, objArr);
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public static Object invoke(Object obj, String str, Class[] clsArr, Object[] objArr) throws Exception {
        if (obj == null) {
            return null;
        }
        return invoke(obj, obj.getClass(), str, clsArr, objArr);
    }

    public static Object invoke(Class<?> cls, String str, Class[] clsArr, Object[] objArr) throws Exception {
        return invoke(null, cls, str, clsArr, objArr);
    }

    public static Object invoke(Object obj, Class<?> cls, String str, Class[] clsArr, Object[] objArr) throws Exception {
        Method method;
        try {
            method = cls.getDeclaredMethod(str, clsArr);
        } catch (Throwable unused) {
            method = cls.getMethod(str, clsArr);
        }
        return invoke(obj, cls, method, objArr);
    }

    public static Object invoke(Object obj, Class<?> cls, Method method, Object[] objArr) throws Exception {
        method.setAccessible(true);
        try {
            return method.invoke(obj, objArr);
        } catch (InvocationTargetException e11) {
            Throwable targetException = e11.getTargetException();
            if (!(targetException instanceof Exception)) {
                if (targetException instanceof Error) {
                    throw ((Error) targetException);
                }
                throw new RuntimeException(targetException);
            }
            throw ((Exception) targetException);
        }
    }
}
