package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.p069db.AerEventDao;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(m57990d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", "", "Lcom/aliexpress/aer/core/analytics/aer/db/EventEntity;"}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.db.AerEventDao_Impl$updateStateToProcessingAndGetEvents$2", m58029f = "AerEventDao_Impl.kt", m58030i = {}, m58031l = {81}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AerEventDao_Impl$updateStateToProcessingAndGetEvents$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends EventEntity>>, Object> {
    final /* synthetic */ int $maxBucketSize;
    final /* synthetic */ int $minBucketSize;
    int label;
    final /* synthetic */ AerEventDao_Impl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerEventDao_Impl$updateStateToProcessingAndGetEvents$2(AerEventDao_Impl aerEventDao_Impl, int i11, int i12, Continuation<? super AerEventDao_Impl$updateStateToProcessingAndGetEvents$2> continuation) {
        super(1, continuation);
        this.this$0 = aerEventDao_Impl;
        this.$maxBucketSize = i11;
        this.$minBucketSize = i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AerEventDao_Impl$updateStateToProcessingAndGetEvents$2(this.this$0, this.$maxBucketSize, this.$minBucketSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends EventEntity>> continuation) {
        return invoke2((Continuation<? super List<EventEntity>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        AerEventDao_Impl aerEventDao_Impl = this.this$0;
        int i12 = this.$maxBucketSize;
        int i13 = this.$minBucketSize;
        this.label = 1;
        Object objM19731b = AerEventDao.DefaultImpls.m19731b(aerEventDao_Impl, i12, i13, this);
        return objM19731b == coroutine_suspended ? coroutine_suspended : objM19731b;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<EventEntity>> continuation) {
        return ((AerEventDao_Impl$updateStateToProcessingAndGetEvents$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
