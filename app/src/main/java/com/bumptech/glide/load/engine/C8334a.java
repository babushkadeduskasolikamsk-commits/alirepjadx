package com.bumptech.glide.load.engine;

import android.os.Process;
import com.bumptech.glide.load.engine.C8360n;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import p197ev.InterfaceC14298b;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.a */
/* loaded from: classes.dex */
public final class C8334a {

    /* renamed from: a */
    public final boolean f25682a;

    /* renamed from: b */
    public final Executor f25683b;

    /* renamed from: c */
    public final Map f25684c;

    /* renamed from: d */
    public final ReferenceQueue f25685d;

    /* renamed from: e */
    public C8360n.a f25686e;

    /* renamed from: f */
    public volatile boolean f25687f;

    /* renamed from: com.bumptech.glide.load.engine.a$a */
    public class a implements ThreadFactory {

        /* renamed from: com.bumptech.glide.load.engine.a$a$a, reason: collision with other inner class name */
        public class RunnableC23682a implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ Runnable f25688a;

            public RunnableC23682a(Runnable runnable) {
                this.f25688a = runnable;
            }

            @Override // java.lang.Runnable
            public void run() throws SecurityException, IllegalArgumentException {
                Process.setThreadPriority(10);
                this.f25688a.run();
            }
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(new RunnableC23682a(runnable), "glide-active-resources");
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.a$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C8334a.this.m31437b();
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.a$c */
    public static final class c extends WeakReference {

        /* renamed from: a */
        public final InterfaceC14298b f25691a;

        /* renamed from: b */
        public final boolean f25692b;

        /* renamed from: c */
        public InterfaceC8365s f25693c;

        public c(InterfaceC14298b interfaceC14298b, C8360n c8360n, ReferenceQueue referenceQueue, boolean z11) {
            super(c8360n, referenceQueue);
            this.f25691a = (InterfaceC14298b) AbstractC21945k.m70053d(interfaceC14298b);
            this.f25693c = (c8360n.m31590d() && z11) ? (InterfaceC8365s) AbstractC21945k.m70053d(c8360n.m31589c()) : null;
            this.f25692b = c8360n.m31590d();
        }

        /* renamed from: a */
        public void m31442a() {
            this.f25693c = null;
            clear();
        }
    }

    public C8334a(boolean z11) {
        this(z11, Executors.newSingleThreadExecutor(new a()));
    }

    /* renamed from: a */
    public synchronized void m31436a(InterfaceC14298b interfaceC14298b, C8360n c8360n) {
        c cVar = (c) this.f25684c.put(interfaceC14298b, new c(interfaceC14298b, c8360n, this.f25685d, this.f25682a));
        if (cVar != null) {
            cVar.m31442a();
        }
    }

    /* renamed from: b */
    public void m31437b() {
        while (!this.f25687f) {
            try {
                m31438c((c) this.f25685d.remove());
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* renamed from: c */
    public void m31438c(c cVar) {
        InterfaceC8365s interfaceC8365s;
        synchronized (this) {
            this.f25684c.remove(cVar.f25691a);
            if (cVar.f25692b && (interfaceC8365s = cVar.f25693c) != null) {
                this.f25686e.mo31550c(cVar.f25691a, new C8360n(interfaceC8365s, true, false, cVar.f25691a, this.f25686e));
            }
        }
    }

    /* renamed from: d */
    public synchronized void m31439d(InterfaceC14298b interfaceC14298b) {
        c cVar = (c) this.f25684c.remove(interfaceC14298b);
        if (cVar != null) {
            cVar.m31442a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public synchronized C8360n m31440e(InterfaceC14298b interfaceC14298b) {
        c cVar = (c) this.f25684c.get(interfaceC14298b);
        if (cVar == null) {
            return null;
        }
        C8360n c8360n = (C8360n) cVar.get();
        if (c8360n == null) {
            m31438c(cVar);
        }
        return c8360n;
    }

    /* renamed from: f */
    public void m31441f(C8360n.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.f25686e = aVar;
            }
        }
    }

    public C8334a(boolean z11, Executor executor) {
        this.f25684c = new HashMap();
        this.f25685d = new ReferenceQueue();
        this.f25682a = z11;
        this.f25683b = executor;
        executor.execute(new b());
    }
}
