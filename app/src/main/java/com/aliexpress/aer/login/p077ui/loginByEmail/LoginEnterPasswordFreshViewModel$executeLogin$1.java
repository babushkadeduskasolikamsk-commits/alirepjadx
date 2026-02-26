package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshViewModel", m58029f = "LoginEnterPasswordFreshViewModel.kt", m58030i = {0, 1}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH}, m58032m = "executeLogin", m58033n = {"email", "email"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class LoginEnterPasswordFreshViewModel$executeLogin$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginEnterPasswordFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginEnterPasswordFreshViewModel$executeLogin$1(LoginEnterPasswordFreshViewModel loginEnterPasswordFreshViewModel, Continuation<? super LoginEnterPasswordFreshViewModel$executeLogin$1> continuation) {
        super(continuation);
        this.this$0 = loginEnterPasswordFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23670c0(null, null, this);
    }
}
