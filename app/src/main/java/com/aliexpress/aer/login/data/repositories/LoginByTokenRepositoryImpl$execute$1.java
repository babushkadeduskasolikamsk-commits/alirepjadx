package com.aliexpress.aer.login.data.repositories;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.data.repositories.LoginByTokenRepositoryImpl", m58029f = "LoginByTokenRepositoryImpl.kt", m58030i = {1}, m58031l = {23, 33}, m58032m = "execute", m58033n = {IWaStat.KEY_VERIFY_RESULT}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class LoginByTokenRepositoryImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByTokenRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByTokenRepositoryImpl$execute$1(LoginByTokenRepositoryImpl loginByTokenRepositoryImpl, Continuation<? super LoginByTokenRepositoryImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loginByTokenRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo22867a(null, this);
    }
}
