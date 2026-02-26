package ru.mail.libverify.p580n;

import dagger.internal.C13995a;
import dagger.internal.InterfaceC13997c;
import hg0.C15125d;
import ia0.InterfaceC15348a;
import ru.mail.libverify.p588t.InterfaceC21267y;
import uf0.C22227f;
import uf0.C22228g;
import uf0.InterfaceC22225d;
import xf0.InterfaceC22983a;

/* renamed from: ru.mail.libverify.n.h */
/* loaded from: classes6.dex */
public final class C21182h implements InterfaceC13997c {

    /* renamed from: a */
    public final C13995a f62941a;

    /* renamed from: b */
    public final C22228g f62942b;

    /* renamed from: c */
    public final C22227f f62943c;

    /* renamed from: d */
    public final InterfaceC15348a f62944d;

    public C21182h(C13995a c13995a, C22228g c22228g, C22227f c22227f, InterfaceC15348a interfaceC15348a) {
        this.f62941a = c13995a;
        this.f62942b = c22228g;
        this.f62943c = c22227f;
        this.f62944d = interfaceC15348a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C21181g((InterfaceC21267y) this.f62941a.get(), (C15125d) this.f62942b.get(), (InterfaceC22983a) this.f62943c.get(), (InterfaceC22225d) this.f62944d.get());
    }
}
