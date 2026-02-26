package com.aliexpress.aer.login.p077ui.social;

import com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.social.LoginBySocialViewModel$verifyBySns$1", m58029f = "LoginBySocialViewModel.kt", m58030i = {}, m58031l = {79, 78}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginBySocialViewModel$verifyBySns$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseSnsUserInfo $userInfo;
    Object L$0;
    int label;
    final /* synthetic */ LoginBySocialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginBySocialViewModel$verifyBySns$1(LoginBySocialViewModel loginBySocialViewModel, BaseSnsUserInfo baseSnsUserInfo, Continuation<? super LoginBySocialViewModel$verifyBySns$1> continuation) {
        super(2, continuation);
        this.this$0 = loginBySocialViewModel;
        this.$userInfo = baseSnsUserInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginBySocialViewModel$verifyBySns$1(this.this$0, this.$userInfo, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        if (r1.m25820c0((com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r8, r7) == r0) goto L18;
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
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L13
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1b:
            java.lang.Object r1 = r7.L$0
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = (com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L47
        L23:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r1 = r7.this$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r8 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25813R(r1)
            com.alibaba.snsauth.user.bean.internal.BaseSnsUserInfo r5 = r7.$userInfo
            com.aliexpress.aer.login.ui.social.LoginBySocialViewModel r6 = r7.this$0
            java.lang.String r6 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25816U(r6)
            if (r6 != 0) goto L3c
            java.lang.String r6 = "snsAuthType"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r6 = r2
        L3c:
            r7.L$0 = r1
            r7.label = r4
            java.lang.Object r8 = r8.m23060j(r5, r6, r7)
            if (r8 != r0) goto L47
            goto L53
        L47:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$a r8 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r8
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r8 = com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel.m25817V(r1, r8, r7)
            if (r8 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.social.LoginBySocialViewModel$verifyBySns$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginBySocialViewModel$verifyBySns$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
