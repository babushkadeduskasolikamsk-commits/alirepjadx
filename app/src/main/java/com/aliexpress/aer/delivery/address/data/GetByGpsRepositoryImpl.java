package com.aliexpress.aer.delivery.address.data;

import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse;
import com.aliexpress.aer.delivery.address.domain.InterfaceC5385e;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GetByGpsRepositoryImpl implements InterfaceC5385e {

    /* renamed from: a */
    public final AERNetworkClient f18459a;

    /* renamed from: com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl$a */
    public /* synthetic */ class C5359a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18460a;

        static {
            int[] iArr = new int[GetByGpsResponse.Status.values().length];
            try {
                iArr[GetByGpsResponse.Status.f18468OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GetByGpsResponse.Status.NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18460a = iArr;
        }
    }

    public GetByGpsRepositoryImpl(AERNetworkClient networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f18459a = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
    
        if (r0 == r2) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0070 A[Catch: Exception -> 0x00c3, AkInvokeException -> 0x00c6, TryCatch #2 {AkInvokeException -> 0x00c6, Exception -> 0x00c3, blocks: (B:12:0x002b, B:33:0x0087, B:35:0x0091, B:37:0x0096, B:39:0x0099, B:42:0x00a9, B:44:0x00ac, B:45:0x00b1, B:46:0x00b2, B:16:0x0037, B:24:0x0066, B:26:0x0070, B:29:0x0076, B:19:0x003e, B:21:0x005d, B:30:0x007e), top: B:51:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0076 A[Catch: Exception -> 0x00c3, AkInvokeException -> 0x00c6, TryCatch #2 {AkInvokeException -> 0x00c6, Exception -> 0x00c3, blocks: (B:12:0x002b, B:33:0x0087, B:35:0x0091, B:37:0x0096, B:39:0x0099, B:42:0x00a9, B:44:0x00ac, B:45:0x00b1, B:46:0x00b2, B:16:0x0037, B:24:0x0066, B:26:0x0070, B:29:0x0076, B:19:0x003e, B:21:0x005d, B:30:0x007e), top: B:51:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // com.aliexpress.aer.delivery.address.domain.InterfaceC5385e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21740a(java.lang.String r14, double r15, double r17, kotlin.coroutines.Continuation r19) {
        /*
            r13 = this;
            r0 = r19
            boolean r1 = r0 instanceof com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl$execute$1
            if (r1 == 0) goto L15
            r1 = r0
            com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl$execute$1 r1 = (com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl$execute$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl$execute$1 r1 = new com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl$execute$1
            r1.<init>(r13, r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L3b
            if (r3 == r6) goto L37
            if (r3 != r5) goto L2f
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            goto L87
        L2f:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L37:
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            goto L66
        L3b:
            kotlin.ResultKt.throwOnFailure(r0)
            com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest$Body r7 = new com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest$Body     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r8 = r14
            r11 = r15
            r9 = r17
            r7.<init>(r8, r9, r11)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.delivery.address.data.request.d r14 = new com.aliexpress.aer.delivery.address.data.request.d     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r14.<init>(r7)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest r0 = new com.aliexpress.aer.delivery.address.data.request.GetByGpsRequest     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r0.<init>(r7)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.aernetwork.core.AERNetworkClient r3 = r13.f18459a     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r3 = com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a.m19235a(r3)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            boolean r7 = p364kf.C17759a.m57857o()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            if (r7 == 0) goto L7e
            r1.label = r6     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            java.lang.Object r0 = r3.m19228g(r0, r1)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            if (r0 != r2) goto L66
            goto L86
        L66:
            com.aliexpress.aer.core.network.pojo.Response r0 = (com.aliexpress.aer.core.network.pojo.Response) r0     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.core.network.pojo.Result r14 = r0.getResult()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            boolean r0 = r14 instanceof com.aliexpress.aer.core.network.pojo.Result.Success     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            if (r0 == 0) goto L73
            com.aliexpress.aer.core.network.pojo.Result$Success r14 = (com.aliexpress.aer.core.network.pojo.Result.Success) r14     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            goto L74
        L73:
            r14 = r4
        L74:
            if (r14 == 0) goto L94
            java.lang.Object r14 = r14.getData()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r4 = r14
            com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse r4 = (com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse) r4     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            goto L94
        L7e:
            r1.label = r5     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            java.lang.Object r0 = r3.m19231j(r14, r1)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            if (r0 != r2) goto L87
        L86:
            return r2
        L87:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r0 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r0     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            java.lang.Object r14 = r0.getData()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            boolean r0 = r14 instanceof com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            if (r0 == 0) goto L94
            r4 = r14
            com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse r4 = (com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse) r4     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
        L94:
            if (r4 != 0) goto L99
            com.aliexpress.aer.delivery.address.domain.e$a$a$c r14 = com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.AbstractC23556a.c.f18573b     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            return r14
        L99:
            com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse$Status r14 = r4.getCode()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            int[] r0 = com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl.C5359a.f18460a     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            int r14 = r14.ordinal()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r14 = r0[r14]     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            if (r14 == r6) goto Lb2
            if (r14 != r5) goto Lac
            com.aliexpress.aer.delivery.address.domain.e$a$a$a$a r14 = com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.AbstractC23556a.AbstractC23557a.C23558a.f18571b     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            return r14
        Lac:
            kotlin.NoWhenBranchMatchedException r14 = new kotlin.NoWhenBranchMatchedException     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r14.<init>()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            throw r14     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
        Lb2:
            com.aliexpress.aer.delivery.address.domain.e$a$b r14 = new com.aliexpress.aer.delivery.address.domain.e$a$b     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.delivery.address.data.model.GetByGpsResponse$Data r0 = r4.getResult()     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            com.aliexpress.aer.delivery.address.domain.model.CainiaoAddress r0 = com.aliexpress.aer.delivery.address.data.model.GetByGpsResponseKt.toCainiaoAddress(r0)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            r14.<init>(r0)     // Catch: java.lang.Exception -> Lc3 com.aliexpress.common.p085io.net.akita.exception.AkInvokeException -> Lc6
            return r14
        Lc3:
            com.aliexpress.aer.delivery.address.domain.e$a$a$c r14 = com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.AbstractC23556a.c.f18573b
            goto Lc8
        Lc6:
            com.aliexpress.aer.delivery.address.domain.e$a$a$b r14 = com.aliexpress.aer.delivery.address.domain.InterfaceC5385e.a.AbstractC23556a.b.f18572b
        Lc8:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.delivery.address.data.GetByGpsRepositoryImpl.mo21740a(java.lang.String, double, double, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
