package com.aliexpress.aer.login.p077ui.social;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.social.LoginBySocialViewModel$register$1", m58029f = "LoginBySocialViewModel.kt", m58030i = {}, m58031l = {64, 66, 62}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginBySocialViewModel$register$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $flowSessionId;
    Object L$0;
    int label;
    final /* synthetic */ LoginBySocialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySocialViewModel$register$1(LoginBySocialViewModel loginBySocialViewModel, String str, Continuation<? super LoginBySocialViewModel$register$1> continuation) {
        super(2, continuation);
        this.this$0 = loginBySocialViewModel;
        this.$flowSessionId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginBySocialViewModel$register$1(this.this$0, this.$flowSessionId, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0048, code lost:
    
        if (r6 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r6 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        if (r1.m25820c0(r6, r5) == r0) goto L24;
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
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            kotlin.ResultKt.throwOnFailure(r6)
            goto L6f
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            java.lang.Object r1 = r5.L$0
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = (com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L61
        L25:
            java.lang.Object r1 = r5.L$0
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = (com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L2d:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = r5.this$0
            java.lang.String r6 = r5.$flowSessionId
            int r6 = r6.length()
            if (r6 != 0) goto L4e
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r6 = r5.this$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r6 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25813R(r6)
            r5.L$0 = r1
            r5.label = r4
            java.lang.Object r6 = r6.m23056e(r5)
            if (r6 != r0) goto L4b
            goto L6e
        L4b:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$a r6 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r6
            goto L63
        L4e:
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r6 = r5.this$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r6 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25813R(r6)
            java.lang.String r4 = r5.$flowSessionId
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = r6.m23063n(r4, r5)
            if (r6 != r0) goto L61
            goto L6e
        L61:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$a r6 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r6
        L63:
            r3 = 0
            r5.L$0 = r3
            r5.label = r2
            java.lang.Object r6 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25817V(r1, r6, r5)
            if (r6 != r0) goto L6f
        L6e:
            return r0
        L6f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel$register$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginBySocialViewModel$register$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
