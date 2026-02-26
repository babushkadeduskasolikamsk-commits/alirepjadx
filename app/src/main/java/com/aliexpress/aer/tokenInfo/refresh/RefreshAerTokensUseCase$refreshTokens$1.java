package com.aliexpress.aer.tokenInfo.refresh;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase", m58029f = "RefreshAerTokensUseCase.kt", m58030i = {0}, m58031l = {UCCore.DELETE_CORE_POLICY_ALL, 69, 79}, m58032m = "refreshTokens", m58033n = {"tokens"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class RefreshAerTokensUseCase$refreshTokens$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RefreshAerTokensUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshAerTokensUseCase$refreshTokens$1(RefreshAerTokensUseCase refreshAerTokensUseCase, Continuation<? super RefreshAerTokensUseCase$refreshTokens$1> continuation) {
        super(continuation);
        this.this$0 = refreshAerTokensUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m28450j(null, this);
    }
}
