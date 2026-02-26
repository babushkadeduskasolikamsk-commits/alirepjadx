package com.aliexpress.aer.login.p077ui.social;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.social.LoginBySocialViewModel", m58029f = "LoginBySocialViewModel.kt", m58030i = {0, 0, 1, 2}, m58031l = {216, 248, 251}, m58032m = "handleSuccessResult", m58033n = {"global", "trackerContext", "snsLoginInfo", "snsLoginInfo"}, m58034s = {"L$0", "L$1", "L$0", "L$0"})
/* loaded from: classes4.dex */
public final class LoginBySocialViewModel$handleSuccessResult$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginBySocialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySocialViewModel$handleSuccessResult$1(LoginBySocialViewModel loginBySocialViewModel, Continuation<? super LoginBySocialViewModel$handleSuccessResult$1> continuation) {
        super(continuation);
        this.this$0 = loginBySocialViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m25825d0(null, this);
    }
}
