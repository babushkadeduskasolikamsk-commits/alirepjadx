package dh0;

import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import ru.mail.libverify.p580n.InterfaceC21180f;
import uf0.C22227f;
import xf0.InterfaceC22983a;

/* renamed from: dh0.b */
/* loaded from: classes6.dex */
public final class C14051b implements InterfaceC13997c {

    /* renamed from: a */
    public final C22227f f41585a;

    /* renamed from: b */
    public final InterfaceC15348a f41586b;

    public C14051b(C22227f c22227f, InterfaceC15348a interfaceC15348a) {
        this.f41585a = c22227f;
        this.f41586b = interfaceC15348a;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C14050a((InterfaceC22983a) this.f41585a.get(), (InterfaceC21180f) this.f41586b.get());
    }
}
