package com.aliexpress.aer.delivery.address.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.delivery.address.domain.GetAddressByIdUseCase", m58029f = "GetAddressByIdUseCase.kt", m58030i = {0, 0}, m58031l = {20}, m58032m = "execute", m58033n = {"addressStateFlow", "id"}, m58034s = {"L$0", "J$0"})
/* loaded from: classes4.dex */
public final class GetAddressByIdUseCase$execute$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetAddressByIdUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetAddressByIdUseCase$execute$1(GetAddressByIdUseCase getAddressByIdUseCase, Continuation<? super GetAddressByIdUseCase$execute$1> continuation) {
        super(continuation);
        this.this$0 = getAddressByIdUseCase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m21783a(0L, this);
    }
}
