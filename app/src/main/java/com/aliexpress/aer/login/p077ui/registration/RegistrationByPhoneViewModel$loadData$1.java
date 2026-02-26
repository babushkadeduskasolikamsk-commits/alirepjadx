package com.aliexpress.aer.login.p077ui.registration;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1", m58029f = "RegistrationByPhoneViewModel.kt", m58030i = {0, 0, 1}, m58031l = {160, 161, 162}, m58032m = "invokeSuspend", m58033n = {"loadLayout", "loadPhoneMasks", "loadPhoneMasks"}, m58034s = {"L$0", "L$1", "L$0"})
/* loaded from: classes4.dex */
public final class RegistrationByPhoneViewModel$loadData$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ RegistrationByPhoneViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationByPhoneViewModel$loadData$1(RegistrationByPhoneViewModel registrationByPhoneViewModel, Continuation<? super RegistrationByPhoneViewModel$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationByPhoneViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RegistrationByPhoneViewModel$loadData$1 registrationByPhoneViewModel$loadData$1 = new RegistrationByPhoneViewModel$loadData$1(this.this$0, continuation);
        registrationByPhoneViewModel$loadData$1.L$0 = obj;
        return registrationByPhoneViewModel$loadData$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00ad  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L3f
            if (r1 == r4) goto L2f
            if (r1 == r3) goto L23
            if (r1 != r2) goto L1b
            java.lang.Object r0 = r12.L$0
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r0 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto Laf
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L23:
            java.lang.Object r1 = r12.L$1
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r1 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel) r1
            java.lang.Object r3 = r12.L$0
            kotlinx.coroutines.s0 r3 = (kotlinx.coroutines.InterfaceC18468s0) r3
            kotlin.ResultKt.throwOnFailure(r13)
            goto L99
        L2f:
            java.lang.Object r1 = r12.L$2
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r1 = (com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel) r1
            java.lang.Object r4 = r12.L$1
            kotlinx.coroutines.s0 r4 = (kotlinx.coroutines.InterfaceC18468s0) r4
            java.lang.Object r6 = r12.L$0
            kotlinx.coroutines.s0 r6 = (kotlinx.coroutines.InterfaceC18468s0) r6
            kotlin.ResultKt.throwOnFailure(r13)
            goto L82
        L3f:
            kotlin.ResultKt.throwOnFailure(r13)
            java.lang.Object r13 = r12.L$0
            r6 = r13
            kotlinx.coroutines.n0 r6 = (kotlinx.coroutines.InterfaceC18448n0) r6
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1$loadLayout$1 r9 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1$loadLayout$1
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r13 = r12.this$0
            r9.<init>(r13, r5)
            r10 = 3
            r11 = 0
            r7 = 0
            r8 = 0
            kotlinx.coroutines.s0 r13 = kotlinx.coroutines.AbstractC18380h.m58941b(r6, r7, r8, r9, r10, r11)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1$loadLoginConfig$1 r9 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1$loadLoginConfig$1
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r1 = r12.this$0
            r9.<init>(r1, r5)
            kotlinx.coroutines.s0 r1 = kotlinx.coroutines.AbstractC18380h.m58941b(r6, r7, r8, r9, r10, r11)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1$loadPhoneMasks$1 r9 = new com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$loadData$1$loadPhoneMasks$1
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r7 = r12.this$0
            r9.<init>(r7, r5)
            r7 = 0
            kotlinx.coroutines.s0 r6 = kotlinx.coroutines.AbstractC18380h.m58941b(r6, r7, r8, r9, r10, r11)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r7 = r12.this$0
            r12.L$0 = r13
            r12.L$1 = r6
            r12.L$2 = r7
            r12.label = r4
            java.lang.Object r1 = r1.mo59218k(r12)
            if (r1 != r0) goto L7e
            goto Lac
        L7e:
            r4 = r6
            r6 = r13
            r13 = r1
            r1 = r7
        L82:
            com.aliexpress.aer.login.tools.data.models.LoginConfig r13 = (com.aliexpress.aer.login.tools.data.models.LoginConfig) r13
            com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25579x0(r1, r13)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r1 = r12.this$0
            r12.L$0 = r4
            r12.L$1 = r1
            r12.L$2 = r5
            r12.label = r3
            java.lang.Object r13 = r6.mo59218k(r12)
            if (r13 != r0) goto L98
            goto Lac
        L98:
            r3 = r4
        L99:
            com.aliexpress.aer.login.data.repositories.c0 r13 = (com.aliexpress.aer.login.data.repositories.C5674c0) r13
            com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25578w0(r1, r13)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r13 = r12.this$0
            r12.L$0 = r13
            r12.L$1 = r5
            r12.label = r2
            java.lang.Object r1 = r3.mo59218k(r12)
            if (r1 != r0) goto Lad
        Lac:
            return r0
        Lad:
            r0 = r13
            r13 = r1
        Laf:
            java.util.List r13 = (java.util.List) r13
            com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25580y0(r0, r13)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r13 = r12.this$0
            com.aliexpress.aer.login.tools.data.models.LoginConfig r0 = com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25569n0(r13)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r1 = r12.this$0
            com.aliexpress.aer.login.data.repositories.c0 r1 = com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25567l0(r1)
            com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel r2 = r12.this$0
            java.util.List r2 = com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25573r0(r2)
            com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel.m25581z0(r13, r0, r1, r2)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.registration.RegistrationByPhoneViewModel$loadData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RegistrationByPhoneViewModel$loadData$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
