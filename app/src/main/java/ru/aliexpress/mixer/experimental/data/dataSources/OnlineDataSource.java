package ru.aliexpress.mixer.experimental.data.dataSources;

import de0.InterfaceC14021a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class OnlineDataSource implements InterfaceC20917a {

    /* renamed from: a */
    public final InterfaceC20918b f62036a;

    /* renamed from: b */
    public final InterfaceC14021a f62037b;

    public OnlineDataSource(InterfaceC20918b api, InterfaceC14021a responseDecoder) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(responseDecoder, "responseDecoder");
        this.f62036a = api;
        this.f62037b = responseDecoder;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo20538a(ru.aliexpress.mixer.data.MixerRequestMeta r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getTemplate$1
            if (r0 == 0) goto L13
            r0 = r6
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getTemplate$1 r0 = (ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getTemplate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getTemplate$1 r0 = new ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getTemplate$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource r5 = (ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L46
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            ru.aliexpress.mixer.experimental.data.dataSources.b r6 = r4.f62036a
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r6 = r6.mo20516a(r5, r0)
            if (r6 != r1) goto L45
            return r1
        L45:
            r5 = r4
        L46:
            ge0.a r6 = (ge0.AbstractC14819a) r6
            boolean r0 = r6 instanceof ge0.C14820b
            if (r0 == 0) goto L62
            ru.aliexpress.mixer.experimental.data.dataSources.c r0 = new ru.aliexpress.mixer.experimental.data.dataSources.c
            de0.a r5 = r5.f62037b
            ge0.b r6 = (ge0.C14820b) r6
            java.lang.String r1 = r6.m52019a()
            ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody r5 = r5.decode(r1)
            java.util.Map r6 = r6.m52020b()
            r0.<init>(r5, r6)
            return r0
        L62:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource.mo20538a(ru.aliexpress.mixer.data.MixerRequestMeta, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo20539b(ru.aliexpress.mixer.data.MixerRequestMeta r5, fe0.C14476c r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getWidget$1
            if (r0 == 0) goto L13
            r0 = r7
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getWidget$1 r0 = (ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getWidget$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getWidget$1 r0 = new ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource$getWidget$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.L$0
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource r5 = (ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource) r5
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4a
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            ru.aliexpress.mixer.experimental.data.dataSources.b r7 = r4.f62036a
            java.lang.String r6 = r6.m50960a()
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r7 = r7.mo20517b(r5, r6, r0)
            if (r7 != r1) goto L49
            return r1
        L49:
            r5 = r4
        L4a:
            ge0.a r7 = (ge0.AbstractC14819a) r7
            boolean r6 = r7 instanceof ge0.C14820b
            if (r6 == 0) goto L5d
            de0.a r5 = r5.f62037b
            ge0.b r7 = (ge0.C14820b) r7
            java.lang.String r6 = r7.m52019a()
            ru.aliexpress.mixer.experimental.data.dataSources.response.AsyncWidgetsResponse r5 = r5.mo49614a(r6)
            return r5
        L5d:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource.mo20539b(ru.aliexpress.mixer.data.MixerRequestMeta, fe0.c, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
