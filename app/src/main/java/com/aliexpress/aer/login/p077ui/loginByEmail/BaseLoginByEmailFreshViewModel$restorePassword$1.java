package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.BaseLoginByEmailFreshViewModel$restorePassword$1", m58029f = "BaseLoginByEmailFreshViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_NULL_APPLICTION_CONTEXT}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nBaseLoginByEmailFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseLoginByEmailFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/BaseLoginByEmailFreshViewModel$restorePassword$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,146:1\n230#2,5:147\n230#2,5:152\n230#2,5:157\n*S KotlinDebug\n*F\n+ 1 BaseLoginByEmailFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/BaseLoginByEmailFreshViewModel$restorePassword$1\n*L\n115#1:147,5\n125#1:152,5\n128#1:157,5\n*E\n"})
/* loaded from: classes4.dex */
public final class BaseLoginByEmailFreshViewModel$restorePassword$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ BaseLoginByEmailFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoginByEmailFreshViewModel$restorePassword$1(BaseLoginByEmailFreshViewModel baseLoginByEmailFreshViewModel, String str, Continuation<? super BaseLoginByEmailFreshViewModel$restorePassword$1> continuation) {
        super(2, continuation);
        this.this$0 = baseLoginByEmailFreshViewModel;
        this.$email = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(ProcessUseCase.AbstractC5719a abstractC5719a, InterfaceC15406a interfaceC15406a) {
        ((ProcessUseCase.AbstractC5719a.g) abstractC5719a).m23140c().invoke(interfaceC15406a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLoginByEmailFreshViewModel$restorePassword$1(this.this$0, this.$email, continuation);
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
            InterfaceC18369w0 interfaceC18369w0M23525d0 = this.this$0.m23525d0();
            do {
                value = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, true, false, null, null, null, null, null, null, 509, null)));
            ProcessUseCase processUseCaseM23523b0 = this.this$0.m23523b0();
            ProcessStateRequestBody.ProcessType processType = ProcessStateRequestBody.ProcessType.RECOVER_PASSWORD;
            String str = this.$email;
            this.label = 1;
            objM23123u = ProcessUseCase.m23123u(processUseCaseM23523b0, processType, str, null, null, null, null, this, 60, null);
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
            this.this$0.m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByEmail.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BaseLoginByEmailFreshViewModel$restorePassword$1.invokeSuspend$lambda$1(abstractC5719a, (InterfaceC15406a) obj2);
                }
            });
        } else {
            InterfaceC18369w0 interfaceC18369w0M23525d02 = this.this$0.m23525d0();
            do {
                value2 = interfaceC18369w0M23525d02.getValue();
            } while (!interfaceC18369w0M23525d02.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(null), null, null, null, null, 495, null)));
        }
        InterfaceC18369w0 interfaceC18369w0M23525d03 = this.this$0.m23525d0();
        do {
            value3 = interfaceC18369w0M23525d03.getValue();
        } while (!interfaceC18369w0M23525d03.mo58754e(value3, LoginByEmailUiState.m23569b((LoginByEmailUiState) value3, null, false, false, null, null, null, null, null, null, 509, null)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((BaseLoginByEmailFreshViewModel$restorePassword$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
