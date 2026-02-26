package dagger.internal;

import f90.InterfaceC14459a;
import ia0.InterfaceC15348a;

/* renamed from: dagger.internal.b */
/* loaded from: classes3.dex */
public final class C13996b implements InterfaceC14000f, InterfaceC14459a {

    /* renamed from: c */
    public static final Object f41501c = new Object();

    /* renamed from: a */
    public volatile InterfaceC14000f f41502a;

    /* renamed from: b */
    public volatile Object f41503b = f41501c;

    public C13996b(InterfaceC14000f interfaceC14000f) {
        this.f41502a = interfaceC14000f;
    }

    /* renamed from: b */
    public static InterfaceC14459a m49556b(InterfaceC14000f interfaceC14000f) {
        return interfaceC14000f instanceof InterfaceC14459a ? (InterfaceC14459a) interfaceC14000f : new C13996b((InterfaceC14000f) AbstractC13999e.m49566b(interfaceC14000f));
    }

    /* renamed from: c */
    public static InterfaceC14459a m49557c(InterfaceC15348a interfaceC15348a) {
        return m49556b(AbstractC14001g.m49570a(interfaceC15348a));
    }

    /* renamed from: d */
    public static InterfaceC14000f m49558d(InterfaceC14000f interfaceC14000f) {
        AbstractC13999e.m49566b(interfaceC14000f);
        return interfaceC14000f instanceof C13996b ? interfaceC14000f : new C13996b(interfaceC14000f);
    }

    /* renamed from: e */
    public static InterfaceC15348a m49559e(InterfaceC15348a interfaceC15348a) {
        return m49558d(AbstractC14001g.m49570a(interfaceC15348a));
    }

    /* renamed from: f */
    private static Object m49560f(Object obj, Object obj2) {
        if (obj == f41501c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    /* renamed from: a */
    public final synchronized Object m49561a() {
        Object obj;
        obj = this.f41503b;
        if (obj == f41501c) {
            obj = this.f41502a.get();
            this.f41503b = m49560f(this.f41503b, obj);
            this.f41502a = null;
        }
        return obj;
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        Object obj = this.f41503b;
        return obj == f41501c ? m49561a() : obj;
    }
}
