package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel", m58029f = "LoginByPhoneConfirmFreshViewModel.kt", m58030i = {0, 0, 0}, m58031l = {375}, m58032m = "onValidateCodeSuccess", m58033n = {"countryNumber", "phoneNumber", "authLoginInfo"}, m58034s = {"L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFreshViewModel$onValidateCodeSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByPhoneConfirmFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneConfirmFreshViewModel$onValidateCodeSuccess$1(LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, Continuation<? super LoginByPhoneConfirmFreshViewModel$onValidateCodeSuccess$1> continuation) {
        super(continuation);
        this.this$0 = loginByPhoneConfirmFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m24746L0(null, null, null, this);
    }
}
