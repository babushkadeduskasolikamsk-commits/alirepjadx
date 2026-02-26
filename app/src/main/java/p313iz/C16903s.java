package p313iz;

import bz.AbstractC3485p;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kz.InterfaceC18813a;
import p348jz.InterfaceC17574d;

/* renamed from: iz.s */
/* loaded from: classes.dex */
public class C16903s {

    /* renamed from: a */
    public final Executor f49375a;

    /* renamed from: b */
    public final InterfaceC17574d f49376b;

    /* renamed from: c */
    public final InterfaceC16905u f49377c;

    /* renamed from: d */
    public final InterfaceC18813a f49378d;

    public C16903s(Executor executor, InterfaceC17574d interfaceC17574d, InterfaceC16905u interfaceC16905u, InterfaceC18813a interfaceC18813a) {
        this.f49375a = executor;
        this.f49376b = interfaceC17574d;
        this.f49377c = interfaceC16905u;
        this.f49378d = interfaceC18813a;
    }

    /* renamed from: a */
    public static /* synthetic */ Object m55912a(C16903s c16903s) {
        Iterator it = c16903s.f49376b.mo57380M().iterator();
        while (it.hasNext()) {
            c16903s.f49377c.mo55893b((AbstractC3485p) it.next(), 1);
        }
        return null;
    }

    /* renamed from: c */
    public void m55914c() {
        this.f49375a.execute(new Runnable() { // from class: iz.q
            @Override // java.lang.Runnable
            public final void run() {
                C16903s c16903s = this.f49373a;
                c16903s.f49378d.mo57449b(new InterfaceC18813a.a() { // from class: iz.r
                    @Override // kz.InterfaceC18813a.a
                    public final Object execute() {
                        return C16903s.m55912a(c16903s);
                    }
                });
            }
        });
    }
}
