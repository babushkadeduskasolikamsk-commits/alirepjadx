package com.aliexpress.aer.login.domain;

import com.p125uc.webview.export.extension.UCCore;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.PhoneInitUseCase", m58029f = "PhoneInitUseCase.kt", m58030i = {}, m58031l = {91, 120}, m58032m = UCCore.LEGACY_EVENT_INIT, m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PhoneInitUseCase$init$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhoneInitUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneInitUseCase$init$1(PhoneInitUseCase phoneInitUseCase, Continuation<? super PhoneInitUseCase$init$1> continuation) {
        super(continuation);
        this.this$0 = phoneInitUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23082d(null, null, null, null, this);
    }
}
