package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.IReporter;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.wg */
/* loaded from: classes6.dex */
public final class C16684wg extends AbstractC16534qg {

    /* renamed from: b */
    public final IReporter f48826b;

    public C16684wg(@NonNull C16348j5 c16348j5, @NonNull IReporter iReporter) {
        super(c16348j5);
        this.f48826b = iReporter;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        C16555rc c16555rc = (C16555rc) C16555rc.f48474c.get(c15954t5.f46870d);
        HashMap map = new HashMap();
        map.put("type", c16555rc.f48475a);
        map.put("delivery_method", c16555rc.f48476b);
        this.f48826b.reportEvent("crash_saved", map);
        return false;
    }
}
