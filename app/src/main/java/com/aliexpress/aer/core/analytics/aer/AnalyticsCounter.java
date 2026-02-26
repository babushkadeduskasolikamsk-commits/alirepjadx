package com.aliexpress.aer.core.analytics.aer;

import android.content.SharedPreferences;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes.dex */
public final class AnalyticsCounter {

    /* renamed from: a */
    public static final AnalyticsCounter f16998a = new AnalyticsCounter();

    /* renamed from: b */
    public static final SharedPreferences f16999b;

    /* renamed from: c */
    public static int f17000c;

    /* renamed from: d */
    public static int f17001d;

    /* renamed from: e */
    public static final InterfaceC18492a f17002e;

    /* renamed from: f */
    public static final Set f17003f;

    static {
        SharedPreferences sharedPreferences = AbstractC8160a.m30717b().getSharedPreferences("ANALYTICS_COUNTER", 0);
        f16999b = sharedPreferences;
        f17000c = sharedPreferences.getInt("SENT_EVENTS_COUNT", 0);
        f17001d = sharedPreferences.getInt("CONSOLE_EVENT_KEY", 0);
        f17002e = MutexKt.m59323b(false, 1, null);
        f17003f = new LinkedHashSet();
    }

    /* renamed from: a */
    public final int m19690a() {
        return f17000c;
    }

    /* renamed from: b */
    public final int m19691b() {
        return f17000c - f17003f.size();
    }

    /* renamed from: c */
    public final int m19692c() {
        return f17001d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m19693d(java.util.List r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.core.analytics.aer.AnalyticsCounter$incrementSentEventsCount$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.core.analytics.aer.AnalyticsCounter$incrementSentEventsCount$1 r0 = (com.aliexpress.aer.core.analytics.aer.AnalyticsCounter$incrementSentEventsCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.AnalyticsCounter$incrementSentEventsCount$1 r0 = new com.aliexpress.aer.core.analytics.aer.AnalyticsCounter$incrementSentEventsCount$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            kotlinx.coroutines.sync.a r6 = (kotlinx.coroutines.sync.InterfaceC18492a) r6
            java.lang.Object r0 = r0.L$0
            java.util.List r0 = (java.util.List) r0
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            r6 = r0
            goto L57
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r7)
            boolean r7 = r5.m19695f()
            if (r7 != 0) goto L48
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L48:
            kotlinx.coroutines.sync.a r7 = com.aliexpress.aer.core.analytics.aer.AnalyticsCounter.f17002e
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r3
            java.lang.Object r0 = r7.mo12825g(r4, r0)
            if (r0 != r1) goto L57
            return r1
        L57:
            int r0 = com.aliexpress.aer.core.analytics.aer.AnalyticsCounter.f17000c     // Catch: java.lang.Throwable -> L87
            int r1 = r6.size()     // Catch: java.lang.Throwable -> L87
            int r0 = r0 + r1
            com.aliexpress.aer.core.analytics.aer.AnalyticsCounter.f17000c = r0     // Catch: java.lang.Throwable -> L87
            java.util.Set r0 = com.aliexpress.aer.core.analytics.aer.AnalyticsCounter.f17003f     // Catch: java.lang.Throwable -> L87
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch: java.lang.Throwable -> L87
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L87
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r2)     // Catch: java.lang.Throwable -> L87
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L87
            java.util.Iterator r6 = r6.iterator()     // Catch: java.lang.Throwable -> L87
        L73:
            boolean r2 = r6.hasNext()     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L89
            java.lang.Object r2 = r6.next()     // Catch: java.lang.Throwable -> L87
            pe.e r2 = (pe.C20168e) r2     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = r2.getUuid()     // Catch: java.lang.Throwable -> L87
            r1.add(r2)     // Catch: java.lang.Throwable -> L87
            goto L73
        L87:
            r6 = move-exception
            goto L92
        L89:
            r0.addAll(r1)     // Catch: java.lang.Throwable -> L87
            r7.mo12826h(r4)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L92:
            r7.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.AnalyticsCounter.m19693d(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final void m19694e() {
        if (m19695f()) {
            f17001d++;
        }
    }

    /* renamed from: f */
    public final boolean m19695f() {
        return f16999b.getBoolean("IS_COUNTING_ENABLED", false);
    }

    /* renamed from: g */
    public final void m19696g(boolean z11) {
        SharedPreferences sharedPref = f16999b;
        Intrinsics.checkNotNullExpressionValue(sharedPref, "sharedPref");
        SharedPreferences.Editor editorEdit = sharedPref.edit();
        editorEdit.putBoolean("IS_COUNTING_ENABLED", z11);
        editorEdit.apply();
        if (z11) {
            return;
        }
        f17001d = 0;
        f17000c = 0;
        f17003f.clear();
    }
}
