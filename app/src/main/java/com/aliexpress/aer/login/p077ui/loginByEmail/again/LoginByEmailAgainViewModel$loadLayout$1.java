package com.aliexpress.aer.login.p077ui.loginByEmail.again;

import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.loginByEmail.again.InterfaceC5920l0;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByEmail.again.LoginByEmailAgainViewModel$loadLayout$1", m58029f = "LoginByEmailAgainViewModel.kt", m58030i = {}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_PLUGIN_CLASS_ERROR}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByEmailAgainViewModel$loadLayout$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByEmailAgainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByEmailAgainViewModel$loadLayout$1(LoginByEmailAgainViewModel loginByEmailAgainViewModel, Continuation<? super LoginByEmailAgainViewModel$loadLayout$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByEmailAgainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByEmailAgainViewModel$loadLayout$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C5674c0 c5674c0M22996a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5703r interfaceC5703r = this.this$0.f20114p;
            String strMo23542i0 = this.this$0.mo23542i0();
            String strM23848E0 = this.this$0.m23848E0();
            this.label = 1;
            obj = interfaceC5703r.mo22845e(strMo23542i0, strM23848E0, this);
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
            this.this$0.mo19562h().mo23785c0(InterfaceC5920l0.a.C23643a.f20150a);
        } else {
            this.this$0.mo19562h().getApplyLayout().invoke(c5674c0M22996a);
            this.this$0.mo19562h().mo23785c0(InterfaceC5920l0.a.c.f20152a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByEmailAgainViewModel$loadLayout$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
