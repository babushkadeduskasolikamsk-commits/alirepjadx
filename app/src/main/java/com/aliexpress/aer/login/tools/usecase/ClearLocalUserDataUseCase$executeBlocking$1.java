package com.aliexpress.aer.login.tools.usecase;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase$executeBlocking$1", m58029f = "ClearLocalUserDataUseCase.kt", m58030i = {}, m58031l = {62}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
final class ClearLocalUserDataUseCase$executeBlocking$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ boolean $isSaveAutoLogin;
    final /* synthetic */ String $reason;
    int label;
    final /* synthetic */ ClearLocalUserDataUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClearLocalUserDataUseCase$executeBlocking$1(ClearLocalUserDataUseCase clearLocalUserDataUseCase, boolean z11, String str, Continuation<? super ClearLocalUserDataUseCase$executeBlocking$1> continuation) {
        super(2, continuation);
        this.this$0 = clearLocalUserDataUseCase;
        this.$isSaveAutoLogin = z11;
        this.$reason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClearLocalUserDataUseCase$executeBlocking$1(this.this$0, this.$isSaveAutoLogin, this.$reason, continuation);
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
        ClearLocalUserDataUseCase clearLocalUserDataUseCase = this.this$0;
        boolean z11 = this.$isSaveAutoLogin;
        String str = this.$reason;
        this.label = 1;
        Object objM23330b = clearLocalUserDataUseCase.m23330b(z11, str, this);
        return objM23330b == coroutine_suspended ? coroutine_suspended : objM23330b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Boolean> continuation) {
        return ((ClearLocalUserDataUseCase$executeBlocking$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
