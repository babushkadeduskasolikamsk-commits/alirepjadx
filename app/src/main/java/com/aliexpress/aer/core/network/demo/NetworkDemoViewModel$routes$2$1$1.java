package com.aliexpress.aer.core.network.demo;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class NetworkDemoViewModel$routes$2$1$1 extends AdaptedFunctionReference implements Function1<String, Unit> {
    public NetworkDemoViewModel$routes$2$1$1(Object obj) {
        super(1, obj, NetworkDemoViewModel.class, "postOkHttpResponseData", "postOkHttpResponseData(Ljava/lang/String;)Lkotlinx/coroutines/Job;", 8);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((NetworkDemoViewModel) this.receiver).m21160Y(p02);
    }
}
