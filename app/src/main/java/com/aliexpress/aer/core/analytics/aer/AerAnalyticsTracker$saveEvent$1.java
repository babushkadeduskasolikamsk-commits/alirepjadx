package com.aliexpress.aer.core.analytics.aer;

import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import pe.AbstractC20164a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$saveEvent$1", m58029f = "AerAnalyticsTracker.kt", m58030i = {}, m58031l = {98}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerAnalyticsTracker$saveEvent$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC20164a $event;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AerAnalyticsTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerAnalyticsTracker$saveEvent$1(AerAnalyticsTracker aerAnalyticsTracker, AbstractC20164a abstractC20164a, Continuation<? super AerAnalyticsTracker$saveEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = aerAnalyticsTracker;
        this.$event = abstractC20164a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AerAnalyticsTracker$saveEvent$1 aerAnalyticsTracker$saveEvent$1 = new AerAnalyticsTracker$saveEvent$1(this.this$0, this.$event, continuation);
        aerAnalyticsTracker$saveEvent$1.L$0 = obj;
        return aerAnalyticsTracker$saveEvent$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM74317constructorimpl;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                AerAnalyticsTracker aerAnalyticsTracker = this.this$0;
                AbstractC20164a abstractC20164a = this.$event;
                Result.Companion companion = Result.INSTANCE;
                InterfaceC4755b interfaceC4755b = aerAnalyticsTracker.f16990b;
                this.label = 1;
                if (interfaceC4755b.mo19872b(abstractC20164a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        AerAnalyticsTracker aerAnalyticsTracker2 = this.this$0;
        AbstractC20164a abstractC20164a2 = this.$event;
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            aerAnalyticsTracker2.m19683l(CollectionsKt.listOf(abstractC20164a2), "saveError");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerAnalyticsTracker$saveEvent$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
