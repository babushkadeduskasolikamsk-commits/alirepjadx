package com.aliexpress.aer.login.p077ui.registration;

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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$onContinueButtonClick$1", m58029f = "RegistrationByPhoneFreshViewModel.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nRegistrationByPhoneFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationByPhoneFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshViewModel$onContinueButtonClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,366:1\n230#2,5:367\n230#2,5:372\n*S KotlinDebug\n*F\n+ 1 RegistrationByPhoneFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registration/RegistrationByPhoneFreshViewModel$onContinueButtonClick$1\n*L\n76#1:367,5\n78#1:372,5\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationByPhoneFreshViewModel$onContinueButtonClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationByPhoneFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationByPhoneFreshViewModel$onContinueButtonClick$1(RegistrationByPhoneFreshViewModel registrationByPhoneFreshViewModel, Continuation<? super RegistrationByPhoneFreshViewModel$onContinueButtonClick$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationByPhoneFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationByPhoneFreshViewModel$onContinueButtonClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC18369w0 interfaceC18369w0 = this.this$0.f21225j;
        do {
            value = interfaceC18369w0.getValue();
        } while (!interfaceC18369w0.mo58754e(value, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value, null, true, null, null, null, null, null, null, 253, null)));
        RegistrationByPhoneFreshViewModel registrationByPhoneFreshViewModel = this.this$0;
        registrationByPhoneFreshViewModel.m25479Q0(registrationByPhoneFreshViewModel.f21227l, this.this$0.f21228m);
        InterfaceC18369w0 interfaceC18369w02 = this.this$0.f21225j;
        do {
            value2 = interfaceC18369w02.getValue();
        } while (!interfaceC18369w02.mo58754e(value2, RegistrationByPhoneUiState.m25524b((RegistrationByPhoneUiState) value2, null, false, null, null, null, null, null, null, 253, null)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RegistrationByPhoneFreshViewModel$onContinueButtonClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
