package n20;

/* renamed from: n20.d */
/* loaded from: classes5.dex */
public final class C19346d implements InterfaceC19348f {

    /* renamed from: c */
    public static final Object f56747c = new Object();

    /* renamed from: a */
    public volatile InterfaceC19348f f56748a;

    /* renamed from: b */
    public volatile Object f56749b = f56747c;

    public C19346d(InterfaceC19348f interfaceC19348f) {
        this.f56748a = interfaceC19348f;
    }

    /* renamed from: a */
    public static InterfaceC19348f m62086a(InterfaceC19348f interfaceC19348f) {
        interfaceC19348f.getClass();
        return interfaceC19348f instanceof C19346d ? interfaceC19348f : new C19346d(interfaceC19348f);
    }

    @Override // n20.InterfaceC19348f
    public final Object zza() {
        Object objZza;
        Object obj = this.f56749b;
        Object obj2 = f56747c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objZza = this.f56749b;
                if (objZza == obj2) {
                    objZza = this.f56748a.zza();
                    Object obj3 = this.f56749b;
                    if (obj3 != obj2 && obj3 != objZza) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objZza + ". This is likely due to a circular dependency.");
                    }
                    this.f56749b = objZza;
                    this.f56748a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objZza;
    }
}
