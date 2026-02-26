package androidx.work.impl;

import androidx.view.C2141c0;
import androidx.work.InterfaceC2997o;
import androidx.work.impl.utils.futures.C2986a;
import com.google.common.util.concurrent.InterfaceFutureC11769o;

/* renamed from: androidx.work.impl.o */
/* loaded from: classes.dex */
public class C2970o implements InterfaceC2997o {

    /* renamed from: c */
    public final C2141c0 f10792c = new C2141c0();

    /* renamed from: d */
    public final C2986a f10793d = C2986a.m14013t();

    public C2970o() {
        m13954a(InterfaceC2997o.f10882b);
    }

    /* renamed from: a */
    public void m13954a(InterfaceC2997o.b bVar) {
        this.f10792c.mo10281m(bVar);
        if (bVar instanceof InterfaceC2997o.b.c) {
            this.f10793d.mo14003p((InterfaceC2997o.b.c) bVar);
        } else if (bVar instanceof InterfaceC2997o.b.a) {
            this.f10793d.mo14004q(((InterfaceC2997o.b.a) bVar).m14065a());
        }
    }

    @Override // androidx.work.InterfaceC2997o
    public InterfaceFutureC11769o getResult() {
        return this.f10793d;
    }
}
