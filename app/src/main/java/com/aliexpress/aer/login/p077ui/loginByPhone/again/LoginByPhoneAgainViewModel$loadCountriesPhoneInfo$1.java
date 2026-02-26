package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5757b;
import com.aliexpress.aer.login.tools.dto.Credential;
import com.aliexpress.aer.login.tools.mask.PhoneMask;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.InterfaceC18448n0;
import pk.AbstractC20239j;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1", m58029f = "LoginByPhoneAgainViewModel.kt", m58030i = {}, m58031l = {127}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByPhoneAgainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1(LoginByPhoneAgainViewModel loginByPhoneAgainViewModel, Continuation<? super LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneAgainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String unformattedPhone;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5757b interfaceC5757b = this.this$0.f20488p;
            this.label = 1;
            obj = interfaceC5757b.mo23222a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5757b.a aVar = (InterfaceC5757b.a) obj;
        if (aVar instanceof InterfaceC5757b.a.b) {
            Credential.Phone.PhoneInfo phoneInfo = new Credential.Phone.PhoneInfo(this.this$0.f20492t, this.this$0.f20493u);
            PhoneMask phoneMaskM64779a = AbstractC20239j.m64779a(((InterfaceC5757b.a.b) aVar).m23238a(), this.this$0.f20492t);
            LoginByPhoneAgainViewModel loginByPhoneAgainViewModel = this.this$0;
            if (phoneMaskM64779a == null || (unformattedPhone = phoneMaskM64779a.m23298a(phoneInfo.getPhoneNumber())) == null) {
                unformattedPhone = phoneInfo.getUnformattedPhone();
            }
            loginByPhoneAgainViewModel.m24330N0(new Credential.Phone(phoneInfo, unformattedPhone));
            this.this$0.m24314G0();
        } else {
            if (!Intrinsics.areEqual(aVar, InterfaceC5757b.a.C23631a.f19781a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.mo19562h().mo24261R(InterfaceC6109a0.a.C23647a.f20503a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneAgainViewModel$loadCountriesPhoneInfo$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
