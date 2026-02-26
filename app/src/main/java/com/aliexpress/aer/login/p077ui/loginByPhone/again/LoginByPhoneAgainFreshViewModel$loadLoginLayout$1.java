package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel", m58029f = "LoginByPhoneAgainFreshViewModel.kt", m58030i = {}, m58031l = {107}, m58032m = "loadLoginLayout", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneAgainFreshViewModel$loadLoginLayout$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByPhoneAgainFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainFreshViewModel$loadLoginLayout$1(LoginByPhoneAgainFreshViewModel loginByPhoneAgainFreshViewModel, Continuation<? super LoginByPhoneAgainFreshViewModel$loadLoginLayout$1> continuation) {
        super(continuation);
        this.this$0 = loginByPhoneAgainFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m24307s0(null, this);
    }
}
