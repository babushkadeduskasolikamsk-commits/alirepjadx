package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1", m58029f = "ChooseVerificationMethodV2ViewModel.kt", m58030i = {}, m58031l = {161, 162, 163, 165, 169}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ChooseVerificationMethodV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1(ChooseVerificationMethodV2ViewModel chooseVerificationMethodV2ViewModel, Continuation<? super ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1> continuation) {
        super(2, continuation);
        this.this$0 = chooseVerificationMethodV2ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
    
        if (r7.this$0.m19624X((com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.c) r8, r7) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        if (r1.emit(r2, r7) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
    
        if (r1.emit(r3, r7) == r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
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
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2d
            if (r1 == r6) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L20
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            goto L20
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            kotlin.ResultKt.throwOnFailure(r8)
            goto La7
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L50
        L29:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L41
        L2d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r8 = r7.this$0
            kotlinx.coroutines.flow.w0 r8 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19616U(r8)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$c r1 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.InterfaceC4696j.c.f16966a
            r7.label = r6
            java.lang.Object r8 = r8.emit(r1, r7)
            if (r8 != r0) goto L41
            goto La6
        L41:
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r8 = r7.this$0
            com.aliexpress.aer.change.data.repositories.a r8 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19613R(r8)
            r7.label = r5
            java.lang.Object r8 = r8.mo19478a(r7)
            if (r8 != r0) goto L50
            goto La6
        L50:
            com.aliexpress.aer.change.data.repositories.a$a r8 = (com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a) r8
            boolean r1 = r8 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.c
            if (r1 == 0) goto L63
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r1 = r7.this$0
            com.aliexpress.aer.change.data.repositories.a$a$c r8 = (com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.c) r8
            r7.label = r4
            java.lang.Object r8 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19617V(r1, r8, r7)
            if (r8 != r0) goto La7
            goto La6
        L63:
            boolean r1 = r8 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.C23541a
            if (r1 == 0) goto L81
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r1 = r7.this$0
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19616U(r1)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b r2 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b
            com.aliexpress.aer.change.data.repositories.a$a$a r8 = (com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.C23541a) r8
            java.lang.String r8 = r8.m19484a()
            r2.<init>(r8)
            r7.label = r3
            java.lang.Object r8 = r1.emit(r2, r7)
            if (r8 != r0) goto La7
            goto La6
        L81:
            boolean r1 = r8 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.b
            if (r1 == 0) goto Laa
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r1 = r7.this$0
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19616U(r1)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b r3 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b
            com.aliexpress.aer.change.data.repositories.a$a$b r8 = (com.aliexpress.aer.change.data.repositories.InterfaceC4634a.a.b) r8
            java.lang.Exception r8 = r8.m19485a()
            if (r8 == 0) goto L9a
            java.lang.String r8 = r8.getMessage()
            goto L9b
        L9a:
            r8 = 0
        L9b:
            r3.<init>(r8)
            r7.label = r2
            java.lang.Object r8 = r1.emit(r3, r7)
            if (r8 != r0) goto La7
        La6:
            return r0
        La7:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        Laa:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChooseVerificationMethodV2ViewModel$requestVerificationFlows$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
