package com.aliexpress.aer.debug.mixerAbTests;

import com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import si.InterfaceC21547a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$setAbTestEnabled$2", m58029f = "MixerAbTests.kt", m58030i = {}, m58031l = {84}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class MixerAbTests$setAbTestEnabled$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $alias;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerAbTests$setAbTestEnabled$2(String str, Continuation<? super MixerAbTests$setAbTestEnabled$2> continuation) {
        super(2, continuation);
        this.$alias = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerAbTests$setAbTestEnabled$2(this.$alias, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            MixerAbTest mixerAbTest = (MixerAbTest) MixerAbTests.f18396b.get(this.$alias);
            if (mixerAbTest != null) {
                InterfaceC21547a interfaceC21547aMo21694g0 = MixerAbTestDb.INSTANCE.m21695a().mo21694g0();
                this.label = 1;
                if (interfaceC21547aMo21694g0.mo21716e(mixerAbTest, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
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
        return ((MixerAbTests$setAbTestEnabled$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
