package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.H4 */
/* loaded from: classes6.dex */
public final class C15664H4 extends AbstractC15689I4 {
    public C15664H4(@NonNull C15871Ph c15871Ph) {
        super(c15871Ph);
    }

    /* renamed from: a */
    public final void m53843a(@NonNull EnumC15935Sa enumC15935Sa, @NonNull List<AbstractC16534qg> list) {
        if (!AbstractC16577s9.f48550g.contains(enumC15935Sa)) {
            list.add(this.f46231a.f46685s);
        }
        if (AbstractC16577s9.f48545b.contains(enumC15935Sa)) {
            return;
        }
        list.add(this.f46231a.f46669c);
    }
}
