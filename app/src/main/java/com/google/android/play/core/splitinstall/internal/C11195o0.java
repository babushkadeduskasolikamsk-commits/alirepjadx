package com.google.android.play.core.splitinstall.internal;

/* renamed from: com.google.android.play.core.splitinstall.internal.o0 */
/* loaded from: classes5.dex */
public final class C11195o0 implements InterfaceC11201r0, InterfaceC11193n0 {

    /* renamed from: c */
    public static final Object f34886c = new Object();

    /* renamed from: a */
    public volatile InterfaceC11201r0 f34887a;

    /* renamed from: b */
    public volatile Object f34888b = f34886c;

    public C11195o0(InterfaceC11201r0 interfaceC11201r0) {
        this.f34887a = interfaceC11201r0;
    }

    /* renamed from: a */
    public static InterfaceC11193n0 m40491a(InterfaceC11201r0 interfaceC11201r0) {
        return interfaceC11201r0 instanceof InterfaceC11193n0 ? (InterfaceC11193n0) interfaceC11201r0 : new C11195o0(interfaceC11201r0);
    }

    /* renamed from: b */
    public static InterfaceC11201r0 m40492b(InterfaceC11201r0 interfaceC11201r0) {
        interfaceC11201r0.getClass();
        return interfaceC11201r0 instanceof C11195o0 ? interfaceC11201r0 : new C11195o0(interfaceC11201r0);
    }

    @Override // com.google.android.play.core.splitinstall.internal.InterfaceC11201r0, com.google.android.play.core.splitinstall.internal.InterfaceC11193n0
    public final Object zza() {
        Object objZza;
        Object obj = this.f34888b;
        Object obj2 = f34886c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f34888b;
                if (objZza == obj2) {
                    objZza = this.f34887a.zza();
                    Object obj3 = this.f34888b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f34888b = objZza;
                    this.f34887a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZza;
    }
}
