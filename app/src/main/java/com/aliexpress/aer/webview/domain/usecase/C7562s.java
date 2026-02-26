package com.aliexpress.aer.webview.domain.usecase;

import ao.C3077a;
import kotlin.jvm.internal.Intrinsics;
import p298ih.C15393a;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.s */
/* loaded from: classes4.dex */
public final class C7562s {

    /* renamed from: a */
    public final C3077a f23437a;

    public C7562s(C3077a debugSettingsRepository) {
        Intrinsics.checkNotNullParameter(debugSettingsRepository, "debugSettingsRepository");
        this.f23437a = debugSettingsRepository;
    }

    /* renamed from: a */
    public final String m28626a(String sourceUrl) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        return C15393a.f45476b.m53460c(sourceUrl);
    }
}
