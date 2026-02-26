package com.yandex.pay;

import androidx.view.AbstractC2165o0;

/* renamed from: com.yandex.pay.v */
/* loaded from: classes3.dex */
public final class C13785v extends AbstractC2165o0 implements InterfaceC13780q {

    /* renamed from: d */
    public volatile C13781r f41088d;

    @Override // com.yandex.pay.InterfaceC13780q
    /* renamed from: K */
    public void mo48999K(C13781r c13781r) {
        this.f41088d = c13781r;
    }

    @Override // com.yandex.pay.InterfaceC13780q
    /* renamed from: f */
    public void mo49000f() {
        mo48999K(null);
    }

    @Override // com.yandex.pay.InterfaceC13780q
    public C13781r getParams() {
        return this.f41088d;
    }
}
