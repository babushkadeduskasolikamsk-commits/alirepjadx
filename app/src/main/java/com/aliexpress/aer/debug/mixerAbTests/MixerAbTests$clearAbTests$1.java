package com.aliexpress.aer.debug.mixerAbTests;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$clearAbTests$1", m58029f = "MixerAbTests.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class MixerAbTests$clearAbTests$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;

    public MixerAbTests$clearAbTests$1(Continuation<? super MixerAbTests$clearAbTests$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MixerAbTests$clearAbTests$1(continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r5.m21672f(r4) == r0) goto L15;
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
            goto L3f
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L34
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb$a r5 = com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb.INSTANCE
            com.aliexpress.aer.debug.mixerAbTests.data.MixerAbTestDb r5 = r5.m21695a()
            si.a r5 = r5.mo21694g0()
            r4.label = r3
            java.lang.Object r5 = r5.mo21713b(r4)
            if (r5 != r0) goto L34
            goto L3e
        L34:
            com.aliexpress.aer.debug.mixerAbTests.MixerAbTests r5 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.f18395a
            r4.label = r2
            java.lang.Object r5 = com.aliexpress.aer.debug.mixerAbTests.MixerAbTests.m21668e(r5, r4)
            if (r5 != r0) goto L3f
        L3e:
            return r0
        L3f:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.debug.mixerAbTests.MixerAbTests$clearAbTests$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MixerAbTests$clearAbTests$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
