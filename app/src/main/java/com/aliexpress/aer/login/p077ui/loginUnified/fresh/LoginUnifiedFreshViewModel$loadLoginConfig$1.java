package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel", m58029f = "LoginUnifiedFreshViewModel.kt", m58030i = {}, m58031l = {165}, m58032m = "loadLoginConfig", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginUnifiedFreshViewModel$loadLoginConfig$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginUnifiedFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginUnifiedFreshViewModel$loadLoginConfig$1(LoginUnifiedFreshViewModel loginUnifiedFreshViewModel, Continuation<? super LoginUnifiedFreshViewModel$loadLoginConfig$1> continuation) {
        super(continuation);
        this.this$0 = loginUnifiedFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m25165r0(this);
    }
}
