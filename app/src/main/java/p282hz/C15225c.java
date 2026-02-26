package p282hz;

import bz.AbstractC3478i;
import bz.AbstractC3485p;
import bz.C3490u;
import cz.InterfaceC13858d;
import cz.InterfaceC13865k;
import java.util.concurrent.Executor;
import java.util.logging.Logger;
import kz.InterfaceC18813a;
import p313iz.InterfaceC16905u;
import p348jz.InterfaceC17574d;
import p797yy.InterfaceC23278j;

/* renamed from: hz.c */
/* loaded from: classes.dex */
public class C15225c implements InterfaceC15227e {

    /* renamed from: f */
    public static final Logger f45098f = Logger.getLogger(C3490u.class.getName());

    /* renamed from: a */
    public final InterfaceC16905u f45099a;

    /* renamed from: b */
    public final Executor f45100b;

    /* renamed from: c */
    public final InterfaceC13858d f45101c;

    /* renamed from: d */
    public final InterfaceC17574d f45102d;

    /* renamed from: e */
    public final InterfaceC18813a f45103e;

    public C15225c(Executor executor, InterfaceC13858d interfaceC13858d, InterfaceC16905u interfaceC16905u, InterfaceC17574d interfaceC17574d, InterfaceC18813a interfaceC18813a) {
        this.f45100b = executor;
        this.f45101c = interfaceC13858d;
        this.f45099a = interfaceC16905u;
        this.f45102d = interfaceC17574d;
        this.f45103e = interfaceC18813a;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m53076b(C15225c c15225c, AbstractC3485p abstractC3485p, AbstractC3478i abstractC3478i) {
        c15225c.f45102d.mo57378E1(abstractC3485p, abstractC3478i);
        c15225c.f45099a.mo55893b(abstractC3485p, 1);
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ void m53077c(final C15225c c15225c, final AbstractC3485p abstractC3485p, InterfaceC23278j interfaceC23278j, AbstractC3478i abstractC3478i) {
        c15225c.getClass();
        try {
            InterfaceC13865k interfaceC13865k = c15225c.f45101c.get(abstractC3485p.mo15406b());
            if (interfaceC13865k == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC3485p.mo15406b());
                f45098f.warning(str);
                interfaceC23278j.mo15444a(new IllegalArgumentException(str));
            } else {
                final AbstractC3478i abstractC3478iMo49172a = interfaceC13865k.mo49172a(abstractC3478i);
                c15225c.f45103e.mo57449b(new InterfaceC18813a.a() { // from class: hz.b
                    @Override // kz.InterfaceC18813a.a
                    public final Object execute() {
                        return C15225c.m53076b(this.f45095a, abstractC3485p, abstractC3478iMo49172a);
                    }
                });
                interfaceC23278j.mo15444a(null);
            }
        } catch (Exception e11) {
            f45098f.warning("Error scheduling event " + e11.getMessage());
            interfaceC23278j.mo15444a(e11);
        }
    }

    @Override // p282hz.InterfaceC15227e
    /* renamed from: a */
    public void mo53078a(final AbstractC3485p abstractC3485p, final AbstractC3478i abstractC3478i, final InterfaceC23278j interfaceC23278j) {
        this.f45100b.execute(new Runnable() { // from class: hz.a
            @Override // java.lang.Runnable
            public final void run() {
                C15225c.m53077c(this.f45091a, abstractC3485p, interfaceC23278j, abstractC3478i);
            }
        });
    }
}
