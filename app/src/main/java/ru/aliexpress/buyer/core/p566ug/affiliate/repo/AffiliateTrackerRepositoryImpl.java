package ru.aliexpress.buyer.core.p566ug.affiliate.repo;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes3.dex */
public final class AffiliateTrackerRepositoryImpl implements InterfaceC20894a {

    /* renamed from: a */
    public final InterfaceC23407a f61954a;

    public AffiliateTrackerRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f61954a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ru.aliexpress.buyer.core.p566ug.affiliate.repo.InterfaceC20894a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo66870a(java.lang.String r5, java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof ru.aliexpress.buyer.core.p566ug.affiliate.repo.AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1
            if (r0 == 0) goto L13
            r0 = r8
            ru.aliexpress.buyer.core.ug.affiliate.repo.AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1 r0 = (ru.aliexpress.buyer.core.p566ug.affiliate.repo.AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.buyer.core.ug.affiliate.repo.AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1 r0 = new ru.aliexpress.buyer.core.ug.affiliate.repo.AffiliateTrackerRepositoryImpl$trackAffiliateTraffic$1
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r8)
            goto L44
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r8)
            zg.a r8 = r4.f61954a
            ru.aliexpress.buyer.core.ug.affiliate.model.TrafficRedirectRequest r2 = new ru.aliexpress.buyer.core.ug.affiliate.model.TrafficRedirectRequest
            r2.<init>(r5, r6, r7)
            r0.label = r3
            java.lang.Object r8 = r8.mo15941b(r2, r0)
            if (r8 != r1) goto L44
            return r1
        L44:
            com.aliexpress.aer.core.network.pojo.Response r8 = (com.aliexpress.aer.core.network.pojo.Response) r8
            com.aliexpress.aer.core.network.pojo.Result r5 = r8.getResult()
            boolean r6 = r5 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r6 == 0) goto L5a
            ru.aliexpress.buyer.core.ug.affiliate.model.a$b r6 = new ru.aliexpress.buyer.core.ug.affiliate.model.a$b
            com.aliexpress.aer.core.network.pojo.Result$Success r5 = (com.aliexpress.aer.core.network.pojo.Result.Success) r5
            java.lang.Object r5 = r5.getData()
            r6.<init>(r5)
            return r6
        L5a:
            ru.aliexpress.buyer.core.ug.affiliate.model.a$a r5 = new ru.aliexpress.buyer.core.ug.affiliate.model.a$a
            r6 = 3
            r7 = 0
            r5.<init>(r7, r7, r6, r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.buyer.core.p566ug.affiliate.repo.AffiliateTrackerRepositoryImpl.mo66870a(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
