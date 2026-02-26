package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.loginByEmail.LoginByEmailUiState;
import io.appmetrica.analytics.AppMetricaDefaultValues;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainFreshViewModel$loadLayout$2", m58029f = "LoginByEmailAgainFreshViewModel.kt", m58030i = {}, m58031l = {AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nLoginByEmailAgainFreshViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginByEmailAgainFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshViewModel$loadLayout$2\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,107:1\n230#2,5:108\n230#2,5:113\n*S KotlinDebug\n*F\n+ 1 LoginByEmailAgainFreshViewModel.kt\ncom/aliexpress/aer/login/ui/loginByEmail/again/LoginByEmailAgainFreshViewModel$loadLayout$2\n*L\n96#1:108,5\n100#1:113,5\n*E\n"})
/* loaded from: classes4.dex */
public final class LoginByEmailAgainFreshViewModel$loadLayout$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByEmailAgainFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailAgainFreshViewModel$loadLayout$2(LoginByEmailAgainFreshViewModel loginByEmailAgainFreshViewModel, Continuation<? super LoginByEmailAgainFreshViewModel$loadLayout$2> continuation) {
        super(2, continuation);
        this.this$0 = loginByEmailAgainFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByEmailAgainFreshViewModel$loadLayout$2(this.this$0, continuation);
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
            InterfaceC5703r interfaceC5703r = this.this$0.f20107l;
            String strMo23520Y = this.this$0.mo23520Y();
            String str = this.this$0.f20112q;
            this.label = 1;
            obj = interfaceC5703r.mo22845e(strMo23520Y, str, this);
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
            InterfaceC18369w0 interfaceC18369w0M23525d0 = this.this$0.m23525d0();
            do {
                value2 = interfaceC18369w0M23525d0.getValue();
            } while (!interfaceC18369w0M23525d0.mo58754e(value2, LoginByEmailUiState.m23569b((LoginByEmailUiState) value2, LoginByEmailUiState.ScreenState.ERROR, false, false, null, null, null, null, null, null, 510, null)));
        } else {
            InterfaceC18369w0 interfaceC18369w0M23525d02 = this.this$0.m23525d0();
            do {
                value = interfaceC18369w0M23525d02.getValue();
            } while (!interfaceC18369w0M23525d02.mo58754e(value, LoginByEmailUiState.m23569b((LoginByEmailUiState) value, LoginByEmailUiState.ScreenState.SUCCESS, false, false, null, null, null, c5674c0M22996a, null, null, 446, null)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByEmailAgainFreshViewModel$loadLayout$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
