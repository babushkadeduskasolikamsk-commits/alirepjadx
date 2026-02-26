package com.aliexpress.aer.login.domain;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.LoginByEmailUseCase", m58029f = "LoginByEmailUseCase.kt", m58030i = {0, 1, 4, 6}, m58031l = {73, 84, 96, 98, 108, 110, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR}, m58032m = "handleNextAction", m58033n = {"email", "phone", "email", "email"}, m58034s = {"L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes4.dex */
public final class LoginByEmailUseCase$handleNextAction$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByEmailUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailUseCase$handleNextAction$1(LoginByEmailUseCase loginByEmailUseCase, Continuation<? super LoginByEmailUseCase$handleNextAction$1> continuation) {
        super(continuation);
        this.this$0 = loginByEmailUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23039c(null, this);
    }
}
