package com.aliexpress.aer.core.network.shared.interceptors.fresh;

import android.webkit.WebSettings;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.b */
/* loaded from: classes.dex */
public final class C5219b extends AerInterceptor {

    /* renamed from: a */
    public static final C5219b f18100a = new C5219b();

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        String str = (String) C5206e.f18077a.m21244d().getFirst();
        String defaultUserAgent = WebSettings.getDefaultUserAgent(AbstractC8160a.m30717b());
        C19770y.a aVarM63663i = chain.mo57731b().m63663i();
        Intrinsics.checkNotNull(defaultUserAgent);
        return chain.mo57730a(aVarM63663i.m63671e(str, defaultUserAgent).m63668b());
    }
}
