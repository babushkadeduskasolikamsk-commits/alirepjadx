package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import com.aliexpress.aer.core.analytics.aer.InterfaceC4738l;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import pe.AbstractC20164a;
import pe.C20167d;
import pe.C20168e;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$checkEventHasCorrectPvId$1", m58029f = "TrackedEventsStorage.kt", m58030i = {}, m58031l = {82}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class TrackedEventsStorage$checkEventHasCorrectPvId$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC20164a $event;
    Object L$0;
    int label;
    final /* synthetic */ TrackedEventsStorage this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackedEventsStorage$checkEventHasCorrectPvId$1(AbstractC20164a abstractC20164a, TrackedEventsStorage trackedEventsStorage, Continuation<? super TrackedEventsStorage$checkEventHasCorrectPvId$1> continuation) {
        super(2, continuation);
        this.$event = abstractC20164a;
        this.this$0 = trackedEventsStorage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TrackedEventsStorage$checkEventHasCorrectPvId$1(this.$event, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InterfaceC4738l interfaceC4738l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!Intrinsics.areEqual(C20167d.m75821getPageLoadIdimpl(((C20168e) this.$event).m75833getPagerSyTqfU()), this.this$0.m19896n())) {
                InterfaceC4738l interfaceC4738l2 = this.this$0.f17130e;
                TrackedEventsStorage trackedEventsStorage = this.this$0;
                this.L$0 = interfaceC4738l2;
                this.label = 1;
                Object objM19894l = trackedEventsStorage.m19894l(this);
                if (objM19894l == coroutine_suspended) {
                    return coroutine_suspended;
                }
                interfaceC4738l = interfaceC4738l2;
                obj = objM19894l;
            }
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC4738l = (InterfaceC4738l) this.L$0;
        ResultKt.throwOnFailure(obj);
        interfaceC4738l.mo19799h((List) obj, this.this$0.m19896n(), this.this$0.m19895m(), (C20168e) this.$event, this.this$0.f17126a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((TrackedEventsStorage$checkEventHasCorrectPvId$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
