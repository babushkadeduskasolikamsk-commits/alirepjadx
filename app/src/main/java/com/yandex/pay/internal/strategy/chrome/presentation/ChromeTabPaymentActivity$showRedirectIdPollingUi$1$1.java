package com.yandex.pay.internal.strategy.chrome.presentation;

import android.content.res.Resources;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.yandex.pay.core.widgets.buttons.MainButton;
import com.yandex.pay.core.widgets.buttons.MainButtonStateView;
import i80.C15329a;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC18448n0;
import o70.AbstractC19585b;
import org.xmlpull.v1.XmlPullParserException;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
@DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1", m58029f = "ChromeTabPaymentActivity.kt", m58030i = {}, m58031l = {ModuleDescriptor.MODULE_VERSION}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ C15329a $this_with;
    int label;
    final /* synthetic */ ChromeTabPaymentActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1(C15329a c15329a, ChromeTabPaymentActivity chromeTabPaymentActivity, Continuation<? super ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1> continuation) {
        super(2, continuation);
        this.$this_with = c15329a;
        this.this$0 = chromeTabPaymentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1(this.$this_with, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws XmlPullParserException, Resources.NotFoundException, IOException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (DelayKt.m58190b(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$this_with.f45344d.setVisibility(0);
        this.$this_with.f45343c.setVisibility(0);
        this.$this_with.f45347g.setVisibility(0);
        this.$this_with.f45346f.setVisibility(0);
        this.$this_with.f45346f.setText(this.this$0.getString(AbstractC19585b.f57512t));
        this.$this_with.f45345e.setVisibility(0);
        this.$this_with.f45345e.setText(this.this$0.getString(AbstractC19585b.f57511s));
        this.$this_with.f45342b.setVisibility(0);
        MainButton mainButton = this.$this_with.f45342b;
        MainButtonStateView state = mainButton.getState();
        String string = this.this$0.getString(AbstractC19585b.f57510r);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mainButton.setState(MainButtonStateView.m48680c(state, null, null, string, null, false, 11, null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
