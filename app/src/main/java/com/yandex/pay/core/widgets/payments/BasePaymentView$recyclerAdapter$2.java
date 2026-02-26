package com.yandex.pay.core.widgets.payments;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import u70.C22054d;

@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class BasePaymentView$recyclerAdapter$2 extends FunctionReferenceImpl implements Function1<C22054d, Unit> {
    public BasePaymentView$recyclerAdapter$2(Object obj) {
        super(1, obj, BasePaymentView.class, "onSbpTokenClick", "onSbpTokenClick-VYYiY6E(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C22054d c22054d) {
        m74299invokeVYYiY6E(c22054d.m70310e());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-VYYiY6E, reason: not valid java name */
    public final void m74299invokeVYYiY6E(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((BasePaymentView) this.receiver).m48709M1(p02);
    }
}
