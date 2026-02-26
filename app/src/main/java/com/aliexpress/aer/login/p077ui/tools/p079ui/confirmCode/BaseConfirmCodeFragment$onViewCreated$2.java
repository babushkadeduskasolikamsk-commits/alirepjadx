package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class BaseConfirmCodeFragment$onViewCreated$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public BaseConfirmCodeFragment$onViewCreated$2(Object obj) {
        super(1, obj, BaseConfirmCodeViewModel.class, "onCodeChanged", "onCodeChanged(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((BaseConfirmCodeViewModel) this.receiver).m26069p0(p02);
    }
}
