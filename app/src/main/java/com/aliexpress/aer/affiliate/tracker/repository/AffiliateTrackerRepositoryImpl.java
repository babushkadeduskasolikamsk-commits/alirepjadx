package com.aliexpress.aer.affiliate.tracker.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.affiliate.tracker.repository.request.InstallTrackRequest;
import com.aliexpress.aer.affiliate.tracker.repository.request.NewInstallTrackRequest;
import com.aliexpress.aer.affiliate.tracker.repository.request.NewPageViewRequest;
import com.aliexpress.aer.affiliate.tracker.repository.request.NewRecommendationClickRequest;
import com.aliexpress.aer.affiliate.tracker.repository.request.PageViewRequest;
import com.aliexpress.aer.affiliate.tracker.repository.request.RecommendationClickRequest;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;

/* loaded from: classes.dex */
public final class AffiliateTrackerRepositoryImpl implements InterfaceC4616a {

    /* renamed from: b */
    public final ClientCompat f16777b;

    public AffiliateTrackerRepositoryImpl(ClientCompat client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f16777b = client;
    }

    @Override // com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4616a
    /* renamed from: a */
    public Object mo19313a(String str, String str2, Continuation continuation) {
        if (C17759a.m57865t0()) {
            Object objM19228g = this.f16777b.m19228g(new NewRecommendationClickRequest(str, str2), continuation);
            return objM19228g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19228g : Unit.INSTANCE;
        }
        Object objM19231j = this.f16777b.m19231j(new RecommendationClickRequest(str, str2), continuation);
        return objM19231j == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19231j : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4616a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19314b(java.lang.String r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.affiliate.tracker.repository.AffiliateTrackerRepositoryImpl$trafficRedirect$1
            if (r0 == 0) goto L13
            r0 = r11
            com.aliexpress.aer.affiliate.tracker.repository.AffiliateTrackerRepositoryImpl$trafficRedirect$1 r0 = (com.aliexpress.aer.affiliate.tracker.repository.AffiliateTrackerRepositoryImpl$trafficRedirect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.affiliate.tracker.repository.AffiliateTrackerRepositoryImpl$trafficRedirect$1 r0 = new com.aliexpress.aer.affiliate.tracker.repository.AffiliateTrackerRepositoryImpl$trafficRedirect$1
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = ""
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L3b
            if (r2 == r6) goto L37
            if (r2 != r5) goto L2f
            kotlin.ResultKt.throwOnFailure(r11)
            goto L87
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L54
        L3b:
            kotlin.ResultKt.throwOnFailure(r11)
            boolean r11 = p364kf.C17759a.m57865t0()
            if (r11 == 0) goto L77
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r11 = r7.f16777b
            com.aliexpress.aer.affiliate.tracker.repository.request.NewTrafficRedirectRequest r2 = new com.aliexpress.aer.affiliate.tracker.repository.request.NewTrafficRedirectRequest
            r2.<init>(r8, r9, r10)
            r0.label = r6
            java.lang.Object r11 = r11.m19228g(r2, r0)
            if (r11 != r1) goto L54
            goto L86
        L54:
            com.aliexpress.aer.core.network.pojo.Response r11 = (com.aliexpress.aer.core.network.pojo.Response) r11
            com.aliexpress.aer.core.network.pojo.Result r8 = r11.getResult()
            boolean r9 = r8 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r9 == 0) goto L6a
            com.aliexpress.aer.affiliate.tracker.repository.b$b r9 = new com.aliexpress.aer.affiliate.tracker.repository.b$b
            com.aliexpress.aer.core.network.pojo.Result$Success r8 = (com.aliexpress.aer.core.network.pojo.Result.Success) r8
            java.lang.Object r8 = r8.getData()
            r9.<init>(r8)
            return r9
        L6a:
            com.aliexpress.aer.affiliate.tracker.repository.b$a r9 = new com.aliexpress.aer.affiliate.tracker.repository.b$a
            boolean r10 = r8 instanceof java.lang.Exception
            if (r10 == 0) goto L73
            r3 = r8
            java.lang.Exception r3 = (java.lang.Exception) r3
        L73:
            r9.<init>(r4, r3)
            return r9
        L77:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r11 = r7.f16777b
            com.aliexpress.aer.affiliate.tracker.repository.request.TrafficRedirectRequest r2 = new com.aliexpress.aer.affiliate.tracker.repository.request.TrafficRedirectRequest
            r2.<init>(r8, r9, r10)
            r0.label = r5
            java.lang.Object r11 = r11.m19231j(r2, r0)
            if (r11 != r1) goto L87
        L86:
            return r1
        L87:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r11 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r11
            java.lang.Object r8 = r11.getData()
            boolean r9 = r8 instanceof com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse
            if (r9 == 0) goto L97
            com.aliexpress.aer.affiliate.tracker.repository.b$b r9 = new com.aliexpress.aer.affiliate.tracker.repository.b$b
            r9.<init>(r8)
            return r9
        L97:
            com.aliexpress.aer.affiliate.tracker.repository.b$a r9 = new com.aliexpress.aer.affiliate.tracker.repository.b$a
            boolean r10 = r8 instanceof java.lang.Exception
            if (r10 == 0) goto La0
            r3 = r8
            java.lang.Exception r3 = (java.lang.Exception) r3
        La0:
            r9.<init>(r4, r3)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.affiliate.tracker.repository.AffiliateTrackerRepositoryImpl.mo19314b(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4616a
    /* renamed from: c */
    public Object mo19315c(String str, String str2, Continuation continuation) {
        if (C17759a.m57865t0()) {
            Object objM19228g = this.f16777b.m19228g(new NewPageViewRequest(str, str2), continuation);
            return objM19228g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19228g : Unit.INSTANCE;
        }
        Object objM19231j = this.f16777b.m19231j(new PageViewRequest(str, str2), continuation);
        return objM19231j == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19231j : Unit.INSTANCE;
    }

    @Override // com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4616a
    /* renamed from: d */
    public Object mo19316d(String str, String str2, Continuation continuation) {
        if (C17759a.m57865t0()) {
            Object objM19228g = this.f16777b.m19228g(new NewInstallTrackRequest(str, str2), continuation);
            return objM19228g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19228g : Unit.INSTANCE;
        }
        Object objM19231j = this.f16777b.m19231j(new InstallTrackRequest(str, str2), continuation);
        return objM19231j == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19231j : Unit.INSTANCE;
    }
}
