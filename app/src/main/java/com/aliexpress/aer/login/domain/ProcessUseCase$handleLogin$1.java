package com.aliexpress.aer.login.domain;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.ProcessUseCase", m58029f = "ProcessUseCase.kt", m58030i = {0, 0, 1, 1, 1}, m58031l = {383, 385, SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY}, m58032m = "handleLogin", m58033n = {"global", "trackerContext", "global", "trackerContext", "userData"}, m58034s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
/* loaded from: classes4.dex */
public final class ProcessUseCase$handleLogin$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProcessUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessUseCase$handleLogin$1(ProcessUseCase processUseCase, Continuation<? super ProcessUseCase$handleLogin$1> continuation) {
        super(continuation);
        this.this$0 = processUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23125k(null, this);
    }
}
