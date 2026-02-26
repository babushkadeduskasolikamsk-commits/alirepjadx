package com.aliexpress.aer.reviews.product.data;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DetailizationRepositoryImpl implements InterfaceC7270b {

    /* renamed from: a */
    public final ClientCompat f22751a;

    public DetailizationRepositoryImpl(ClientCompat mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f22751a = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0059, code lost:
    
        if (r8 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0091, code lost:
    
        if (r8 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.reviews.product.data.InterfaceC7270b
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27622a(com.aliexpress.aer.reviews.product.data.pojo.DetailizationData r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl$createDetailization$1
            if (r0 == 0) goto L13
            r0 = r8
            com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl$createDetailization$1 r0 = (com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl$createDetailization$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl$createDetailization$1 r0 = new com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl$createDetailization$1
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
            cn.c r8 = new cn.c
            com.aliexpress.aer.reviews.product.data.plain.request.DetailizationBody r7 = cn.AbstractC3722d.m16052a(r7)
            r8.<init>(r7)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r6.f22751a
            r0.label = r4
            java.lang.Object r8 = r7.m19228g(r8, r0)
            if (r8 != r1) goto L5c
            goto L93
        L5c:
            com.aliexpress.aer.core.network.pojo.Response r8 = (com.aliexpress.aer.core.network.pojo.Response) r8
            com.aliexpress.aer.core.network.pojo.Result r7 = r8.getResult()
            boolean r7 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r7 == 0) goto L6e
            com.aliexpress.aer.reviews.product.data.e$b r7 = new com.aliexpress.aer.reviews.product.data.e$b
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r7.<init>(r8)
            return r7
        L6e:
            com.aliexpress.aer.reviews.product.data.e$a r7 = new com.aliexpress.aer.reviews.product.data.e$a
            com.aliexpress.aer.core.network.pojo.Result r8 = r8.getResult()
            boolean r0 = r8 instanceof java.lang.Exception
            if (r0 == 0) goto L7b
            java.lang.Exception r8 = (java.lang.Exception) r8
            goto L7c
        L7b:
            r8 = r5
        L7c:
            r7.<init>(r5, r8, r4, r5)
            return r7
        L80:
            cn.e r8 = new cn.e
            com.aliexpress.aer.reviews.product.data.plain.request.DetailizationBody r7 = cn.AbstractC3722d.m16052a(r7)
            r8.<init>(r7, r5, r3, r5)
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r6.f22751a
            r0.label = r3
            java.lang.Object r8 = r7.m19231j(r8, r0)
            if (r8 != r1) goto L94
        L93:
            return r1
        L94:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r8 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r8
            boolean r7 = r8.isSuccessful()
            if (r7 != r4) goto La4
            com.aliexpress.aer.reviews.product.data.e$b r7 = new com.aliexpress.aer.reviews.product.data.e$b
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            r7.<init>(r8)
            return r7
        La4:
            if (r7 != 0) goto Lb8
            com.aliexpress.aer.reviews.product.data.e$a r7 = new com.aliexpress.aer.reviews.product.data.e$a
            java.lang.Object r8 = r8.getData()
            boolean r0 = r8 instanceof java.lang.Exception
            if (r0 == 0) goto Lb3
            java.lang.Exception r8 = (java.lang.Exception) r8
            goto Lb4
        Lb3:
            r8 = r5
        Lb4:
            r7.<init>(r5, r8, r4, r5)
            return r7
        Lb8:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.reviews.product.data.DetailizationRepositoryImpl.mo27622a(com.aliexpress.aer.reviews.product.data.pojo.DetailizationData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
