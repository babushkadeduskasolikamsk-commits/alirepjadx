package com.p130vk.api.sdk.okhttp;

import com.p130vk.api.sdk.utils.InterfaceC13370g;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: com.vk.api.sdk.okhttp.g */
/* loaded from: classes5.dex */
public final class C13349g implements InterfaceC19766u {

    /* renamed from: a */
    public final InterfaceC13370g f39761a;

    public C13349g(InterfaceC13370g userAgent) {
        Intrinsics.checkNotNullParameter(userAgent, "userAgent");
        this.f39761a = userAgent;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(chain.mo57731b().m63663i().m63671e("User-Agent", this.f39761a.getUserAgent()).m63668b());
    }
}
