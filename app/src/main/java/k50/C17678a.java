package k50;

import ia0.InterfaceC15348a;
import j50.InterfaceC17436a;

/* renamed from: k50.a */
/* loaded from: classes5.dex */
public final class C17678a implements InterfaceC15348a, InterfaceC17436a {

    /* renamed from: c */
    public static final Object f52504c = new Object();

    /* renamed from: a */
    public volatile InterfaceC15348a f52505a;

    /* renamed from: b */
    public volatile Object f52506b = f52504c;

    public C17678a(InterfaceC15348a interfaceC15348a) {
        this.f52505a = interfaceC15348a;
    }

    /* renamed from: a */
    public static InterfaceC17436a m57599a(InterfaceC15348a interfaceC15348a) {
        return interfaceC15348a instanceof InterfaceC17436a ? (InterfaceC17436a) interfaceC15348a : new C17678a((InterfaceC15348a) AbstractC17681d.m57604b(interfaceC15348a));
    }

    /* renamed from: b */
    public static InterfaceC15348a m57600b(InterfaceC15348a interfaceC15348a) {
        AbstractC17681d.m57604b(interfaceC15348a);
        return interfaceC15348a instanceof C17678a ? interfaceC15348a : new C17678a(interfaceC15348a);
    }

    /* renamed from: c */
    private static Object m57601c(Object obj, Object obj2) {
        if (obj == f52504c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        Object obj;
        Object obj2 = this.f52506b;
        Object obj3 = f52504c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f52506b;
                if (obj == obj3) {
                    obj = this.f52505a.get();
                    this.f52506b = m57601c(this.f52506b, obj);
                    this.f52505a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
