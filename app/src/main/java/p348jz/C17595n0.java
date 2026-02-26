package p348jz;

import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import p402lz.InterfaceC19001a;

/* renamed from: jz.n0 */
/* loaded from: classes.dex */
public final class C17595n0 implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f50768a;

    /* renamed from: b */
    public final InterfaceC15348a f50769b;

    /* renamed from: c */
    public final InterfaceC15348a f50770c;

    /* renamed from: d */
    public final InterfaceC15348a f50771d;

    /* renamed from: e */
    public final InterfaceC15348a f50772e;

    public C17595n0(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f50768a = interfaceC15348a;
        this.f50769b = interfaceC15348a2;
        this.f50770c = interfaceC15348a3;
        this.f50771d = interfaceC15348a4;
        this.f50772e = interfaceC15348a5;
    }

    /* renamed from: a */
    public static C17595n0 m57456a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        return new C17595n0(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5);
    }

    /* renamed from: c */
    public static C17593m0 m57457c(InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, Object obj, Object obj2, InterfaceC15348a interfaceC15348a) {
        return new C17593m0(interfaceC19001a, interfaceC19001a2, (AbstractC17576e) obj, (C17611v0) obj2, interfaceC15348a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C17593m0 get() {
        return m57457c((InterfaceC19001a) this.f50768a.get(), (InterfaceC19001a) this.f50769b.get(), this.f50770c.get(), this.f50771d.get(), this.f50772e);
    }
}
