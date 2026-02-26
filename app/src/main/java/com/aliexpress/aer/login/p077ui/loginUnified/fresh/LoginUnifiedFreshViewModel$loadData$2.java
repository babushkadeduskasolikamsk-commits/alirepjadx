package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadData$2", m58029f = "LoginUnifiedFreshViewModel.kt", m58030i = {0, 0, 1}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR, SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR}, m58032m = "invokeSuspend", m58033n = {"loadLayout", "loadPhoneMasks", "loadPhoneMasks"}, m58034s = {"L$0", "L$1", "L$0"})
@SourceDebugExtension({"SMAP\nLoginUnifiedFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginUnifiedFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshViewModel$loadData$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,430:1\n230#2,5:431\n*S KotlinDebug\n*F\n+ 1 LoginUnifiedFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshViewModel$loadData$2\n*L\n141#1:431,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginUnifiedFreshViewModel$loadData$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ LoginUnifiedFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginUnifiedFreshViewModel$loadData$2(LoginUnifiedFreshViewModel loginUnifiedFreshViewModel, Continuation<? super LoginUnifiedFreshViewModel$loadData$2> continuation) {
        super(2, continuation);
        this.this$0 = loginUnifiedFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginUnifiedFreshViewModel$loadData$2 loginUnifiedFreshViewModel$loadData$2 = new LoginUnifiedFreshViewModel$loadData$2(this.this$0, continuation);
        loginUnifiedFreshViewModel$loadData$2.L$0 = obj;
        return loginUnifiedFreshViewModel$loadData$2;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0112  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedFreshViewModel$loadData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginUnifiedFreshViewModel$loadData$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
