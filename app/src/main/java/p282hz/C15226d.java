package p282hz;

import cz.InterfaceC13858d;
import dz.InterfaceC14097b;
import ia0.InterfaceC15348a;
import java.util.concurrent.Executor;
import kz.InterfaceC18813a;
import p313iz.InterfaceC16905u;
import p348jz.InterfaceC17574d;

/* renamed from: hz.d */
/* loaded from: classes.dex */
public final class C15226d implements InterfaceC14097b {

    /* renamed from: a */
    public final InterfaceC15348a f45104a;

    /* renamed from: b */
    public final InterfaceC15348a f45105b;

    /* renamed from: c */
    public final InterfaceC15348a f45106c;

    /* renamed from: d */
    public final InterfaceC15348a f45107d;

    /* renamed from: e */
    public final InterfaceC15348a f45108e;

    public C15226d(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        this.f45104a = interfaceC15348a;
        this.f45105b = interfaceC15348a2;
        this.f45106c = interfaceC15348a3;
        this.f45107d = interfaceC15348a4;
        this.f45108e = interfaceC15348a5;
    }

    /* renamed from: a */
    public static C15226d m53079a(InterfaceC15348a interfaceC15348a, InterfaceC15348a interfaceC15348a2, InterfaceC15348a interfaceC15348a3, InterfaceC15348a interfaceC15348a4, InterfaceC15348a interfaceC15348a5) {
        return new C15226d(interfaceC15348a, interfaceC15348a2, interfaceC15348a3, interfaceC15348a4, interfaceC15348a5);
    }

    /* renamed from: c */
    public static C15225c m53080c(Executor executor, InterfaceC13858d interfaceC13858d, InterfaceC16905u interfaceC16905u, InterfaceC17574d interfaceC17574d, InterfaceC18813a interfaceC18813a) {
        return new C15225c(executor, interfaceC13858d, interfaceC16905u, interfaceC17574d, interfaceC18813a);
    }

    @Override // ia0.InterfaceC15348a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C15225c get() {
        return m53080c((Executor) this.f45104a.get(), (InterfaceC13858d) this.f45105b.get(), (InterfaceC16905u) this.f45106c.get(), (InterfaceC17574d) this.f45107d.get(), (InterfaceC18813a) this.f45108e.get());
    }
}
