package com.aliexpress.aer.login.p077ui.registrationSuggestion;

import com.aliexpress.aer.login.data.repositories.InterfaceC5694m0;
import com.aliexpress.aer.login.tools.utils.AbstractC5790c;
import com.aliexpress.aer.login.tools.utils.C5789b;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshViewModel$onLoginAnotherAccountButtonClick$1", m58029f = "RegistrationSuggestionFreshViewModel.kt", m58030i = {}, m58031l = {165}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nRegistrationSuggestionFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RegistrationSuggestionFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel$onLoginAnotherAccountButtonClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,222:1\n230#2,5:223\n*S KotlinDebug\n*F\n+ 1 RegistrationSuggestionFreshViewModel.kt\ncom/aliexpress/aer/login/ui/registrationSuggestion/RegistrationSuggestionFreshViewModel$onLoginAnotherAccountButtonClick$1\n*L\n164#1:223,5\n*E\n"})
/* renamed from: com.aliexpress.aer.login.ui.registrationSuggestion.RegistrationSuggestionFreshViewModel$onLoginAnotherAccountButtonClick$1 */
/* loaded from: classes4.dex */
public final class C6632xd2b11b00 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RegistrationSuggestionFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6632xd2b11b00(RegistrationSuggestionFreshViewModel registrationSuggestionFreshViewModel, Continuation<? super C6632xd2b11b00> continuation) {
        super(2, continuation);
        this.this$0 = registrationSuggestionFreshViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$1(InterfaceC15406a interfaceC15406a) {
        interfaceC15406a.mo53482D();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6632xd2b11b00(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f21352j;
            do {
                value = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value, RegistrationSuggestionUiState.m25705b((RegistrationSuggestionUiState) value, null, true, null, null, null, 29, null)));
            InterfaceC5694m0 interfaceC5694m0 = this.this$0.f21346d;
            String strM23364d = AbstractC5790c.m23364d(C5789b.f19857a.m23356a(), null, 1, null);
            this.label = 1;
            obj = interfaceC5694m0.mo22877b(strM23364d, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.m25690b0(new Function1() { // from class: com.aliexpress.aer.login.ui.registrationSuggestion.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return C6632xd2b11b00.invokeSuspend$lambda$1((InterfaceC15406a) obj2);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((C6632xd2b11b00) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
