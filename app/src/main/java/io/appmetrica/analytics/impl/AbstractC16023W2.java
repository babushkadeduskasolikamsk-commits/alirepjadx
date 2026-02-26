package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.W2 */
/* loaded from: classes6.dex */
public abstract class AbstractC16023W2 {

    /* renamed from: a */
    public final AbstractC16083Ye f46996a;

    /* renamed from: b */
    public final InterfaceC16703xa f46997b;

    public AbstractC16023W2(AbstractC16083Ye abstractC16083Ye, InterfaceC16703xa interfaceC16703xa) {
        this.f46996a = abstractC16083Ye;
        this.f46997b = interfaceC16703xa;
    }

    /* renamed from: a */
    public final boolean m54363a(@NonNull C15954T5 c15954t5, @NonNull InterfaceC15999V2 interfaceC15999V2) {
        Iterator it = ((C15957T8) this.f46996a.mo54245a(c15954t5.f46870d)).f46883a.iterator();
        while (it.hasNext()) {
            if (interfaceC15999V2.mo54151a(it.next(), c15954t5)) {
                return true;
            }
        }
        return false;
    }

    @VisibleForTesting
    /* renamed from: b */
    public final AbstractC16083Ye m54364b() {
        return this.f46996a;
    }

    /* renamed from: a */
    public final InterfaceC16703xa m54362a() {
        return this.f46997b;
    }
}
