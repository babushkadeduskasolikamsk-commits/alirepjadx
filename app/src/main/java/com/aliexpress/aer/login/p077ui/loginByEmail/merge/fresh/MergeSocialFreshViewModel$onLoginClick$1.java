package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel$onLoginClick$1", m58029f = "MergeSocialFreshViewModel.kt", m58030i = {}, m58031l = {101, 100}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MergeSocialFreshViewModel$onLoginClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $id;
    Object L$0;
    int label;
    final /* synthetic */ MergeSocialFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialFreshViewModel$onLoginClick$1(MergeSocialFreshViewModel mergeSocialFreshViewModel, String str, Continuation<? super MergeSocialFreshViewModel$onLoginClick$1> continuation) {
        super(2, continuation);
        this.this$0 = mergeSocialFreshViewModel;
        this.$id = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MergeSocialFreshViewModel$onLoginClick$1(this.this$0, this.$id, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r1.m24119G0((com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r8, r7) == r0) goto L15;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            java.lang.Object r1 = r7.L$0
            com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel r1 = (com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel) r1
            kotlin.ResultKt.throwOnFailure(r8)
            goto L3e
        L22:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel r1 = r7.this$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r8 = com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel.m24138v0(r1)
            java.lang.String r4 = r7.$id
            r5 = 0
            long r4 = hc0.AbstractC15098b.m52747S(r4, r5)
            r7.L$0 = r1
            r7.label = r3
            java.lang.Object r8 = r8.m23057f(r4, r7)
            if (r8 != r0) goto L3e
            goto L4b
        L3e:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$a r8 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r8
            r3 = 0
            r7.L$0 = r3
            r7.label = r2
            java.lang.Object r8 = com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel.m24142z0(r1, r8, r7)
            if (r8 != r0) goto L4c
        L4b:
            return r0
        L4c:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel$onLoginClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MergeSocialFreshViewModel$onLoginClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
