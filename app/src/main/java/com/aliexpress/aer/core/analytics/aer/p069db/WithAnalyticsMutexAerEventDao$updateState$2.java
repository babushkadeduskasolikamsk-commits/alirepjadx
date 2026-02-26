package com.aliexpress.aer.core.analytics.aer.p069db;

import com.aliexpress.aer.core.analytics.aer.p069db.EventEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.db.WithAnalyticsMutexAerEventDao$updateState$2", m58029f = "WithAnalyticsMutexAerEventDao.kt", m58030i = {}, m58031l = {39}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class WithAnalyticsMutexAerEventDao$updateState$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ EventEntity.State $fromState;
    final /* synthetic */ EventEntity.State $toState;
    int label;
    final /* synthetic */ WithAnalyticsMutexAerEventDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithAnalyticsMutexAerEventDao$updateState$2(WithAnalyticsMutexAerEventDao withAnalyticsMutexAerEventDao, EventEntity.State state, EventEntity.State state2, Continuation<? super WithAnalyticsMutexAerEventDao$updateState$2> continuation) {
        super(1, continuation);
        this.this$0 = withAnalyticsMutexAerEventDao;
        this.$fromState = state;
        this.$toState = state2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WithAnalyticsMutexAerEventDao$updateState$2(this.this$0, this.$fromState, this.$toState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AerEventDao aerEventDao = this.this$0.f17022a;
            EventEntity.State state = this.$fromState;
            EventEntity.State state2 = this.$toState;
            this.label = 1;
            if (aerEventDao.mo19729j(state, state2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Unit> continuation) {
        return ((WithAnalyticsMutexAerEventDao$updateState$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
