package com.aliexpress.aer.core.network.demo;

import com.aliexpress.aer.core.network.model.request.Request;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.network.demo.NetworkDemoViewModel$call$1", m58029f = "NetworkDemoViewModel.kt", m58030i = {}, m58031l = {43, 44}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class NetworkDemoViewModel$call$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Request<?> $request;
    Object L$0;
    int label;
    final /* synthetic */ NetworkDemoViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkDemoViewModel$call$1(Request<?> request, NetworkDemoViewModel networkDemoViewModel, Continuation<? super NetworkDemoViewModel$call$1> continuation) {
        super(2, continuation);
        this.$request = request;
        this.this$0 = networkDemoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NetworkDemoViewModel$call$1(this.$request, this.this$0, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        if (r1.emit(r6, r5) != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r6)
            goto L50
        L12:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1a:
            java.lang.Object r1 = r5.L$0
            com.aliexpress.aer.core.network.demo.NetworkDemoViewModel r1 = (com.aliexpress.aer.core.network.demo.NetworkDemoViewModel) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3a
        L22:
            kotlin.ResultKt.throwOnFailure(r6)
            com.aliexpress.aer.core.network.model.request.Request<?> r6 = r5.$request
            if (r6 == 0) goto L50
            com.aliexpress.aer.core.network.demo.NetworkDemoViewModel r1 = r5.this$0
            zg.a r4 = com.aliexpress.aer.core.network.demo.NetworkDemoViewModel.m21153R(r1)
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = r4.mo15941b(r6, r5)
            if (r6 != r0) goto L3a
            goto L4f
        L3a:
            com.aliexpress.aer.core.network.pojo.Response r6 = (com.aliexpress.aer.core.network.pojo.Response) r6
            kotlinx.coroutines.flow.v0 r1 = r1.m21157V()
            java.lang.String r6 = r6.toString()
            r3 = 0
            r5.L$0 = r3
            r5.label = r2
            java.lang.Object r6 = r1.emit(r6, r5)
            if (r6 != r0) goto L50
        L4f:
            return r0
        L50:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.demo.NetworkDemoViewModel$call$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((NetworkDemoViewModel$call$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
