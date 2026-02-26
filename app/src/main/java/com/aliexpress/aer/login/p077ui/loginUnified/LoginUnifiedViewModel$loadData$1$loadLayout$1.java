package com.aliexpress.aer.login.p077ui.loginUnified;

import com.aliexpress.aer.login.data.repositories.C5674c0;
import com.aliexpress.aer.login.data.repositories.InterfaceC5703r;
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

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/login/data/repositories/c0;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/login/data/repositories/c0;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.loginUnified.LoginUnifiedViewModel$loadData$1$loadLayout$1", m58029f = "LoginUnifiedViewModel.kt", m58030i = {}, m58031l = {184}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class LoginUnifiedViewModel$loadData$1$loadLayout$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super C5674c0>, Object> {
    int label;
    final /* synthetic */ LoginUnifiedViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginUnifiedViewModel$loadData$1$loadLayout$1(LoginUnifiedViewModel loginUnifiedViewModel, Continuation<? super LoginUnifiedViewModel$loadData$1$loadLayout$1> continuation) {
        super(2, continuation);
        this.this$0 = loginUnifiedViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoginUnifiedViewModel$loadData$1$loadLayout$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.f20947u != null) {
                return this.this$0.f20947u;
            }
            InterfaceC5703r interfaceC5703r = this.this$0.f20939m;
            this.label = 1;
            obj = interfaceC5703r.mo22844d(this);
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
            return ((InterfaceC5703r.a.b) aVar).m22996a();
        }
        if ((aVar instanceof InterfaceC5703r.a.AbstractC23602a.C23603a) || (aVar instanceof InterfaceC5703r.a.AbstractC23602a.b)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super C5674c0> continuation) {
        return ((LoginUnifiedViewModel$loadData$1$loadLayout$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
