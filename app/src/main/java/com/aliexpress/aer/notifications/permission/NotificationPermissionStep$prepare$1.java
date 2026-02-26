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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.permission.NotificationPermissionStep$prepare$1", m58029f = "NotificationPermissionStep.kt", m58030i = {}, m58031l = {54}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationPermissionStep$prepare$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ NotificationPermissionStep this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPermissionStep$prepare$1(NotificationPermissionStep notificationPermissionStep, Continuation<? super NotificationPermissionStep$prepare$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationPermissionStep;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NotificationPermissionStep$prepare$1 notificationPermissionStep$prepare$1 = new NotificationPermissionStep$prepare$1(this.this$0, continuation);
        notificationPermissionStep$prepare$1.L$0 = obj;
        return notificationPermissionStep$prepare$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NotificationPermissionStep notificationPermissionStep;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationPermissionStep notificationPermissionStep2 = this.this$0;
                Result.Companion companion = Result.INSTANCE;
                InterfaceC17528a interfaceC17528a = notificationPermissionStep2.f22501e;
                this.L$0 = notificationPermissionStep2;
                this.label = 1;
                Object objMo27277a = interfaceC17528a.mo27277a(this);
                if (objMo27277a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notificationPermissionStep = notificationPermissionStep2;
                obj = objMo27277a;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                notificationPermissionStep = (NotificationPermissionStep) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            ResponseDataWrapper responseDataWrapper = (ResponseDataWrapper) obj;
            if (responseDataWrapper instanceof ResponseDataWrapper.Success) {
                if (((ResponseDataWrapper.Success) responseDataWrapper).getInfo() != null) {
                    notificationPermissionStep.f22502f.mo27196b(((ResponseDataWrapper.Success) responseDataWrapper).getInfo());
                }
            } else if (responseDataWrapper instanceof ResponseDataWrapper.OptInCompleted) {
                notificationPermissionStep.m27264s(false);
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
        return ((NotificationPermissionStep$prepare$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
