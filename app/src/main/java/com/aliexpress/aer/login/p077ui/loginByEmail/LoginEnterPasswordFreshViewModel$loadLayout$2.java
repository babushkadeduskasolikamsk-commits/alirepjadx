package com.aliexpress.aer.login.p077ui.loginByEmail;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginEnterPasswordUiState;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.LoginEnterPasswordFreshViewModel$loadLayout$2", m58029f = "LoginEnterPasswordFreshViewModel.kt", m58030i = {}, m58031l = {93}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginEnterPasswordFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginEnterPasswordFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshViewModel$loadLayout$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,236:1\n230#2,5:237\n230#2,5:242\n*S KotlinDebug\n*F\n+ 1 LoginEnterPasswordFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/LoginEnterPasswordFreshViewModel$loadLayout$2\n*L\n99#1:237,5\n103#1:242,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginEnterPasswordFreshViewModel$loadLayout$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginEnterPasswordFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginEnterPasswordFreshViewModel$loadLayout$2(LoginEnterPasswordFreshViewModel loginEnterPasswordFreshViewModel, Continuation<? super LoginEnterPasswordFreshViewModel$loadLayout$2> continuation) {
        super(2, continuation);
        this.this$0 = loginEnterPasswordFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginEnterPasswordFreshViewModel$loadLayout$2(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C5674c0 c5674c0M22996a;
        Object value;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5703r interfaceC5703r = this.this$0.f20038e;
            String str = this.this$0.f20044k;
            this.label = 1;
            obj = interfaceC5703r.mo22848h(str, this);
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
        } else {
            if (!(aVar instanceof InterfaceC5703r.a.AbstractC23602a.C23603a) && !(aVar instanceof InterfaceC5703r.a.AbstractC23602a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            c5674c0M22996a = null;
        }
        if (c5674c0M22996a == null) {
            InterfaceC18369w0 interfaceC18369w0 = this.this$0.f20042i;
            do {
                value2 = interfaceC18369w0.getValue();
            } while (!interfaceC18369w0.mo58754e(value2, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value2, LoginEnterPasswordUiState.ScreenState.ERROR, false, false, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w02 = this.this$0.f20042i;
            do {
                value = interfaceC18369w02.getValue();
            } while (!interfaceC18369w02.mo58754e(value, LoginEnterPasswordUiState.m23692b((LoginEnterPasswordUiState) value, LoginEnterPasswordUiState.ScreenState.SUCCESS, false, false, null, null, c5674c0M22996a, null, 94, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginEnterPasswordFreshViewModel$loadLayout$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
