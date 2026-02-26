package com.aliexpress.aer.core.network.shared.interceptors.fresh;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.common.MtopHeaders;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.a */
/* loaded from: classes.dex */
public final class C5214a extends AerInterceptor {

    /* renamed from: a */
    public static final C5214a f18085a = new C5214a();

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y c19770yMo57731b = chain.mo57731b();
        C19770y.a aVarM63663i = c19770yMo57731b.m63663i();
        String strM63262b = c19770yMo57731b.m63660f().m63262b("x-reqbiz-ext");
        aVarM63663i.m63675i("x-reqbiz-ext");
        for (Map.Entry entry : MtopHeaders.f18060a.m21218g(c19770yMo57731b.m63666l(), strM63262b).entrySet()) {
            aVarM63663i.m63671e((String) entry.getKey(), (String) entry.getValue());
        }
        return chain.mo57730a(aVarM63663i.m63668b());
    }
}
