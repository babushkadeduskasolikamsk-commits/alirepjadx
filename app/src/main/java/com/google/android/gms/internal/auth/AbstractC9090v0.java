package com.google.android.gms.internal.auth;

import java.io.Serializable;

/* renamed from: com.google.android.gms.internal.auth.v0 */
/* loaded from: classes5.dex */
public abstract class AbstractC9090v0 {
    /* renamed from: a */
    public static InterfaceC9080t0 m34586a(InterfaceC9080t0 interfaceC9080t0) {
        return ((interfaceC9080t0 instanceof C9085u0) || (interfaceC9080t0 instanceof zzdk)) ? interfaceC9080t0 : interfaceC9080t0 instanceof Serializable ? new zzdk(interfaceC9080t0) : new C9085u0(interfaceC9080t0);
    }

    /* renamed from: b */
    public static InterfaceC9080t0 m34587b(Object obj) {
        return new zzdm(obj);
    }
}
