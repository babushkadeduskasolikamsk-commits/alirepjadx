package com.yandex.pay;

import com.yandex.pay.wigets.button.YPayButtonState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@kotlin.Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
final /* synthetic */ class YPayButton$bindWithComponent$1$1 extends FunctionReferenceImpl implements Function1<YPayButtonState, Unit> {
    public YPayButton$bindWithComponent$1$1(Object obj) {
        super(1, obj, YPayButton.class, "render", "render(Lcom/yandex/pay/wigets/button/YPayButtonState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(YPayButtonState yPayButtonState) {
        invoke2(yPayButtonState);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(YPayButtonState p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((YPayButton) this.receiver).m47899i(p02);
    }
}
