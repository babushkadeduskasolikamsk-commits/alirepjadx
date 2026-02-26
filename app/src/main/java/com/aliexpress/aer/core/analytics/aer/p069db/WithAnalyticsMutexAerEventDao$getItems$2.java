package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import io.appmetrica.analytics.impl.C16177c9;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.db.WithAnalyticsMutexAerEventDao$getItems$2", m58029f = "WithAnalyticsMutexAerEventDao.kt", m58030i = {}, m58031l = {C16177c9.f47433J}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class WithAnalyticsMutexAerEventDao$getItems$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends EventEntity>>, Object> {
    final /* synthetic */ int $maxBucketSize;
    final /* synthetic */ int $minBucketSize;
    final /* synthetic */ EventEntity.State $state;
    int label;
    final /* synthetic */ WithAnalyticsMutexAerEventDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithAnalyticsMutexAerEventDao$getItems$2(WithAnalyticsMutexAerEventDao withAnalyticsMutexAerEventDao, EventEntity.State state, int i11, int i12, Continuation<? super WithAnalyticsMutexAerEventDao$getItems$2> continuation) {
        super(1, continuation);
        this.this$0 = withAnalyticsMutexAerEventDao;
        this.$state = state;
        this.$maxBucketSize = i11;
        this.$minBucketSize = i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WithAnalyticsMutexAerEventDao$getItems$2(this.this$0, this.$state, this.$maxBucketSize, this.$minBucketSize, continuation);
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
        AerEventDao aerEventDao = this.this$0.f17022a;
        EventEntity.State state = this.$state;
        int i12 = this.$maxBucketSize;
        int i13 = this.$minBucketSize;
        this.label = 1;
        Object objMo19725f = aerEventDao.mo19725f(state, i12, i13, this);
        return objMo19725f == coroutine_suspended ? coroutine_suspended : objMo19725f;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<EventEntity>> continuation) {
        return ((WithAnalyticsMutexAerEventDao$getItems$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
