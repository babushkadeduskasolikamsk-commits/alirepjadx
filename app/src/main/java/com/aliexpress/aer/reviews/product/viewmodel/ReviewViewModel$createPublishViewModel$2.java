package com.aliexpress.aer.reviews.product.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import p193en.InterfaceC14274a;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ReviewViewModel$createPublishViewModel$2 extends FunctionReferenceImpl implements Function1<InterfaceC14274a, Unit> {
    public ReviewViewModel$createPublishViewModel$2(Object obj) {
        super(1, obj, ReviewViewModel.class, "sendEffect", "sendEffect(Lcom/aliexpress/aer/reviews/product/viewmodel/data/Effect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC14274a interfaceC14274a) {
        invoke2(interfaceC14274a);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC14274a p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((ReviewViewModel) this.receiver).m27951z0(p02);
    }
}
