package com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel;

import com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18367v0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$setSettingsToggle$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {59}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NotificationSettingsViewModel$setSettingsToggle$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SettingEvent $event;
    int label;
    final /* synthetic */ NotificationSettingsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationSettingsViewModel$setSettingsToggle$1(NotificationSettingsViewModel notificationSettingsViewModel, SettingEvent settingEvent, Continuation<? super NotificationSettingsViewModel$setSettingsToggle$1> continuation) {
        super(2, continuation);
        this.this$0 = notificationSettingsViewModel;
        this.$event = settingEvent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotificationSettingsViewModel$setSettingsToggle$1(this.this$0, this.$event, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18367v0 interfaceC18367v0 = this.this$0.f22564h;
            SettingEvent settingEvent = this.$event;
            this.label = 1;
            if (interfaceC18367v0.emit(settingEvent, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NotificationSettingsViewModel$setSettingsToggle$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
