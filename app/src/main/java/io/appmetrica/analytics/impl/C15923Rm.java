package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.internal.CounterConfiguration;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.Rm */
/* loaded from: classes6.dex */
public final class C15923Rm {

    /* renamed from: a */
    public final C16154bb f46789a;

    public C15923Rm() {
        this(new C16154bb());
    }

    /* renamed from: a */
    public final C16061Xg m54205a(C15876Pm c15876Pm, C16285gh c16285gh) {
        C15632Fm c15632Fm = c15876Pm.f46693a;
        String str = c15632Fm != null ? (String) WrapUtils.getOrDefault(c15632Fm.f46121a, "") : "";
        byte[] bArrFromModel = this.f46789a.fromModel(c15876Pm);
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(c16285gh.f47799b.getApiKey());
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(bArrFromModel, str, 5891, c16408lfM54012a);
        c16347j4.f46869c = c16285gh.m54888d();
        return new C16061Xg(c16347j4, true, 1, c16347j4.f47946q, new C16285gh(new C16035We(c16285gh.f47798a), new CounterConfiguration(c16285gh.f47799b), c16285gh.f47766f));
    }

    public C15923Rm(C16154bb c16154bb) {
        this.f46789a = c16154bb;
    }
}
