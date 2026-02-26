package com.aliexpress.aer.login.domain;

import com.taobao.agoo.control.data.RegisterDO;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.LoginBySnsUseCase", m58029f = "LoginBySnsUseCase.kt", m58030i = {}, m58031l = {78, 77}, m58032m = RegisterDO.JSON_CMD_REGISTER, m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginBySnsUseCase$register$2 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginBySnsUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySnsUseCase$register$2(LoginBySnsUseCase loginBySnsUseCase, Continuation<? super LoginBySnsUseCase$register$2> continuation) {
        super(continuation);
        this.this$0 = loginBySnsUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23064o(this);
    }
}
