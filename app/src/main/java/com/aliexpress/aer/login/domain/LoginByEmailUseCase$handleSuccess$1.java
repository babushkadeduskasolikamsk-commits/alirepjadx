package com.aliexpress.aer.login.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.LoginByEmailUseCase", m58029f = "LoginByEmailUseCase.kt", m58030i = {0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, m58031l = {164, 168, 171}, m58032m = "handleSuccess", m58033n = {"global", "trackerContext", "global", "trackerContext", "userData", "email", "global", "trackerContext", "userData", "email"}, m58034s = {"L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes4.dex */
public final class LoginByEmailUseCase$handleSuccess$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByEmailUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailUseCase$handleSuccess$1(LoginByEmailUseCase loginByEmailUseCase, Continuation<? super LoginByEmailUseCase$handleSuccess$1> continuation) {
        super(continuation);
        this.this$0 = loginByEmailUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23040d(null, this);
    }
}
