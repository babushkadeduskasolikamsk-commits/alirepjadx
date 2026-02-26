package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel$onVerify$1", m58029f = "LoginByPhoneConfirmFreshViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_LOAD_REQUIREMENT_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFreshViewModel$onVerify$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $sessionId;
    final /* synthetic */ String $token;
    int label;
    final /* synthetic */ LoginByPhoneConfirmFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneConfirmFreshViewModel$onVerify$1(LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, String str, String str2, Continuation<? super LoginByPhoneConfirmFreshViewModel$onVerify$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneConfirmFreshViewModel;
        this.$sessionId = str;
        this.$token = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneConfirmFreshViewModel$onVerify$1(this.this$0, this.$sessionId, this.$token, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ConfirmCodeParams confirmCodeParams;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel = this.this$0;
            ConfirmCodeParams confirmCodeParams2 = loginByPhoneConfirmFreshViewModel.f20792p;
            ConfirmCodeParams confirmCodeParams3 = null;
            if (confirmCodeParams2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
                confirmCodeParams = null;
            } else {
                confirmCodeParams = confirmCodeParams2;
            }
            loginByPhoneConfirmFreshViewModel.f20792p = ConfirmCodeParams.m22683c(confirmCodeParams, null, null, null, null, 0, null, 0, this.$sessionId, null, 383, null);
            LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel2 = this.this$0;
            ConfirmCodeParams confirmCodeParams4 = loginByPhoneConfirmFreshViewModel2.f20792p;
            if (confirmCodeParams4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("params");
            } else {
                confirmCodeParams3 = confirmCodeParams4;
            }
            String str = this.$token;
            this.label = 1;
            if (loginByPhoneConfirmFreshViewModel2.m24756T0(confirmCodeParams3, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneConfirmFreshViewModel$onVerify$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
