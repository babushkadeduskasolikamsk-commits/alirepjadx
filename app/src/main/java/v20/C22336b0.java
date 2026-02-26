package v20;

/* renamed from: v20.b0 */
/* loaded from: classes5.dex */
public final class C22336b0 implements InterfaceC22338d {

    /* renamed from: c */
    public static final Object f66379c = new Object();

    /* renamed from: a */
    public volatile InterfaceC22338d f66380a;

    /* renamed from: b */
    public volatile Object f66381b = f66379c;

    public C22336b0(InterfaceC22338d interfaceC22338d) {
        this.f66380a = interfaceC22338d;
    }

    /* renamed from: b */
    public static InterfaceC22338d m71239b(InterfaceC22338d interfaceC22338d) {
        interfaceC22338d.getClass();
        return interfaceC22338d instanceof C22336b0 ? interfaceC22338d : new C22336b0(interfaceC22338d);
    }

    @Override // v20.InterfaceC22338d
    /* renamed from: a */
    public final Object mo64318a() {
        Object objMo64318a;
        Object obj = this.f66381b;
        Object obj2 = f66379c;
        if (obj != obj2) {
            return obj;
        }
        synchronized (this) {
            try {
                objMo64318a = this.f66381b;
                if (objMo64318a == obj2) {
                    objMo64318a = this.f66380a.mo64318a();
                    Object obj3 = this.f66381b;
                    if (obj3 != obj2 && obj3 != objMo64318a) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj3 + " & " + objMo64318a + ". This is likely due to a circular dependency.");
                    }
                    this.f66381b = objMo64318a;
                    this.f66380a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objMo64318a;
    }
}
