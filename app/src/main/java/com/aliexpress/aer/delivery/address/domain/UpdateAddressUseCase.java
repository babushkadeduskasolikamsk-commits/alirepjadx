package com.aliexpress.aer.delivery.address.domain;

import com.aliexpress.aer.delivery.address.domain.model.Address;
import com.aliexpress.aer.delivery.address.presentation.p075vm.state.InterfaceC5476l;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.InterfaceC18367v0;

/* loaded from: classes4.dex */
public final class UpdateAddressUseCase {

    /* renamed from: a */
    public final InterfaceC5391k f18551a;

    /* renamed from: b */
    public final InterfaceC5476l f18552b;

    /* renamed from: c */
    public final InterfaceC18367v0 f18553c;

    /* renamed from: d */
    public final InterfaceC18448n0 f18554d;

    /* renamed from: e */
    public InterfaceC18512v1 f18555e;

    /* renamed from: com.aliexpress.aer.delivery.address.domain.UpdateAddressUseCase$a */
    public static final class C5380a {

        /* renamed from: a */
        public final InterfaceC5391k f18556a;

        /* renamed from: b */
        public final InterfaceC5476l f18557b;

        /* renamed from: c */
        public final InterfaceC18367v0 f18558c;

        public C5380a(InterfaceC5391k repository, InterfaceC5476l stateConsumer, InterfaceC18367v0 result) {
            Intrinsics.checkNotNullParameter(repository, "repository");
            Intrinsics.checkNotNullParameter(stateConsumer, "stateConsumer");
            Intrinsics.checkNotNullParameter(result, "result");
            this.f18556a = repository;
            this.f18557b = stateConsumer;
            this.f18558c = result;
        }

        /* renamed from: a */
        public final UpdateAddressUseCase m21797a(InterfaceC18448n0 coroutineScope) {
            Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
            return new UpdateAddressUseCase(this.f18556a, this.f18557b, this.f18558c, coroutineScope);
        }
    }

    public UpdateAddressUseCase(InterfaceC5391k repository, InterfaceC5476l stateConsumer, InterfaceC18367v0 result, InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(stateConsumer, "stateConsumer");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f18551a = repository;
        this.f18552b = stateConsumer;
        this.f18553c = result;
        this.f18554d = coroutineScope;
    }

    /* renamed from: d */
    public final void m21796d(long j11, Address address) {
        Intrinsics.checkNotNullParameter(address, "address");
        InterfaceC18512v1 interfaceC18512v1 = this.f18555e;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f18555e = AbstractC18431j.m59116d(this.f18554d, C18527z0.m59437b(), null, new UpdateAddressUseCase$execute$1(this, j11, address, null), 2, null);
    }
}
