package com.aliexpress.aer.login.p077ui.loginByPhone;

import com.aliexpress.aer.login.domain.PhoneInitUseCase;
import com.aliexpress.aer.login.tools.dto.Credential;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.BaseLoginByPhoneFreshViewModel$executeRequestCode$1", m58029f = "BaseLoginByPhoneFreshViewModel.kt", m58030i = {}, m58031l = {46}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nBaseLoginByPhoneFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseLoginByPhoneFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/BaseLoginByPhoneFreshViewModel$executeRequestCode$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,143:1\n230#2,5:144\n230#2,5:149\n*S KotlinDebug\n*F\n+ 1 BaseLoginByPhoneFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByPhone/BaseLoginByPhoneFreshViewModel$executeRequestCode$1\n*L\n45#1:144,5\n47#1:149,5\n*E\n"})
/* loaded from: classes4.dex */
public final class BaseLoginByPhoneFreshViewModel$executeRequestCode$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BaseLoginByPhoneFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoginByPhoneFreshViewModel$executeRequestCode$1(BaseLoginByPhoneFreshViewModel baseLoginByPhoneFreshViewModel, Continuation<? super BaseLoginByPhoneFreshViewModel$executeRequestCode$1> continuation) {
        super(2, continuation);
        this.this$0 = baseLoginByPhoneFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseLoginByPhoneFreshViewModel$executeRequestCode$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC18369w0 interfaceC18369w0M24205c0 = this.this$0.m24205c0();
            do {
                value = interfaceC18369w0M24205c0.getValue();
            } while (!interfaceC18369w0M24205c0.mo58754e(value, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value, null, true, null, null, null, 29, null)));
            BaseLoginByPhoneFreshViewModel baseLoginByPhoneFreshViewModel = this.this$0;
            Credential.Phone phoneMo24203a0 = baseLoginByPhoneFreshViewModel.mo24203a0();
            PhoneInitUseCase phoneInitUseCase = this.this$0.f20432d;
            this.label = 1;
            if (baseLoginByPhoneFreshViewModel.m24199i0(phoneMo24203a0, phoneInitUseCase, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC18369w0 interfaceC18369w0M24205c02 = this.this$0.m24205c0();
        do {
            value2 = interfaceC18369w0M24205c02.getValue();
        } while (!interfaceC18369w0M24205c02.mo58754e(value2, LoginByPhoneUiState.m24226b((LoginByPhoneUiState) value2, null, false, null, null, null, 29, null)));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((BaseLoginByPhoneFreshViewModel$executeRequestCode$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
