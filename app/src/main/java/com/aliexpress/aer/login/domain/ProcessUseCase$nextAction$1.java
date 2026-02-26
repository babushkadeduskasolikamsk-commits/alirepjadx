package com.aliexpress.aer.login.domain;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p502q.InterfaceC20330q;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.ProcessUseCase", m58029f = "ProcessUseCase.kt", m58030i = {}, m58031l = {47, 59, 61, InterfaceC20330q.FROM_UC_WEBVIEW_E, 73, 87, 89, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET}, m58032m = "nextAction", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ProcessUseCase$nextAction$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ProcessUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessUseCase$nextAction$1(ProcessUseCase processUseCase, Continuation<? super ProcessUseCase$nextAction$1> continuation) {
        super(continuation);
        this.this$0 = processUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23132v(null, this);
    }
}
