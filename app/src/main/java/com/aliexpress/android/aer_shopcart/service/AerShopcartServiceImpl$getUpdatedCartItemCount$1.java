package com.aliexpress.android.aer_shopcart.service;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.android.aer_shopcart.service.AerShopcartServiceImpl", m58029f = "AerShopcartServiceImpl.kt", m58030i = {}, m58031l = {66}, m58032m = "getUpdatedCartItemCount-IoAF18A", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerShopcartServiceImpl$getUpdatedCartItemCount$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AerShopcartServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerShopcartServiceImpl$getUpdatedCartItemCount$1(AerShopcartServiceImpl aerShopcartServiceImpl, Continuation<? super AerShopcartServiceImpl$getUpdatedCartItemCount$1> continuation) {
        super(continuation);
        this.this$0 = aerShopcartServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM74275getUpdatedCartItemCountIoAF18A = this.this$0.m74275getUpdatedCartItemCountIoAF18A(this);
        return objM74275getUpdatedCartItemCountIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM74275getUpdatedCartItemCountIoAF18A : Result.m74316boximpl(objM74275getUpdatedCartItemCountIoAF18A);
    }
}
