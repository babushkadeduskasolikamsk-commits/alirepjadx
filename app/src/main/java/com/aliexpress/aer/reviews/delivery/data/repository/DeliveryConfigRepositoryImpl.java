package com.aliexpress.aer.reviews.delivery.data.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DeliveryConfigRepositoryImpl implements InterfaceC7188a {

    /* renamed from: a */
    public final ClientCompat f22600a;

    public DeliveryConfigRepositoryImpl(ClientCompat mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f22600a = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if (r15 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008d, code lost:
    
        if (r15 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.reviews.delivery.data.repository.InterfaceC7188a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27397a(long r13, kotlin.coroutines.Continuation r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl$getReviewConfig$1
            if (r0 == 0) goto L13
            r0 = r15
            com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl$getReviewConfig$1 r0 = (com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl$getReviewConfig$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl$getReviewConfig$1 r0 = new com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl$getReviewConfig$1
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r15)
            goto L90
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            kotlin.ResultKt.throwOnFailure(r15)
            goto L58
        L39:
            kotlin.ResultKt.throwOnFailure(r15)
            boolean r15 = p364kf.C17759a.m57863s0()
            if (r15 == 0) goto L7c
            boolean r15 = p364kf.C17759a.m57858o0()
            if (r15 == 0) goto L7c
            wm.c r15 = new wm.c
            r15.<init>(r13)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r13 = r12.f22600a
            r0.label = r4
            java.lang.Object r15 = r13.m19228g(r15, r0)
            if (r15 != r1) goto L58
            goto L8f
        L58:
            com.aliexpress.aer.core.network.pojo.Response r15 = (com.aliexpress.aer.core.network.pojo.Response) r15
            com.aliexpress.aer.core.network.pojo.Result r13 = r15.getResult()
            boolean r14 = r13 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r14 == 0) goto L6e
            com.aliexpress.aer.reviews.product.data.e$b r14 = new com.aliexpress.aer.reviews.product.data.e$b
            com.aliexpress.aer.core.network.pojo.Result$Success r13 = (com.aliexpress.aer.core.network.pojo.Result.Success) r13
            java.lang.Object r13 = r13.getData()
            r14.<init>(r13)
            return r14
        L6e:
            com.aliexpress.aer.reviews.product.data.e$a r14 = new com.aliexpress.aer.reviews.product.data.e$a
            boolean r15 = r13 instanceof java.lang.Exception
            if (r15 == 0) goto L77
            java.lang.Exception r13 = (java.lang.Exception) r13
            goto L78
        L77:
            r13 = r5
        L78:
            r14.<init>(r5, r13, r4, r5)
            return r14
        L7c:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r15 = r12.f22600a
            wm.d r6 = new wm.d
            r10 = 2
            r11 = 0
            r9 = 0
            r7 = r13
            r6.<init>(r7, r9, r10, r11)
            r0.label = r3
            java.lang.Object r15 = r15.m19231j(r6, r0)
            if (r15 != r1) goto L90
        L8f:
            return r1
        L90:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r15 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r15
            java.lang.Object r13 = r15.getData()
            boolean r14 = r13 instanceof com.aliexpress.aer.reviews.delivery.data.pojo.GetDeliveryReviewConfigResponse
            if (r14 == 0) goto La0
            com.aliexpress.aer.reviews.product.data.e$b r14 = new com.aliexpress.aer.reviews.product.data.e$b
            r14.<init>(r13)
            return r14
        La0:
            com.aliexpress.aer.reviews.product.data.e$a r14 = new com.aliexpress.aer.reviews.product.data.e$a
            boolean r15 = r13 instanceof java.lang.Exception
            if (r15 == 0) goto La9
            java.lang.Exception r13 = (java.lang.Exception) r13
            goto Laa
        La9:
            r13 = r5
        Laa:
            r14.<init>(r5, r13, r4, r5)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.delivery.data.repository.DeliveryConfigRepositoryImpl.mo27397a(long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
