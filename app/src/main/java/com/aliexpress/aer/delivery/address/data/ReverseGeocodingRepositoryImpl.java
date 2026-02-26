package com.aliexpress.aer.delivery.address.data;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5389i;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ReverseGeocodingRepositoryImpl implements InterfaceC5389i {

    /* renamed from: a */
    public final AERNetworkClient f18464a;

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/delivery/address/data/ReverseGeocodingRepositoryImpl$RequestFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "module-delivery-address_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class RequestFailedException extends Exception {
        public RequestFailedException() {
            super("GetAddressByLocationRequest failed");
        }
    }

    public ReverseGeocodingRepositoryImpl(AERNetworkClient mixerClient) {
        Intrinsics.checkNotNullParameter(mixerClient, "mixerClient");
        this.f18464a = mixerClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        if (r14 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r14 == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5389i
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21743a(com.aliexpress.aer.delivery.address.domain.model.Location r13, kotlin.coroutines.Continuation r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$getAddress$1
            if (r0 == 0) goto L13
            r0 = r14
            com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$getAddress$1 r0 = (com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$getAddress$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$getAddress$1 r0 = new com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$getAddress$1
            r0.<init>(r12, r14)
        L18:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            r5 = 2
            if (r2 == 0) goto L39
            if (r2 == r3) goto L35
            if (r2 != r5) goto L2d
            kotlin.ResultKt.throwOnFailure(r14)
            goto L92
        L2d:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L35:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L6c
        L39:
            kotlin.ResultKt.throwOnFailure(r14)
            com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest$Body r6 = new com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest$Body
            double r7 = r13.getLatitude()
            double r9 = r13.getLongitude()
            java.lang.String r11 = r12.m21745c()
            r6.<init>(r7, r9, r11)
            com.aliexpress.aer.delivery.address.data.request.c r13 = new com.aliexpress.aer.delivery.address.data.request.c
            r13.<init>(r6, r4, r5, r4)
            com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest r14 = new com.aliexpress.aer.delivery.address.data.request.GetAddressByLocationRequest
            r14.<init>(r6)
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r2 = r12.f18464a
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r2 = com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a.m19235a(r2)
            boolean r6 = p364kf.C17759a.m57857o()
            if (r6 == 0) goto L89
            r0.label = r3
            java.lang.Object r14 = r2.m19228g(r14, r0)
            if (r14 != r1) goto L6c
            goto L91
        L6c:
            com.aliexpress.aer.core.network.pojo.Response r14 = (com.aliexpress.aer.core.network.pojo.Response) r14
            com.aliexpress.aer.core.network.pojo.Result r13 = r14.getResult()
            boolean r14 = r13 instanceof com.aliexpress.aer.core.network.pojo.Result.Success
            if (r14 == 0) goto L79
            r4 = r13
            com.aliexpress.aer.core.network.pojo.Result$Success r4 = (com.aliexpress.aer.core.network.pojo.Result.Success) r4
        L79:
            if (r4 == 0) goto L83
            java.lang.Object r13 = r4.getData()
            com.aliexpress.aer.delivery.address.data.model.GeocodingResult r13 = (com.aliexpress.aer.delivery.address.data.model.GeocodingResult) r13
            if (r13 != 0) goto L98
        L83:
            com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$RequestFailedException r13 = new com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl$RequestFailedException
            r13.<init>()
            goto L98
        L89:
            r0.label = r5
            java.lang.Object r14 = r2.m19231j(r13, r0)
            if (r14 != r1) goto L92
        L91:
            return r1
        L92:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r14 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r14
            java.lang.Object r13 = r14.getData()
        L98:
            boolean r14 = r13 instanceof com.aliexpress.aer.delivery.address.data.model.GeocodingResult
            if (r14 == 0) goto La2
            com.aliexpress.aer.delivery.address.data.model.ResultData$Success r14 = new com.aliexpress.aer.delivery.address.data.model.ResultData$Success
            r14.<init>(r13)
            return r14
        La2:
            com.aliexpress.aer.delivery.address.data.model.ResultData$Failed r14 = new com.aliexpress.aer.delivery.address.data.model.ResultData$Failed
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.Exception"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13, r0)
            java.lang.Exception r13 = (java.lang.Exception) r13
            r14.<init>(r13)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.data.ReverseGeocodingRepositoryImpl.mo21743a(com.aliexpress.aer.delivery.address.domain.model.Location, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final Locale m21744b(Locale locale) {
        return Intrinsics.areEqual(locale.getLanguage(), new Locale("ru").getLanguage()) ? locale : Locale.US;
    }

    /* renamed from: c */
    public final String m21745c() {
        String string = m21744b(C4886a.m20336i(C4886a.m20334a())).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
