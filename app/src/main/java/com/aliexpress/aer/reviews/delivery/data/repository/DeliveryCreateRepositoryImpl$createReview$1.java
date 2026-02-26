package com.aliexpress.aer.reviews.delivery.data.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.delivery.data.repository.DeliveryCreateRepositoryImpl", m58029f = "DeliveryCreateRepositoryImpl.kt", m58030i = {}, m58031l = {19, 25}, m58032m = "createReview", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class DeliveryCreateRepositoryImpl$createReview$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ DeliveryCreateRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeliveryCreateRepositoryImpl$createReview$1(DeliveryCreateRepositoryImpl deliveryCreateRepositoryImpl, Continuation<? super DeliveryCreateRepositoryImpl$createReview$1> continuation) {
        super(continuation);
        this.this$0 = deliveryCreateRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27398a(null, this);
    }
}
