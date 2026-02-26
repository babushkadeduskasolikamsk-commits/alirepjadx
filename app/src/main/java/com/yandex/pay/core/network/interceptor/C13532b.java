package com.yandex.pay.core.network.interceptor;

import com.yandex.pay.core.network.common.Header;
import f70.C14451a;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;

/* renamed from: com.yandex.pay.core.network.interceptor.b */
/* loaded from: classes4.dex */
public final class C13532b implements InterfaceC19766u {

    /* renamed from: a */
    public final C14451a f40187a;

    public C13532b(C14451a sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.f40187a = sessionId;
    }

    @Override // okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(chain.mo57731b().m63663i().m63667a(Header.SessionId.getValue(), this.f40187a.m50879a()).m63668b());
    }
}
