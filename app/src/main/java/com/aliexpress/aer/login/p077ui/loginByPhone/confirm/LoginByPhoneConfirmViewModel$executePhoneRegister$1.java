package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.data.models.ConfirmCodeParams;
import com.aliexpress.aer.login.domain.RegisterPhoneUseCase;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.InterfaceC6292b;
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
import kotlinx.coroutines.InterfaceC18448n0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmViewModel$executePhoneRegister$1", m58029f = "LoginByPhoneConfirmViewModel.kt", m58030i = {}, m58031l = {529}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmViewModel$executePhoneRegister$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ ConfirmCodeParams $params;
    int label;
    final /* synthetic */ LoginByPhoneConfirmViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneConfirmViewModel$executePhoneRegister$1(LoginByPhoneConfirmViewModel loginByPhoneConfirmViewModel, ConfirmCodeParams confirmCodeParams, Continuation<? super LoginByPhoneConfirmViewModel$executePhoneRegister$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneConfirmViewModel;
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
        return new LoginByPhoneConfirmViewModel$executePhoneRegister$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            RegisterPhoneUseCase registerPhoneUseCase = this.this$0.f20810l;
            String safeTicket = this.$params.getSafeTicket();
            this.label = 1;
            obj = registerPhoneUseCase.m23145c(safeTicket, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        final RegisterPhoneUseCase.AbstractC5721a abstractC5721a = (RegisterPhoneUseCase.AbstractC5721a) obj;
        if (abstractC5721a instanceof RegisterPhoneUseCase.AbstractC5721a.c) {
            this.this$0.f20811m.mo24901y(this.$params.getPhone().getUnformattedPhone());
            this.this$0.f20812n.m23333b(((RegisterPhoneUseCase.AbstractC5721a.c) abstractC5721a).m23149a(), this.$params.m22688h(), this.$params.m22691m());
            this.this$0.mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.y0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoginByPhoneConfirmViewModel$executePhoneRegister$1.invokeSuspend$lambda$0((InterfaceC15406a) obj2);
                }
            });
        } else if (abstractC5721a instanceof RegisterPhoneUseCase.AbstractC5721a.a) {
            RegisterPhoneUseCase.AbstractC5721a.a aVar = (RegisterPhoneUseCase.AbstractC5721a.a) abstractC5721a;
            InterfaceC6292b.a.m24902a(this.this$0.f20811m, null, aVar.mo23147a(), 1, null);
            this.this$0.mo19562h().getDisplayUndefinedError().invoke(aVar.mo23147a());
        } else {
            if (!(abstractC5721a instanceof RegisterPhoneUseCase.AbstractC5721a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.mo19562h().getExecuteNavigation().invoke(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.confirm.z0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LoginByPhoneConfirmViewModel$executePhoneRegister$1.invokeSuspend$lambda$1(abstractC5721a, (InterfaceC15406a) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneConfirmViewModel$executePhoneRegister$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
