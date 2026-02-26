package com.yandex.pay.core.mvi.components;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.InterfaceC18448n0;
import q70.InterfaceC20393a;
import q70.InterfaceC20394b;

/* renamed from: com.yandex.pay.core.mvi.components.a */
/* loaded from: classes4.dex */
public final class C13490a {

    /* renamed from: a */
    public final InterfaceC18448n0 f40171a;

    /* renamed from: b */
    public final AbstractC18385i0 f40172b;

    public C13490a(InterfaceC20394b coroutineScopes, InterfaceC20393a coroutineDispatchers) {
        Intrinsics.checkNotNullParameter(coroutineScopes, "coroutineScopes");
        Intrinsics.checkNotNullParameter(coroutineDispatchers, "coroutineDispatchers");
        this.f40171a = coroutineScopes.mo65289a();
        this.f40172b = coroutineDispatchers.getDefault();
    }
}
