package com.google.protobuf;

/* renamed from: com.google.protobuf.d */
/* loaded from: classes.dex */
public abstract class AbstractC12537d {

    /* renamed from: a */
    public static boolean f37563a;

    /* renamed from: b */
    public static final Class f37564b = m45305a("libcore.io.Memory");

    /* renamed from: c */
    public static final boolean f37565c;

    static {
        f37565c = (f37563a || m45305a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* renamed from: a */
    public static Class m45305a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class m45306b() {
        return f37564b;
    }

    /* renamed from: c */
    public static boolean m45307c() {
        if (f37563a) {
            return true;
        }
        return (f37564b == null || f37565c) ? false : true;
    }
}
