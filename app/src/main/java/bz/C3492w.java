package bz;

import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import p282hz.InterfaceC15227e;
import p313iz.C16899o;
import p313iz.C16903s;
import p402lz.InterfaceC19001a;

/* renamed from: bz.w */
/* loaded from: classes.dex */
public final class C3492w implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f12157a;

    /* renamed from: b */
    public final InterfaceC15348a f12158b;

    /* renamed from: c */
    public final InterfaceC15348a f12159c;

    /* renamed from: d */
    public final InterfaceC15348a f12160d;

    /* renamed from: e */
    public final InterfaceC15348a f12161e;

    public C3492w(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f12157a = interfaceC15348a;
        this.f12158b = interfaceC15348a2;
        this.f12159c = interfaceC15348a3;
        this.f12160d = interfaceC15348a4;
        this.f12161e = interfaceC15348a5;
    }

    /* renamed from: a */
    public static C3492w m15456a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        return new C3492w(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5);
    }

    /* renamed from: c */
    public static C3490u m15457c(InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, InterfaceC15227e interfaceC15227e, C16899o c16899o, C16903s c16903s) {
        return new C3490u(interfaceC19001a, interfaceC19001a2, interfaceC15227e, c16899o, c16903s);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C3490u get() {
        return m15457c((InterfaceC19001a) this.f12157a.get(), (InterfaceC19001a) this.f12158b.get(), (InterfaceC15227e) this.f12159c.get(), (C16899o) this.f12160d.get(), (C16903s) this.f12161e.get());
    }
}
