package com.taobao.process.interaction.common;

import com.taobao.process.interaction.annotation.AutoGenerate;
import com.taobao.process.interaction.annotation.DefaultImpl;
import com.taobao.process.interaction.extension.Extension;
import com.taobao.process.interaction.extension.ExtensionPoint;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;
import p315j$.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public class PRProxy {
    private static volatile Printer sPrinter;
    private static final Map<Class, Object> sProxyMap = new ConcurrentHashMap();

    public static class EmptyPrinter implements Printer {
        @Override // com.taobao.process.interaction.common.PRProxy.Printer
        public void print(String str) {
        }
    }

    public interface LazyGetter<T> {
        T get();
    }

    public interface Printer {
        void print(String str);
    }

    public static <T> T get(final Class<T> cls) {
        if (!cls.isInterface()) {
            getPrinter().print("got proxy clazz must a Interface:" + cls.getSimpleName());
        }
        Map<Class, Object> map = sProxyMap;
        synchronized (map) {
            try {
                LazyGetter lazyGetter = (T) map.get(cls);
                if (lazyGetter != null) {
                    if (lazyGetter instanceof LazyGetter) {
                        lazyGetter = (T) lazyGetter.get();
                        getPrinter().print("Lazy initialize of " + cls + " to " + lazyGetter);
                    }
                    if (lazyGetter != null) {
                        map.put(cls, lazyGetter);
                        return (T) lazyGetter;
                    }
                }
                DefaultImpl defaultImpl = (DefaultImpl) cls.getAnnotation(DefaultImpl.class);
                if (defaultImpl != null) {
                    try {
                        Class<?> cls2 = Class.forName(defaultImpl.value());
                        if (cls.isAssignableFrom(cls2)) {
                            T t11 = (T) cls2.newInstance();
                            getPrinter().print("Default initialize of " + cls + " to " + t11);
                            set(cls, t11);
                            return t11;
                        }
                        getPrinter().print("Default impl " + defaultImpl.value() + " is not instance of " + cls);
                    } catch (Throwable th2) {
                        getPrinter().print("DefaultImpl instantiate exception!" + th2.getMessage());
                    }
                }
                if (!Extension.class.isAssignableFrom(cls) || cls.getAnnotation(AutoGenerate.class) == null) {
                    T t12 = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.taobao.process.interaction.common.PRProxy.2
                        @Override // java.lang.reflect.InvocationHandler
                        public Object invoke(Object obj, Method method, Object[] objArr) {
                            Class<?> returnType = method.getReturnType();
                            PRProxy.getPrinter().print("unimplemented proxy:" + cls.getSimpleName() + "." + method.getName());
                            if (!returnType.isPrimitive()) {
                                return null;
                            }
                            Class<?> cls3 = Boolean.TYPE;
                            if (returnType == cls3 || returnType == cls3) {
                                return Boolean.FALSE;
                            }
                            return 0;
                        }
                    });
                    set(cls, t12);
                    return t12;
                }
                T t13 = (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.taobao.process.interaction.common.PRProxy.1
                    @Override // java.lang.reflect.InvocationHandler
                    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                        Extension extensionCreate = ExtensionPoint.m46641as(cls).create();
                        if (extensionCreate != null) {
                            return method.invoke(extensionCreate, objArr);
                        }
                        return null;
                    }
                });
                set(cls, t13);
                return t13;
            } finally {
            }
        }
    }

    public static synchronized Printer getPrinter() {
        try {
            if (sPrinter == null) {
                sPrinter = new EmptyPrinter();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sPrinter;
    }

    public static <T> void set(Class<? super T> cls, T t11) {
        setInternal(cls, t11, true);
    }

    private static <T> void setInternal(Class cls, Object obj, boolean z11) {
        if (cls == null) {
            return;
        }
        if (obj == null) {
            sProxyMap.remove(cls);
            return;
        }
        if (!cls.isInterface()) {
            throw new IllegalArgumentException("set proxy class must a Interface: " + cls);
        }
        if (!Proxiable.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("set proxy class must a Proxiable: " + cls);
        }
        if (!cls.isInstance(obj) && !(obj instanceof LazyGetter)) {
            throw new IllegalArgumentException(obj.getClass().getSimpleName() + " is not instance of " + cls.getSimpleName() + " and not instance of LazyGetter");
        }
        getPrinter().print(cls.getSimpleName() + " >>> " + obj.getClass());
        Map<Class, Object> map = sProxyMap;
        synchronized (map) {
            try {
                if (z11 || map.get(cls) == null) {
                    map.put(cls, obj);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static <T> void setLazy(Class<T> cls, LazyGetter<T> lazyGetter) {
        setInternal(cls, lazyGetter, true);
    }

    public static void setPrinter(Printer printer) {
        sPrinter = printer;
    }

    public static <T> void set(Class<? super T> cls, T t11, boolean z11) {
        setInternal(cls, t11, z11);
    }
}
