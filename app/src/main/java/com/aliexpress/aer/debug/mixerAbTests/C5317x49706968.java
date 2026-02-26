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
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initAbTestsList$listener$1$setAbTestEnabled$1", m58029f = "MixerABTestsActivity.kt", m58030i = {}, m58031l = {128}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* renamed from: com.aliexpress.aer.debug.mixerAbTests.MixerABTestsActivity$initAbTestsList$listener$1$setAbTestEnabled$1 */
/* loaded from: classes4.dex */
public final class C5317x49706968 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MixerAbTest $abTest;
    final /* synthetic */ boolean $isEnabled;
    int label;
    final /* synthetic */ MixerABTestsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5317x49706968(MixerABTestsActivity mixerABTestsActivity, MixerAbTest mixerAbTest, boolean z11, Continuation<? super C5317x49706968> continuation) {
        super(2, continuation);
        this.this$0 = mixerABTestsActivity;
        this.$abTest = mixerAbTest;
        this.$isEnabled = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5317x49706968(this.this$0, this.$abTest, this.$isEnabled, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5323a0 interfaceC5323a0 = this.this$0.mixerAbTestsRepository;
            String alias = this.$abTest.getAlias();
            boolean z11 = this.$isEnabled;
            this.label = 1;
            if (interfaceC5323a0.mo21685d(alias, z11, this) == coroutine_suspended) {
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
        return ((C5317x49706968) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
