package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"", "Lcom/aliexpress/aer/core/analytics/aer/trackedEventsStorage/g;", "<anonymous>", "()Ljava/util/List;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.WithAnalyticsMutexTrackedEventDao$getEvents$2", m58029f = "WithAnalyticsMutexTrackedEventDao.kt", m58030i = {}, m58031l = {11}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class WithAnalyticsMutexTrackedEventDao$getEvents$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends C4764g>>, Object> {
    final /* synthetic */ int $limit;
    int label;
    final /* synthetic */ WithAnalyticsMutexTrackedEventDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithAnalyticsMutexTrackedEventDao$getEvents$2(WithAnalyticsMutexTrackedEventDao withAnalyticsMutexTrackedEventDao, int i11, Continuation<? super WithAnalyticsMutexTrackedEventDao$getEvents$2> continuation) {
        super(1, continuation);
        this.this$0 = withAnalyticsMutexTrackedEventDao;
        this.$limit = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WithAnalyticsMutexTrackedEventDao$getEvents$2(this.this$0, this.$limit, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends C4764g>> continuation) {
        return invoke2((Continuation<? super List<C4764g>>) continuation);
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
        InterfaceC4759b interfaceC4759b = this.this$0.f17136b;
        int i12 = this.$limit;
        this.label = 1;
        Object objMo19904a = interfaceC4759b.mo19904a(i12, this);
        return objMo19904a == coroutine_suspended ? coroutine_suspended : objMo19904a;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<C4764g>> continuation) {
        return ((WithAnalyticsMutexTrackedEventDao$getEvents$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
