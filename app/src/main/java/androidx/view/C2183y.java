package androidx.view;

import android.support.v4.media.AbstractC0272a;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: androidx.lifecycle.y */
/* loaded from: classes.dex */
public final class C2183y {

    /* renamed from: a */
    public static final C2183y f7888a = new C2183y();

    /* renamed from: b */
    public static final Map f7889b = new HashMap();

    /* renamed from: c */
    public static final Map f7890c = new HashMap();

    /* renamed from: c */
    public static final String m10442c(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return StringsKt.replace$default(className, ".", "_", false, 4, (Object) null) + "_LifecycleAdapter";
    }

    /* renamed from: f */
    public static final InterfaceC2172s m10443f(Object object) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(object, "object");
        boolean z11 = object instanceof InterfaceC2172s;
        boolean z12 = object instanceof InterfaceC2152i;
        if (z11 && z12) {
            return new DefaultLifecycleObserverAdapter((InterfaceC2152i) object, (InterfaceC2172s) object);
        }
        if (z12) {
            return new DefaultLifecycleObserverAdapter((InterfaceC2152i) object, null);
        }
        if (z11) {
            return (InterfaceC2172s) object;
        }
        Class<?> cls = object.getClass();
        C2183y c2183y = f7888a;
        if (c2183y.m10446d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(object);
        }
        Object obj = f7890c.get(cls);
        Intrinsics.checkNotNull(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            c2183y.m10444a((Constructor) list.get(0), object);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        InterfaceC2162n[] interfaceC2162nArr = new InterfaceC2162n[size];
        for (int i11 = 0; i11 < size; i11++) {
            f7888a.m10444a((Constructor) list.get(i11), object);
            interfaceC2162nArr[i11] = null;
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC2162nArr);
    }

    /* renamed from: a */
    public final InterfaceC2162n m10444a(Constructor constructor, Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            AbstractC0272a.m854a(objNewInstance);
            return null;
        } catch (IllegalAccessException e11) {
            throw new RuntimeException(e11);
        } catch (InstantiationException e12) {
            throw new RuntimeException(e12);
        } catch (InvocationTargetException e13) {
            throw new RuntimeException(e13);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final Constructor m10445b(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        try {
            Package r02 = cls.getPackage();
            String name = cls.getCanonicalName();
            String fullPackage = r02 != null ? r02.getName() : "";
            Intrinsics.checkNotNullExpressionValue(fullPackage, "fullPackage");
            if (fullPackage.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(name, "name");
                name = name.substring(fullPackage.length() + 1);
                Intrinsics.checkNotNullExpressionValue(name, "this as java.lang.String).substring(startIndex)");
            }
            Intrinsics.checkNotNullExpressionValue(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strM10442c = m10442c(name);
            if (fullPackage.length() != 0) {
                strM10442c = fullPackage + '.' + strM10442c;
            }
            Class<?> cls2 = Class.forName(strM10442c);
            Intrinsics.checkNotNull(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: d */
    public final int m10446d(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        Map map = f7889b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iM10448g = m10448g(cls);
        map.put(cls, Integer.valueOf(iM10448g));
        return iM10448g;
    }

    /* renamed from: e */
    public final boolean m10447e(Class cls) {
        return cls != null && InterfaceC2176u.class.isAssignableFrom(cls);
    }

    /* renamed from: g */
    public final int m10448g(Class cls) throws NoSuchMethodException, ClassNotFoundException, SecurityException {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorM10445b = m10445b(cls);
        if (constructorM10445b != null) {
            f7890c.put(cls, CollectionsKt.listOf(constructorM10445b));
            return 2;
        }
        if (C2142d.f7799c.m10327d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (m10447e(superclass)) {
            Intrinsics.checkNotNullExpressionValue(superclass, "superclass");
            if (m10446d(superclass) == 1) {
                return 1;
            }
            Object obj = f7890c.get(superclass);
            Intrinsics.checkNotNull(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "klass.interfaces");
        for (Class<?> intrface : interfaces) {
            if (m10447e(intrface)) {
                Intrinsics.checkNotNullExpressionValue(intrface, "intrface");
                if (m10446d(intrface) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f7890c.get(intrface);
                Intrinsics.checkNotNull(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f7890c.put(cls, arrayList);
        return 2;
    }
}
