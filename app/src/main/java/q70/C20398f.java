package q70;

import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;

/* renamed from: q70.f */
/* loaded from: classes4.dex */
public final class C20398f implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f60056a;

    public C20398f(InterfaceC15348a interfaceC15348a) {
        this.f60056a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C20398f m65294a(InterfaceC15348a interfaceC15348a) {
        return new C20398f(interfaceC15348a);
    }

    /* renamed from: c */
    public static C20397e m65295c(InterfaceC20393a interfaceC20393a) {
        return new C20397e(interfaceC20393a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C20397e get() {
        return m65295c((InterfaceC20393a) this.f60056a.get());
    }
}
