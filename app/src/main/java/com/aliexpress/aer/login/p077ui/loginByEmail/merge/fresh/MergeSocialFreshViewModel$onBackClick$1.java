package com.aliexpress.aer.login.p077ui.loginByEmail.merge.fresh;

import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.merge.fresh.MergeSocialFreshViewModel$onBackClick$1", m58029f = "MergeSocialFreshViewModel.kt", m58030i = {}, m58031l = {442}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMergeSocialFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MergeSocialFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshViewModel$onBackClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,458:1\n230#2,5:459\n230#2,5:464\n230#2,5:469\n230#2,5:474\n230#2,5:479\n*S KotlinDebug\n*F\n+ 1 MergeSocialFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/merge/fresh/MergeSocialFreshViewModel$onBackClick$1\n*L\n441#1:459,5\n444#1:464,5\n448#1:469,5\n449#1:474,5\n453#1:479,5\n*E\n"})
/* loaded from: classes4.dex */
public final class MergeSocialFreshViewModel$onBackClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MergeSocialFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSocialFreshViewModel$onBackClick$1(MergeSocialFreshViewModel mergeSocialFreshViewModel, Continuation<? super MergeSocialFreshViewModel$onBackClick$1> continuation) {
        super(2, continuation);
        this.this$0 = mergeSocialFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MergeSocialFreshViewModel$onBackClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object objM23134y;
        Object value3;
        Object value4;
        Object value5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.f20327D.length() != 0) {
                InterfaceC18369w0 interfaceC18369w0M23525d0 = this.this$0.m23525d0();
                do {
                    value = interfaceC18369w0M23525d0.getValue();
                } while (!interfaceC18369w0M23525d0.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, null, false, true, null, null, null, null, null, null, 507, null)));
                return Unit.INSTANCE;
            }
            InterfaceC18369w0 interfaceC18369w0M23525d02 = this.this$0.m23525d0();
            do {
                value2 = interfaceC18369w0M23525d02.getValue();
            } while (!interfaceC18369w0M23525d02.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, null, true, false, null, null, null, null, null, null, 509, null)));
            ProcessUseCase processUseCaseM23523b0 = this.this$0.m23523b0();
            this.label = 1;
            objM23134y = processUseCaseM23523b0.m23134y(this);
            if (objM23134y == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objM23134y = obj;
        }
        if (((ProcessUseCase.AbstractC5719a) objM23134y) instanceof ProcessUseCase.AbstractC5719a.g) {
            InterfaceC18369w0 interfaceC18369w0M23525d03 = this.this$0.m23525d0();
            do {
                value5 = interfaceC18369w0M23525d03.getValue();
            } while (!interfaceC18369w0M23525d03.mo58754e(value5, LoginByEmailUiState.m23569b((LoginByEmailUiState) value5, null, false, true, null, null, null, null, null, null, 507, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w0M23525d04 = this.this$0.m23525d0();
            do {
                value3 = interfaceC18369w0M23525d04.getValue();
            } while (!interfaceC18369w0M23525d04.mo58754e(value3, LoginByEmailUiState.m23569b((LoginByEmailUiState) value3, null, false, false, null, null, null, null, null, null, 509, null)));
            InterfaceC18369w0 interfaceC18369w0M23525d05 = this.this$0.m23525d0();
            do {
                value4 = interfaceC18369w0M23525d05.getValue();
            } while (!interfaceC18369w0M23525d05.mo58754e(value4, LoginByEmailUiState.m23569b((LoginByEmailUiState) value4, null, false, false, null, new LoginByEmailUiState.AbstractC5861b.a(null), null, null, null, null, 495, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MergeSocialFreshViewModel$onBackClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
