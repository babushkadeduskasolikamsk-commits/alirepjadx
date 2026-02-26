package com.aliexpress.aer.core.analytics.network.aer.repository;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p813ze.C23397a;

/* loaded from: classes.dex */
public final class MonetizationTrackerNetworkRepository implements InterfaceC4754a {

    /* renamed from: c */
    public static final C4806a f17236c = new C4806a(null);

    /* renamed from: a */
    public final ClientCompat f17237a;

    /* renamed from: b */
    public final C23397a f17238b;

    /* renamed from: com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$a */
    public static final class C4806a {
        public /* synthetic */ C4806a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4806a() {
        }
    }

    public MonetizationTrackerNetworkRepository(ClientCompat networkClient, C23397a mapper) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.f17237a = networkClient;
        this.f17238b = mapper;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (mo19880b(r9, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (kotlinx.coroutines.DelayKt.m58190b(200, r0) == r1) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0076 -> B:13:0x0033). Please report as a decompilation issue!!! */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19879a(java.util.List r8, int r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$sendWithRetry$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$sendWithRetry$1 r0 = (com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$sendWithRetry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$sendWithRetry$1 r0 = new com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$sendWithRetry$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L4c
            if (r2 == r4) goto L3e
            if (r2 != r3) goto L36
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r10)
        L33:
            r10 = r9
            r9 = r2
            goto L53
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L4a
            goto L79
        L4a:
            goto L67
        L4c:
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = 0
            r10 = r9
            r9 = r8
            r8 = 0
        L53:
            if (r8 > r10) goto L79
            r0.L$0 = r9     // Catch: java.lang.Exception -> L64
            r0.I$0 = r10     // Catch: java.lang.Exception -> L64
            r0.I$1 = r8     // Catch: java.lang.Exception -> L64
            r0.label = r4     // Catch: java.lang.Exception -> L64
            java.lang.Object r8 = r7.mo19880b(r9, r0)     // Catch: java.lang.Exception -> L64
            if (r8 != r1) goto L79
            goto L78
        L64:
            r2 = r9
            r9 = r10
        L67:
            int r8 = r8 + r4
            r0.L$0 = r2
            r0.I$0 = r9
            r0.I$1 = r8
            r0.label = r3
            r5 = 200(0xc8, double:9.9E-322)
            java.lang.Object r10 = kotlinx.coroutines.DelayKt.m58190b(r5, r0)
            if (r10 != r1) goto L33
        L78:
            return r1
        L79:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository.mo19879a(java.util.List, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r7 == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.analytics.aer.repository.InterfaceC4754a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19880b(java.util.List r6, kotlin.coroutines.Continuation r7) throws java.lang.Exception {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$send$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$send$1 r0 = (com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$send$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$send$1 r0 = new com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository$send$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2c
            goto L75
        L2c:
            r6 = move-exception
            goto L8b
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L2c
            goto L59
        L3a:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = p364kf.C17759a.m57815K()     // Catch: java.lang.Exception -> L2c
            if (r7 == 0) goto L5f
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r5.f17237a     // Catch: java.lang.Exception -> L2c
            com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest r2 = new com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest     // Catch: java.lang.Exception -> L2c
            ze.a r3 = r5.f17238b     // Catch: java.lang.Exception -> L2c
            com.aliexpress.aer.core.analytics.network.aer.request.MonetizationNewRequest$Body r6 = r3.m74060c(r6)     // Catch: java.lang.Exception -> L2c
            r2.<init>(r6)     // Catch: java.lang.Exception -> L2c
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r7 = r7.m19228g(r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r7 != r1) goto L59
            goto L74
        L59:
            com.aliexpress.aer.core.network.pojo.Response r7 = (com.aliexpress.aer.core.network.pojo.Response) r7     // Catch: java.lang.Exception -> L2c
            ye.AbstractC23201a.m73523a(r7)     // Catch: java.lang.Exception -> L2c
            goto L80
        L5f:
            com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat r7 = r5.f17237a     // Catch: java.lang.Exception -> L2c
            com.aliexpress.aer.core.analytics.network.aer.request.MonetizationRequest r2 = new com.aliexpress.aer.core.analytics.network.aer.request.MonetizationRequest     // Catch: java.lang.Exception -> L2c
            ze.a r4 = r5.f17238b     // Catch: java.lang.Exception -> L2c
            com.aliexpress.aer.core.analytics.network.aer.request.MonetizationRequest$Body r6 = r4.m74058a(r6)     // Catch: java.lang.Exception -> L2c
            r2.<init>(r6)     // Catch: java.lang.Exception -> L2c
            r0.label = r3     // Catch: java.lang.Exception -> L2c
            java.lang.Object r7 = r7.m19231j(r2, r0)     // Catch: java.lang.Exception -> L2c
            if (r7 != r1) goto L75
        L74:
            return r1
        L75:
            com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult r7 = (com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult) r7     // Catch: java.lang.Exception -> L2c
            int r6 = r7.getResponseCode()     // Catch: java.lang.Exception -> L2c
            r7 = 65530(0xfffa, float:9.1827E-41)
            if (r6 == r7) goto L83
        L80:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L83:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Exception -> L2c
            java.lang.String r7 = "No internet connection"
            r6.<init>(r7)     // Catch: java.lang.Exception -> L2c
            throw r6     // Catch: java.lang.Exception -> L2c
        L8b:
            java.lang.Class<com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository> r7 = com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository.class
            kotlin.reflect.KClass r7 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r7)
            java.lang.String r7 = r7.getSimpleName()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error sending analytics ("
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = ")"
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            te.b r0 = p623te.C21850b.f64903a
            r0.m69832m(r7, r6)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.network.aer.repository.MonetizationTrackerNetworkRepository.mo19880b(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ MonetizationTrackerNetworkRepository(ClientCompat clientCompat, C23397a c23397a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC4595a.m19235a(C4603d.f16735t.m19289l()) : clientCompat, (i11 & 2) != 0 ? new C23397a() : c23397a);
    }
}
