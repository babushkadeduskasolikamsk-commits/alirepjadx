package p425n6;

import coil.request.AbstractC3796h;
import coil.request.C3792d;
import coil.request.C3802n;
import p425n6.InterfaceC19392b;

/* renamed from: n6.a */
/* loaded from: classes3.dex */
public final class C19391a implements InterfaceC19392b {

    /* renamed from: a */
    public final InterfaceC19393c f56891a;

    /* renamed from: b */
    public final AbstractC3796h f56892b;

    /* renamed from: n6.a$a */
    public static final class a implements InterfaceC19392b.a {
        @Override // p425n6.InterfaceC19392b.a
        /* renamed from: a */
        public InterfaceC19392b mo62147a(InterfaceC19393c interfaceC19393c, AbstractC3796h abstractC3796h) {
            return new C19391a(interfaceC19393c, abstractC3796h);
        }

        public boolean equals(Object obj) {
            return obj instanceof a;
        }

        public int hashCode() {
            return a.class.hashCode();
        }
    }

    public C19391a(InterfaceC19393c interfaceC19393c, AbstractC3796h abstractC3796h) {
        this.f56891a = interfaceC19393c;
        this.f56892b = abstractC3796h;
    }

    @Override // p425n6.InterfaceC19392b
    /* renamed from: a */
    public void mo62146a() {
        AbstractC3796h abstractC3796h = this.f56892b;
        if (abstractC3796h instanceof C3802n) {
            this.f56891a.mo16495a(((C3802n) abstractC3796h).mo16384a());
        } else if (abstractC3796h instanceof C3792d) {
            this.f56891a.mo16497d(abstractC3796h.mo16384a());
        }
    }
}
