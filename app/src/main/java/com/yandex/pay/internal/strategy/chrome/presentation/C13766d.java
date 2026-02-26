package com.yandex.pay.internal.strategy.chrome.presentation;

import androidx.view.C2155j0;
import com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel;
import dagger.internal.C13998d;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.d */
/* loaded from: classes4.dex */
public final class C13766d implements ChromeTabActivityViewModel.InterfaceC13754b {

    /* renamed from: a */
    public final C13765c f41051a;

    public C13766d(C13765c c13765c) {
        this.f41051a = c13765c;
    }

    /* renamed from: c */
    public static InterfaceC14000f m48977c(C13765c c13765c) {
        return C13998d.m49562a(new C13766d(c13765c));
    }

    @Override // com.yandex.pay.core.p133di.viewmodel.InterfaceC13481a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ChromeTabActivityViewModel mo47974a(C2155j0 c2155j0) {
        return this.f41051a.m48976b(c2155j0);
    }
}
