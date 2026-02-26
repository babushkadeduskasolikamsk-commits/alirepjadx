package com.aliexpress.aer.aernetwork.core.compatibility;

import com.aliexpress.aer.core.network.model.request.Request;
import com.aliexpress.aer.core.network.pojo.Response;
import io.appmetrica.analytics.impl.C16177c9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m57991d2 = {"R", "Lkotlinx/coroutines/n0;", "Lcom/aliexpress/aer/core/network/pojo/Response;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Lcom/aliexpress/aer/core/network/pojo/Response;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$2", m58029f = "ClientCompat.kt", m58030i = {}, m58031l = {41, C16177c9.f47438O}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class ClientCompat$request$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Response<Object>>, Object> {
    final /* synthetic */ Request<Object> $request;
    int label;
    final /* synthetic */ ClientCompat this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClientCompat$request$2(ClientCompat clientCompat, Request<Object> request, Continuation<? super ClientCompat$request$2> continuation) {
        super(2, continuation);
        this.this$0 = clientCompat;
        this.$request = request;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ClientCompat$request$2(this.this$0, this.$request, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0035, code lost:
    
        if (r5 == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r5 == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4c
        L12:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L1a:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L38
        L1e:
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = p364kf.C17759a.m57858o0()
            if (r5 == 0) goto L3b
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r5 = r4.this$0
            zg.a r5 = com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat.m19222a(r5)
            com.aliexpress.aer.core.network.model.request.Request<java.lang.Object> r1 = r4.$request
            r4.label = r3
            java.lang.Object r5 = r5.mo15941b(r1, r4)
            if (r5 != r0) goto L38
            goto L4b
        L38:
            com.aliexpress.aer.core.network.pojo.Response r5 = (com.aliexpress.aer.core.network.pojo.Response) r5
            return r5
        L3b:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r5 = r4.this$0
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r1 = com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat.m19223b(r5)
            com.aliexpress.aer.core.network.model.request.Request<java.lang.Object> r3 = r4.$request
            r4.label = r2
            java.lang.Object r5 = com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat.m19225d(r5, r1, r3, r4)
            if (r5 != r0) goto L4c
        L4b:
            return r0
        L4c:
            com.aliexpress.aer.core.network.pojo.Response r5 = (com.aliexpress.aer.core.network.pojo.Response) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat$request$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Response<Object>> continuation) {
        return ((ClientCompat$request$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
