package p313iz;

import android.content.Context;
import cz.InterfaceC13858d;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import java.util.concurrent.Executor;
import kz.InterfaceC18813a;
import p348jz.InterfaceC17572c;
import p348jz.InterfaceC17574d;
import p402lz.InterfaceC19001a;

/* renamed from: iz.p */
/* loaded from: classes.dex */
public final class C16900p implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f49364a;

    /* renamed from: b */
    public final InterfaceC15348a f49365b;

    /* renamed from: c */
    public final InterfaceC15348a f49366c;

    /* renamed from: d */
    public final InterfaceC15348a f49367d;

    /* renamed from: e */
    public final InterfaceC15348a f49368e;

    /* renamed from: f */
    public final InterfaceC15348a f49369f;

    /* renamed from: g */
    public final InterfaceC15348a f49370g;

    /* renamed from: h */
    public final InterfaceC15348a f49371h;

    /* renamed from: i */
    public final InterfaceC15348a f49372i;

    public C16900p(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6, InterfaceC15348a interfaceC15348a7, InterfaceC15348a interfaceC15348a8, InterfaceC15348a interfaceC15348a9) {
        this.f49364a = interfaceC15348a;
        this.f49365b = interfaceC15348a2;
        this.f49366c = interfaceC15348a3;
        this.f49367d = interfaceC15348a4;
        this.f49368e = interfaceC15348a5;
        this.f49369f = interfaceC15348a6;
        this.f49370g = interfaceC15348a7;
        this.f49371h = interfaceC15348a8;
        this.f49372i = interfaceC15348a9;
    }

    /* renamed from: a */
    public static C16900p m55909a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5, InterfaceC15348a interfaceC15348a6, InterfaceC15348a interfaceC15348a7, InterfaceC15348a interfaceC15348a8, InterfaceC15348a interfaceC15348a9) {
        return new C16900p(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5, interfaceC15348a6, interfaceC15348a7, interfaceC15348a8, interfaceC15348a9);
    }

    /* renamed from: c */
    public static C16899o m55910c(Context context, InterfaceC13858d interfaceC13858d, InterfaceC17574d interfaceC17574d, InterfaceC16905u interfaceC16905u, Executor executor, InterfaceC18813a interfaceC18813a, InterfaceC19001a interfaceC19001a, InterfaceC19001a interfaceC19001a2, InterfaceC17572c interfaceC17572c) {
        return new C16899o(context, interfaceC13858d, interfaceC17574d, interfaceC16905u, executor, interfaceC18813a, interfaceC19001a, interfaceC19001a2, interfaceC17572c);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16899o get() {
        return m55910c((Context) this.f49364a.get(), (InterfaceC13858d) this.f49365b.get(), (InterfaceC17574d) this.f49366c.get(), (InterfaceC16905u) this.f49367d.get(), (Executor) this.f49368e.get(), (InterfaceC18813a) this.f49369f.get(), (InterfaceC19001a) this.f49370g.get(), (InterfaceC19001a) this.f49371h.get(), (InterfaceC17572c) this.f49372i.get());
    }
}
