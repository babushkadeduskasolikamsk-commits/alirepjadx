package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.n */
/* loaded from: classes.dex */
public abstract class AbstractC11891n {

    /* renamed from: a */
    public static final Class f35988a = m42784c();

    /* renamed from: a */
    public static C11893o m42782a() {
        C11893o c11893oM42783b = m42783b("getEmptyRegistry");
        return c11893oM42783b != null ? c11893oM42783b : C11893o.f35995d;
    }

    /* renamed from: b */
    public static final C11893o m42783b(String str) {
        Class cls = f35988a;
        if (cls == null) {
            return null;
        }
        try {
            return (C11893o) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Class m42784c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
