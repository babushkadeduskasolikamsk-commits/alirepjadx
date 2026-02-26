package com.aliexpress.aer.notifications.onboarding;

import com.aliexpress.aer.notifications.general.domain.model.BaseNotificationsInfo;
import com.aliexpress.aer.notifications.general.domain.model.ResponseDataWrapper;
import fm.InterfaceC14511a;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$prepare$1", m58029f = "NotificationOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {31}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationOnBoardingStepOldNav$prepare$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationOnBoardingStepOldNav this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationOnBoardingStepOldNav$prepare$1(NotificationOnBoardingStepOldNav notificationOnBoardingStepOldNav, Continuation<? super NotificationOnBoardingStepOldNav$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationOnBoardingStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NotificationOnBoardingStepOldNav$prepare$1 notificationOnBoardingStepOldNav$prepare$1 = new NotificationOnBoardingStepOldNav$prepare$1(this.this$0, continuation);
        notificationOnBoardingStepOldNav$prepare$1.L$0 = obj;
        return notificationOnBoardingStepOldNav$prepare$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotificationOnBoardingStepOldNav notificationOnBoardingStepOldNav;
        Unit unit;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationOnBoardingStepOldNav notificationOnBoardingStepOldNav2 = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                InterfaceC14511a interfaceC14511a = notificationOnBoardingStepOldNav2.f22432e;
                this.L$0 = notificationOnBoardingStepOldNav2;
                this.label = 1;
                Object objMo27205b = interfaceC14511a.mo27205b(this);
                if (objMo27205b == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notificationOnBoardingStepOldNav = notificationOnBoardingStepOldNav2;
                obj = objMo27205b;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                notificationOnBoardingStepOldNav = (NotificationOnBoardingStepOldNav) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ResponseDataWrapper responseDataWrapper = (ResponseDataWrapper) obj;
            if (responseDataWrapper instanceof ResponseDataWrapper.Success) {
                BaseNotificationsInfo info = ((ResponseDataWrapper.Success) responseDataWrapper).getInfo();
                if (info != null) {
                    notificationOnBoardingStepOldNav.f22433f.mo27196b(info);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
            } else {
                if (!(responseDataWrapper instanceof ResponseDataWrapper.OptInCompleted) && !(responseDataWrapper instanceof ResponseDataWrapper.RequestFailed)) {
                    throw new NoWhenBranchMatchedException();
                }
                unit = Unit.INSTANCE;
            }
            Result.m74317constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NotificationOnBoardingStepOldNav$prepare$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
