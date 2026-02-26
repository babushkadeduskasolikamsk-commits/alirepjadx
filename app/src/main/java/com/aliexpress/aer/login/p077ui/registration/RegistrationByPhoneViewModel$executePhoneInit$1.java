package com.aliexpress.aer.login.p077ui.registration;

import com.aliexpress.aer.login.domain.PhoneInitUseCase;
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
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registration.RegistrationByPhoneViewModel$executePhoneInit$1", m58029f = "RegistrationByPhoneViewModel.kt", m58030i = {}, m58031l = {231}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RegistrationByPhoneViewModel$executePhoneInit$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Credential.Phone $credential;
    int label;
    final /* synthetic */ RegistrationByPhoneViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationByPhoneViewModel$executePhoneInit$1(RegistrationByPhoneViewModel registrationByPhoneViewModel, Credential.Phone phone, Continuation<? super RegistrationByPhoneViewModel$executePhoneInit$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationByPhoneViewModel;
        this.$credential = phone;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationByPhoneViewModel$executePhoneInit$1(this.this$0, this.$credential, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RegistrationByPhoneViewModel$executePhoneInit$1 registrationByPhoneViewModel$executePhoneInit$1;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneInitUseCase phoneInitUseCase = this.this$0.f21245m;
            String countryCode = this.$credential.getPhoneInfo().getCountryCode();
            String phoneNumber = this.$credential.getPhoneInfo().getPhoneNumber();
            EntrySource entrySource = EntrySource.REGISTRATION;
            this.label = 1;
            registrationByPhoneViewModel$executePhoneInit$1 = this;
            obj = PhoneInitUseCase.m23080c(phoneInitUseCase, null, countryCode, phoneNumber, entrySource, registrationByPhoneViewModel$executePhoneInit$1, 1, null);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            registrationByPhoneViewModel$executePhoneInit$1 = this;
        }
        PhoneInitUseCase.AbstractC5717a abstractC5717a = (PhoneInitUseCase.AbstractC5717a) obj;
        registrationByPhoneViewModel$executePhoneInit$1.this$0.m25592g1(abstractC5717a);
        if (abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.b) {
            registrationByPhoneViewModel$executePhoneInit$1.this$0.m25583G0((PhoneInitUseCase.AbstractC5717a.b) abstractC5717a, registrationByPhoneViewModel$executePhoneInit$1.$credential);
        } else {
            if (!(abstractC5717a instanceof PhoneInitUseCase.AbstractC5717a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            registrationByPhoneViewModel$executePhoneInit$1.this$0.m25540H0((PhoneInitUseCase.AbstractC5717a.a) abstractC5717a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RegistrationByPhoneViewModel$executePhoneInit$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
