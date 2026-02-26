package com.aliexpress.aer.login.p077ui.registration;

import com.aliexpress.aer.login.tools.data.models.LoginConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/login/tools/data/models/LoginConfig;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/login/tools/data/models/LoginConfig;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.ui.registration.RegistrationByPhoneFreshViewModel$loadData$2$1$loadLoginConfig$1", m58029f = "RegistrationByPhoneFreshViewModel.kt", m58030i = {}, m58031l = {92}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RegistrationByPhoneFreshViewModel$loadData$2$1$loadLoginConfig$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super LoginConfig>, Object> {
    int label;
    final /* synthetic */ RegistrationByPhoneFreshViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RegistrationByPhoneFreshViewModel$loadData$2$1$loadLoginConfig$1(RegistrationByPhoneFreshViewModel registrationByPhoneFreshViewModel, Continuation<? super RegistrationByPhoneFreshViewModel$loadData$2$1$loadLoginConfig$1> continuation) {
        super(2, continuation);
        this.this$0 = registrationByPhoneFreshViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RegistrationByPhoneFreshViewModel$loadData$2$1$loadLoginConfig$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        RegistrationByPhoneFreshViewModel registrationByPhoneFreshViewModel = this.this$0;
        this.label = 1;
        Object objM25509t0 = registrationByPhoneFreshViewModel.m25509t0(this);
        return objM25509t0 == coroutine_suspended ? coroutine_suspended : objM25509t0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super LoginConfig> continuation) {
        return ((RegistrationByPhoneFreshViewModel$loadData$2$1$loadLoginConfig$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
