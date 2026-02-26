package com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.change.data.models.InitVerifyConfigResponse;
import com.aliexpress.module.share.service.interf.GetShortUrlCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$requestCode$1", m58029f = "ChooseVerificationMethodV2ViewModel.kt", m58030i = {}, m58031l = {GetShortUrlCallback.OTHER_ERROR, 106, 109, SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class ChooseVerificationMethodV2ViewModel$requestCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InitVerifyConfigResponse.Flow $selectedFlow;
    int label;
    final /* synthetic */ ChooseVerificationMethodV2ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseVerificationMethodV2ViewModel$requestCode$1(InitVerifyConfigResponse.Flow flow, ChooseVerificationMethodV2ViewModel chooseVerificationMethodV2ViewModel, Continuation<? super ChooseVerificationMethodV2ViewModel$requestCode$1> continuation) {
        super(2, continuation);
        this.$selectedFlow = flow;
        this.this$0 = chooseVerificationMethodV2ViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChooseVerificationMethodV2ViewModel$requestCode$1(this.$selectedFlow, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (r1.emit(r2, r6) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0094, code lost:
    
        if (r1.emit(r2, r6) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ba, code lost:
    
        if (r1.emit(r3, r6) == r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L26
            if (r1 == r5) goto L22
            if (r1 == r4) goto L1d
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            goto L1d
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            goto Lc3
        L22:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L47
        L26:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Flow r7 = r6.$selectedFlow
            com.aliexpress.aer.login.tools.dto.VerificationChannel r7 = r7.getChannel()
            if (r7 == 0) goto Lc3
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r7 = r6.this$0
            com.aliexpress.aer.change.data.repositories.b r7 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19614S(r7)
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Flow r1 = r6.$selectedFlow
            com.aliexpress.aer.login.tools.dto.VerificationChannel r1 = r1.getChannel()
            r6.label = r5
            java.lang.Object r7 = r7.mo19469a(r1, r6)
            if (r7 != r0) goto L47
            goto Lbc
        L47:
            com.aliexpress.aer.change.data.repositories.b$a r7 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a) r7
            boolean r1 = r7 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.c
            if (r1 == 0) goto L5b
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r0 = r6.this$0
            com.aliexpress.aer.change.data.repositories.b$a$c r7 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.c) r7
            com.aliexpress.aer.login.ui.tools.data.models.RequestCodeResult r7 = r7.m19489a()
            com.aliexpress.aer.change.data.models.InitVerifyConfigResponse$Flow r1 = r6.$selectedFlow
            com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19618W(r0, r7, r1)
            goto Lc3
        L5b:
            boolean r1 = r7 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.C23542a
            if (r1 == 0) goto L79
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r1 = r6.this$0
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19616U(r1)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b r2 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b
            com.aliexpress.aer.change.data.repositories.b$a$a r7 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.C23542a) r7
            java.lang.String r7 = r7.m19487a()
            r2.<init>(r7)
            r6.label = r4
            java.lang.Object r7 = r1.emit(r2, r6)
            if (r7 != r0) goto Lc3
            goto Lbc
        L79:
            boolean r1 = r7 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.d
            if (r1 == 0) goto L97
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r1 = r6.this$0
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19616U(r1)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b r2 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b
            com.aliexpress.aer.change.data.repositories.b$a$d r7 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.d) r7
            java.lang.String r7 = r7.m19490a()
            r2.<init>(r7)
            r6.label = r3
            java.lang.Object r7 = r1.emit(r2, r6)
            if (r7 != r0) goto Lc3
            goto Lbc
        L97:
            boolean r1 = r7 instanceof com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.b
            if (r1 == 0) goto Lbd
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel r1 = r6.this$0
            kotlinx.coroutines.flow.w0 r1 = com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel.m19616U(r1)
            com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b r3 = new com.aliexpress.aer.change.ui.chooseVerificationMethodV2.j$b
            com.aliexpress.aer.change.data.repositories.b$a$b r7 = (com.aliexpress.aer.change.data.repositories.InterfaceC4635b.a.b) r7
            java.lang.Exception r7 = r7.m19488a()
            if (r7 == 0) goto Lb0
            java.lang.String r7 = r7.getMessage()
            goto Lb1
        Lb0:
            r7 = 0
        Lb1:
            r3.<init>(r7)
            r6.label = r2
            java.lang.Object r7 = r1.emit(r3, r6)
            if (r7 != r0) goto Lc3
        Lbc:
            return r0
        Lbd:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        Lc3:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.change.p068ui.chooseVerificationMethodV2.ChooseVerificationMethodV2ViewModel$requestCode$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((ChooseVerificationMethodV2ViewModel$requestCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
