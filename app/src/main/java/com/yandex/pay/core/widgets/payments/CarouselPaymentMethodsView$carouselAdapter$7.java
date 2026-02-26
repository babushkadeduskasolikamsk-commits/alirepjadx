package com.yandex.pay.core.widgets.payments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class CarouselPaymentMethodsView$carouselAdapter$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public CarouselPaymentMethodsView$carouselAdapter$7(Object obj) {
        super(0, obj, CarouselPaymentMethodsView.class, "onNewSbpTokenSelected", "onNewSbpTokenSelected()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((CarouselPaymentMethodsView) this.receiver).m48726W1();
    }
}
