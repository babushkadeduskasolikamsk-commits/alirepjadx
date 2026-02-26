package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.w2 */
/* loaded from: classes5.dex */
public abstract class AbstractC9097w2 {

    /* renamed from: a */
    public static final C9092v2 f28752a;

    /* renamed from: b */
    public static final C9092v2 f28753b;

    static {
        C9092v2 c9092v2 = null;
        try {
            c9092v2 = (C9092v2) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f28752a = c9092v2;
        f28753b = new C9092v2();
    }

    /* renamed from: a */
    public static C9092v2 m34590a() {
        return f28752a;
    }

    /* renamed from: b */
    public static C9092v2 m34591b() {
        return f28753b;
    }
}
