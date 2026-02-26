package ag0;

import dagger.internal.C13996b;
import dagger.internal.InterfaceC13997c;
import eg0.InterfaceC14247g;
import ia0.InterfaceC15348a;
import ih0.InterfaceC15398a;
import rg0.InterfaceC20816a;
import uf0.C22227f;
import uf0.InterfaceC22225d;
import uf0.InterfaceC22236o;
import xf0.InterfaceC22983a;

/* renamed from: ag0.d */
/* loaded from: classes6.dex */
public final class C0220d implements InterfaceC13997c {

    /* renamed from: a */
    public final InterfaceC15348a f545a;

    /* renamed from: b */
    public final InterfaceC15348a f546b;

    /* renamed from: c */
    public final InterfaceC15348a f547c;

    /* renamed from: d */
    public final InterfaceC15348a f548d;

    /* renamed from: e */
    public final InterfaceC15348a f549e;

    /* renamed from: f */
    public final InterfaceC15348a f550f;

    /* renamed from: g */
    public final C22227f f551g;

    public C0220d(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6, C22227f c22227f) {
        this.f545a = interfaceC15348a;
        this.f546b = interfaceC15348a2;
        this.f547c = interfaceC15348a3;
        this.f548d = interfaceC15348a4;
        this.f549e = interfaceC15348a5;
        this.f550f = interfaceC15348a6;
        this.f551g = c22227f;
    }

    @Override // ia0.InterfaceC15348a
    public final Object get() {
        return new C0219c((InterfaceC22225d) this.f545a.get(), (InterfaceC22236o) this.f546b.get(), (InterfaceC20816a) this.f547c.get(), (InterfaceC15398a) this.f548d.get(), (InterfaceC14247g) this.f549e.get(), C13996b.m49557c(this.f550f), (InterfaceC22983a) this.f551g.get());
    }
}
