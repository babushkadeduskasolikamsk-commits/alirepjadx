package com.aliexpress.aer.webview.domain.usecase;

import com.aliexpress.aer.core.cookie.C4855e;
import kotlin.jvm.internal.Intrinsics;
import pg.InterfaceC20182a;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.u */
/* loaded from: classes4.dex */
public final class C7564u {

    /* renamed from: a */
    public final InterfaceC20182a f23440a;

    public C7564u(InterfaceC20182a mixerSettingsStorage) {
        Intrinsics.checkNotNullParameter(mixerSettingsStorage, "mixerSettingsStorage");
        this.f23440a = mixerSettingsStorage;
    }

    /* renamed from: a */
    public final void m28628a(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        String strMo64656b = this.f23440a.mo64656b();
        if (strMo64656b != null) {
            C4855e.f17346a.m20250g().m20232n(url, "aer_abid=" + strMo64656b);
        }
    }
}
