package com.alipay.p087a.p088a.p089a.p090a;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.alipay.a.a.a.a.h */
/* loaded from: classes4.dex */
public final class C8202h implements InterfaceC8218x {

    /* renamed from: h */
    public static C8202h f25258h;

    /* renamed from: i */
    public static final ThreadFactory f25259i = new b();

    /* renamed from: a */
    public Context f25260a;

    /* renamed from: b */
    public ThreadPoolExecutor f25261b;

    /* renamed from: c */
    public C8196b f25262c = C8196b.m30890b(ConstantDeviceInfo.APP_PLATFORM);

    /* renamed from: d */
    public long f25263d;

    /* renamed from: e */
    public long f25264e;

    /* renamed from: f */
    public long f25265f;

    /* renamed from: g */
    public int f25266g;

    /* renamed from: com.alipay.a.a.a.a.h$a */
    public class a extends FutureTask {

        /* renamed from: a */
        public final /* synthetic */ CallableC8206l f25267a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Callable callable, CallableC8206l callableC8206l) {
            super(callable);
            this.f25267a = callableC8206l;
        }

        @Override // java.util.concurrent.FutureTask
        public final void done() {
            this.f25267a.m30918c().m30931a();
            super.done();
        }
    }

    /* renamed from: com.alipay.a.a.a.a.h$b */
    public static class b implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f25269a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "com.alipay.mobile.common.transport.http.HttpManager.HttpWorker #" + this.f25269a.getAndIncrement());
            thread.setPriority(4);
            return thread;
        }
    }

    public C8202h(Context context) {
        this.f25260a = context;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(10, 11, 3L, TimeUnit.SECONDS, new ArrayBlockingQueue(20), f25259i, new ThreadPoolExecutor.CallerRunsPolicy());
        this.f25261b = threadPoolExecutor;
        try {
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Exception unused) {
        }
        CookieSyncManager.createInstance(this.f25260a);
        CookieManager.getInstance().setAcceptCookie(true);
    }

    /* renamed from: b */
    public static final C8202h m30908b(Context context) {
        C8202h c8202h = f25258h;
        return c8202h != null ? c8202h : m30909c(context);
    }

    /* renamed from: c */
    public static final synchronized C8202h m30909c(Context context) {
        C8202h c8202h = f25258h;
        if (c8202h != null) {
            return c8202h;
        }
        C8202h c8202h2 = new C8202h(context);
        f25258h = c8202h2;
        return c8202h2;
    }

    @Override // com.alipay.p087a.p088a.p089a.p090a.InterfaceC8218x
    /* renamed from: a */
    public final Future mo30910a(AbstractC8209o abstractC8209o) {
        if (AbstractC8208n.m30930a(this.f25260a)) {
            String str = "HttpManager" + hashCode() + ": Active Task = %d, Completed Task = %d, All Task = %d,Avarage Speed = %d KB/S, Connetct Time = %d ms, All data size = %d bytes, All enqueueConnect time = %d ms, All socket time = %d ms, All request times = %d times";
            Integer numValueOf = Integer.valueOf(this.f25261b.getActiveCount());
            Long lValueOf = Long.valueOf(this.f25261b.getCompletedTaskCount());
            Long lValueOf2 = Long.valueOf(this.f25261b.getTaskCount());
            long j11 = this.f25265f;
            Long lValueOf3 = Long.valueOf(j11 == 0 ? 0L : ((this.f25263d * 1000) / j11) >> 10);
            int i11 = this.f25266g;
            String.format(str, numValueOf, lValueOf, lValueOf2, lValueOf3, Long.valueOf(i11 != 0 ? this.f25264e / i11 : 0L), Long.valueOf(this.f25263d), Long.valueOf(this.f25264e), Long.valueOf(this.f25265f), Integer.valueOf(this.f25266g));
        }
        CallableC8206l callableC8206l = new CallableC8206l(this, (C8204j) abstractC8209o);
        a aVar = new a(callableC8206l, callableC8206l);
        this.f25261b.execute(aVar);
        return aVar;
    }
}
