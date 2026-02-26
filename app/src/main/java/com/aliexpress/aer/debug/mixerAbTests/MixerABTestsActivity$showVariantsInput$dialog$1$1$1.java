package com.aliexpress.aer.debug.mixerAbTests;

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
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$showVariantsInput$dialog$1$1$1", m58029f = "MixerABTestsActivity.kt", m58030i = {}, m58031l = {188}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MixerABTestsActivity$showVariantsInput$dialog$1$1$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MixerAbTest $abTest;
    final /* synthetic */ int $it;
    int label;
    final /* synthetic */ MixerABTestsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerABTestsActivity$showVariantsInput$dialog$1$1$1(MixerABTestsActivity mixerABTestsActivity, MixerAbTest mixerAbTest, int i11, Continuation<? super MixerABTestsActivity$showVariantsInput$dialog$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = mixerABTestsActivity;
        this.$abTest = mixerAbTest;
        this.$it = i11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerABTestsActivity$showVariantsInput$dialog$1$1$1(this.this$0, this.$abTest, this.$it, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5323a0 interfaceC5323a0 = this.this$0.mixerAbTestsRepository;
            MixerAbTest mixerAbTestCopy$default = MixerAbTest.copy$default(this.$abTest, null, null, this.$it, false, 11, null);
            this.label = 1;
            if (interfaceC5323a0.mo21688g(mixerAbTestCopy$default, this) == coroutine_suspended) {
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
        return ((MixerABTestsActivity$showVariantsInput$dialog$1$1$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
