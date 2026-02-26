package com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel;

import com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$handleSettingToggleRequest$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {39, 43}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationSettingsViewModel$handleSettingToggleRequest$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SettingEvent $event;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ NotificationSettingsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationSettingsViewModel$handleSettingToggleRequest$1(NotificationSettingsViewModel notificationSettingsViewModel, SettingEvent settingEvent, int i11, Continuation<? super NotificationSettingsViewModel$handleSettingToggleRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationSettingsViewModel;
        this.$event = settingEvent;
        this.$position = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationSettingsViewModel$handleSettingToggleRequest$1(this.this$0, this.$event, this.$position, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0060, code lost:
    
        if (r1.emit(r5, r4) == r0) goto L18;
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
            goto L63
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
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r5 = r4.this$0
            com.aliexpress.aer.notifications.settings.platform.data.repository.a r5 = com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel.m27358U(r5)
            com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent r1 = r4.$event
            r4.label = r3
            java.lang.Object r5 = r5.mo27316b(r1, r4)
            if (r5 != r0) goto L32
            goto L62
        L32:
            rm.c r5 = (p560rm.AbstractC20851c) r5
            boolean r1 = r5 instanceof p560rm.AbstractC20851c.b
            if (r1 == 0) goto L54
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r1 = r4.this$0
            java.util.List r1 = com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel.m27359V(r1)
            int r3 = r4.$position
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r3 = "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r3)
            com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle r1 = (com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle) r1
            com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent r3 = r4.$event
            boolean r3 = r3.getIsChecked()
            r1.setChecked(r3)
        L54:
            com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel r1 = r4.this$0
            kotlinx.coroutines.flow.v0 r1 = r1.m27365b0()
            r4.label = r2
            java.lang.Object r5 = r1.emit(r5, r4)
            if (r5 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$handleSettingToggleRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NotificationSettingsViewModel$handleSettingToggleRequest$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
