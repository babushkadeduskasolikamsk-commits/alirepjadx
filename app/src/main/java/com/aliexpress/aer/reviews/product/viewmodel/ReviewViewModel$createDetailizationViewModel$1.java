package com.aliexpress.aer.reviews.product.viewmodel;

import com.aliexpress.aer.reviews.product.usecase.InterfaceC7356a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class ReviewViewModel$createDetailizationViewModel$1 extends FunctionReferenceImpl implements Function1<InterfaceC7356a, Unit> {
    public ReviewViewModel$createDetailizationViewModel$1(Object obj) {
        super(1, obj, ReviewViewModel.class, "sendBizEvent", "sendBizEvent(Lcom/aliexpress/aer/reviews/product/usecase/BizEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC7356a interfaceC7356a) {
        invoke2(interfaceC7356a);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC7356a p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((ReviewViewModel) this.receiver).m27949x0(p02);
    }
}
