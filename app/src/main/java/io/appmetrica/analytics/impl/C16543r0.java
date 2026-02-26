package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;
import java.util.Map;
import java.util.concurrent.FutureTask;

/* renamed from: io.appmetrica.analytics.impl.r0 */
/* loaded from: classes6.dex */
public final class C16543r0 implements InterfaceC15792Ma {

    /* renamed from: f */
    public static volatile C16543r0 f48449f = null;

    /* renamed from: g */
    public static volatile boolean f48450g = false;

    /* renamed from: a */
    public final Context f48451a;

    /* renamed from: b */
    public final C16368k0 f48452b;

    /* renamed from: c */
    public final FutureTask f48453c;

    /* renamed from: d */
    public final InterfaceC16628ua f48454d;

    /* renamed from: e */
    public final C16472o4 f48455e;

    public C16543r0(Context context, C16368k0 c16368k0, C16472o4 c16472o4) {
        this(context, c16368k0, c16368k0.m55034a(context, c16472o4), c16472o4);
    }

    @NonNull
    @AnyThread
    /* renamed from: a */
    public static C16543r0 m55276a(@NonNull Context context) {
        if (f48449f == null) {
            synchronized (C16543r0.class) {
                try {
                    if (f48449f == null) {
                        f48449f = new C16543r0(context.getApplicationContext(), new C16368k0(), C16647v4.m55487h().m55493e());
                        C16543r0 c16543r0 = f48449f;
                        c16543r0.f48455e.m55176b().execute(new RunnableC16518q0(c16543r0));
                    }
                } finally {
                }
            }
        }
        return f48449f;
    }

    @WorkerThread
    public static void clearAppEnvironment() {
        m55281e().clearAppEnvironment();
    }

    /* renamed from: e */
    public static InterfaceC16580sc m55281e() {
        return m55283k() ? f48449f.m55300i() : C16647v4.m55487h().f48747b;
    }

    @AnyThread
    /* renamed from: j */
    public static synchronized boolean m55282j() {
        return f48450g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    @androidx.annotation.AnyThread
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized boolean m55283k() {
        /*
            java.lang.Class<io.appmetrica.analytics.impl.r0> r0 = io.appmetrica.analytics.impl.C16543r0.class
            monitor-enter(r0)
            io.appmetrica.analytics.impl.r0 r1 = io.appmetrica.analytics.impl.C16543r0.f48449f     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            io.appmetrica.analytics.impl.r0 r1 = io.appmetrica.analytics.impl.C16543r0.f48449f     // Catch: java.lang.Throwable -> L1f
            java.util.concurrent.FutureTask r1 = r1.f48453c     // Catch: java.lang.Throwable -> L1f
            boolean r1 = r1.isDone()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            io.appmetrica.analytics.impl.r0 r1 = io.appmetrica.analytics.impl.C16543r0.f48449f     // Catch: java.lang.Throwable -> L1f
            io.appmetrica.analytics.impl.va r1 = r1.m55300i()     // Catch: java.lang.Throwable -> L1f
            io.appmetrica.analytics.impl.Yb r1 = r1.mo55421h()     // Catch: java.lang.Throwable -> L1f
            if (r1 == 0) goto L21
            r1 = 1
            goto L22
        L1f:
            r1 = move-exception
            goto L24
        L21:
            r1 = 0
        L22:
            monitor-exit(r0)
            return r1
        L24:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.impl.C16543r0.m55283k():boolean");
    }

    @VisibleForTesting
    /* renamed from: l */
    public static void m55284l() {
        f48449f = null;
        f48450g = false;
    }

    @AnyThread
    /* renamed from: m */
    public static synchronized void m55285m() {
        f48450g = true;
    }

    @Nullable
    @AnyThread
    /* renamed from: n */
    public static C16543r0 m55286n() {
        return f48449f;
    }

    @WorkerThread
    public static void putAppEnvironmentValue(String str, String str2) {
        m55281e().putAppEnvironmentValue(str, str2);
    }

    @WorkerThread
    public static void setDataSendingEnabled(boolean z11) {
        m55281e().setDataSendingEnabled(z11);
    }

    @WorkerThread
    public static void setUserProfileID(@Nullable String str) {
        m55281e().setUserProfileID(str);
    }

    @AnyThread
    /* renamed from: b */
    public final void m55292b(@NonNull AppMetricaConfig appMetricaConfig) {
        this.f48454d.mo54966a(appMetricaConfig, this);
    }

    @NonNull
    @WorkerThread
    /* renamed from: c */
    public final InterfaceC15744Ka m55294c(@NonNull ReporterConfig reporterConfig) {
        return m55300i().mo55417c(reporterConfig);
    }

    @Nullable
    @AnyThread
    /* renamed from: d */
    public final String m55296d() {
        return m55300i().mo55418d();
    }

    @Nullable
    @AnyThread
    /* renamed from: f */
    public final Map<String, String> m55297f() {
        return m55300i().mo55419f();
    }

    @NonNull
    @AnyThread
    /* renamed from: g */
    public final AdvIdentifiersResult m55298g() {
        return m55300i().mo55420g();
    }

    @NonNull
    @AnyThread
    public final C15910R9 getFeatures() {
        return m55300i().getFeatures();
    }

    @Nullable
    @WorkerThread
    /* renamed from: h */
    public final C16080Yb m55299h() {
        return m55300i().mo55421h();
    }

    /* renamed from: i */
    public final InterfaceC16653va m55300i() {
        try {
            return (InterfaceC16653va) this.f48453c.get();
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m55293b(@NonNull AppMetricaConfig appMetricaConfig, @NonNull AppMetricaConfig appMetricaConfig2) {
        m55300i().mo55411a(appMetricaConfig, appMetricaConfig2);
    }

    @NonNull
    @AnyThread
    /* renamed from: c */
    public final C16672w4 m55295c() {
        return this.f48454d.mo54965a();
    }

    public C16543r0(Context context, C16368k0 c16368k0, InterfaceC16628ua interfaceC16628ua, C16472o4 c16472o4) {
        this.f48451a = context;
        this.f48452b = c16368k0;
        this.f48454d = interfaceC16628ua;
        this.f48455e = c16472o4;
        FutureTask futureTask = new FutureTask(new CallableC16443n0(this));
        this.f48453c = futureTask;
        ((C16677w9) c16472o4.m55176b()).execute(new RunnableC16468o0(context));
        ((C16677w9) c16472o4.m55176b()).execute(futureTask);
    }

    @NonNull
    @AnyThread
    /* renamed from: b */
    public final InterfaceC16603ta m55291b() {
        return this.f48454d.mo54970e();
    }

    @WorkerThread
    /* renamed from: a */
    public static void m55277a(@Nullable Location location) {
        m55281e().mo53664a(location);
    }

    @WorkerThread
    /* renamed from: a */
    public static void m55280a(boolean z11) {
        m55281e().mo53672a(z11);
    }

    @WorkerThread
    /* renamed from: a */
    public static void m55279a(String str, String str2) {
        m55281e().mo53670a(str, str2);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m55288a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        m55300i().mo55413a(deferredDeeplinkParametersListener);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m55287a(DeferredDeeplinkListener deferredDeeplinkListener) {
        m55300i().mo55412a(deferredDeeplinkListener);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m55289a(@NonNull ReporterConfig reporterConfig) {
        m55300i().mo55414a(reporterConfig);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m55290a(@NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        m55300i().mo55415a(startupParamsCallback, list);
    }

    @VisibleForTesting
    /* renamed from: a */
    public static void m55278a(@Nullable C16543r0 c16543r0) {
        f48449f = c16543r0;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15792Ma
    @NonNull
    /* renamed from: a */
    public final InterfaceC15768La mo53900a() {
        return m55300i().mo53900a();
    }
}
