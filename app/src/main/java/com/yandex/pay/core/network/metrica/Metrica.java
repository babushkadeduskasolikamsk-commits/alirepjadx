package com.yandex.pay.core.network.metrica;

import kotlin.jvm.internal.Intrinsics;
import o60.AbstractC19579b;
import q60.AbstractC20388a;

/* loaded from: classes4.dex */
public abstract class Metrica {
    /* renamed from: a */
    public final void m48049a(Throwable throwable, String str, Object obj) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        mo48053e(new AbstractC20388a.b(throwable, str, obj));
    }

    /* renamed from: b */
    public final void m48050b(String details) {
        Intrinsics.checkNotNullParameter(details, "details");
        mo48053e(new AbstractC20388a.c(details));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48051c(java.lang.String r15, kotlin.jvm.functions.Function1 r16, kotlin.coroutines.Continuation r17) {
        /*
            r14 = this;
            r0 = r17
            boolean r1 = r0 instanceof com.yandex.pay.core.network.metrica.Metrica$reportTraceEvent$1
            if (r1 == 0) goto L15
            r1 = r0
            com.yandex.pay.core.network.metrica.Metrica$reportTraceEvent$1 r1 = (com.yandex.pay.core.network.metrica.Metrica$reportTraceEvent$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.label = r2
            goto L1a
        L15:
            com.yandex.pay.core.network.metrica.Metrica$reportTraceEvent$1 r1 = new com.yandex.pay.core.network.metrica.Metrica$reportTraceEvent$1
            r1.<init>(r14, r0)
        L1a:
            java.lang.Object r0 = r1.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.label
            r4 = 1
            if (r3 == 0) goto L46
            if (r3 != r4) goto L3e
            long r2 = r1.J$0
            int r15 = r1.I$0
            java.lang.Object r5 = r1.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r1.L$0
            com.yandex.pay.core.network.metrica.Metrica r1 = (com.yandex.pay.core.network.metrica.Metrica) r1
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Throwable -> L39
            r9 = r2
            r8 = r5
            goto L64
        L39:
            r0 = move-exception
            r15 = r0
            r7 = r1
            r1 = r5
            goto L7c
        L3e:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L46:
            kotlin.ResultKt.throwOnFailure(r0)
            long r5 = java.lang.System.currentTimeMillis()
            r1.L$0 = r14     // Catch: java.lang.Throwable -> L77
            r1.L$1 = r15     // Catch: java.lang.Throwable -> L77
            r1.I$0 = r4     // Catch: java.lang.Throwable -> L77
            r1.J$0 = r5     // Catch: java.lang.Throwable -> L77
            r1.label = r4     // Catch: java.lang.Throwable -> L77
            r0 = r16
            java.lang.Object r0 = r0.invoke(r1)     // Catch: java.lang.Throwable -> L77
            if (r0 != r2) goto L60
            return r2
        L60:
            r1 = r14
            r8 = r15
            r9 = r5
            r15 = 1
        L64:
            long r11 = java.lang.System.currentTimeMillis()
            com.yandex.pay.core.network.metrica.a r7 = new com.yandex.pay.core.network.metrica.a
            if (r15 == 0) goto L6e
            r13 = 1
            goto L70
        L6e:
            r4 = 0
            r13 = 0
        L70:
            r7.<init>(r8, r9, r11, r13)
            r1.mo48052d(r7)
            return r0
        L77:
            r0 = move-exception
            r7 = r14
            r1 = r15
            r15 = r0
            r2 = r5
        L7c:
            java.lang.String r0 = "Trace failed"
            r7.m48049a(r15, r0, r1)     // Catch: java.lang.Throwable -> L82
            throw r15     // Catch: java.lang.Throwable -> L82
        L82:
            r0 = move-exception
            r15 = r0
            long r4 = java.lang.System.currentTimeMillis()
            com.yandex.pay.core.network.metrica.a r0 = new com.yandex.pay.core.network.metrica.a
            r6 = 0
            r0.<init>(r1, r2, r4, r6)
            r7.mo48052d(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.core.network.metrica.Metrica.m48051c(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public abstract void mo48052d(AbstractC19579b abstractC19579b);

    /* renamed from: e */
    public abstract void mo48053e(AbstractC20388a abstractC20388a);
}
