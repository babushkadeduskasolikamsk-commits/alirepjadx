package com.aliexpress.aer.core.analytics.aer;

import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$forceTrackEvents$1", m58029f = "AerAnalyticsTracker.kt", m58030i = {}, m58031l = {65}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerAnalyticsTracker$forceTrackEvents$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $sendTrigger;
    int label;
    final /* synthetic */ AerAnalyticsTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerAnalyticsTracker$forceTrackEvents$1(AerAnalyticsTracker aerAnalyticsTracker, String str, Continuation<? super AerAnalyticsTracker$forceTrackEvents$1> continuation) {
        super(2, continuation);
        this.this$0 = aerAnalyticsTracker;
        this.$sendTrigger = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerAnalyticsTracker$forceTrackEvents$1(this.this$0, this.$sendTrigger, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC4755b interfaceC4755b = this.this$0.f16990b;
            this.label = 1;
            obj = interfaceC4755b.mo19871a(1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.m19683l((List) obj, this.$sendTrigger);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerAnalyticsTracker$forceTrackEvents$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
