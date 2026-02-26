package com.aliexpress.aer.delivery.address.data;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5386f;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetByPostalCodeRepositoryImpl implements InterfaceC5386f {

    /* renamed from: a */
    public final AERNetworkClient f18461a;

    /* renamed from: com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl$a */
    public /* synthetic */ class C5360a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18462a;

        static {
            int[] iArr = new int[GetByPostalCodeResponse.Status.values().length];
            try {
                iArr[GetByPostalCodeResponse.Status.f18469OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GetByPostalCodeResponse.Status.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18462a = iArr;
        }
    }

    public GetByPostalCodeRepositoryImpl(AERNetworkClient networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f18461a = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r9 == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[Catch: Exception -> 0x00bd, AkInvokeException -> 0x00c0, TryCatch #2 {AkInvokeException -> 0x00c0, Exception -> 0x00bd, blocks: (B:12:0x0029, B:33:0x0081, B:35:0x008b, B:37:0x0090, B:39:0x0093, B:42:0x00a3, B:44:0x00a6, B:45:0x00ab, B:46:0x00ac, B:16:0x0035, B:24:0x0060, B:26:0x006a, B:29:0x0070, B:19:0x003c, B:21:0x0057, B:30:0x0078), top: B:51:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[Catch: Exception -> 0x00bd, AkInvokeException -> 0x00c0, TryCatch #2 {AkInvokeException -> 0x00c0, Exception -> 0x00bd, blocks: (B:12:0x0029, B:33:0x0081, B:35:0x008b, B:37:0x0090, B:39:0x0093, B:42:0x00a3, B:44:0x00a6, B:45:0x00ab, B:46:0x00ac, B:16:0x0035, B:24:0x0060, B:26:0x006a, B:29:0x0070, B:19:0x003c, B:21:0x0057, B:30:0x0078), top: B:51:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5386f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21741a(java.lang.String r7, java.lang.String r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl$execute$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl$execute$1 r0 = (com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl$execute$1 r0 = new com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl$execute$1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2d
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            goto L81
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            goto L60
        L39:
            kotlin.ResultKt.throwOnFailure(r9)
            com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest$Body r9 = new com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest$Body     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r9.<init>(r7, r8)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.delivery.address.data.request.e r7 = new com.aliexpress.aer.delivery.address.data.request.e     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r7.<init>(r9)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest r8 = new com.aliexpress.aer.delivery.address.data.request.GetByPostalCodeRequest     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r8.<init>(r9)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r9 = r6.f18461a     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r9 = com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a.m19235a(r9)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            boolean r2 = p364kf.C17759a.m57857o()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            if (r2 == 0) goto L78
            r0.label = r5     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            java.lang.Object r9 = r9.m19228g(r8, r0)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            if (r9 != r1) goto L60
            goto L80
        L60:
            com.aliexpress.aer.core.network.pojo.Response r9 = (com.aliexpress.aer.core.network.pojo.Response) r9     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.core.network.pojo.Result r7 = r9.getResult()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            boolean r8 = r7 instanceof com.aliexpress.aer.core.network.pojo.Result.Success     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            if (r8 == 0) goto L6d
            com.aliexpress.aer.core.network.pojo.Result$Success r7 = (com.aliexpress.aer.core.network.pojo.Result.Success) r7     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            goto L6e
        L6d:
            r7 = r3
        L6e:
            if (r7 == 0) goto L8e
            java.lang.Object r7 = r7.getData()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r3 = r7
            com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse r3 = (com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse) r3     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            goto L8e
        L78:
            r0.label = r4     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            java.lang.Object r9 = r9.m19231j(r7, r0)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            if (r9 != r1) goto L81
        L80:
            return r1
        L81:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r9 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r9     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            java.lang.Object r7 = r9.getData()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            boolean r8 = r7 instanceof com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            if (r8 == 0) goto L8e
            r3 = r7
            com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse r3 = (com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse) r3     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
        L8e:
            if (r3 != 0) goto L93
            com.aliexpress.aer.delivery.address.domain.f$a$a$c r7 = com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a.AbstractC23559a.c.f18578b     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            return r7
        L93:
            com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse$Status r7 = r3.getCode()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            int[] r8 = com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl.C5360a.f18462a     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            int r7 = r7.ordinal()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r7 = r8[r7]     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            if (r7 == r5) goto Lac
            if (r7 != r4) goto La6
            com.aliexpress.aer.delivery.address.domain.f$a$a$a$a r7 = com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a.AbstractC23559a.AbstractC23560a.C23561a.f18576b     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            return r7
        La6:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r7.<init>()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            throw r7     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
        Lac:
            com.aliexpress.aer.delivery.address.domain.f$a$b r7 = new com.aliexpress.aer.delivery.address.domain.f$a$b     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponse$Data r8 = r3.getResult()     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress r8 = com.aliexpress.aer.delivery.address.data.model.GetByPostalCodeResponseKt.toCainiaoAddress(r8)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            r7.<init>(r8)     // Catch: java.lang.Exception -> Lbd com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc0
            return r7
        Lbd:
            com.aliexpress.aer.delivery.address.domain.f$a$a$c r7 = com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a.AbstractC23559a.c.f18578b
            goto Lc2
        Lc0:
            com.aliexpress.aer.delivery.address.domain.f$a$a$b r7 = com.aliexpress.aer.delivery.address.domain.InterfaceC5386f.a.AbstractC23559a.b.f18577b
        Lc2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.data.GetByPostalCodeRepositoryImpl.mo21741a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
