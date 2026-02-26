package com.aliexpress.aer.login.p077ui.loginUnified.fresh;

import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginUnified.fresh.LoginUnifiedUiState;
import com.aliexpress.aer.login.tools.EntrySource;
import com.aliexpress.aer.login.tools.dto.Credential;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginUnified.fresh.LoginUnifiedFreshViewModel$executePhoneInit$2", m58029f = "LoginUnifiedFreshViewModel.kt", m58030i = {}, m58031l = {232}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginUnifiedFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginUnifiedFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshViewModel$executePhoneInit$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,430:1\n230#2,5:431\n*S KotlinDebug\n*F\n+ 1 LoginUnifiedFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginUnified/fresh/LoginUnifiedFreshViewModel$executePhoneInit$2\n*L\n237#1:431,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginUnifiedFreshViewModel$executePhoneInit$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Credential.Phone $phone;
    int label;
    final /* synthetic */ LoginUnifiedFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginUnifiedFreshViewModel$executePhoneInit$2(LoginUnifiedFreshViewModel loginUnifiedFreshViewModel, Credential.Phone phone, Continuation<? super LoginUnifiedFreshViewModel$executePhoneInit$2> continuation) {
        super(2, continuation);
        this.this$0 = loginUnifiedFreshViewModel;
        this.$phone = phone;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginUnifiedFreshViewModel$executePhoneInit$2(this.this$0, this.$phone, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM23080c;
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneInitUseCase phoneInitUseCase = this.this$0.f20990f;
            String countryCode = this.$phone.getPhoneInfo().getCountryCode();
            String phoneNumber = this.$phone.getPhoneInfo().getPhoneNumber();
            EntrySource entrySource = EntrySource.LOGIN;
            this.label = 1;
            objM23080c = PhoneInitUseCase.m23080c(phoneInitUseCase, null, countryCode, phoneNumber, entrySource, this, 1, null);
            if (objM23080c == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM23080c = obj;
        }
        PhoneInitUseCase.AbstractC5717a abstractC5717a = (PhoneInitUseCase.AbstractC5717a) objM23080c;
        InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20994j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, LoginUnifiedUiState.m25183b((LoginUnifiedUiState) value, LoginUnifiedUiState.ScreenState.SUCCESS, false, null, null, null, null, null, null, null, null, 1022, null)));
        this.this$0.m25136Q0(abstractC5717a);
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            this.this$0.m25163p0((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a, this.$phone);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.m25161n0((PhoneInitUseCase.AbstractC5717a.a) abstractC5717a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginUnifiedFreshViewModel$executePhoneInit$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
