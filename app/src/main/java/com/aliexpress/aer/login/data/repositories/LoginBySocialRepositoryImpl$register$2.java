package com.aliexpress.aer.login.data.repositories;

import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.agoo.control.data.RegisterDO;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl", m58029f = "LoginBySocialRepositoryImpl.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE}, m58032m = RegisterDO.JSON_CMD_REGISTER, m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginBySocialRepositoryImpl$register$2 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginBySocialRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySocialRepositoryImpl$register$2(LoginBySocialRepositoryImpl loginBySocialRepositoryImpl, Continuation<? super LoginBySocialRepositoryImpl$register$2> continuation) {
        super(continuation);
        this.this$0 = loginBySocialRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo22858c(this);
    }
}
