package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.b8 */
/* loaded from: classes.dex */
public abstract class AbstractC9236b8 {

    /* renamed from: a */
    public static InterfaceC9219a8 f28945a;

    /* renamed from: a */
    public static synchronized void m34783a(InterfaceC9219a8 interfaceC9219a8) {
        if (f28945a != null) {
            throw new IllegalStateException("init() already called");
        }
        f28945a = interfaceC9219a8;
    }

    /* renamed from: b */
    public static synchronized InterfaceC9219a8 m34784b() {
        try {
            if (f28945a == null) {
                m34783a(new C9270d8());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28945a;
    }
}
