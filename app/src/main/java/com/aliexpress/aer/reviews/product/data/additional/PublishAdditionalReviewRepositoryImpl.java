package com.aliexpress.aer.reviews.product.data.additional;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.reviews.product.data.C7274f;
import com.aliexpress.aer.reviews.product.data.InterfaceC7272d;
import com.aliexpress.aer.reviews.product.data.additional.request.RequestBody;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PublishAdditionalReviewRepositoryImpl implements InterfaceC7272d {

    /* renamed from: b */
    public final ClientCompat f22755b;

    public PublishAdditionalReviewRepositoryImpl(ClientCompat mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f22755b = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r8 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r8 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.reviews.product.data.InterfaceC7272d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27625a(com.aliexpress.aer.reviews.product.data.C7274f r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl$publishReview$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl$publishReview$1 r0 = (com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl$publishReview$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl$publishReview$1 r0 = new com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl$publishReview$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r8)
            goto L94
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5c
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = p364kf.C17759a.m57863s0()
            if (r8 == 0) goto L80
            boolean r8 = p364kf.C17759a.m57858o0()
            if (r8 == 0) goto L80
            bn.a r8 = new bn.a
            com.aliexpress.aer.reviews.product.data.additional.request.RequestBody r7 = r6.m27626b(r7)
            r8.<init>(r7)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r6.f22755b
            r0.label = r4
            java.lang.Object r8 = r7.m19228g(r8, r0)
            if (r8 != r1) goto L5c
            goto L93
        L5c:
            com.aliexpress.aer.core.network.pojo.Response r8 = (com.aliexpress.aer.core.network.pojo.Response) r8
            com.aliexpress.aer.core.network.pojo.Result r7 = r8.getResult()
            boolean r8 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r8 == 0) goto L72
            com.aliexpress.aer.reviews.product.data.e$b r8 = new com.aliexpress.aer.reviews.product.data.e$b
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7
            java.lang.Object r7 = r7.getData()
            r8.<init>(r7)
            return r8
        L72:
            com.aliexpress.aer.reviews.product.data.e$a r8 = new com.aliexpress.aer.reviews.product.data.e$a
            boolean r0 = r7 instanceof java.lang.Exception
            if (r0 == 0) goto L7b
            java.lang.Exception r7 = (java.lang.Exception) r7
            goto L7c
        L7b:
            r7 = r5
        L7c:
            r8.<init>(r5, r7, r4, r5)
            return r8
        L80:
            bn.b r8 = new bn.b
            com.aliexpress.aer.reviews.product.data.additional.request.RequestBody r7 = r6.m27626b(r7)
            r8.<init>(r7, r5, r3, r5)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r6.f22755b
            r0.label = r3
            java.lang.Object r8 = r7.m19231j(r8, r0)
            if (r8 != r1) goto L94
        L93:
            return r1
        L94:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r8 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r8
            java.lang.Object r7 = r8.getData()
            boolean r8 = r7 instanceof com.aliexpress.aer.reviews.product.data.pojo.PublishReviewResult
            if (r8 == 0) goto La4
            com.aliexpress.aer.reviews.product.data.e$b r8 = new com.aliexpress.aer.reviews.product.data.e$b
            r8.<init>(r7)
            return r8
        La4:
            com.aliexpress.aer.reviews.product.data.e$a r8 = new com.aliexpress.aer.reviews.product.data.e$a
            boolean r0 = r7 instanceof java.lang.Exception
            if (r0 == 0) goto Lad
            java.lang.Exception r7 = (java.lang.Exception) r7
            goto Lae
        Lad:
            r7 = r5
        Lae:
            r8.<init>(r5, r7, r4, r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.data.additional.PublishAdditionalReviewRepositoryImpl.mo27625a(com.aliexpress.aer.reviews.product.data.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final RequestBody m27626b(C7274f c7274f) {
        return new RequestBody(c7274f.m27633d(), c7274f.m27631b(), c7274f.m27634e(), c7274f.m27632c());
    }
}
