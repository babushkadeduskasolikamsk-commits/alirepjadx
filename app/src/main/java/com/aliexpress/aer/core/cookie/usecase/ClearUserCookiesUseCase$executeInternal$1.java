package com.aliexpress.aer.core.cookie.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.cookie.usecase.ClearUserCookiesUseCase", m58029f = "ClearUserCookiesUseCase.kt", m58030i = {}, m58031l = {33, 34}, m58032m = "executeInternal$cookie_release", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ClearUserCookiesUseCase$executeInternal$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ClearUserCookiesUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearUserCookiesUseCase$executeInternal$1(ClearUserCookiesUseCase clearUserCookiesUseCase, Continuation<? super ClearUserCookiesUseCase$executeInternal$1> continuation) {
        super(continuation);
        this.this$0 = clearUserCookiesUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20268e(this);
    }
}
