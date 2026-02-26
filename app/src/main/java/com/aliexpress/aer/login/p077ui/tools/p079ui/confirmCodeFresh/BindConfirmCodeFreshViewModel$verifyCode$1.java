package com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyCode$1", m58029f = "BindConfirmCodeFreshViewModel.kt", m58030i = {}, m58031l = {49, 51}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nBindConfirmCodeFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindConfirmCodeFreshViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/BindConfirmCodeFreshViewModel$verifyCode$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,177:1\n230#2,5:178\n*S KotlinDebug\n*F\n+ 1 BindConfirmCodeFreshViewModel.kt\ncom/aliexpress/aer/login/ui/tools/ui/confirmCodeFresh/BindConfirmCodeFreshViewModel$verifyCode$1\n*L\n47#1:178,5\n*E\n"})
/* loaded from: classes4.dex */
public final class BindConfirmCodeFreshViewModel$verifyCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindConfirmCodeFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindConfirmCodeFreshViewModel$verifyCode$1(BindConfirmCodeFreshViewModel bindConfirmCodeFreshViewModel, Continuation<? super BindConfirmCodeFreshViewModel$verifyCode$1> continuation) {
        super(2, continuation);
        this.this$0 = bindConfirmCodeFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindConfirmCodeFreshViewModel$verifyCode$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r6.m26169s0(r5) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r6.m26167q0(r5) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0050, code lost:
    
        return r0;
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
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto Lf
            goto L17
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L51
        L1b:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel r6 = r5.this$0
            kotlinx.coroutines.flow.w0 r6 = r6.m26147Y()
        L24:
            java.lang.Object r1 = r6.getValue()
            r4 = r1
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m r4 = (com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m) r4
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.m$c r4 = com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.InterfaceC6842m.c.f21723a
            boolean r1 = r6.mo58754e(r1, r4)
            if (r1 == 0) goto L24
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel r6 = r5.this$0
            boolean r6 = r6.m26154f0()
            if (r6 == 0) goto L46
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel r6 = r5.this$0
            r5.label = r3
            java.lang.Object r6 = com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel.m26163m0(r6, r5)
            if (r6 != r0) goto L51
            goto L50
        L46:
            com.aliexpress.aer.login.ui.tools.ui.confirmCodeFresh.BindConfirmCodeFreshViewModel r6 = r5.this$0
            r5.label = r2
            java.lang.Object r6 = com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel.m26162l0(r6, r5)
            if (r6 != r0) goto L51
        L50:
            return r0
        L51:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCodeFresh.BindConfirmCodeFreshViewModel$verifyCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((BindConfirmCodeFreshViewModel$verifyCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
