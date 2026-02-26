package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmUiState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1", m58029f = "LoginByPhoneConfirmFreshViewModel.kt", m58030i = {}, m58031l = {465}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginByPhoneConfirmFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByPhoneConfirmFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,540:1\n230#2,5:541\n*S KotlinDebug\n*F\n+ 1 LoginByPhoneConfirmFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1\n*L\n478#1:541,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConfirmCodeParams $params;
    int label;
    final /* synthetic */ LoginByPhoneConfirmFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1(LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, ConfirmCodeParams confirmCodeParams, Continuation<? super LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneConfirmFreshViewModel;
        this.$params = confirmCodeParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(InterfaceC15406a interfaceC15406a) {
        interfaceC15406a.mo53494l();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(RegisterPhoneUseCase.AbstractC5721a abstractC5721a, InterfaceC15406a interfaceC15406a) {
        ((RegisterPhoneUseCase.AbstractC5721a.b) abstractC5721a).m23148a().invoke(interfaceC15406a);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM23145c;
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            RegisterPhoneUseCase registerPhoneUseCase = this.this$0.f20783g;
            String safeTicket = this.$params.getSafeTicket();
            this.label = 1;
            objM23145c = registerPhoneUseCase.m23145c(safeTicket, this);
            if (objM23145c == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM23145c = obj;
        }
        final RegisterPhoneUseCase.AbstractC5721a abstractC5721a = (RegisterPhoneUseCase.AbstractC5721a) objM23145c;
        if (abstractC5721a instanceof RegisterPhoneUseCase.AbstractC5721a.c) {
            this.this$0.f20784h.mo24901y(this.$params.getPhone().getUnformattedPhone());
            this.this$0.f20785i.m23333b(((RegisterPhoneUseCase.AbstractC5721a.c) abstractC5721a).m23149a(), this.$params.m22688h(), this.$params.m22691m());
            this.this$0.m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.m0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1.invokeSuspend$lambda$0((InterfaceC15406a) obj2);
                }
            });
        } else if (abstractC5721a instanceof RegisterPhoneUseCase.AbstractC5721a.b) {
            this.this$0.m24777n0(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.n0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1.invokeSuspend$lambda$1(abstractC5721a, (InterfaceC15406a) obj2);
                }
            });
        } else {
            if (!(abstractC5721a instanceof RegisterPhoneUseCase.AbstractC5721a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            RegisterPhoneUseCase.AbstractC5721a.a aVar = (RegisterPhoneUseCase.AbstractC5721a.a) abstractC5721a;
            InterfaceC6292b.a.m24902a(this.this$0.f20784h, null, aVar.mo23147a(), 1, null);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20787k;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, null, false, 0, null, null, null, 0L, new LoginByPhoneConfirmUiState.AbstractC6284a.a(aVar.mo23147a()), null, null, 895, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneConfirmFreshViewModel$executePhoneRegister$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
