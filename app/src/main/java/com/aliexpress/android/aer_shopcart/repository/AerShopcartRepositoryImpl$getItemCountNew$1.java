package com.aliexpress.android.aer_shopcart.repository;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.android.aer_shopcart.repository.AerShopcartRepositoryImpl", m58029f = "AerShopcartRepositoryImpl.kt", m58030i = {}, m58031l = {26}, m58032m = "getItemCountNew-IoAF18A", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AerShopcartRepositoryImpl$getItemCountNew$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AerShopcartRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerShopcartRepositoryImpl$getItemCountNew$1(AerShopcartRepositoryImpl aerShopcartRepositoryImpl, Continuation<? super AerShopcartRepositoryImpl$getItemCountNew$1> continuation) {
        super(continuation);
        this.this$0 = aerShopcartRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM29088d = this.this$0.m29088d(this);
        return objM29088d == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM29088d : Result.m74316boximpl(objM29088d);
    }
}
