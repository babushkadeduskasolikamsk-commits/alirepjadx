package com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshViewModel;
import com.aliexpress.aer.login.tools.domain.ProcessUseCase;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import p040bl.InterfaceC3414c;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.tools.ui.createNewPassword.confirmcode.RecoveryPasswordConfirmCodeViewModel$verifyCode$2", m58029f = "RecoveryPasswordConfirmCodeViewModel.kt", m58030i = {}, m58031l = {127, SecExceptionCode.SEC_ERROR_INIT_PACKAGE_NULL_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RecoveryPasswordConfirmCodeViewModel$verifyCode$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    int label;
    final /* synthetic */ RecoveryPasswordConfirmCodeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecoveryPasswordConfirmCodeViewModel$verifyCode$2(RecoveryPasswordConfirmCodeViewModel recoveryPasswordConfirmCodeViewModel, String str, Continuation<? super RecoveryPasswordConfirmCodeViewModel$verifyCode$2> continuation) {
        super(2, continuation);
        this.this$0 = recoveryPasswordConfirmCodeViewModel;
        this.$code = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(RecoveryPasswordConfirmCodeViewModel recoveryPasswordConfirmCodeViewModel, InterfaceC3414c interfaceC3414c) {
        ConfirmCodeFreshViewModel.ViewModelConfig viewModelConfig = recoveryPasswordConfirmCodeViewModel.f21845l;
        if (viewModelConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            viewModelConfig = null;
        }
        interfaceC3414c.mo15266o("", "", viewModelConfig.getCredential());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ProcessUseCase.AbstractC5771a abstractC5771a, InterfaceC3414c interfaceC3414c) {
        ProcessUseCase.AbstractC5771a.c cVar = (ProcessUseCase.AbstractC5771a.c) abstractC5771a;
        interfaceC3414c.mo15267y(cVar.m23269b(), cVar.m23268a());
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecoveryPasswordConfirmCodeViewModel$verifyCode$2(this.this$0, this.$code, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r11 == r0) goto L17;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.RecoveryPasswordConfirmCodeViewModel$verifyCode$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RecoveryPasswordConfirmCodeViewModel$verifyCode$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
