package com.bumptech.glide.request;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p533qv.InterfaceC20533h;
import p533qv.InterfaceC20534i;
import p591rv.InterfaceC21305d;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.request.e */
/* loaded from: classes4.dex */
public class C8446e implements InterfaceFutureC8444c, InterfaceC8447f {

    /* renamed from: k */
    public static final a f26106k = new a();

    /* renamed from: a */
    public final int f26107a;

    /* renamed from: b */
    public final int f26108b;

    /* renamed from: c */
    public final boolean f26109c;

    /* renamed from: d */
    public final a f26110d;

    /* renamed from: e */
    public Object f26111e;

    /* renamed from: f */
    public InterfaceC8445d f26112f;

    /* renamed from: g */
    public boolean f26113g;

    /* renamed from: h */
    public boolean f26114h;

    /* renamed from: i */
    public boolean f26115i;

    /* renamed from: j */
    public GlideException f26116j;

    /* renamed from: com.bumptech.glide.request.e$a */
    public static class a {
        /* renamed from: a */
        public void m31915a(Object obj) {
            obj.notifyAll();
        }

        /* renamed from: b */
        public void m31916b(Object obj, long j11) throws InterruptedException {
            obj.wait(j11);
        }
    }

    public C8446e(int i11, int i12) {
        this(i11, i12, true, f26106k);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: a */
    public synchronized InterfaceC8445d mo31909a() {
        return this.f26112f;
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: c */
    public synchronized boolean mo17583c(GlideException glideException, Object obj, InterfaceC20534i interfaceC20534i, boolean z11) {
        this.f26115i = true;
        this.f26116j = glideException;
        this.f26110d.m31915a(this);
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z11) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f26113g = true;
                this.f26110d.m31915a(this);
                InterfaceC8445d interfaceC8445d = null;
                if (z11) {
                    InterfaceC8445d interfaceC8445d2 = this.f26112f;
                    this.f26112f = null;
                    interfaceC8445d = interfaceC8445d2;
                }
                if (interfaceC8445d != null) {
                    interfaceC8445d.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: d */
    public void mo31910d(Drawable drawable) {
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: e */
    public void mo28296e(Drawable drawable) {
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: f */
    public synchronized void mo28297f(Object obj, InterfaceC21305d interfaceC21305d) {
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: g */
    public synchronized void mo31911g(InterfaceC8445d interfaceC8445d) {
        this.f26112f = interfaceC8445d;
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        try {
            return m31914l(null);
        } catch (TimeoutException e11) {
            throw new AssertionError(e11);
        }
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: h */
    public void mo31912h(InterfaceC20533h interfaceC20533h) {
        interfaceC20533h.mo31815d(this.f26107a, this.f26108b);
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: i */
    public synchronized void mo31332i(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public synchronized boolean isCancelled() {
        return this.f26113g;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0012  */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean isDone() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.f26113g     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f26114h     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            boolean r0 = r1.f26115i     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.C8446e.isDone():boolean");
    }

    @Override // com.bumptech.glide.request.InterfaceC8447f
    /* renamed from: j */
    public synchronized boolean mo17584j(Object obj, Object obj2, InterfaceC20534i interfaceC20534i, DataSource dataSource, boolean z11) {
        this.f26114h = true;
        this.f26111e = obj;
        this.f26110d.m31915a(this);
        return false;
    }

    /* renamed from: l */
    public final synchronized Object m31914l(Long l11) {
        try {
            if (this.f26109c && !isDone()) {
                AbstractC21946l.m70055a();
            }
            if (this.f26113g) {
                throw new CancellationException();
            }
            if (this.f26115i) {
                throw new ExecutionException(this.f26116j);
            }
            if (this.f26114h) {
                return this.f26111e;
            }
            if (l11 == null) {
                this.f26110d.m31916b(this, 0L);
            } else if (l11.longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long jLongValue = l11.longValue() + jCurrentTimeMillis;
                while (!isDone() && jCurrentTimeMillis < jLongValue) {
                    this.f26110d.m31916b(this, jLongValue - jCurrentTimeMillis);
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (this.f26115i) {
                throw new ExecutionException(this.f26116j);
            }
            if (this.f26113g) {
                throw new CancellationException();
            }
            if (!this.f26114h) {
                throw new TimeoutException();
            }
            return this.f26111e;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStart() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public void onStop() {
    }

    public String toString() {
        InterfaceC8445d interfaceC8445d;
        String str;
        String str2 = super.toString() + "[status=";
        synchronized (this) {
            try {
                interfaceC8445d = null;
                if (this.f26113g) {
                    str = "CANCELLED";
                } else if (this.f26115i) {
                    str = "FAILURE";
                } else if (this.f26114h) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    interfaceC8445d = this.f26112f;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC8445d == null) {
            return str2 + str + "]";
        }
        return str2 + str + ", request=[" + interfaceC8445d + "]]";
    }

    public C8446e(int i11, int i12, boolean z11, a aVar) {
        this.f26107a = i11;
        this.f26108b = i12;
        this.f26109c = z11;
        this.f26110d = aVar;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j11, TimeUnit timeUnit) {
        return m31914l(Long.valueOf(timeUnit.toMillis(j11)));
    }

    @Override // p533qv.InterfaceC20534i
    /* renamed from: k */
    public void mo31913k(InterfaceC20533h interfaceC20533h) {
    }
}
