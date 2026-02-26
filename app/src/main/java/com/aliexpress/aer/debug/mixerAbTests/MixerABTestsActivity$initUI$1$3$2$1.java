package com.aliexpress.aer.debug.mixerAbTests;

import android.text.Editable;
import com.aliexpress.aer.kernel.design.buttons.AerButton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.InterfaceC18448n0;
import p556ri.C20823a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initUI$1$3$2$1", m58029f = "MixerABTestsActivity.kt", m58030i = {}, m58031l = {79}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerABTestsActivity$initUI$1$3$2$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Editable $it;
    final /* synthetic */ C20823a $this_with;
    Object L$0;
    int label;
    final /* synthetic */ MixerABTestsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerABTestsActivity$initUI$1$3$2$1(C20823a c20823a, Editable editable, MixerABTestsActivity mixerABTestsActivity, Continuation<? super MixerABTestsActivity$initUI$1$3$2$1> continuation) {
        super(2, continuation);
        this.$this_with = c20823a;
        this.$it = editable;
        this.this$0 = mixerABTestsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerABTestsActivity$initUI$1$3$2$1(this.$this_with, this.$it, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AerButton aerButton;
        AerButton aerButton2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        boolean z11 = true;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            aerButton = this.$this_with.f61590e;
            Editable editable = this.$it;
            if (editable != null && !StringsKt.isBlank(editable)) {
                InterfaceC5323a0 interfaceC5323a0 = this.this$0.mixerAbTestsRepository;
                String string = this.$it.toString();
                this.L$0 = aerButton;
                this.label = 1;
                Object objMo21686e = interfaceC5323a0.mo21686e(string, this);
                if (objMo21686e == coroutine_suspended) {
                    return coroutine_suspended;
                }
                aerButton2 = aerButton;
                obj = objMo21686e;
            }
            z11 = false;
            aerButton2 = aerButton;
            aerButton2.setEnabled(z11);
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        aerButton2 = (AerButton) this.L$0;
        ResultKt.throwOnFailure(obj);
        if (obj != null) {
            aerButton = aerButton2;
            z11 = false;
            aerButton2 = aerButton;
        }
        aerButton2.setEnabled(z11);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerABTestsActivity$initUI$1$3$2$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
