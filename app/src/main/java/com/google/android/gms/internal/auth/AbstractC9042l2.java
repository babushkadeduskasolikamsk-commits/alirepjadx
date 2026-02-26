package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.l2 */
/* loaded from: classes5.dex */
public abstract class AbstractC9042l2 {

    /* renamed from: a */
    public static final C9036k2 f28667a;

    /* renamed from: b */
    public static final C9036k2 f28668b;

    static {
        C9036k2 c9036k2 = null;
        try {
            c9036k2 = (C9036k2) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f28667a = c9036k2;
        f28668b = new C9036k2();
    }

    /* renamed from: a */
    public static C9036k2 m34446a() {
        return f28667a;
    }

    /* renamed from: b */
    public static C9036k2 m34447b() {
        return f28668b;
    }
}
