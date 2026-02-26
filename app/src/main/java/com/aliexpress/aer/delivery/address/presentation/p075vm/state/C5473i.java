package com.aliexpress.aer.delivery.address.presentation.p075vm.state;

import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* renamed from: com.aliexpress.aer.delivery.address.presentation.vm.state.i */
/* loaded from: classes4.dex */
public final class C5473i implements InterfaceC5477m, InterfaceC5476l {

    /* renamed from: a */
    public final InterfaceC18369w0 f18786a = AbstractC18311i1.m58842a(RequestState.IDLE);

    /* renamed from: b */
    public final InterfaceC18308h1 f18787b = AbstractC18300f.m58811e(mo22091a());

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5476l
    /* renamed from: a */
    public InterfaceC18369w0 mo22091a() {
        return this.f18786a;
    }

    @Override // com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5477m
    public InterfaceC18308h1 getState() {
        return this.f18787b;
    }
}
