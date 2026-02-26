package com.aliexpress.aer.core.cookie.usecase;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.cookie.usecase.LoadChinaCookiesAndSetUseCase", m58029f = "LoadChinaCookiesAndSetUseCase.kt", m58030i = {0}, m58031l = {74}, m58032m = "setCookies", m58033n = {"domainsMap"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class LoadChinaCookiesAndSetUseCase$setCookies$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadChinaCookiesAndSetUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadChinaCookiesAndSetUseCase$setCookies$1(LoadChinaCookiesAndSetUseCase loadChinaCookiesAndSetUseCase, Continuation<? super LoadChinaCookiesAndSetUseCase$setCookies$1> continuation) {
        super(continuation);
        this.this$0 = loadChinaCookiesAndSetUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m20281j(null, this);
    }
}
