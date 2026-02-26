package com.aliexpress.aer.geo.onBoarding;

import com.aliexpress.aer.geo.repository.InterfaceC5500b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.geo.onBoarding.SelectAddressOnBoardingStepOldNav$prepare$1", m58029f = "SelectAddressOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {41}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class SelectAddressOnBoardingStepOldNav$prepare$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SelectAddressOnBoardingStepOldNav this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectAddressOnBoardingStepOldNav$prepare$1(SelectAddressOnBoardingStepOldNav selectAddressOnBoardingStepOldNav, Continuation<? super SelectAddressOnBoardingStepOldNav$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = selectAddressOnBoardingStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SelectAddressOnBoardingStepOldNav$prepare$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zM57281a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5500b interfaceC5500b = this.this$0.f18832e;
            this.label = 1;
            obj = interfaceC5500b.mo22178a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5500b.a aVar = (InterfaceC5500b.a) obj;
        if (aVar instanceof InterfaceC5500b.a.c) {
            InterfaceC5500b.a.c cVar = (InterfaceC5500b.a.c) aVar;
            zM57281a = this.this$0.f18833f.m57281a(cVar.m22189a().getCountry(), cVar.m22189a().getProvince(), null, cVar.m22189a().getCity(), null, null, null, null, null, null);
        } else {
            zM57281a = false;
        }
        this.this$0.f18834g.mo59406I(Boxing.boxBoolean(zM57281a));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((SelectAddressOnBoardingStepOldNav$prepare$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
