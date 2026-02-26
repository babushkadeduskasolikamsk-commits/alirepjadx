package com.aliexpress.aer.delivery.address.data;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5387g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class IdAddressRepositoryImpl implements InterfaceC5387g {

    /* renamed from: a */
    public final AERNetworkClient f18463a;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/IdAddressRepositoryImpl$RequestFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RequestFailedException extends Exception {
        public RequestFailedException() {
            super("GetAddressByIdRequest failed");
        }
    }

    public IdAddressRepositoryImpl(AERNetworkClient mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f18463a = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005d, code lost:
    
        if (r9 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0083, code lost:
    
        if (r9 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5387g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21742a(long r7, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$getAddress$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$getAddress$1 r0 = (com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$getAddress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$getAddress$1 r0 = new com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$getAddress$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L39
            if (r2 == r3) goto L35
            if (r2 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L60
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest$Body r9 = new com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest$Body
            r9.<init>(r7)
            com.aliexpress.aer.delivery.address.data.request.b r7 = new com.aliexpress.aer.delivery.address.data.request.b
            r7.<init>(r9, r4, r5, r4)
            com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest r8 = new com.aliexpress.aer.delivery.address.data.request.GetAddressByIdRequest
            r8.<init>(r9)
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r9 = r6.f18463a
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r9 = com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a.m19235a(r9)
            boolean r2 = p364kf.C17759a.m57857o()
            if (r2 == 0) goto L7d
            r0.label = r3
            java.lang.Object r9 = r9.m19228g(r8, r0)
            if (r9 != r1) goto L60
            goto L85
        L60:
            com.aliexpress.aer.core.network.pojo.Response r9 = (com.aliexpress.aer.core.network.pojo.Response) r9
            com.aliexpress.aer.core.network.pojo.Result r7 = r9.getResult()
            boolean r8 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r8 == 0) goto L6d
            r4 = r7
            com.aliexpress.aer.core.network.pojo.Result$Success r4 = (com.aliexpress.aer.core.network.pojo.Result.Success) r4
        L6d:
            if (r4 == 0) goto L77
            java.lang.Object r7 = r4.getData()
            com.aliexpress.aer.delivery.address.data.model.Address r7 = (com.aliexpress.aer.delivery.address.data.model.Address) r7
            if (r7 != 0) goto L8c
        L77:
            com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$RequestFailedException r7 = new com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl$RequestFailedException
            r7.<init>()
            goto L8c
        L7d:
            r0.label = r5
            java.lang.Object r9 = r9.m19231j(r7, r0)
            if (r9 != r1) goto L86
        L85:
            return r1
        L86:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r9 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r9
            java.lang.Object r7 = r9.getData()
        L8c:
            boolean r8 = r7 instanceof com.aliexpress.aer.delivery.address.data.model.Address
            if (r8 == 0) goto L96
            com.aliexpress.aer.delivery.address.data.model.ResultData$Success r8 = new com.aliexpress.aer.delivery.address.data.model.ResultData$Success
            r8.<init>(r7)
            return r8
        L96:
            com.aliexpress.aer.delivery.address.data.model.ResultData$Failed r8 = new com.aliexpress.aer.delivery.address.data.model.ResultData$Failed
            java.lang.String r9 = "null cannot be cast to non-null type java.lang.Exception"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7, r9)
            java.lang.Exception r7 = (java.lang.Exception) r7
            r8.<init>(r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.data.IdAddressRepositoryImpl.mo21742a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
