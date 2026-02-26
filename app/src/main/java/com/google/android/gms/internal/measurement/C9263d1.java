package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: com.google.android.gms.internal.measurement.d1 */
/* loaded from: classes5.dex */
public final class C9263d1 {

    /* renamed from: a */
    public final C9468p3 f28978a;

    /* renamed from: b */
    public C9486q4 f28979b;

    /* renamed from: c */
    public final C9244c f28980c;

    /* renamed from: d */
    public final C9548tf f28981d;

    public C9263d1() {
        C9468p3 c9468p3 = new C9468p3();
        this.f28978a = c9468p3;
        this.f28979b = c9468p3.f29240b.m35422c();
        this.f28980c = new C9244c();
        this.f28981d = new C9548tf();
        c9468p3.f29242d.m35583a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.d0
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f28977a.m34842g();
            }
        });
        c9468p3.f29242d.m35583a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new C9524s8(this.f28931a.f28980c);
            }
        });
    }

    /* renamed from: a */
    public final void m34836a(String str, Callable callable) {
        this.f28978a.f29242d.m35583a(str, callable);
    }

    /* renamed from: b */
    public final boolean m34837b(C9227b c9227b) throws zzd {
        try {
            C9244c c9244c = this.f28980c;
            c9244c.m34793b(c9227b);
            this.f28978a.f29241c.m35424e("runtime.counter", new C9362j(Double.valueOf(0.0d)));
            this.f28981d.m35613b(this.f28979b.m35422c(), c9244c);
            if (m34838c()) {
                return true;
            }
            return m34839d();
        } catch (Throwable th2) {
            throw new zzd(th2);
        }
    }

    /* renamed from: c */
    public final boolean m34838c() {
        C9244c c9244c = this.f28980c;
        return !c9244c.m34794c().equals(c9244c.m34792a());
    }

    /* renamed from: d */
    public final boolean m34839d() {
        return !this.f28980c.m34797f().isEmpty();
    }

    /* renamed from: e */
    public final C9244c m34840e() {
        return this.f28980c;
    }

    /* renamed from: f */
    public final void m34841f(C9540t7 c9540t7) {
        AbstractC9379k abstractC9379k;
        try {
            C9468p3 c9468p3 = this.f28978a;
            this.f28979b = c9468p3.f29240b.m35422c();
            if (c9468p3.m35393a(this.f28979b, (C9605x7[]) c9540t7.m35601C().toArray(new C9605x7[0])) instanceof C9329h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (C9489q7 c9489q7 : c9540t7.m35602D().m35322C()) {
                List listM35431D = c9489q7.m35431D();
                String strM35430C = c9489q7.m35430C();
                Iterator it = listM35431D.iterator();
                while (it.hasNext()) {
                    InterfaceC9498r interfaceC9498rM35393a = c9468p3.m35393a(this.f28979b, (C9605x7) it.next());
                    if (!(interfaceC9498rM35393a instanceof C9447o)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    C9486q4 c9486q4 = this.f28979b;
                    if (c9486q4.m35423d(strM35430C)) {
                        InterfaceC9498r interfaceC9498rM35427h = c9486q4.m35427h(strM35430C);
                        if (!(interfaceC9498rM35427h instanceof AbstractC9379k)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strM35430C)));
                        }
                        abstractC9379k = (AbstractC9379k) interfaceC9498rM35427h;
                    } else {
                        abstractC9379k = null;
                    }
                    if (abstractC9379k == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strM35430C)));
                    }
                    abstractC9379k.mo34726a(this.f28979b, Collections.singletonList(interfaceC9498rM35393a));
                }
            }
        } catch (Throwable th2) {
            throw new zzd(th2);
        }
    }

    /* renamed from: g */
    public final /* synthetic */ AbstractC9379k m34842g() {
        return new C9480pf(this.f28981d);
    }
}
