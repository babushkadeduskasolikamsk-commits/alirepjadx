package com.aliexpress.aer.login.p077ui.loginByEmail.confirmcode;

import com.aliexpress.aer.login.domain.ProcessUseCase;
import com.aliexpress.aer.login.p077ui.tools.p079ui.confirmCode.AbstractC6819u;
import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.confirmcode.ConfirmCodeFreshUiState;
import com.p125uc.webview.export.cyclone.ErrorCode;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.confirmcode.LoginConfirmCodeViewModel$onBackClick$1", m58029f = "LoginConfirmCodeViewModel.kt", m58030i = {}, m58031l = {73}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginConfirmCodeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginConfirmCodeViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/confirmcode/LoginConfirmCodeViewModel$onBackClick$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,323:1\n230#2,5:324\n230#2,5:329\n230#2,5:334\n*S KotlinDebug\n*F\n+ 1 LoginConfirmCodeViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/confirmcode/LoginConfirmCodeViewModel$onBackClick$1\n*L\n72#1:324,5\n75#1:329,5\n83#1:334,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginConfirmCodeViewModel$onBackClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginConfirmCodeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginConfirmCodeViewModel$onBackClick$1(LoginConfirmCodeViewModel loginConfirmCodeViewModel, Continuation<? super LoginConfirmCodeViewModel$onBackClick$1> continuation) {
        super(2, continuation);
        this.this$0 = loginConfirmCodeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginConfirmCodeViewModel$onBackClick$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object value;
        Object value2;
        Object objM23134y;
        Object value3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.f20182k.length() != 0) {
                InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20179h;
                do {
                    value = interfaceC18369w0.getValue();
                } while (!interfaceC18369w0.mo58754e(value, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value, null, false, true, null, 0, null, null, 0L, null, null, 1019, null)));
                return Unit.INSTANCE;
            }
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f20179h;
            do {
                value2 = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value2, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value2, null, false, false, AbstractC6819u.b.f21671a, 0, null, null, 0L, null, null, ErrorCode.PAK_FILE_HASH_MISMATCH, null)));
            ProcessUseCase processUseCase = this.this$0.f20175d;
            this.label = 1;
            objM23134y = processUseCase.m23134y(this);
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
            InterfaceC18369w0 interfaceC18369w03 = this.this$0.f20179h;
            do {
                value3 = interfaceC18369w03.getValue();
            } while (!interfaceC18369w03.mo58754e(value3, ConfirmCodeFreshUiState.m26384b((ConfirmCodeFreshUiState) value3, null, false, true, null, 0, null, null, 0L, null, null, 1019, null)));
        } else {
            this.this$0.m23899i0(null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginConfirmCodeViewModel$onBackClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
