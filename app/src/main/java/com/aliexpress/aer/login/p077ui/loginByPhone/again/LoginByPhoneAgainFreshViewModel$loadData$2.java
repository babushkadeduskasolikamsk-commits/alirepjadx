package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadData$2", m58029f = "LoginByPhoneAgainFreshViewModel.kt", m58030i = {0, 1}, m58031l = {73, 74}, m58032m = "invokeSuspend", m58033n = {"$this$launch", "phoneMasks"}, m58034s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nLoginByPhoneAgainFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByPhoneAgainFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainFreshViewModel$loadData$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,120:1\n1#2:121\n230#3,5:122\n*S KotlinDebug\n*F\n+ 1 LoginByPhoneAgainFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/again/LoginByPhoneAgainFreshViewModel$loadData$2\n*L\n85#1:122,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByPhoneAgainFreshViewModel$loadData$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ LoginByPhoneAgainFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainFreshViewModel$loadData$2(LoginByPhoneAgainFreshViewModel loginByPhoneAgainFreshViewModel, Continuation<? super LoginByPhoneAgainFreshViewModel$loadData$2> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneAgainFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoginByPhoneAgainFreshViewModel$loadData$2 loginByPhoneAgainFreshViewModel$loadData$2 = new LoginByPhoneAgainFreshViewModel$loadData$2(this.this$0, continuation);
        loginByPhoneAgainFreshViewModel$loadData$2.L$0 = obj;
        return loginByPhoneAgainFreshViewModel$loadData$2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|68|(1:(1:(11:6|66|7|34|39|(1:42)|43|(3:47|(1:51)|52)|53|(3:54|(1:59)(1:58)|60)|63)(2:11|12))(2:13|14))(3:18|19|(2:21|32))|22|25|(1:28)|29|64|30|(9:33|34|39|(0)|43|(3:45|47|(3:49|51|52)(0))|53|(3:54|(2:56|59)(0)|60)|63)|32|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0077, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByPhone.again.LoginByPhoneAgainFreshViewModel$loadData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneAgainFreshViewModel$loadData$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
