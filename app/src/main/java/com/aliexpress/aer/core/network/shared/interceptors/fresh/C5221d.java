package com.aliexpress.aer.core.network.shared.interceptors.fresh;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.d */
/* loaded from: classes.dex */
public final class C5221d extends AerInterceptor {

    /* renamed from: a */
    public static final C5221d f18102a = new C5221d();

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C5206e c5206e = C5206e.f18077a;
        return chain.mo57730a(chain.mo57731b().m63663i().m63671e((String) c5206e.m21244d().getFirst(), (String) c5206e.m21244d().getSecond()).m63668b());
    }
}
