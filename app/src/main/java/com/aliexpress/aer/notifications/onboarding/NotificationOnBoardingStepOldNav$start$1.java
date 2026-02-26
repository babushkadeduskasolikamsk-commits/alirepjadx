package com.aliexpress.aer.notifications.onboarding;

import android.content.Intent;
import com.aliexpress.aer.notifications.onboarding.presentation.view.NotificationsOnboardingActivity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18287a1;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$start$1", m58029f = "NotificationOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {49, 53}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationOnBoardingStepOldNav$start$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NotificationOnBoardingStepOldNav this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$start$1$1", m58029f = "NotificationOnBoardingStepOldNav.kt", m58030i = {}, m58031l = {55}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$start$1$1 */
    public static final class C71221 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NotificationOnBoardingStepOldNav this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C71221(NotificationOnBoardingStepOldNav notificationOnBoardingStepOldNav, Continuation<? super C71221> continuation) {
            super(2, continuation);
            this.this$0 = notificationOnBoardingStepOldNav;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C71221(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                this.this$0.f22431d.startActivity(new Intent(this.this$0.f22431d, (Class<?>) NotificationsOnboardingActivity.class));
                InterfaceC18287a1 interfaceC18287a1M27194c = ResultFlow.f22438a.m27194c();
                this.label = 1;
                obj = AbstractC18300f.m58777A(interfaceC18287a1M27194c, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.mo22134c(((Boolean) obj).booleanValue());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C71221) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationOnBoardingStepOldNav$start$1(NotificationOnBoardingStepOldNav notificationOnBoardingStepOldNav, Continuation<? super NotificationOnBoardingStepOldNav$start$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationOnBoardingStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationOnBoardingStepOldNav$start$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r6, r3, r5) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L73
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L32
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r6 = r5.this$0
            kotlinx.coroutines.v1 r6 = com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav.m27178j(r6)
            if (r6 == 0) goto L32
            r5.label = r3
            java.lang.Object r6 = r6.mo58242S(r5)
            if (r6 != r0) goto L32
            goto L6c
        L32:
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r6 = r5.this$0
            r1 = 0
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav.m27182n(r6, r1)
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r6 = r5.this$0
            wl.a r6 = com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav.m27176h(r6)
            boolean r6 = r6.mo27197c()
            if (r6 == 0) goto L6d
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r6 = r5.this$0
            androidx.fragment.app.FragmentActivity r6 = com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav.m27177i(r6)
            boolean r6 = r6.isDestroyed()
            if (r6 != 0) goto L6d
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r6 = r5.this$0
            wl.c r6 = com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav.m27180l(r6)
            r6.mo27199e()
            kotlinx.coroutines.c2 r6 = kotlinx.coroutines.C18527z0.m59438c()
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$start$1$1 r3 = new com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$start$1$1
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r4 = r5.this$0
            r3.<init>(r4, r1)
            r5.label = r2
            java.lang.Object r6 = kotlinx.coroutines.AbstractC18380h.m58946g(r6, r3, r5)
            if (r6 != r0) goto L73
        L6c:
            return r0
        L6d:
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav r6 = r5.this$0
            r0 = 0
            com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav.m27181m(r6, r0)
        L73:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.onboarding.NotificationOnBoardingStepOldNav$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NotificationOnBoardingStepOldNav$start$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
