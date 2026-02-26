package com.aliexpress.aer.login.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p764y.C23082f;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.PhoneVerifyLoginUseCase", m58029f = "PhoneVerifyLoginUseCase.kt", m58030i = {0, 3}, m58031l = {37, C23082f.MEDIUM_LIMITED_MAX_APP_NUM, 77, 82}, m58032m = "confirmCode", m58033n = {"params", "params"}, m58034s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class PhoneVerifyLoginUseCase$confirmCode$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhoneVerifyLoginUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneVerifyLoginUseCase$confirmCode$1(PhoneVerifyLoginUseCase phoneVerifyLoginUseCase, Continuation<? super PhoneVerifyLoginUseCase$confirmCode$1> continuation) {
        super(continuation);
        this.this$0 = phoneVerifyLoginUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23100h(null, null, this);
    }
}
