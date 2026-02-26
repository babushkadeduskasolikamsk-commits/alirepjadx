package ru.mail.libverify.p580n;

import dagger.internal.C13995a;
import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import ru.mail.libverify.p588t.InterfaceC21267y;
import ru.p590ok.tracer.lite.TracerLite;

/* renamed from: ru.mail.libverify.n.k */
/* loaded from: classes6.dex */
public final class C21185k implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f62949a;

    /* renamed from: b */
    public final C13995a f62950b;

    public C21185k(InterfaceC15348a interfaceC15348a, C13995a c13995a) {
        this.f62949a = interfaceC15348a;
        this.f62950b = c13995a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C21184j((TracerLite) this.f62949a.get(), (InterfaceC21267y) this.f62950b.get());
    }
}
