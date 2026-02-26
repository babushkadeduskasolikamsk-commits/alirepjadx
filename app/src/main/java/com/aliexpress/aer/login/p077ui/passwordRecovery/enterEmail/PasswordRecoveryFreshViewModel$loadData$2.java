package com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadData$2", m58029f = "PasswordRecoveryFreshViewModel.kt", m58030i = {0}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR, SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR}, m58032m = "invokeSuspend", m58033n = {"loadLayout"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nPasswordRecoveryFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PasswordRecoveryFreshViewModel.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshViewModel$loadData$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,190:1\n230#2,5:191\n*S KotlinDebug\n*F\n+ 1 PasswordRecoveryFreshViewModel.kt\ncom/aliexpress/aer/login/ui/passwordRecovery/enterEmail/PasswordRecoveryFreshViewModel$loadData$2\n*L\n145#1:191,5\n*E\n"})
/* loaded from: classes4.dex */
public final class PasswordRecoveryFreshViewModel$loadData$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PasswordRecoveryFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PasswordRecoveryFreshViewModel$loadData$2(PasswordRecoveryFreshViewModel passwordRecoveryFreshViewModel, Continuation<? super PasswordRecoveryFreshViewModel$loadData$2> continuation) {
        super(2, continuation);
        this.this$0 = passwordRecoveryFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PasswordRecoveryFreshViewModel$loadData$2 passwordRecoveryFreshViewModel$loadData$2 = new PasswordRecoveryFreshViewModel$loadData$2(this.this$0, continuation);
        passwordRecoveryFreshViewModel$loadData$2.L$0 = obj;
        return passwordRecoveryFreshViewModel$loadData$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.passwordRecovery.enterEmail.PasswordRecoveryFreshViewModel$loadData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((PasswordRecoveryFreshViewModel$loadData$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
