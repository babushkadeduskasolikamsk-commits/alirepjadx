package com.aliexpress.aer.login.data.repositories;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.data.repositories.LoginBySocialRepositoryImpl", m58029f = "LoginBySocialRepositoryImpl.kt", m58030i = {2, 3}, m58031l = {43, 74, 88, 95}, m58032m = "execute", m58033n = {IWaStat.KEY_VERIFY_RESULT, IWaStat.KEY_VERIFY_RESULT}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class LoginBySocialRepositoryImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginBySocialRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySocialRepositoryImpl$execute$1(LoginBySocialRepositoryImpl loginBySocialRepositoryImpl, Continuation<? super LoginBySocialRepositoryImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loginBySocialRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo22856a(null, null, this);
    }
}
