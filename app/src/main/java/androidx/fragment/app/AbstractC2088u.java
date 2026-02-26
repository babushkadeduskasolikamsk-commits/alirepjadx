package androidx.fragment.app;

import androidx.collection.C1390g0;
import androidx.fragment.app.Fragment;

/* renamed from: androidx.fragment.app.u */
/* loaded from: classes.dex */
public abstract class AbstractC2088u {

    /* renamed from: a */
    public static final C1390g0 f7603a = new C1390g0();

    /* renamed from: b */
    public static boolean m10106b(ClassLoader classLoader, String str) {
        try {
            return Fragment.class.isAssignableFrom(m10107c(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* renamed from: c */
    public static Class m10107c(ClassLoader classLoader, String str) throws ClassNotFoundException {
        C1390g0 c1390g0 = f7603a;
        C1390g0 c1390g02 = (C1390g0) c1390g0.get(classLoader);
        if (c1390g02 == null) {
            c1390g02 = new C1390g0();
            c1390g0.put(classLoader, c1390g02);
        }
        Class cls = (Class) c1390g02.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        c1390g02.put(str, cls2);
        return cls2;
    }

    /* renamed from: d */
    public static Class m10108d(ClassLoader classLoader, String str) {
        try {
            return m10107c(classLoader, str);
        } catch (ClassCastException e11) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class is a valid subclass of Fragment", e11);
        } catch (ClassNotFoundException e12) {
            throw new Fragment.InstantiationException("Unable to instantiate fragment " + str + ": make sure class name exists", e12);
        }
    }

    /* renamed from: a */
    public abstract Fragment mo9822a(ClassLoader classLoader, String str);
}
