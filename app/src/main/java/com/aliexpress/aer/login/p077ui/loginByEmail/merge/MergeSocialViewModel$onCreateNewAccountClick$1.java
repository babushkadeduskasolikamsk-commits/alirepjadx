package com.aliexpress.aer.login.p077ui.loginByEmail.merge;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel$onCreateNewAccountClick$1", m58029f = "MergeSocialViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_DYN_ENC_GET_SYS_PROPERTIES_FAILED, SecExceptionCode.SEC_ERROR_DYN_ENC_NO_MEMORY}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MergeSocialViewModel$onCreateNewAccountClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ MergeSocialViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialViewModel$onCreateNewAccountClick$1(MergeSocialViewModel mergeSocialViewModel, Continuation<? super MergeSocialViewModel$onCreateNewAccountClick$1> continuation) {
        super(2, continuation);
        this.this$0 = mergeSocialViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MergeSocialViewModel$onCreateNewAccountClick$1(this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r1.m24036Z0((com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r5, r4) == r0) goto L15;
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
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            java.lang.Object r1 = r4.L$0
            com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel r1 = (com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel) r1
            kotlin.ResultKt.throwOnFailure(r5)
            goto L36
        L22:
            kotlin.ResultKt.throwOnFailure(r5)
            com.aliexpress.aer.login.ui.loginByEmail.merge.MergeSocialViewModel r1 = r4.this$0
            com.aliexpress.aer.login.domain.LoginBySnsUseCase r5 = com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel.m24010K0(r1)
            r4.L$0 = r1
            r4.label = r3
            java.lang.Object r5 = r5.m23056e(r4)
            if (r5 != r0) goto L36
            goto L43
        L36:
            com.aliexpress.aer.login.domain.LoginBySnsUseCase$a r5 = (com.aliexpress.aer.login.domain.LoginBySnsUseCase.AbstractC5715a) r5
            r3 = 0
            r4.L$0 = r3
            r4.label = r2
            java.lang.Object r5 = com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel.m24017R0(r1, r5, r4)
            if (r5 != r0) goto L44
        L43:
            return r0
        L44:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.merge.MergeSocialViewModel$onCreateNewAccountClick$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MergeSocialViewModel$onCreateNewAccountClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
