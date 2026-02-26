package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState;
import com.aliexpress.aer.login.tools.data.models.ProcessStateRequestBody;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1", m58029f = "LoginEnterPasswordFreshViewModel.kt", m58030i = {}, m58031l = {56}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginEnterPasswordFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginEnterPasswordFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,236:1\n230#2,5:237\n230#2,5:242\n230#2,5:247\n*S KotlinDebug\n*F\n+ 1 LoginEnterPasswordFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1\n*L\n55#1:237,5\n61#1:242,5\n66#1:247,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginEnterPasswordFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1(LoginEnterPasswordFreshViewModel loginEnterPasswordFreshViewModel, Continuation<? super LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = loginEnterPasswordFreshViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2(ProcessUseCase.AbstractC5719a abstractC5719a, InterfaceC15406a interfaceC15406a) {
        ((ProcessUseCase.AbstractC5719a.g) abstractC5719a).m23140c().invoke(interfaceC15406a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object objM23123u;
        Object value2;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20042i;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, null, true, false, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            ProcessUseCase processUseCase = this.this$0.f20037d;
            ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD;
            String str = this.this$0.f20044k;
            this.label = 1;
            objM23123u = ProcessUseCase.m23123u(processUseCase, processType, str, null, null, null, null, this, 60, null);
            if (objM23123u == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM23123u = obj;
        }
        final ProcessUseCase.AbstractC5719a abstractC5719a = (ProcessUseCase.AbstractC5719a) objM23123u;
        if (abstractC5719a instanceof ProcessUseCase.AbstractC5719a.g) {
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f20042i;
            do {
                value3 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value3, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value3, null, false, false, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null)));
            this.this$0.m23673f0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.e1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1.invokeSuspend$lambda$2(abstractC5719a, (InterfaceC15406a) obj2);
                }
            });
        } else {
            InterfaceC18369w0 interfaceC18369w03 = this.this$0.f20042i;
            do {
                value2 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value2, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value2, null, false, false, null, new LoginEnterPasswordUiState.AbstractC5878a.a(null), null, null, 109, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginEnterPasswordFreshViewModel$onForgotPasswordButtonClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
