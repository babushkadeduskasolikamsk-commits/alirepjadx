package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class LoginByPhoneConfirmFragment$onActivityCreated$1 extends FunctionReferenceImpl implements Function1<CharSequence, Unit> {
    public LoginByPhoneConfirmFragment$onActivityCreated$1(Object obj) {
        super(1, obj, LoginByPhoneConfirmViewModel.class, "onCodeChanged", "onCodeChanged(Ljava/lang/CharSequence;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(CharSequence charSequence) {
        invoke2(charSequence);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(CharSequence p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((LoginByPhoneConfirmViewModel) this.receiver).m24849P0(p02);
    }
}
