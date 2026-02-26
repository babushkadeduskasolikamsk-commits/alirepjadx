package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class MixerTemplatePreloader {

    /* renamed from: a */
    public static final MixerTemplatePreloader f17543a = new MixerTemplatePreloader();

    /* renamed from: b */
    public static final InterfaceC18492a f17544b = MutexKt.m59323b(false, 1, null);

    /* renamed from: c */
    public static final Map f17545c = new LinkedHashMap();

    /* renamed from: d */
    public static final InterfaceC18448n0 f17546d = AbstractC18452o0.m59180a(AbstractC18450n2.m59144b(null, 1, null));

    /* renamed from: c */
    public final InterfaceC18512v1 m20536c(String path, Function1 request) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        return AbstractC18431j.m59116d(f17546d, null, null, new MixerTemplatePreloader$load$1(path, request, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m20537d(java.lang.String r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$removeAndAwait$1
            if (r0 == 0) goto L13
            r0 = r9
            com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$removeAndAwait$1 r0 = (com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$removeAndAwait$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$removeAndAwait$1 r0 = new com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader$removeAndAwait$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r8 = r0.L$0
            kotlinx.coroutines.sync.a r8 = (kotlinx.coroutines.sync.InterfaceC18492a) r8
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L31
            goto L75
        L31:
            r9 = move-exception
            goto L83
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3b:
            java.lang.Object r8 = r0.L$1
            kotlinx.coroutines.sync.a r8 = (kotlinx.coroutines.sync.InterfaceC18492a) r8
            java.lang.Object r2 = r0.L$0
            java.lang.String r2 = (java.lang.String) r2
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            r8 = r2
            goto L5b
        L49:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.sync.a r9 = com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader.f17544b
            r0.L$0 = r8
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r2 = r9.mo12825g(r5, r0)
            if (r2 != r1) goto L5b
            goto L71
        L5b:
            java.util.Map r2 = com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader.f17545c     // Catch: java.lang.Throwable -> L78
            java.lang.Object r8 = r2.remove(r8)     // Catch: java.lang.Throwable -> L78
            kotlinx.coroutines.s0 r8 = (kotlinx.coroutines.InterfaceC18468s0) r8     // Catch: java.lang.Throwable -> L78
            if (r8 == 0) goto L7d
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L78
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L78
            r0.label = r3     // Catch: java.lang.Throwable -> L78
            java.lang.Object r8 = r8.mo59218k(r0)     // Catch: java.lang.Throwable -> L78
            if (r8 != r1) goto L72
        L71:
            return r1
        L72:
            r6 = r9
            r9 = r8
            r8 = r6
        L75:
            ru.aliexpress.mixer.experimental.data.dataSources.c r9 = (ru.aliexpress.mixer.experimental.data.dataSources.C20919c) r9     // Catch: java.lang.Throwable -> L31
            goto L7f
        L78:
            r8 = move-exception
            r6 = r9
            r9 = r8
            r8 = r6
            goto L83
        L7d:
            r8 = r9
            r9 = r5
        L7f:
            r8.mo12826h(r5)
            return r9
        L83:
            r8.mo12826h(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader.m20537d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
