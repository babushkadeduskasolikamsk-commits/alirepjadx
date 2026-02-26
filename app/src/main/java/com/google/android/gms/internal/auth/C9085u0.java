package com.google.android.gms.internal.auth;

/* renamed from: com.google.android.gms.internal.auth.u0 */
/* loaded from: classes5.dex */
public final class C9085u0 implements InterfaceC9080t0 {

    /* renamed from: a */
    public volatile InterfaceC9080t0 f28745a;

    /* renamed from: b */
    public volatile boolean f28746b;

    /* renamed from: c */
    public Object f28747c;

    public C9085u0(InterfaceC9080t0 interfaceC9080t0) {
        interfaceC9080t0.getClass();
        this.f28745a = interfaceC9080t0;
    }

    public final String toString() {
        Object obj = this.f28745a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.f28747c + ">";
        }
        sb2.append(obj);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9080t0
    public final Object zza() {
        if (!this.f28746b) {
            synchronized (this) {
                try {
                    if (!this.f28746b) {
                        InterfaceC9080t0 interfaceC9080t0 = this.f28745a;
                        interfaceC9080t0.getClass();
                        Object objZza = interfaceC9080t0.zza();
                        this.f28747c = objZza;
                        this.f28746b = true;
                        this.f28745a = null;
                        return objZza;
                    }
                } finally {
                }
            }
        }
        return this.f28747c;
    }
}
