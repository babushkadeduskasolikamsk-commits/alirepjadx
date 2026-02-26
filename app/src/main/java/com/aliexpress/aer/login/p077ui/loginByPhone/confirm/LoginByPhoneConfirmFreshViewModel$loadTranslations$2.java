package com.aliexpress.aer.login.p077ui.loginByPhone.confirm;

import com.aliexpress.aer.login.p077ui.TranslationProvider;
import com.aliexpress.aer.login.p077ui.loginByPhone.confirm.LoginByPhoneConfirmUiState;
import java.util.List;
import kotlin.Metadata;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.confirm.LoginByPhoneConfirmFreshViewModel$loadTranslations$2", m58029f = "LoginByPhoneConfirmFreshViewModel.kt", m58030i = {}, m58031l = {110}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginByPhoneConfirmFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByPhoneConfirmFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshViewModel$loadTranslations$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,540:1\n230#2,5:541\n230#2,5:546\n*S KotlinDebug\n*F\n+ 1 LoginByPhoneConfirmFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/confirm/LoginByPhoneConfirmFreshViewModel$loadTranslations$2\n*L\n112#1:541,5\n114#1:546,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByPhoneConfirmFreshViewModel$loadTranslations$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByPhoneConfirmFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneConfirmFreshViewModel$loadTranslations$2(LoginByPhoneConfirmFreshViewModel loginByPhoneConfirmFreshViewModel, Continuation<? super LoginByPhoneConfirmFreshViewModel$loadTranslations$2> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneConfirmFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneConfirmFreshViewModel$loadTranslations$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM23381b;
        Object value;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            TranslationProvider.C5791a c5791a = TranslationProvider.f19863d;
            List list = this.this$0.f20791o;
            this.label = 1;
            objM23381b = c5791a.m23381b(list, this);
            if (objM23381b == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM23381b = obj;
        }
        TranslationProvider translationProvider = (TranslationProvider) objM23381b;
        if (translationProvider == null) {
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20787k;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value2, LoginByPhoneConfirmUiState.ScreenState.ERROR, false, 0, null, null, null, 0L, null, null, null, 1022, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f20787k;
            do {
                value = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value, LoginByPhoneConfirmUiState.m24801b((LoginByPhoneConfirmUiState) value, LoginByPhoneConfirmUiState.ScreenState.SUCCESS, false, 0, null, null, null, 0L, null, translationProvider, null, 766, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneConfirmFreshViewModel$loadTranslations$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
