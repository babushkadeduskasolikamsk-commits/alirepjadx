package com.aliexpress.aer.geo.onBoarding;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav$start$1", m58029f = "SelectAddressOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {65, 68}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SelectAddressOnBoardingStepOldNav$start$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SelectAddressOnBoardingStepOldNav this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectAddressOnBoardingStepOldNav$start$1(SelectAddressOnBoardingStepOldNav selectAddressOnBoardingStepOldNav, Continuation<? super SelectAddressOnBoardingStepOldNav$start$1> continuation) {
        super(2, continuation);
        this.this$0 = selectAddressOnBoardingStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectAddressOnBoardingStepOldNav$start$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r5 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L47
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L32
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav r5 = r4.this$0
            kotlinx.coroutines.v1 r5 = com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav.m22152j(r5)
            if (r5 == 0) goto L32
            r4.label = r3
            java.lang.Object r5 = r5.mo58242S(r4)
            if (r5 != r0) goto L32
            goto L46
        L32:
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav r5 = r4.this$0
            r1 = 0
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav.m22156n(r5, r1)
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav r5 = r4.this$0
            kotlinx.coroutines.w r5 = com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav.m22154l(r5)
            r4.label = r2
            java.lang.Object r5 = r5.mo59218k(r4)
            if (r5 != r0) goto L47
        L46:
            return r0
        L47:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L59
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav r5 = r4.this$0
            androidx.fragment.app.FragmentActivity r0 = com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav.m22151i(r5)
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav.m22155m(r5, r0)
            goto L5f
        L59:
            com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav r5 = r4.this$0
            r0 = 0
            r5.mo22134c(r0)
        L5f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((SelectAddressOnBoardingStepOldNav$start$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
