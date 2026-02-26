package com.aliexpress.aer.login.p077ui.loginByEmail;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailFreshViewModel", m58029f = "BaseLoginByEmailFreshViewModel.kt", m58030i = {}, m58031l = {54, 61}, m58032m = "login", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class BaseLoginByEmailFreshViewModel$login$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BaseLoginByEmailFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoginByEmailFreshViewModel$login$1(BaseLoginByEmailFreshViewModel baseLoginByEmailFreshViewModel, Continuation<? super BaseLoginByEmailFreshViewModel$login$1> continuation) {
        super(continuation);
        this.this$0 = baseLoginByEmailFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23514h0(this);
    }
}
