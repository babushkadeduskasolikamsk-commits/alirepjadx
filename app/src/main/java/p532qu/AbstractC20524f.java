package p532qu;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: qu.f */
/* loaded from: classes.dex */
public abstract class AbstractC20524f {

    /* renamed from: d */
    public static final int f60326d = Runtime.getRuntime().availableProcessors();

    /* renamed from: e */
    public static Handler f60327e = new Handler(Looper.getMainLooper());

    /* renamed from: f */
    public static final b f60328f = new c();

    /* renamed from: a */
    public d f60329a;

    /* renamed from: b */
    public d f60330b;

    /* renamed from: c */
    public final Executor f60331c;

    /* renamed from: qu.f$a */
    public interface a {
        /* renamed from: a */
        Object mo552a(b bVar);
    }

    /* renamed from: qu.f$b */
    public interface b {
    }

    /* renamed from: qu.f$c */
    public static class c implements b {
        public c() {
        }
    }

    /* renamed from: qu.f$d */
    public static class d {

        /* renamed from: a */
        public int f60332a;

        public d(int i11) {
            this.f60332a = i11;
        }
    }

    /* renamed from: qu.f$e */
    public interface e extends a {
        /* renamed from: b */
        int mo64239b();
    }

    /* renamed from: qu.f$f */
    public class f implements Runnable, InterfaceC20519a, b, Comparable {

        /* renamed from: a */
        public final a f60333a;

        /* renamed from: b */
        public final InterfaceC20520b f60334b;

        /* renamed from: c */
        public d f60335c;

        /* renamed from: d */
        public volatile boolean f60336d;

        /* renamed from: e */
        public boolean f60337e;

        /* renamed from: f */
        public Object f60338f;

        /* renamed from: g */
        public int f60339g;

        /* renamed from: h */
        public boolean f60340h;

        /* renamed from: i */
        public int f60341i;

        /* renamed from: qu.f$f$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    f.this.f60334b.mo29984a(f.this);
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: qu.f$f$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    f.this.f60334b.mo29985b(f.this);
                } catch (Exception unused) {
                }
            }
        }

        public f(a aVar, InterfaceC20520b interfaceC20520b, boolean z11) {
            this.f60333a = aVar;
            this.f60334b = interfaceC20520b;
            this.f60340h = z11;
            this.f60341i = 1;
            if (aVar instanceof e) {
                this.f60341i = ((e) aVar).mo64239b();
            }
        }

        /* renamed from: b */
        public final boolean m65577b(d dVar) {
            while (true) {
                synchronized (this) {
                    try {
                        if (this.f60336d) {
                            this.f60335c = null;
                            return false;
                        }
                        this.f60335c = dVar;
                        synchronized (dVar) {
                            int i11 = dVar.f60332a;
                            if (i11 > 0) {
                                dVar.f60332a = i11 - 1;
                                synchronized (this) {
                                    this.f60335c = null;
                                }
                                return true;
                            }
                            try {
                                dVar.wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        @Override // java.lang.Comparable
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int compareTo(f fVar) {
            return ((Comparable) this.f60333a).compareTo(fVar.f60333a);
        }

        @Override // p532qu.InterfaceC20519a
        public synchronized void cancel() {
            if (this.f60336d) {
                return;
            }
            this.f60336d = true;
            d dVar = this.f60335c;
            if (dVar != null) {
                synchronized (dVar) {
                    this.f60335c.notifyAll();
                }
            }
        }

        /* renamed from: e */
        public final d m65579e(int i11) {
            if (i11 == 1) {
                return AbstractC20524f.this.f60329a;
            }
            if (i11 == 2) {
                return AbstractC20524f.this.f60330b;
            }
            return null;
        }

        @Override // p532qu.InterfaceC20519a
        public synchronized Object get() {
            while (!this.f60337e) {
                try {
                    wait();
                } catch (Exception unused) {
                }
            }
            return this.f60338f;
        }

        /* renamed from: i */
        public final void m65580i(d dVar) {
            synchronized (dVar) {
                dVar.f60332a++;
                dVar.notifyAll();
            }
        }

        @Override // p532qu.InterfaceC20519a
        public boolean isCancelled() {
            return this.f60336d;
        }

        /* renamed from: j */
        public boolean m65581j(int i11) {
            d dVarM65579e = m65579e(this.f60339g);
            if (dVarM65579e != null) {
                m65580i(dVarM65579e);
            }
            this.f60339g = 0;
            d dVarM65579e2 = m65579e(i11);
            if (dVarM65579e2 == null) {
                return true;
            }
            if (!m65577b(dVarM65579e2)) {
                return false;
            }
            this.f60339g = i11;
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objMo552a;
            InterfaceC20520b interfaceC20520b = this.f60334b;
            if (interfaceC20520b != null) {
                if (this.f60340h) {
                    AbstractC20524f.f60327e.post(new a());
                } else {
                    try {
                        interfaceC20520b.mo29984a(this);
                    } catch (Exception unused) {
                    }
                }
            }
            if (m65581j(this.f60341i)) {
                try {
                    objMo552a = this.f60333a.mo552a(this);
                } catch (Exception e11) {
                    Log.e("ThreadPool", "Job failed", e11);
                }
            } else {
                objMo552a = null;
            }
            synchronized (this) {
                m65581j(0);
                this.f60338f = objMo552a;
                this.f60337e = true;
                notifyAll();
            }
            InterfaceC20520b interfaceC20520b2 = this.f60334b;
            if (interfaceC20520b2 != null) {
                if (this.f60340h) {
                    AbstractC20524f.f60327e.post(new b());
                } else {
                    try {
                        interfaceC20520b2.mo29985b(this);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    public AbstractC20524f(String str, int i11, int i12, BlockingQueue blockingQueue) {
        this.f60329a = null;
        this.f60330b = null;
        int i13 = i11 <= 0 ? 1 : i11;
        int i14 = i12 <= i13 ? i13 : i12;
        this.f60331c = new ThreadPoolExecutor(i13, i14, 10L, TimeUnit.SECONDS, (BlockingQueue<Runnable>) blockingQueue, new ThreadFactoryC20521c(str, 10));
        this.f60329a = new d(i13);
        this.f60330b = new d(i14);
    }

    /* renamed from: b */
    public InterfaceC20519a mo65567b(a aVar, InterfaceC20520b interfaceC20520b, boolean z11) {
        f fVar = new f(aVar, interfaceC20520b, z11);
        this.f60331c.execute(fVar);
        return fVar;
    }
}
