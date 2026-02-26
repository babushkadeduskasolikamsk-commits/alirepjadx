package com.aliexpress.aer.login.data.repositories;

import com.p125uc.webview.export.internal.interfaces.IWaStat;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.data.repositories.LoginByEmailRepositoryImpl", m58029f = "LoginByEmailRepositoryImpl.kt", m58030i = {0, 1}, m58031l = {28, C16177c9.f47436M}, m58032m = "execute", m58033n = {"password", IWaStat.KEY_VERIFY_RESULT}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class LoginByEmailRepositoryImpl$execute$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoginByEmailRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailRepositoryImpl$execute$1(LoginByEmailRepositoryImpl loginByEmailRepositoryImpl, Continuation<? super LoginByEmailRepositoryImpl$execute$1> continuation) {
        super(continuation);
        this.this$0 = loginByEmailRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo22850a(null, null, this);
    }
}
