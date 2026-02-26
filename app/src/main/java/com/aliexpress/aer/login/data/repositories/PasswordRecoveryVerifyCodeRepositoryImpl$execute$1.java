package com.aliexpress.aer.login.data.repositories;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.data.repositories.PasswordRecoveryVerifyCodeRepositoryImpl", m58029f = "PasswordRecoveryVerifyCodeRepositoryImpl.kt", m58030i = {}, m58031l = {32, 77}, m58032m = "execute", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PasswordRecoveryVerifyCodeRepositoryImpl$execute$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PasswordRecoveryVerifyCodeRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryVerifyCodeRepositoryImpl$execute$1(PasswordRecoveryVerifyCodeRepositoryImpl passwordRecoveryVerifyCodeRepositoryImpl, Continuation<? super PasswordRecoveryVerifyCodeRepositoryImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = passwordRecoveryVerifyCodeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo19465a(null, null, null, null, this);
    }
}
