package com.aliexpress.aer.core.network.shared.headers;

import bh.InterfaceC3396a;
import com.aliexpress.aer.core.network.shared.headers.data.NetworkHeaderDb;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NetworkHeadersRepositoryImpl implements InterfaceC5195a {

    /* renamed from: a */
    public final InterfaceC3396a f18041a;

    public NetworkHeadersRepositoryImpl(InterfaceC3396a database) {
        Intrinsics.checkNotNullParameter(database, "database");
        this.f18041a = database;
    }

    @Override // com.aliexpress.aer.core.network.shared.headers.InterfaceC5195a
    /* renamed from: a */
    public Object mo21168a(NetworkHeader networkHeader, Continuation continuation) {
        Object objMo15231b = this.f18041a.mo15231b(networkHeader, continuation);
        return objMo15231b == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo15231b : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.core.network.shared.headers.InterfaceC5195a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo21169b(com.aliexpress.aer.core.network.shared.headers.HostType r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$getEnabledHeadersByHostType$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$getEnabledHeadersByHostType$1 r0 = (com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$getEnabledHeadersByHostType$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$getEnabledHeadersByHostType$1 r0 = new com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$getEnabledHeadersByHostType$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            com.aliexpress.aer.core.network.shared.headers.HostType r5 = (com.aliexpress.aer.core.network.shared.headers.HostType) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L45
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            bh.a r6 = r4.f18041a
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r6 = r6.mo15230a(r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L50:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L6d
            java.lang.Object r1 = r6.next()
            r2 = r1
            com.aliexpress.aer.core.network.shared.headers.NetworkHeader r2 = (com.aliexpress.aer.core.network.shared.headers.NetworkHeader) r2
            boolean r3 = r2.getEnabled()
            if (r3 == 0) goto L50
            com.aliexpress.aer.core.network.shared.headers.HostType r2 = r2.getHostType()
            if (r2 != r5) goto L50
            r0.add(r1)
            goto L50
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl.mo21169b(com.aliexpress.aer.core.network.shared.headers.HostType, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r6.mo15231b(r9, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object m21170c(java.lang.String r6, com.aliexpress.aer.core.network.shared.headers.HostType r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$setHeaderEnabled$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$setHeaderEnabled$1 r0 = (com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$setHeaderEnabled$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$setHeaderEnabled$1 r0 = new com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl$setHeaderEnabled$1
            r0.<init>(r5, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            boolean r8 = r0.Z$0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L4a
        L3a:
            kotlin.ResultKt.throwOnFailure(r9)
            bh.a r9 = r5.f18041a
            r0.Z$0 = r8
            r0.label = r4
            java.lang.Object r9 = r9.mo15232c(r6, r7, r0)
            if (r9 != r1) goto L4a
            goto L5e
        L4a:
            com.aliexpress.aer.core.network.shared.headers.NetworkHeader r9 = (com.aliexpress.aer.core.network.shared.headers.NetworkHeader) r9
            if (r9 != 0) goto L51
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L51:
            r9.setEnabled(r8)
            bh.a r6 = r5.f18041a
            r0.label = r3
            java.lang.Object r6 = r6.mo15231b(r9, r0)
            if (r6 != r1) goto L5f
        L5e:
            return r1
        L5f:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.network.shared.headers.NetworkHeadersRepositoryImpl.m21170c(java.lang.String, com.aliexpress.aer.core.network.shared.headers.HostType, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ NetworkHeadersRepositoryImpl(InterfaceC3396a interfaceC3396a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? NetworkHeaderDb.INSTANCE.m21179a().mo21178g0() : interfaceC3396a);
    }
}
