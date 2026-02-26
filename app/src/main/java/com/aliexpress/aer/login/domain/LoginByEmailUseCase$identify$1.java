package com.aliexpress.aer.login.domain;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.LoginByEmailUseCase", m58029f = "LoginByEmailUseCase.kt", m58030i = {0}, m58031l = {61, 62, UCCore.DELETE_CORE_POLICY_ALL}, m58032m = "identify", m58033n = {"email"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class LoginByEmailUseCase$identify$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByEmailUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailUseCase$identify$1(LoginByEmailUseCase loginByEmailUseCase, Continuation<? super LoginByEmailUseCase$identify$1> continuation) {
        super(continuation);
        this.this$0 = loginByEmailUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23041e(null, null, this);
    }
}
