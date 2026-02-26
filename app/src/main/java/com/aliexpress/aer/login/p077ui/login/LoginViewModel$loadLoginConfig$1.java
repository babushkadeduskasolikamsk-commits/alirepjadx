package com.aliexpress.aer.login.p077ui.login;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.p077ui.login.LoginView;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.login.LoginViewModel$loadLoginConfig$1", m58029f = "LoginViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginViewModel$loadLoginConfig$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel$loadLoginConfig$1(LoginViewModel loginViewModel, Continuation<? super LoginViewModel$loadLoginConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = loginViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginViewModel$loadLoginConfig$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            LoginView.ScreenState screenState = LoginView.ScreenState.LOADING;
            InterfaceC5759d interfaceC5759d = this.this$0.f19919i;
            this.label = 1;
            obj = interfaceC5759d.mo23223a(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        InterfaceC5759d.a aVar = (InterfaceC5759d.a) obj;
        if (aVar instanceof InterfaceC5759d.a.b) {
            this.this$0.mo19562h().mo23450Q(LoginView.ScreenState.SUCCESS);
            this.this$0.m23476u0(((InterfaceC5759d.a.b) aVar).m23242a(), this.this$0.m23469k0());
        } else {
            if (!(aVar instanceof InterfaceC5759d.a.AbstractC23632a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.this$0.mo19562h().mo23450Q(LoginView.ScreenState.ERROR);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginViewModel$loadLoginConfig$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
