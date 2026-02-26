package com.aliexpress.aer.core.mixer.experimental.view.functions;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import p764y.C23082f;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl$clearUserData$1", m58029f = "AuthorizationServiceImpl.kt", m58030i = {}, m58031l = {28, C16177c9.f47434K, C23082f.HIGH_LIMITED_APP_NUM}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AuthorizationServiceImpl$clearUserData$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $saveRelogin;
    int label;
    final /* synthetic */ AuthorizationServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationServiceImpl$clearUserData$1(AuthorizationServiceImpl authorizationServiceImpl, boolean z11, Continuation<? super AuthorizationServiceImpl$clearUserData$1> continuation) {
        super(2, continuation);
        this.this$0 = authorizationServiceImpl;
        this.$saveRelogin = z11;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationServiceImpl$clearUserData$1(this.this$0, this.$saveRelogin, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r6.m20473b(r5) != r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r6)
            goto L55
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4a
        L21:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3b
        L25:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl r6 = r5.this$0
            com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase r6 = com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl.m20849e(r6)
            boolean r1 = r5.$saveRelogin
            r5.label = r4
            java.lang.String r4 = "FUSION_clearUserData"
            java.lang.Object r6 = r6.m23330b(r1, r4, r5)
            if (r6 != r0) goto L3b
            goto L54
        L3b:
            com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl r6 = r5.this$0
            com.aliexpress.aer.core.cookie.AerCookieManager r6 = com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl.m20848d(r6)
            r5.label = r3
            java.lang.Object r6 = r6.m20229j(r5)
            if (r6 != r0) goto L4a
            goto L54
        L4a:
            com.aliexpress.aer.core.mixer.ab.domain.MixerABUseCase r6 = com.aliexpress.aer.core.mixer.p074ab.domain.MixerABUseCase.f17508a
            r5.label = r2
            java.lang.Object r6 = r6.m20473b(r5)
            if (r6 != r0) goto L55
        L54:
            return r0
        L55:
            nk.a r6 = p433nk.C19475a.f57085b
            r6.m21510b()
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl$clearUserData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AuthorizationServiceImpl$clearUserData$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
