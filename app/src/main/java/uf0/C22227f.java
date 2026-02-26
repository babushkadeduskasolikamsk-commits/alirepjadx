package uf0;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import ia0.InterfaceC15348a;
import rg0.InterfaceC20816a;
import xf0.C22984b;
import xf0.InterfaceC22983a;

/* renamed from: uf0.f */
/* loaded from: classes6.dex */
public final class C22227f implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65920a;

    /* renamed from: b */
    public final InterfaceC15348a f65921b;

    public C22227f(C14855c c14855c, InterfaceC15348a interfaceC15348a) {
        this.f65920a = c14855c;
        this.f65921b = interfaceC15348a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        C14855c c14855c = this.f65920a;
        InterfaceC20816a interfaceC20816a = (InterfaceC20816a) this.f65921b.get();
        c14855c.getClass();
        return (InterfaceC22983a) AbstractC13999e.m49569e(new C22984b(interfaceC20816a));
    }
}
