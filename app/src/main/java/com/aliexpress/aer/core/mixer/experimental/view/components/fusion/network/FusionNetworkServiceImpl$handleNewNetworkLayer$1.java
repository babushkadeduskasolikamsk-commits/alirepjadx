package com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import com.fusion.network.C8805a;
import com.fusion.network.FusionNetworkRequest;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl$handleNewNetworkLayer$1", m58029f = "FusionNetworkServiceImpl.kt", m58030i = {}, m58031l = {88}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class FusionNetworkServiceImpl$handleNewNetworkLayer$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<C8805a, Unit> $callback;
    final /* synthetic */ ClientCompat $client;
    final /* synthetic */ C5018b $fusionRequest;
    final /* synthetic */ FusionNetworkRequest $request;
    int label;
    final /* synthetic */ FusionNetworkServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FusionNetworkServiceImpl$handleNewNetworkLayer$1(ClientCompat clientCompat, C5018b c5018b, FusionNetworkServiceImpl fusionNetworkServiceImpl, FusionNetworkRequest fusionNetworkRequest, Function1<? super C8805a, Unit> function1, Continuation<? super FusionNetworkServiceImpl$handleNewNetworkLayer$1> continuation) {
        super(2, continuation);
        this.$client = clientCompat;
        this.$fusionRequest = c5018b;
        this.this$0 = fusionNetworkServiceImpl;
        this.$request = fusionNetworkRequest;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FusionNetworkServiceImpl$handleNewNetworkLayer$1(this.$client, this.$fusionRequest, this.this$0, this.$request, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            ClientCompat clientCompat = this.$client;
            C5018b c5018b = this.$fusionRequest;
            this.label = 1;
            obj = clientCompat.m19228g(c5018b, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Response response = (Response) obj;
        try {
            Result result = response.getResult();
            if (result instanceof Result.Error) {
                this.this$0.m20819v((Result.Error) result, this.$request, response, this.$callback);
            } else if (result instanceof Result.Success) {
                this.this$0.m20817t(this.$request, response, this.$callback);
            } else if (!(result instanceof Result.Other.Cancelled)) {
                throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e11) {
            String message = e11.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            this.$callback.invoke(new C8805a(this.$request, new C8805a.a.b(message)));
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((FusionNetworkServiceImpl$handleNewNetworkLayer$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
