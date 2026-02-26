package dagger.internal;

import ia0.InterfaceC15348a;

/* renamed from: dagger.internal.a */
/* loaded from: classes4.dex */
public final class C13995a implements InterfaceC13997c {

    /* renamed from: a */
    public InterfaceC14000f f41500a;

    /* renamed from: a */
    public static void m49554a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2) {
        m49555b((C13995a) interfaceC15348a, AbstractC14001g.m49570a(interfaceC15348a2));
    }

    /* renamed from: b */
    public static void m49555b(C13995a c13995a, InterfaceC14000f interfaceC14000f) {
        AbstractC13999e.m49566b(interfaceC14000f);
        if (c13995a.f41500a != null) {
            throw new IllegalStateException();
        }
        c13995a.f41500a = interfaceC14000f;
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        InterfaceC14000f interfaceC14000f = this.f41500a;
        if (interfaceC14000f != null) {
            return interfaceC14000f.get();
        }
        throw new IllegalStateException();
    }
}
