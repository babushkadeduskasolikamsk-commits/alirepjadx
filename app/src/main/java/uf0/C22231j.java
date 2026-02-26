package uf0;

import dagger.internal.AbstractC13999e;
import dagger.internal.InterfaceC13997c;
import fg0.C14491c;
import fg0.InterfaceC14489a;
import gh0.C14855c;

/* renamed from: uf0.j */
/* loaded from: classes6.dex */
public final class C22231j implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65928a;

    public C22231j(C14855c c14855c) {
        this.f65928a = c14855c;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        InterfaceC14489a interfaceC14489a;
        this.f65928a.getClass();
        if (C14491c.f42849b != null) {
            interfaceC14489a = C14491c.f42849b;
        } else {
            C14491c.f42849b = new C14491c();
            interfaceC14489a = C14491c.f42849b;
        }
        return (InterfaceC14489a) AbstractC13999e.m49569e(interfaceC14489a);
    }
}
