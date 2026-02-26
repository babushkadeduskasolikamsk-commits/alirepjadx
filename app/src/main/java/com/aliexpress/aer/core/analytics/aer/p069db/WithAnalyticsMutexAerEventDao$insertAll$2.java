package com.aliexpress.aer.core.analytics.aer.p069db;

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

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.db.WithAnalyticsMutexAerEventDao$insertAll$2", m58029f = "WithAnalyticsMutexAerEventDao.kt", m58030i = {}, m58031l = {C16177c9.f47435L}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class WithAnalyticsMutexAerEventDao$insertAll$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ List<EventEntity> $items;
    int label;
    final /* synthetic */ WithAnalyticsMutexAerEventDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithAnalyticsMutexAerEventDao$insertAll$2(WithAnalyticsMutexAerEventDao withAnalyticsMutexAerEventDao, List<EventEntity> list, Continuation<? super WithAnalyticsMutexAerEventDao$insertAll$2> continuation) {
        super(1, continuation);
        this.this$0 = withAnalyticsMutexAerEventDao;
        this.$items = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WithAnalyticsMutexAerEventDao$insertAll$2(this.this$0, this.$items, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AerEventDao aerEventDao = this.this$0.f17022a;
            List<EventEntity> list = this.$items;
            this.label = 1;
            if (aerEventDao.mo19721b(list, this) == coroutine_suspended) {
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
        return ((WithAnalyticsMutexAerEventDao$insertAll$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
