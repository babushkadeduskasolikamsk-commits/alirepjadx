package p313iz;

import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import java.util.concurrent.Executor;
import kz.InterfaceC18813a;
import p348jz.InterfaceC17574d;

/* renamed from: iz.t */
/* loaded from: classes.dex */
public final class C16904t implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f49379a;

    /* renamed from: b */
    public final InterfaceC15348a f49380b;

    /* renamed from: c */
    public final InterfaceC15348a f49381c;

    /* renamed from: d */
    public final InterfaceC15348a f49382d;

    public C16904t(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4) {
        this.f49379a = interfaceC15348a;
        this.f49380b = interfaceC15348a2;
        this.f49381c = interfaceC15348a3;
        this.f49382d = interfaceC15348a4;
    }

    /* renamed from: a */
    public static C16904t m55915a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4) {
        return new C16904t(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4);
    }

    /* renamed from: c */
    public static C16903s m55916c(Executor executor, InterfaceC17574d interfaceC17574d, InterfaceC16905u interfaceC16905u, InterfaceC18813a interfaceC18813a) {
        return new C16903s(executor, interfaceC17574d, interfaceC16905u, interfaceC18813a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16903s get() {
        return m55916c((Executor) this.f49379a.get(), (InterfaceC17574d) this.f49380b.get(), (InterfaceC16905u) this.f49381c.get(), (InterfaceC18813a) this.f49382d.get());
    }
}
