package com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m57991d2 = {"Lkotlinx/coroutines/flow/e;", "Lrm/b;", "", "Lcom/aliexpress/aer/notifications/settings/platform/presentation/model/NotificationSettingsItem;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/e;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$initNotificationSettings$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {0}, m58031l = {C23082f.MEDIUM_LIMITED_APP_NUM, 51, 51}, m58032m = "invokeSuspend", m58033n = {"$this$flow"}, m58034s = {"L$0"})
/* loaded from: classes4.dex */
public final class NotificationSettingsViewModel$initNotificationSettings$1 extends SuspendLambda implements Function2<InterfaceC18297e, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ NotificationSettingsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationSettingsViewModel$initNotificationSettings$1(NotificationSettingsViewModel notificationSettingsViewModel, Continuation<? super NotificationSettingsViewModel$initNotificationSettings$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationSettingsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NotificationSettingsViewModel$initNotificationSettings$1 notificationSettingsViewModel$initNotificationSettings$1 = new NotificationSettingsViewModel$initNotificationSettings$1(this.this$0, continuation);
        notificationSettingsViewModel$initNotificationSettings$1.L$0 = obj;
        return notificationSettingsViewModel$initNotificationSettings$1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0085, code lost:
    
        if (r1.emit(r9, r8) != r0) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L33
            if (r1 == r4) goto L27
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L17
            kotlin.ResultKt.throwOnFailure(r9)
            goto L88
        L17:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L1f:
            java.lang.Object r1 = r8.L$0
            kotlinx.coroutines.flow.e r1 = (kotlinx.coroutines.flow.InterfaceC18297e) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7d
        L27:
            java.lang.Object r1 = r8.L$1
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r1 = (com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel) r1
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.flow.e r4 = (kotlinx.coroutines.flow.InterfaceC18297e) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L50
        L33:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.L$0
            kotlinx.coroutines.flow.e r9 = (kotlinx.coroutines.flow.InterfaceC18297e) r9
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r1 = r8.this$0
            com.aliexpress.aer.notifications.settings.platform.data.repository.a r6 = com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel.m27358U(r1)
            r8.L$0 = r9
            r8.L$1 = r1
            r8.label = r4
            java.lang.Object r4 = r6.mo27315a(r8)
            if (r4 != r0) goto L4d
            goto L87
        L4d:
            r7 = r4
            r4 = r9
            r9 = r7
        L50:
            boolean r6 = r9 instanceof p560rm.AbstractC20850b.b
            if (r6 == 0) goto L57
            rm.b$b r9 = (p560rm.AbstractC20850b.b) r9
            goto L58
        L57:
            r9 = r5
        L58:
            if (r9 == 0) goto L62
            java.lang.Object r9 = r9.m66731a()
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L66
        L62:
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
        L66:
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel.m27363Z(r1, r9)
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r9 = r8.this$0
            com.aliexpress.aer.notifications.settings.platform.data.repository.a r9 = com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel.m27358U(r9)
            r8.L$0 = r4
            r8.L$1 = r5
            r8.label = r3
            java.lang.Object r9 = r9.mo27315a(r8)
            if (r9 != r0) goto L7c
            goto L87
        L7c:
            r1 = r4
        L7d:
            r8.L$0 = r5
            r8.label = r2
            java.lang.Object r9 = r1.emit(r9, r8)
            if (r9 != r0) goto L88
        L87:
            return r0
        L88:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$initNotificationSettings$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18297e interfaceC18297e, Continuation<? super Unit> continuation) {
        return ((NotificationSettingsViewModel$initNotificationSettings$1) create(interfaceC18297e, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
