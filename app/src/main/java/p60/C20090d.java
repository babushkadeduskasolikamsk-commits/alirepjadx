package p60;

import dagger.internal.InterfaceC13997c;
import ia0.InterfaceC15348a;
import o60.InterfaceC19580c;

/* renamed from: p60.d */
/* loaded from: classes4.dex */
public final class C20090d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f59001a;

    public C20090d(InterfaceC15348a interfaceC15348a) {
        this.f59001a = interfaceC15348a;
    }

    /* renamed from: a */
    public static C20090d m64440a(InterfaceC15348a interfaceC15348a) {
        return new C20090d(interfaceC15348a);
    }

    /* renamed from: c */
    public static C20089c m64441c(InterfaceC19580c interfaceC19580c) {
        return new C20089c(interfaceC19580c);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C20089c get() {
        return m64441c((InterfaceC19580c) this.f59001a.get());
    }
}
