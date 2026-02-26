package com.aliexpress.aer.login.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.login.domain.PhoneInitUseCase", m58029f = "PhoneInitUseCase.kt", m58030i = {0, 0, 0, 0}, m58031l = {32, 39, 49, 78}, m58032m = "execute", m58033n = {"processType", "countryNumber", "phoneNumber", "entrySource"}, m58034s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes4.dex */
public final class PhoneInitUseCase$execute$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PhoneInitUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhoneInitUseCase$execute$1(PhoneInitUseCase phoneInitUseCase, Continuation<? super PhoneInitUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = phoneInitUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m23081b(null, null, null, null, this);
    }
}
