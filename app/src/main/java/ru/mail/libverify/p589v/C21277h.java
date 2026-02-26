package ru.mail.libverify.p589v;

import dagger.internal.C13995a;
import dagger.internal.C13996b;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: ru.mail.libverify.v.h */
/* loaded from: classes6.dex */
public final class C21277h implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f63117a;

    /* renamed from: b */
    public final C13995a f63118b;

    public C21277h(InterfaceC15348a interfaceC15348a, C13995a c13995a) {
        this.f63117a = interfaceC15348a;
        this.f63118b = c13995a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C21276g(C13996b.m49557c(this.f63117a), (InterfaceC21267y) this.f63118b.get());
    }
}
