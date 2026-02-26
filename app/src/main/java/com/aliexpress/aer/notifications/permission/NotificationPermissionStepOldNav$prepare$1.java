package com.aliexpress.aer.notifications.permission;

import com.aliexpress.aer.notifications.general.domain.model.ResponseDataWrapper;
import jm.InterfaceC17528a;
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
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$prepare$1", m58029f = "NotificationPermissionStepOldNav.kt", m58030i = {}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationPermissionStepOldNav$prepare$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationPermissionStepOldNav this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPermissionStepOldNav$prepare$1(NotificationPermissionStepOldNav notificationPermissionStepOldNav, Continuation<? super NotificationPermissionStepOldNav$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationPermissionStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NotificationPermissionStepOldNav$prepare$1 notificationPermissionStepOldNav$prepare$1 = new NotificationPermissionStepOldNav$prepare$1(this.this$0, continuation);
        notificationPermissionStepOldNav$prepare$1.L$0 = obj;
        return notificationPermissionStepOldNav$prepare$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotificationPermissionStepOldNav notificationPermissionStepOldNav;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationPermissionStepOldNav notificationPermissionStepOldNav2 = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                InterfaceC17528a interfaceC17528a = notificationPermissionStepOldNav2.f22506e;
                this.L$0 = notificationPermissionStepOldNav2;
                this.label = 1;
                Object objMo27277a = interfaceC17528a.mo27277a(this);
                if (objMo27277a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notificationPermissionStepOldNav = notificationPermissionStepOldNav2;
                obj = objMo27277a;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                notificationPermissionStepOldNav = (NotificationPermissionStepOldNav) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ResponseDataWrapper responseDataWrapper = (ResponseDataWrapper) obj;
            if (responseDataWrapper instanceof ResponseDataWrapper.Success) {
                if (((ResponseDataWrapper.Success) responseDataWrapper).getInfo() != null) {
                    notificationPermissionStepOldNav.f22507f.mo27196b(((ResponseDataWrapper.Success) responseDataWrapper).getInfo());
                }
            } else if (responseDataWrapper instanceof ResponseDataWrapper.OptInCompleted) {
                notificationPermissionStepOldNav.m27276s(false);
            } else if (!(responseDataWrapper instanceof ResponseDataWrapper.RequestFailed)) {
                throw new NoWhenBranchMatchedException();
            }
            Result.m74317constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NotificationPermissionStepOldNav$prepare$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
