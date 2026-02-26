package p040bl;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: bl.m */
/* loaded from: classes4.dex */
public final class C3424m {

    /* renamed from: a */
    public static final C3424m f11988a = new C3424m();

    /* renamed from: b */
    public static final Map f11989b = new LinkedHashMap();

    /* renamed from: a */
    public final void m15280a(Class cls, Set set) {
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
        for (Class<?> cls2 : interfaces) {
            Intrinsics.checkNotNull(cls2);
            set.add(cls2);
            f11988a.m15280a(cls2, set);
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            if (Intrinsics.areEqual(superclass, Object.class)) {
                superclass = null;
            }
            if (superclass != null) {
                f11988a.m15280a(superclass, set);
            }
        }
    }

    /* renamed from: b */
    public final Object m15281b(Class navigatorClass) {
        Intrinsics.checkNotNullParameter(navigatorClass, "navigatorClass");
        WeakReference weakReference = (WeakReference) f11989b.get(navigatorClass);
        Object obj = weakReference != null ? weakReference.get() : null;
        Object obj2 = obj != null ? obj : null;
        if (obj2 != null) {
            return obj2;
        }
        throw new IllegalStateException("Navigator " + navigatorClass.getSimpleName() + " not registered!");
    }

    /* renamed from: c */
    public final Set m15282c(Class cls) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        m15280a(cls, linkedHashSet);
        return linkedHashSet;
    }

    /* renamed from: d */
    public final void m15283d(Object navigator) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        f11989b.put(navigator.getClass(), new WeakReference(navigator));
        Iterator it = m15282c(navigator.getClass()).iterator();
        while (it.hasNext()) {
            f11989b.put((Class) it.next(), new WeakReference(navigator));
        }
    }
}
