package com.yandex.pay.core.widgets.payments;

import android.support.v4.media.AbstractC0272a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import u70.AbstractC22053c;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class BasePaymentView$recyclerAdapter$1 extends FunctionReferenceImpl implements Function1<AbstractC22053c, Unit> {
    public BasePaymentView$recyclerAdapter$1(Object obj) {
        super(1, obj, BasePaymentView.class, "onCardClick", "onCardClick(Lcom/yandex/pay/core/widgets/payments/contracts/UserCardInfo$Id;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC22053c abstractC22053c) {
        AbstractC0272a.m854a(abstractC22053c);
        invoke2((AbstractC22053c) null);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC22053c p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((BasePaymentView) this.receiver).m48708L1(p02);
    }
}
