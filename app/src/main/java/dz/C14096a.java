package dz;

import ia0.InterfaceC15348a;

/* renamed from: dz.a */
/* loaded from: classes.dex */
public final class C14096a implements InterfaceC15348a {

    /* renamed from: c */
    public static final Object f41672c = new Object();

    /* renamed from: a */
    public volatile InterfaceC15348a f41673a;

    /* renamed from: b */
    public volatile Object f41674b = f41672c;

    public C14096a(InterfaceC15348a interfaceC15348a) {
        this.f41673a = interfaceC15348a;
    }

    /* renamed from: a */
    public static InterfaceC15348a m49798a(InterfaceC15348a interfaceC15348a) {
        AbstractC14099d.m49802b(interfaceC15348a);
        return interfaceC15348a instanceof C14096a ? interfaceC15348a : new C14096a(interfaceC15348a);
    }

    /* renamed from: b */
    public static Object m49799b(Object obj, Object obj2) {
        if (obj == f41672c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        Object obj;
        Object obj2 = this.f41674b;
        Object obj3 = f41672c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f41674b;
                if (obj == obj3) {
                    obj = this.f41673a.get();
                    this.f41674b = m49799b(this.f41674b, obj);
                    this.f41673a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
