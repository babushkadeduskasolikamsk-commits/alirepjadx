package com.aliexpress.aer.login.p077ui.loginByPhone.bind;

import com.aliexpress.aer.login.domain.BindPhoneUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import p301ik.InterfaceC15406a;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.bind.BindPhoneWithEmailFreshViewModel$handleSuccess$2", m58029f = "BindPhoneWithEmailFreshViewModel.kt", m58030i = {}, m58031l = {95}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nBindPhoneWithEmailFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BindPhoneWithEmailFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshViewModel$handleSuccess$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,155:1\n230#2,5:156\n230#2,5:161\n230#2,5:166\n*S KotlinDebug\n*F\n+ 1 BindPhoneWithEmailFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/bind/BindPhoneWithEmailFreshViewModel$handleSuccess$2\n*L\n94#1:156,5\n98#1:161,5\n109#1:166,5\n*E\n"})
/* loaded from: classes4.dex */
public final class BindPhoneWithEmailFreshViewModel$handleSuccess$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindPhoneWithEmailFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindPhoneWithEmailFreshViewModel$handleSuccess$2(BindPhoneWithEmailFreshViewModel bindPhoneWithEmailFreshViewModel, Continuation<? super BindPhoneWithEmailFreshViewModel$handleSuccess$2> continuation) {
        super(2, continuation);
        this.this$0 = bindPhoneWithEmailFreshViewModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(InterfaceC15406a interfaceC15406a) {
        interfaceC15406a.mo53494l();
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindPhoneWithEmailFreshViewModel$handleSuccess$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object objM23033a;
        Object value2;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0M23525d0 = this.this$0.m23525d0();
            do {
                value = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, true, false, null, null, null, null, null, null, 509, null)));
            BindPhoneUseCase bindPhoneUseCase = this.this$0.f20561l;
            String str = this.this$0.f20566q;
            this.label = 1;
            objM23033a = bindPhoneUseCase.m23033a(str, this);
            if (objM23033a == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM23033a = obj;
        }
        BindPhoneUseCase.AbstractC5712a abstractC5712a = (BindPhoneUseCase.AbstractC5712a) objM23033a;
        if (abstractC5712a instanceof BindPhoneUseCase.AbstractC5712a.a) {
            BindPhoneUseCase.AbstractC5712a.a aVar = (BindPhoneUseCase.AbstractC5712a.a) abstractC5712a;
            this.this$0.f20563n.mo24617s(null, aVar.mo23034a());
            InterfaceC18369w0 interfaceC18369w0M23525d02 = this.this$0.m23525d0();
            do {
                value3 = interfaceC18369w0M23525d02.getValue();
            } while (!interfaceC18369w0M23525d02.mo58754e(value3, LoginByEmailUiState.m23569b((LoginByEmailUiState) value3, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(aVar.mo23034a()), null, null, null, null, 493, null)));
        } else {
            if (!(abstractC5712a instanceof BindPhoneUseCase.AbstractC5712a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.f20563n.mo24613P(Boxing.boxBoolean(true));
            InterfaceC18369w0 interfaceC18369w0M23525d03 = this.this$0.m23525d0();
            do {
                value2 = interfaceC18369w0M23525d03.getValue();
            } while (!interfaceC18369w0M23525d03.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, null, false, false, null, null, null, null, null, null, 509, null)));
            this.this$0.m23518W(new Function1() { // from class: com.aliexpress.aer.login.ui.loginByPhone.bind.k0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BindPhoneWithEmailFreshViewModel$handleSuccess$2.invokeSuspend$lambda$3((InterfaceC15406a) obj2);
                }
            });
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((BindPhoneWithEmailFreshViewModel$handleSuccess$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
