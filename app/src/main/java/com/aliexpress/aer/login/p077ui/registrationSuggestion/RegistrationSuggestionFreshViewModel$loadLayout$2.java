package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.login.data.models.RegistrationParams;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.registrationSuggestion.RegistrationSuggestionUiState;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshViewModel$loadLayout$2", m58029f = "RegistrationSuggestionFreshViewModel.kt", m58030i = {}, m58031l = {197}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nRegistrationSuggestionFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationSuggestionFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel$loadLayout$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,222:1\n230#2,5:223\n230#2,5:228\n*S KotlinDebug\n*F\n+ 1 RegistrationSuggestionFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel$loadLayout$2\n*L\n203#1:223,5\n207#1:228,5\n*E\n"})
/* loaded from: classes4.dex */
public final class RegistrationSuggestionFreshViewModel$loadLayout$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationSuggestionFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationSuggestionFreshViewModel$loadLayout$2(RegistrationSuggestionFreshViewModel registrationSuggestionFreshViewModel, Continuation<? super RegistrationSuggestionFreshViewModel$loadLayout$2> continuation) {
        super(2, continuation);
        this.this$0 = registrationSuggestionFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationSuggestionFreshViewModel$loadLayout$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Credential.Phone phone;
        Object value;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        C5674c0 c5674c0M22996a = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5703r interfaceC5703r = this.this$0.f21347e;
            RegistrationParams registrationParams = this.this$0.f21354l;
            String formattedPhone = (registrationParams == null || (phone = registrationParams.getPhone()) == null) ? null : phone.getFormattedPhone();
            this.label = 1;
            obj = interfaceC5703r.mo22843c(formattedPhone, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5703r.a aVar = (InterfaceC5703r.a) obj;
        if (aVar instanceof InterfaceC5703r.a.b) {
            c5674c0M22996a = ((InterfaceC5703r.a.b) aVar).m22996a();
        } else if (!(aVar instanceof InterfaceC5703r.a.AbstractC23602a.C23603a) && !(aVar instanceof InterfaceC5703r.a.AbstractC23602a.b)) {
            throw new NoWhenBranchMatchedException();
        }
        C5674c0 c5674c0 = c5674c0M22996a;
        if (c5674c0 == null) {
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f21352j;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, RegistrationSuggestionUiState.m25705b((RegistrationSuggestionUiState) value2, RegistrationSuggestionUiState.ScreenState.ERROR, false, null, null, null, 30, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f21352j;
            do {
                value = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value, RegistrationSuggestionUiState.m25705b((RegistrationSuggestionUiState) value, RegistrationSuggestionUiState.ScreenState.SUCCESS, false, null, c5674c0, null, 22, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RegistrationSuggestionFreshViewModel$loadLayout$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
