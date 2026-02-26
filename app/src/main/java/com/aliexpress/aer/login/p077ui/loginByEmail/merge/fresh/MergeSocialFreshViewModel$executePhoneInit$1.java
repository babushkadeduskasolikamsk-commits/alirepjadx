package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel$executePhoneInit$1", m58029f = "MergeSocialFreshViewModel.kt", m58030i = {}, m58031l = {264}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMergeSocialFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeSocialFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshViewModel$executePhoneInit$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,458:1\n230#2,5:459\n*S KotlinDebug\n*F\n+ 1 MergeSocialFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshViewModel$executePhoneInit$1\n*L\n276#1:459,5\n*E\n"})
/* loaded from: classes4.dex */
public final class MergeSocialFreshViewModel$executePhoneInit$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Credential.Phone $phone;
    int label;
    final /* synthetic */ MergeSocialFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialFreshViewModel$executePhoneInit$1(MergeSocialFreshViewModel mergeSocialFreshViewModel, Credential.Phone phone, Continuation<? super MergeSocialFreshViewModel$executePhoneInit$1> continuation) {
        super(2, continuation);
        this.this$0 = mergeSocialFreshViewModel;
        this.$phone = phone;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MergeSocialFreshViewModel$executePhoneInit$1(this.this$0, this.$phone, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM23080c;
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneInitUseCase phoneInitUseCase = this.this$0.f20334p;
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
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            this.this$0.m24117E0((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a, this.$phone);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC18369w0 interfaceC18369w0M23525d0 = this.this$0.m23525d0();
            do {
                value = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(((PhoneInitUseCase.AbstractC5717a.a) abstractC5717a).mo23083a()), null, null, null, null, 495, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MergeSocialFreshViewModel$executePhoneInit$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
