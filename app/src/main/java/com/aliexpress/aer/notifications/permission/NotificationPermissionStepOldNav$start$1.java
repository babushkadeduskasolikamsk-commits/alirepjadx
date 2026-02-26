package com.aliexpress.aer.notifications.permission;

import androidx.view.result.AbstractC0467d;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$start$1", m58029f = "NotificationPermissionStepOldNav.kt", m58030i = {}, m58031l = {74, 77}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationPermissionStepOldNav$start$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ NotificationPermissionStepOldNav this$0;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$start$1$1", m58029f = "NotificationPermissionStepOldNav.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$start$1$1 */
    public static final class C71461 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ NotificationPermissionStepOldNav this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C71461(NotificationPermissionStepOldNav notificationPermissionStepOldNav, Continuation<? super C71461> continuation) {
            super(2, continuation);
            this.this$0 = notificationPermissionStepOldNav;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C71461(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AbstractC0467d abstractC0467d = this.this$0.f22508g;
            Unit unit = Unit.INSTANCE;
            abstractC0467d.m1256a(unit);
            return unit;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C71461) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationPermissionStepOldNav$start$1(NotificationPermissionStepOldNav notificationPermissionStepOldNav, Continuation<? super NotificationPermissionStepOldNav$start$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationPermissionStepOldNav;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationPermissionStepOldNav$start$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        if (kotlinx.coroutines.AbstractC18380h.m58946g(r7, r4, r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L13:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1b:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L33
        L1f:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav r7 = r6.this$0
            kotlinx.coroutines.v1 r7 = com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav.m27268k(r7)
            if (r7 == 0) goto L33
            r6.label = r4
            java.lang.Object r7 = r7.mo58242S(r6)
            if (r7 != r0) goto L33
            goto L58
        L33:
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav r7 = r6.this$0
            r1 = 0
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav.m27271n(r7, r1)
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav r7 = r6.this$0
            wl.a r7 = com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav.m27267j(r7)
            boolean r7 = r7.mo27197c()
            if (r7 == 0) goto L5f
            kotlinx.coroutines.c2 r7 = kotlinx.coroutines.C18527z0.m59438c()
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$start$1$1 r4 = new com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$start$1$1
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav r5 = r6.this$0
            r4.<init>(r5, r1)
            r6.label = r3
            java.lang.Object r7 = kotlinx.coroutines.AbstractC18380h.m58946g(r7, r4, r6)
            if (r7 != r0) goto L59
        L58:
            return r0
        L59:
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav r7 = r6.this$0
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav.m27272o(r7, r2)
            goto L64
        L5f:
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav r7 = r6.this$0
            com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav.m27270m(r7, r2)
        L64:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.permission.NotificationPermissionStepOldNav$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NotificationPermissionStepOldNav$start$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
