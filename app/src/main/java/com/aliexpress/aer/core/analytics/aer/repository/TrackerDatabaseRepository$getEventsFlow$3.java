package com.aliexpress.aer.core.analytics.aer.repository;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.InterfaceC18297e;

@Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m57991d2 = {"Lpe/a;", "E", "Lkotlinx/coroutines/flow/e;", "", "", "it", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;Ljava/lang/Throwable;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.repository.TrackerDatabaseRepository$getEventsFlow$3", m58029f = "TrackerDatabaseRepository.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class TrackerDatabaseRepository$getEventsFlow$3 extends SuspendLambda implements Function3<InterfaceC18297e, Throwable, Continuation<? super Unit>, Object> {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TrackerDatabaseRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackerDatabaseRepository$getEventsFlow$3(TrackerDatabaseRepository trackerDatabaseRepository, Continuation<? super TrackerDatabaseRepository$getEventsFlow$3> continuation) {
        super(3, continuation);
        this.this$0 = trackerDatabaseRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.m19876i((Throwable) this.L$0);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(InterfaceC18297e interfaceC18297e, Throwable th2, Continuation<? super Unit> continuation) {
        TrackerDatabaseRepository$getEventsFlow$3 trackerDatabaseRepository$getEventsFlow$3 = new TrackerDatabaseRepository$getEventsFlow$3(this.this$0, continuation);
        trackerDatabaseRepository$getEventsFlow$3.L$0 = th2;
        return trackerDatabaseRepository$getEventsFlow$3.invokeSuspend(Unit.INSTANCE);
    }
}
