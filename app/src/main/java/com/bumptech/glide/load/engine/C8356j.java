package com.bumptech.glide.load.engine;

import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C8360n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.request.InterfaceC8449h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import p197ev.InterfaceC14298b;
import p278hv.ExecutorServiceC15209a;
import p659uv.AbstractC22287a;
import p659uv.AbstractC22289c;
import tv.AbstractC21939e;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.j */
/* loaded from: classes.dex */
public class C8356j implements DecodeJob.InterfaceC8328b, AbstractC22287a.f {

    /* renamed from: z */
    public static final c f25801z = new c();

    /* renamed from: a */
    public final e f25802a;

    /* renamed from: b */
    public final AbstractC22289c f25803b;

    /* renamed from: c */
    public final C8360n.a f25804c;

    /* renamed from: d */
    public final InterfaceC1611f f25805d;

    /* renamed from: e */
    public final c f25806e;

    /* renamed from: f */
    public final InterfaceC8357k f25807f;

    /* renamed from: g */
    public final ExecutorServiceC15209a f25808g;

    /* renamed from: h */
    public final ExecutorServiceC15209a f25809h;

    /* renamed from: i */
    public final ExecutorServiceC15209a f25810i;

    /* renamed from: j */
    public final ExecutorServiceC15209a f25811j;

    /* renamed from: k */
    public final AtomicInteger f25812k;

    /* renamed from: l */
    public InterfaceC14298b f25813l;

    /* renamed from: m */
    public boolean f25814m;

    /* renamed from: n */
    public boolean f25815n;

    /* renamed from: o */
    public boolean f25816o;

    /* renamed from: p */
    public boolean f25817p;

    /* renamed from: q */
    public InterfaceC8365s f25818q;

    /* renamed from: r */
    public DataSource f25819r;

    /* renamed from: s */
    public boolean f25820s;

    /* renamed from: t */
    public GlideException f25821t;

    /* renamed from: u */
    public boolean f25822u;

    /* renamed from: v */
    public C8360n f25823v;

    /* renamed from: w */
    public DecodeJob f25824w;

    /* renamed from: x */
    public volatile boolean f25825x;

    /* renamed from: y */
    public boolean f25826y;

    /* renamed from: com.bumptech.glide.load.engine.j$a */
    /* loaded from: classes4.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final InterfaceC8449h f25827a;

        public a(InterfaceC8449h interfaceC8449h) {
            this.f25827a = interfaceC8449h;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f25827a.mo31817f()) {
                synchronized (C8356j.this) {
                    try {
                        if (C8356j.this.f25802a.m31583d(this.f25827a)) {
                            C8356j.this.m31567f(this.f25827a);
                        }
                        C8356j.this.m31570i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$b */
    public class b implements Runnable {

        /* renamed from: a */
        public final InterfaceC8449h f25829a;

        public b(InterfaceC8449h interfaceC8449h) {
            this.f25829a = interfaceC8449h;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f25829a.mo31817f()) {
                synchronized (C8356j.this) {
                    try {
                        if (C8356j.this.f25802a.m31583d(this.f25829a)) {
                            C8356j.this.f25823v.m31587a();
                            C8356j.this.m31568g(this.f25829a);
                            C8356j.this.m31578r(this.f25829a);
                        }
                        C8356j.this.m31570i();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$c */
    public static class c {
        /* renamed from: a */
        public C8360n m31580a(InterfaceC8365s interfaceC8365s, boolean z11, InterfaceC14298b interfaceC14298b, C8360n.a aVar) {
            return new C8360n(interfaceC8365s, z11, true, interfaceC14298b, aVar);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$d */
    public static final class d {

        /* renamed from: a */
        public final InterfaceC8449h f25831a;

        /* renamed from: b */
        public final Executor f25832b;

        public d(InterfaceC8449h interfaceC8449h, Executor executor) {
            this.f25831a = interfaceC8449h;
            this.f25832b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f25831a.equals(((d) obj).f25831a);
            }
            return false;
        }

        public int hashCode() {
            return this.f25831a.hashCode();
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.j$e */
    public static final class e implements Iterable {

        /* renamed from: a */
        public final List f25833a;

        public e() {
            this(new ArrayList(2));
        }

        /* renamed from: i */
        public static d m31581i(InterfaceC8449h interfaceC8449h) {
            return new d(interfaceC8449h, AbstractC21939e.m70041a());
        }

        /* renamed from: b */
        public void m31582b(InterfaceC8449h interfaceC8449h, Executor executor) {
            this.f25833a.add(new d(interfaceC8449h, executor));
        }

        public void clear() {
            this.f25833a.clear();
        }

        /* renamed from: d */
        public boolean m31583d(InterfaceC8449h interfaceC8449h) {
            return this.f25833a.contains(m31581i(interfaceC8449h));
        }

        /* renamed from: f */
        public e m31584f() {
            return new e(new ArrayList(this.f25833a));
        }

        public boolean isEmpty() {
            return this.f25833a.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f25833a.iterator();
        }

        /* renamed from: k */
        public void m31585k(InterfaceC8449h interfaceC8449h) {
            this.f25833a.remove(m31581i(interfaceC8449h));
        }

        public int size() {
            return this.f25833a.size();
        }

        public e(List list) {
            this.f25833a = list;
        }
    }

    public C8356j(ExecutorServiceC15209a executorServiceC15209a, ExecutorServiceC15209a executorServiceC15209a2, ExecutorServiceC15209a executorServiceC15209a3, ExecutorServiceC15209a executorServiceC15209a4, InterfaceC8357k interfaceC8357k, C8360n.a aVar, InterfaceC1611f interfaceC1611f) {
        this(executorServiceC15209a, executorServiceC15209a2, executorServiceC15209a3, executorServiceC15209a4, interfaceC8357k, aVar, interfaceC1611f, f25801z);
    }

    /* renamed from: q */
    private synchronized void m31565q() {
        if (this.f25813l == null) {
            throw new IllegalArgumentException();
        }
        this.f25802a.clear();
        this.f25813l = null;
        this.f25823v = null;
        this.f25818q = null;
        this.f25822u = false;
        this.f25825x = false;
        this.f25820s = false;
        this.f25826y = false;
        this.f25824w.m31391A(false);
        this.f25824w = null;
        this.f25821t = null;
        this.f25819r = null;
        this.f25805d.mo7159a(this);
    }

    /* renamed from: a */
    public synchronized void m31566a(InterfaceC8449h interfaceC8449h, Executor executor) {
        try {
            this.f25803b.mo70976c();
            this.f25802a.m31582b(interfaceC8449h, executor);
            if (this.f25820s) {
                m31572k(1);
                executor.execute(new b(interfaceC8449h));
            } else if (this.f25822u) {
                m31572k(1);
                executor.execute(new a(interfaceC8449h));
            } else {
                AbstractC21945k.m70050a(!this.f25825x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC8328b
    /* renamed from: b */
    public void mo31421b(InterfaceC8365s interfaceC8365s, DataSource dataSource, boolean z11) {
        synchronized (this) {
            this.f25818q = interfaceC8365s;
            this.f25819r = dataSource;
            this.f25826y = z11;
        }
        m31576o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC8328b
    /* renamed from: c */
    public void mo31422c(GlideException glideException) {
        synchronized (this) {
            this.f25821t = glideException;
        }
        m31575n();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC8328b
    /* renamed from: d */
    public void mo31423d(DecodeJob decodeJob) {
        m31571j().execute(decodeJob);
    }

    @Override // p659uv.AbstractC22287a.f
    /* renamed from: e */
    public AbstractC22289c mo31402e() {
        return this.f25803b;
    }

    /* renamed from: f */
    public void m31567f(InterfaceC8449h interfaceC8449h) {
        try {
            interfaceC8449h.mo31814c(this.f25821t);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    /* renamed from: g */
    public void m31568g(InterfaceC8449h interfaceC8449h) {
        try {
            interfaceC8449h.mo31813b(this.f25823v, this.f25819r, this.f25826y);
        } catch (Throwable th2) {
            throw new CallbackException(th2);
        }
    }

    /* renamed from: h */
    public void m31569h() {
        if (m31574m()) {
            return;
        }
        this.f25825x = true;
        this.f25824w.m31400b();
        this.f25807f.mo31549b(this, this.f25813l);
    }

    /* renamed from: i */
    public void m31570i() {
        C8360n c8360n;
        synchronized (this) {
            try {
                this.f25803b.mo70976c();
                AbstractC21945k.m70050a(m31574m(), "Not yet complete!");
                int iDecrementAndGet = this.f25812k.decrementAndGet();
                AbstractC21945k.m70050a(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    c8360n = this.f25823v;
                    m31565q();
                } else {
                    c8360n = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c8360n != null) {
            c8360n.m31591e();
        }
    }

    /* renamed from: j */
    public final ExecutorServiceC15209a m31571j() {
        return this.f25815n ? this.f25810i : this.f25816o ? this.f25811j : this.f25809h;
    }

    /* renamed from: k */
    public synchronized void m31572k(int i11) {
        C8360n c8360n;
        AbstractC21945k.m70050a(m31574m(), "Not yet complete!");
        if (this.f25812k.getAndAdd(i11) == 0 && (c8360n = this.f25823v) != null) {
            c8360n.m31587a();
        }
    }

    /* renamed from: l */
    public synchronized C8356j m31573l(InterfaceC14298b interfaceC14298b, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f25813l = interfaceC14298b;
        this.f25814m = z11;
        this.f25815n = z12;
        this.f25816o = z13;
        this.f25817p = z14;
        return this;
    }

    /* renamed from: m */
    public final boolean m31574m() {
        return this.f25822u || this.f25820s || this.f25825x;
    }

    /* renamed from: n */
    public void m31575n() {
        synchronized (this) {
            try {
                this.f25803b.mo70976c();
                if (this.f25825x) {
                    m31565q();
                    return;
                }
                if (this.f25802a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f25822u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f25822u = true;
                InterfaceC14298b interfaceC14298b = this.f25813l;
                e eVarM31584f = this.f25802a.m31584f();
                m31572k(eVarM31584f.size() + 1);
                this.f25807f.mo31551d(this, interfaceC14298b, null);
                Iterator it = eVarM31584f.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    dVar.f25832b.execute(new a(dVar.f25831a));
                }
                m31570i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: o */
    public void m31576o() {
        synchronized (this) {
            try {
                this.f25803b.mo70976c();
                if (this.f25825x) {
                    this.f25818q.mo31592l();
                    m31565q();
                    return;
                }
                if (this.f25802a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f25820s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f25823v = this.f25806e.m31580a(this.f25818q, this.f25814m, this.f25813l, this.f25804c);
                this.f25820s = true;
                e eVarM31584f = this.f25802a.m31584f();
                m31572k(eVarM31584f.size() + 1);
                this.f25807f.mo31551d(this, this.f25813l, this.f25823v);
                Iterator it = eVarM31584f.iterator();
                while (it.hasNext()) {
                    d dVar = (d) it.next();
                    dVar.f25832b.execute(new b(dVar.f25831a));
                }
                m31570i();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: p */
    public boolean m31577p() {
        return this.f25817p;
    }

    /* renamed from: r */
    public synchronized void m31578r(InterfaceC8449h interfaceC8449h) {
        try {
            this.f25803b.mo70976c();
            this.f25802a.m31585k(interfaceC8449h);
            if (this.f25802a.isEmpty()) {
                m31569h();
                if (this.f25820s || this.f25822u) {
                    if (this.f25812k.get() == 0) {
                        m31565q();
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: s */
    public synchronized void m31579s(DecodeJob decodeJob) {
        try {
            this.f25824w = decodeJob;
            (decodeJob.m31398H() ? this.f25808g : m31571j()).execute(decodeJob);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C8356j(ExecutorServiceC15209a executorServiceC15209a, ExecutorServiceC15209a executorServiceC15209a2, ExecutorServiceC15209a executorServiceC15209a3, ExecutorServiceC15209a executorServiceC15209a4, InterfaceC8357k interfaceC8357k, C8360n.a aVar, InterfaceC1611f interfaceC1611f, c cVar) {
        this.f25802a = new e();
        this.f25803b = AbstractC22289c.m70974a();
        this.f25812k = new AtomicInteger();
        this.f25808g = executorServiceC15209a;
        this.f25809h = executorServiceC15209a2;
        this.f25810i = executorServiceC15209a3;
        this.f25811j = executorServiceC15209a4;
        this.f25807f = interfaceC8357k;
        this.f25804c = aVar;
        this.f25805d = interfaceC1611f;
        this.f25806e = cVar;
    }
}
