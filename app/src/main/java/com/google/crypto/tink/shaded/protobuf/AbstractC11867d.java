package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.d */
/* loaded from: classes.dex */
public abstract class AbstractC11867d {

    /* renamed from: a */
    public static boolean f35867a;

    /* renamed from: b */
    public static final Class f35868b = m42365a("libcore.io.Memory");

    /* renamed from: c */
    public static final boolean f35869c;

    static {
        f35869c = (f35867a || m42365a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* renamed from: a */
    public static Class m42365a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static Class m42366b() {
        return f35868b;
    }

    /* renamed from: c */
    public static boolean m42367c() {
        if (f35867a) {
            return true;
        }
        return (f35868b == null || f35869c) ? false : true;
    }
}
