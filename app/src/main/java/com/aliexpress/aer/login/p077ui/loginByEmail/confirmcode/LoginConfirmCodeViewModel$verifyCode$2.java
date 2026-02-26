package com.aliexpress.aer.login.p077ui.loginByEmail.confirmcode;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import p040bl.InterfaceC3414c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.confirmcode.LoginConfirmCodeViewModel$verifyCode$2", m58029f = "LoginConfirmCodeViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR, 143}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginConfirmCodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginConfirmCodeViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/confirmcode/LoginConfirmCodeViewModel$verifyCode$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,323:1\n230#2,5:324\n*S KotlinDebug\n*F\n+ 1 LoginConfirmCodeViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/confirmcode/LoginConfirmCodeViewModel$verifyCode$2\n*L\n145#1:324,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginConfirmCodeViewModel$verifyCode$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ LoginConfirmCodeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginConfirmCodeViewModel$verifyCode$2(LoginConfirmCodeViewModel loginConfirmCodeViewModel, String str, Continuation<? super LoginConfirmCodeViewModel$verifyCode$2> continuation) {
        super(2, continuation);
        this.this$0 = loginConfirmCodeViewModel;
        this.$code = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ProcessUseCase.AbstractC5719a abstractC5719a, InterfaceC3414c interfaceC3414c) {
        ((ProcessUseCase.AbstractC5719a.d) abstractC5719a).m23137a().invoke(interfaceC3414c);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(LoginConfirmCodeViewModel loginConfirmCodeViewModel, InterfaceC3414c interfaceC3414c) {
        String str = loginConfirmCodeViewModel.f20182k;
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig = loginConfirmCodeViewModel.f20184m;
        if (viewModelConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            viewModelConfig = null;
        }
        interfaceC3414c.mo15266o("", str, viewModelConfig.getCredential());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginConfirmCodeViewModel$verifyCode$2(this.this$0, this.$code, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r0 == r6) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.loginByEmail.confirmcode.LoginConfirmCodeViewModel$verifyCode$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginConfirmCodeViewModel$verifyCode$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
