package com.aliexpress.aer.notifications.settings.platform.presentation.p081ui;

import com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$onSuccessGetItems$1$settingAdapter$1$onCheckedChanged$1", m58029f = "NotificationSettingsFragment.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.ui.NotificationSettingsFragment$onSuccessGetItems$1$settingAdapter$1$onCheckedChanged$1 */
/* loaded from: classes4.dex */
public final class C7169xbd296aa2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SettingToggle $toggle;
    int label;
    final /* synthetic */ NotificationSettingsFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7169xbd296aa2(NotificationSettingsFragment notificationSettingsFragment, SettingToggle settingToggle, Continuation<? super C7169xbd296aa2> continuation) {
        super(2, continuation);
        this.this$0 = notificationSettingsFragment;
        this.$toggle = settingToggle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C7169xbd296aa2(this.this$0, this.$toggle, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.m27342s5().m27371h0(this.$toggle);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((C7169xbd296aa2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
