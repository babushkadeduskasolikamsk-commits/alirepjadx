package com.aliexpress.aer.reviews.product.data.additional;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl", m58029f = "PublishAdditionalReviewRepositoryImpl.kt", m58030i = {}, m58031l = {21, C16177c9.f47433J}, m58032m = "publishReview", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class PublishAdditionalReviewRepositoryImpl$publishReview$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PublishAdditionalReviewRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishAdditionalReviewRepositoryImpl$publishReview$1(PublishAdditionalReviewRepositoryImpl publishAdditionalReviewRepositoryImpl, Continuation<? super PublishAdditionalReviewRepositoryImpl$publishReview$1> continuation) {
        super(continuation);
        this.this$0 = publishAdditionalReviewRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo27625a(null, this);
    }
}
