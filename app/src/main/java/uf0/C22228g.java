package uf0;

import dagger.internal.AbstractC13999e;
import dagger.internal.C13995a;
import dagger.internal.InterfaceC13997c;
import gh0.C14855c;
import hg0.C15125d;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: uf0.g */
/* loaded from: classes6.dex */
public final class C22228g implements InterfaceC13997c {

    /* renamed from: a */
    public final C14855c f65922a;

    /* renamed from: b */
    public final C13995a f65923b;

    public C22228g(C14855c c14855c, C13995a c13995a) {
        this.f65922a = c14855c;
        this.f65923b = c13995a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        C14855c c14855c = this.f65922a;
        InterfaceC21267y interfaceC21267y = (InterfaceC21267y) this.f65923b.get();
        c14855c.getClass();
        return (C15125d) AbstractC13999e.m49569e(new C15125d(interfaceC21267y));
    }
}
