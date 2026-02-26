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

@Metadata(m57990d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m57991d2 = {"<anonymous>", ""}, m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.WithAnalyticsMutexTrackedEventDao$insertAll$2", m58029f = "WithAnalyticsMutexTrackedEventDao.kt", m58030i = {}, m58031l = {15}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class WithAnalyticsMutexTrackedEventDao$insertAll$2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
    final /* synthetic */ List<C4764g> $events;
    int label;
    final /* synthetic */ WithAnalyticsMutexTrackedEventDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WithAnalyticsMutexTrackedEventDao$insertAll$2(WithAnalyticsMutexTrackedEventDao withAnalyticsMutexTrackedEventDao, List<C4764g> list, Continuation<? super WithAnalyticsMutexTrackedEventDao$insertAll$2> continuation) {
        super(1, continuation);
        this.this$0 = withAnalyticsMutexTrackedEventDao;
        this.$events = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new WithAnalyticsMutexTrackedEventDao$insertAll$2(this.this$0, this.$events, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC4759b interfaceC4759b = this.this$0.f17136b;
            List<C4764g> list = this.$events;
            this.label = 1;
            if (interfaceC4759b.mo19905b(list, this) == coroutine_suspended) {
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
        return ((WithAnalyticsMutexTrackedEventDao$insertAll$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
