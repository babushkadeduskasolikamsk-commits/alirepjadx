package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;

/* renamed from: io.appmetrica.analytics.impl.Sg */
/* loaded from: classes6.dex */
public final class C15941Sg extends AbstractC16534qg {
    public C15941Sg(C16348j5 c16348j5) {
        super(c16348j5);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        this.f48404a.f47968q.m55206b();
        C16064Xj c16064Xj = this.f48404a.f47962k;
        synchronized (c16064Xj) {
            try {
                C15729Jj c15729JjM54452b = c16064Xj.m54452b(c15954t5);
                if (c15729JjM54452b.f46360g) {
                    c15729JjM54452b.f46360g = false;
                    C16137ak c16137ak = c15729JjM54452b.f46355b;
                    c16137ak.m54587a(C16137ak.f47336i, Boolean.FALSE);
                    c16137ak.m54589b();
                }
                if (c16064Xj.f47104h != 1) {
                    c16064Xj.m54451a(c16064Xj.f47103g, c15954t5);
                }
                c16064Xj.f47104h = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return false;
    }
}
