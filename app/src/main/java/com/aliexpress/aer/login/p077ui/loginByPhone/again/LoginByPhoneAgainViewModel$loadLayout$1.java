package com.aliexpress.aer.login.p077ui.loginByPhone.again;

import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
import com.aliexpress.aer.login.p077ui.loginByPhone.again.InterfaceC6109a0;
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
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginByPhone.again.LoginByPhoneAgainViewModel$loadLayout$1", m58029f = "LoginByPhoneAgainViewModel.kt", m58030i = {}, m58031l = {149}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginByPhoneAgainViewModel$loadLayout$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ LoginByPhoneAgainViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginByPhoneAgainViewModel$loadLayout$1(LoginByPhoneAgainViewModel loginByPhoneAgainViewModel, Continuation<? super LoginByPhoneAgainViewModel$loadLayout$1> continuation) {
        super(2, continuation);
        this.this$0 = loginByPhoneAgainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginByPhoneAgainViewModel$loadLayout$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C5674c0 c5674c0M22996a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            InterfaceC5703r interfaceC5703r = this.this$0.f20489q;
            String formattedPhone = this.this$0.mo24218j0().getFormattedPhone();
            String str = this.this$0.f20494v;
            this.label = 1;
            obj = interfaceC5703r.mo22846f(formattedPhone, str, this);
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
            this.this$0.mo19562h().mo24261R(InterfaceC6109a0.a.C23647a.f20503a);
        } else {
            this.this$0.mo19562h().getApplyLayout().invoke(c5674c0M22996a);
            this.this$0.mo19562h().mo24261R(InterfaceC6109a0.a.c.f20505a);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((LoginByPhoneAgainViewModel$loadLayout$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
