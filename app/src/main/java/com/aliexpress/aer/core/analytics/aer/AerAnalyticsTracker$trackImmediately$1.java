package com.aliexpress.aer.core.analytics.aer;

import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4755b;
import java.util.List;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.core.analytics.aer.AerAnalyticsTracker$trackImmediately$1", m58029f = "AerAnalyticsTracker.kt", m58030i = {}, m58031l = {54, 56}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerAnalyticsTracker$trackImmediately$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AbstractC20164a $event;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AerAnalyticsTracker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerAnalyticsTracker$trackImmediately$1(AerAnalyticsTracker aerAnalyticsTracker, AbstractC20164a abstractC20164a, Continuation<? super AerAnalyticsTracker$trackImmediately$1> continuation) {
        super(2, continuation);
        this.this$0 = aerAnalyticsTracker;
        this.$event = abstractC20164a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AerAnalyticsTracker$trackImmediately$1 aerAnalyticsTracker$trackImmediately$1 = new AerAnalyticsTracker$trackImmediately$1(this.this$0, this.$event, continuation);
        aerAnalyticsTracker$trackImmediately$1.L$0 = obj;
        return aerAnalyticsTracker$trackImmediately$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM74317constructorimpl;
        AerAnalyticsTracker aerAnalyticsTracker;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            AerAnalyticsTracker aerAnalyticsTracker2 = this.this$0;
            AbstractC20164a abstractC20164a = this.$event;
            Result.Companion companion2 = Result.INSTANCE;
            InterfaceC4754a interfaceC4754a = aerAnalyticsTracker2.f16989a;
            List listListOf = CollectionsKt.listOf(abstractC20164a);
            this.label = 1;
            if (interfaceC4754a.mo19880b(listListOf, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aerAnalyticsTracker = (AerAnalyticsTracker) this.L$0;
                ResultKt.throwOnFailure(obj);
                aerAnalyticsTracker.m19684m();
                this.this$0.f16991c.m19899q(this.$event);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        objM74317constructorimpl = Result.m74317constructorimpl(Unit.INSTANCE);
        AerAnalyticsTracker aerAnalyticsTracker3 = this.this$0;
        AbstractC20164a abstractC20164a2 = this.$event;
        if (Result.m74320exceptionOrNullimpl(objM74317constructorimpl) != null) {
            InterfaceC4755b interfaceC4755b = aerAnalyticsTracker3.f16990b;
            this.L$0 = aerAnalyticsTracker3;
            this.label = 2;
            if (interfaceC4755b.mo19872b(abstractC20164a2, this) != coroutine_suspended) {
                aerAnalyticsTracker = aerAnalyticsTracker3;
                aerAnalyticsTracker.m19684m();
            }
            return coroutine_suspended;
        }
        this.this$0.f16991c.m19899q(this.$event);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerAnalyticsTracker$trackImmediately$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
