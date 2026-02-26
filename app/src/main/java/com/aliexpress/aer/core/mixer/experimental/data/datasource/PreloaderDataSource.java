package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import de0.InterfaceC14021a;
import fe0.C14476c;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20918b;
import ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource;

/* loaded from: classes.dex */
public final class PreloaderDataSource implements InterfaceC20917a {

    /* renamed from: a */
    public final OnlineDataSource f17547a;

    public PreloaderDataSource(InterfaceC20918b api, InterfaceC14021a responseDecoder) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(responseDecoder, "responseDecoder");
        this.f17547a = new OnlineDataSource(api, responseDecoder);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo20538a(ru.aliexpress.mixer.data.MixerRequestMeta r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource$getTemplate$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource$getTemplate$1 r0 = (com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource$getTemplate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource$getTemplate$1 r0 = new com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource$getTemplate$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)
            return r7
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.L$0
            ru.aliexpress.mixer.data.MixerRequestMeta r6 = (ru.aliexpress.mixer.data.MixerRequestMeta) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L50
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader r7 = com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader.f17543a
            java.lang.String r2 = r6.m66885k()
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.m20537d(r2, r0)
            if (r7 != r1) goto L50
            goto L61
        L50:
            ru.aliexpress.mixer.experimental.data.dataSources.c r7 = (ru.aliexpress.mixer.experimental.data.dataSources.C20919c) r7
            if (r7 != 0) goto L63
            ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource r7 = r5.f17547a
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r6 = r7.mo20538a(r6, r0)
            if (r6 != r1) goto L62
        L61:
            return r1
        L62:
            return r6
        L63:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource.mo20538a(ru.aliexpress.mixer.data.MixerRequestMeta, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a
    /* renamed from: b */
    public Object mo20539b(MixerRequestMeta mixerRequestMeta, C14476c c14476c, Continuation continuation) {
        return this.f17547a.mo20539b(mixerRequestMeta, c14476c, continuation);
    }
}
