package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.internal.IAppMetricaService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.i0 */
/* loaded from: classes6.dex */
public final class C16318i0 {

    /* renamed from: j */
    public static final long f47857j = TimeUnit.SECONDS.toMillis(10);

    /* renamed from: a */
    public final Context f47858a;

    /* renamed from: b */
    public final ICommonExecutor f47859b;

    /* renamed from: e */
    public CountDownLatch f47862e;

    /* renamed from: g */
    public final C15759L1 f47864g;

    /* renamed from: d */
    public IAppMetricaService f47861d = null;

    /* renamed from: f */
    public final Object f47863f = new Object();

    /* renamed from: h */
    public final RunnableC16268g0 f47865h = new RunnableC16268g0(this);

    /* renamed from: i */
    public final ServiceConnectionC16293h0 f47866i = new ServiceConnectionC16293h0(this);

    /* renamed from: c */
    public boolean f47860c = false;

    public C16318i0(Context context, ICommonExecutor iCommonExecutor, C15759L1 c15759l1) {
        this.f47858a = context.getApplicationContext();
        this.f47859b = iCommonExecutor;
        this.f47864g = c15759l1;
    }

    /* renamed from: a */
    public final synchronized boolean m54944a() {
        return this.f47861d != null;
    }

    /* renamed from: b */
    public final void m54945b() {
        synchronized (this.f47863f) {
            this.f47859b.remove(this.f47865h);
        }
    }

    /* renamed from: c */
    public final void m54946c() {
        ICommonExecutor iCommonExecutor = this.f47859b;
        synchronized (this.f47863f) {
            try {
                iCommonExecutor.remove(this.f47865h);
                if (!this.f47860c) {
                    iCommonExecutor.executeDelayed(this.f47865h, f47857j);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: a */
    public final void m54943a(Long l11) throws InterruptedException {
        try {
            synchronized (this) {
                try {
                    CountDownLatch countDownLatch = this.f47862e;
                    if (countDownLatch == null) {
                        return;
                    }
                    countDownLatch.await(l11.longValue(), TimeUnit.MILLISECONDS);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (InterruptedException unused) {
        }
    }
}
