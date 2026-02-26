package androidx.view;

import androidx.view.Lifecycle;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.d */
/* loaded from: classes.dex */
public final class C2142d {

    /* renamed from: c */
    public static C2142d f7799c = new C2142d();

    /* renamed from: a */
    public final Map f7800a = new HashMap();

    /* renamed from: b */
    public final Map f7801b = new HashMap();

    /* renamed from: androidx.lifecycle.d$a */
    public static class a {

        /* renamed from: a */
        public final Map f7802a = new HashMap();

        /* renamed from: b */
        public final Map f7803b;

        public a(Map map) {
            this.f7803b = map;
            for (Map.Entry entry : map.entrySet()) {
                Lifecycle.Event event = (Lifecycle.Event) entry.getValue();
                List arrayList = (List) this.f7802a.get(event);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f7802a.put(event, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        /* renamed from: b */
        public static void m10329b(List list, InterfaceC2178v interfaceC2178v, Lifecycle.Event event, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).m10331a(interfaceC2178v, event, obj);
                }
            }
        }

        /* renamed from: a */
        public void m10330a(InterfaceC2178v interfaceC2178v, Lifecycle.Event event, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            m10329b((List) this.f7802a.get(event), interfaceC2178v, event, obj);
            m10329b((List) this.f7802a.get(Lifecycle.Event.ON_ANY), interfaceC2178v, event, obj);
        }
    }

    /* renamed from: androidx.lifecycle.d$b */
    public static final class b {

        /* renamed from: a */
        public final int f7804a;

        /* renamed from: b */
        public final Method f7805b;

        public b(int i11, Method method) throws SecurityException {
            this.f7804a = i11;
            this.f7805b = method;
            method.setAccessible(true);
        }

        /* renamed from: a */
        public void m10331a(InterfaceC2178v interfaceC2178v, Lifecycle.Event event, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                int i11 = this.f7804a;
                if (i11 == 0) {
                    this.f7805b.invoke(obj, null);
                } else if (i11 == 1) {
                    this.f7805b.invoke(obj, interfaceC2178v);
                } else {
                    if (i11 != 2) {
                        return;
                    }
                    this.f7805b.invoke(obj, interfaceC2178v, event);
                }
            } catch (IllegalAccessException e11) {
                throw new RuntimeException(e11);
            } catch (InvocationTargetException e12) {
                throw new RuntimeException("Failed to call observer method", e12.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f7804a == bVar.f7804a && this.f7805b.getName().equals(bVar.f7805b.getName());
        }

        public int hashCode() {
            return (this.f7804a * 31) + this.f7805b.getName().hashCode();
        }
    }

    /* renamed from: a */
    public final a m10324a(Class cls, Method[] methodArr) {
        int i11;
        a aVarM10326c;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarM10326c = m10326c(superclass)) != null) {
            map.putAll(aVarM10326c.f7803b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : m10326c(cls2).f7803b.entrySet()) {
                m10328e(map, (b) entry.getKey(), (Lifecycle.Event) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m10325b(cls);
        }
        boolean z11 = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i11 = 0;
                } else {
                    if (!InterfaceC2178v.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i11 = 1;
                }
                Lifecycle.Event eventValue = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (!Lifecycle.Event.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (eventValue != Lifecycle.Event.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i11 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m10328e(map, new b(i11, method), eventValue, cls);
                z11 = true;
            }
        }
        a aVar = new a(map);
        this.f7800a.put(cls, aVar);
        this.f7801b.put(cls, Boolean.valueOf(z11));
        return aVar;
    }

    /* renamed from: b */
    public final Method[] m10325b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e11) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e11);
        }
    }

    /* renamed from: c */
    public a m10326c(Class cls) {
        a aVar = (a) this.f7800a.get(cls);
        return aVar != null ? aVar : m10324a(cls, null);
    }

    /* renamed from: d */
    public boolean m10327d(Class cls) {
        Boolean bool = (Boolean) this.f7801b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM10325b = m10325b(cls);
        for (Method method : methodArrM10325b) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                m10324a(cls, methodArrM10325b);
                return true;
            }
        }
        this.f7801b.put(cls, Boolean.FALSE);
        return false;
    }

    /* renamed from: e */
    public final void m10328e(Map map, b bVar, Lifecycle.Event event, Class cls) {
        Lifecycle.Event event2 = (Lifecycle.Event) map.get(bVar);
        if (event2 == null || event == event2) {
            if (event2 == null) {
                map.put(bVar, event);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f7805b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + event2 + ", new value " + event);
    }
}
