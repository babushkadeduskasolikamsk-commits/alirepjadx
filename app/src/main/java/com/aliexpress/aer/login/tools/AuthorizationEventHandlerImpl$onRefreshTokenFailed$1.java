package com.aliexpress.aer.login.tools;

import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl$onRefreshTokenFailed$1", m58029f = "AuthorizationEventHandlerImpl.kt", m58030i = {}, m58031l = {C16177c9.f47436M, C16177c9.f47438O, 43}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class AuthorizationEventHandlerImpl$onRefreshTokenFailed$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $errorCode;
    int label;
    final /* synthetic */ AuthorizationEventHandlerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthorizationEventHandlerImpl$onRefreshTokenFailed$1(AuthorizationEventHandlerImpl authorizationEventHandlerImpl, String str, Continuation<? super AuthorizationEventHandlerImpl$onRefreshTokenFailed$1> continuation) {
        super(2, continuation);
        this.this$0 = authorizationEventHandlerImpl;
        this.$errorCode = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AuthorizationEventHandlerImpl$onRefreshTokenFailed$1(this.this$0, this.$errorCode, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (r8.m20473b(r7) != r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r8)
            goto L64
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L59
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4a
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl r8 = r7.this$0
            com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase r8 = com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl.m23169d(r8)
            java.lang.String r1 = r7.$errorCode
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "REFRESH_TOKEN_FAILED-"
            r5.append(r6)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r7.label = r4
            java.lang.Object r8 = r8.m23330b(r4, r1, r7)
            if (r8 != r0) goto L4a
            goto L63
        L4a:
            com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl r8 = r7.this$0
            com.aliexpress.aer.core.cookie.AerCookieManager r8 = com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl.m23168c(r8)
            r7.label = r3
            java.lang.Object r8 = r8.m20229j(r7)
            if (r8 != r0) goto L59
            goto L63
        L59:
            com.aliexpress.aer.core.mixer.ab.domain.MixerABUseCase r8 = com.aliexpress.aer.core.mixer.p074ab.domain.MixerABUseCase.f17508a
            r7.label = r2
            java.lang.Object r8 = r8.m20473b(r7)
            if (r8 != r0) goto L64
        L63:
            return r0
        L64:
            nk.a r8 = p433nk.C19475a.f57085b
            r8.m21510b()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.AuthorizationEventHandlerImpl$onRefreshTokenFailed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AuthorizationEventHandlerImpl$onRefreshTokenFailed$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
