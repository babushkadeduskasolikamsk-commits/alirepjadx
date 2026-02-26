package com.google.protobuf;

/* renamed from: com.google.protobuf.m */
/* loaded from: classes5.dex */
public abstract class AbstractC12561m {

    /* renamed from: a */
    public static final Class f37667a = m45575c();

    /* renamed from: a */
    public static C12563n m45573a() {
        C12563n c12563nM45574b = m45574b("getEmptyRegistry");
        return c12563nM45574b != null ? c12563nM45574b : C12563n.f37670d;
    }

    /* renamed from: b */
    public static final C12563n m45574b(String str) {
        Class cls = f37667a;
        if (cls == null) {
            return null;
        }
        try {
            return (C12563n) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Class m45575c() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
