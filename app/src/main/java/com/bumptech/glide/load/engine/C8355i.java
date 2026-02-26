package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.C8301e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.C8360n;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.request.InterfaceC8449h;
import java.util.Map;
import java.util.concurrent.Executor;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import p249gv.C14964b;
import p249gv.InterfaceC14963a;
import p249gv.InterfaceC14970h;
import p278hv.ExecutorServiceC15209a;
import p315j$.util.Objects;
import p659uv.AbstractC22287a;
import tv.AbstractC21941g;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.i */
/* loaded from: classes.dex */
public class C8355i implements InterfaceC8357k, InterfaceC14970h.a, C8360n.a {

    /* renamed from: i */
    public static final boolean f25775i = Log.isLoggable("Engine", 2);

    /* renamed from: a */
    public final C8362p f25776a;

    /* renamed from: b */
    public final C8359m f25777b;

    /* renamed from: c */
    public final InterfaceC14970h f25778c;

    /* renamed from: d */
    public final b f25779d;

    /* renamed from: e */
    public final C8368v f25780e;

    /* renamed from: f */
    public final c f25781f;

    /* renamed from: g */
    public final a f25782g;

    /* renamed from: h */
    public final C8334a f25783h;

    /* renamed from: com.bumptech.glide.load.engine.i$a */
    public static class a {

        /* renamed from: a */
        public final DecodeJob.InterfaceC8331e f25784a;

        /* renamed from: b */
        public final InterfaceC1611f f25785b = AbstractC22287a.m70962d(150, new C23683a());

        /* renamed from: c */
        public int f25786c;

        /* renamed from: com.bumptech.glide.load.engine.i$a$a, reason: collision with other inner class name */
        public class C23683a implements AbstractC22287a.d {
            public C23683a() {
            }

            @Override // p659uv.AbstractC22287a.d
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DecodeJob mo31560a() {
                a aVar = a.this;
                return new DecodeJob(aVar.f25784a, aVar.f25785b);
            }
        }

        public a(DecodeJob.InterfaceC8331e interfaceC8331e) {
            this.f25784a = interfaceC8331e;
        }

        /* renamed from: a */
        public DecodeJob m31559a(C8301e c8301e, Object obj, C8358l c8358l, InterfaceC14298b interfaceC14298b, int i11, int i12, Class cls, Class cls2, Priority priority, AbstractC8354h abstractC8354h, Map map, boolean z11, boolean z12, boolean z13, C14301e c14301e, DecodeJob.InterfaceC8328b interfaceC8328b) {
            DecodeJob decodeJob = (DecodeJob) AbstractC21945k.m70053d((DecodeJob) this.f25785b.mo7160b());
            int i13 = this.f25786c;
            this.f25786c = i13 + 1;
            return decodeJob.m31412r(c8301e, obj, c8358l, interfaceC14298b, i11, i12, cls, cls2, priority, abstractC8354h, map, z11, z12, z13, c14301e, interfaceC8328b, i13);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.i$b */
    public static class b {

        /* renamed from: a */
        public final ExecutorServiceC15209a f25788a;

        /* renamed from: b */
        public final ExecutorServiceC15209a f25789b;

        /* renamed from: c */
        public final ExecutorServiceC15209a f25790c;

        /* renamed from: d */
        public final ExecutorServiceC15209a f25791d;

        /* renamed from: e */
        public final InterfaceC8357k f25792e;

        /* renamed from: f */
        public final C8360n.a f25793f;

        /* renamed from: g */
        public final InterfaceC1611f f25794g = AbstractC22287a.m70962d(150, new a());

        /* renamed from: com.bumptech.glide.load.engine.i$b$a */
        public class a implements AbstractC22287a.d {
            public a() {
            }

            @Override // p659uv.AbstractC22287a.d
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public C8356j mo31560a() {
                b bVar = b.this;
                return new C8356j(bVar.f25788a, bVar.f25789b, bVar.f25790c, bVar.f25791d, bVar.f25792e, bVar.f25793f, bVar.f25794g);
            }
        }

        public b(ExecutorServiceC15209a executorServiceC15209a, ExecutorServiceC15209a executorServiceC15209a2, ExecutorServiceC15209a executorServiceC15209a3, ExecutorServiceC15209a executorServiceC15209a4, InterfaceC8357k interfaceC8357k, C8360n.a aVar) {
            this.f25788a = executorServiceC15209a;
            this.f25789b = executorServiceC15209a2;
            this.f25790c = executorServiceC15209a3;
            this.f25791d = executorServiceC15209a4;
            this.f25792e = interfaceC8357k;
            this.f25793f = aVar;
        }

        /* renamed from: a */
        public C8356j m31562a(InterfaceC14298b interfaceC14298b, boolean z11, boolean z12, boolean z13, boolean z14) {
            return ((C8356j) AbstractC21945k.m70053d((C8356j) this.f25794g.mo7160b())).m31573l(interfaceC14298b, z11, z12, z13, z14);
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.i$c */
    public static class c implements DecodeJob.InterfaceC8331e {

        /* renamed from: a */
        public final InterfaceC14963a.a f25796a;

        /* renamed from: b */
        public volatile InterfaceC14963a f25797b;

        public c(InterfaceC14963a.a aVar) {
            this.f25796a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.InterfaceC8331e
        /* renamed from: a */
        public InterfaceC14963a mo31429a() {
            if (this.f25797b == null) {
                synchronized (this) {
                    try {
                        if (this.f25797b == null) {
                            this.f25797b = this.f25796a.build();
                        }
                        if (this.f25797b == null) {
                            this.f25797b = new C14964b();
                        }
                    } finally {
                    }
                }
            }
            return this.f25797b;
        }
    }

    /* renamed from: com.bumptech.glide.load.engine.i$d */
    public class d {

        /* renamed from: a */
        public final C8356j f25798a;

        /* renamed from: b */
        public final InterfaceC8449h f25799b;

        public d(InterfaceC8449h interfaceC8449h, C8356j c8356j) {
            this.f25799b = interfaceC8449h;
            this.f25798a = c8356j;
        }

        /* renamed from: a */
        public void m31564a() {
            synchronized (C8355i.this) {
                this.f25798a.m31578r(this.f25799b);
            }
        }
    }

    public C8355i(InterfaceC14970h interfaceC14970h, InterfaceC14963a.a aVar, ExecutorServiceC15209a executorServiceC15209a, ExecutorServiceC15209a executorServiceC15209a2, ExecutorServiceC15209a executorServiceC15209a3, ExecutorServiceC15209a executorServiceC15209a4, boolean z11) {
        this(interfaceC14970h, aVar, executorServiceC15209a, executorServiceC15209a2, executorServiceC15209a3, executorServiceC15209a4, null, null, null, null, null, null, z11);
    }

    /* renamed from: j */
    public static void m31547j(String str, long j11, InterfaceC14298b interfaceC14298b) {
        AbstractC21941g.m70044a(j11);
        Objects.toString(interfaceC14298b);
    }

    @Override // p249gv.InterfaceC14970h.a
    /* renamed from: a */
    public void mo31548a(InterfaceC8365s interfaceC8365s) {
        this.f25780e.m31607a(interfaceC8365s, true);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8357k
    /* renamed from: b */
    public synchronized void mo31549b(C8356j c8356j, InterfaceC14298b interfaceC14298b) {
        this.f25776a.m31597d(interfaceC14298b, c8356j);
    }

    @Override // com.bumptech.glide.load.engine.C8360n.a
    /* renamed from: c */
    public void mo31550c(InterfaceC14298b interfaceC14298b, C8360n c8360n) {
        this.f25783h.m31439d(interfaceC14298b);
        if (c8360n.m31590d()) {
            this.f25778c.mo52371d(interfaceC14298b, c8360n);
        } else {
            this.f25780e.m31607a(c8360n, false);
        }
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC8357k
    /* renamed from: d */
    public synchronized void mo31551d(C8356j c8356j, InterfaceC14298b interfaceC14298b, C8360n c8360n) {
        if (c8360n != null) {
            try {
                if (c8360n.m31590d()) {
                    this.f25783h.m31436a(interfaceC14298b, c8360n);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f25776a.m31597d(interfaceC14298b, c8356j);
    }

    /* renamed from: e */
    public final C8360n m31552e(InterfaceC14298b interfaceC14298b) {
        InterfaceC8365s interfaceC8365sMo52369b = this.f25778c.mo52369b(interfaceC14298b);
        if (interfaceC8365sMo52369b == null) {
            return null;
        }
        return interfaceC8365sMo52369b instanceof C8360n ? (C8360n) interfaceC8365sMo52369b : new C8360n(interfaceC8365sMo52369b, true, true, interfaceC14298b, this);
    }

    /* renamed from: f */
    public d m31553f(C8301e c8301e, Object obj, InterfaceC14298b interfaceC14298b, int i11, int i12, Class cls, Class cls2, Priority priority, AbstractC8354h abstractC8354h, Map map, boolean z11, boolean z12, C14301e c14301e, boolean z13, boolean z14, boolean z15, boolean z16, InterfaceC8449h interfaceC8449h, Executor executor) {
        long jM70045b = f25775i ? AbstractC21941g.m70045b() : 0L;
        C8358l c8358lM31586a = this.f25777b.m31586a(obj, interfaceC14298b, i11, i12, map, cls, cls2, c14301e);
        synchronized (this) {
            try {
                C8360n c8360nM31556i = m31556i(c8358lM31586a, z13, jM70045b);
                if (c8360nM31556i == null) {
                    return m31558l(c8301e, obj, interfaceC14298b, i11, i12, cls, cls2, priority, abstractC8354h, map, z11, z12, c14301e, z13, z14, z15, z16, interfaceC8449h, executor, c8358lM31586a, jM70045b);
                }
                interfaceC8449h.mo31813b(c8360nM31556i, DataSource.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: g */
    public final C8360n m31554g(InterfaceC14298b interfaceC14298b) {
        C8360n c8360nM31440e = this.f25783h.m31440e(interfaceC14298b);
        if (c8360nM31440e != null) {
            c8360nM31440e.m31587a();
        }
        return c8360nM31440e;
    }

    /* renamed from: h */
    public final C8360n m31555h(InterfaceC14298b interfaceC14298b) {
        C8360n c8360nM31552e = m31552e(interfaceC14298b);
        if (c8360nM31552e != null) {
            c8360nM31552e.m31587a();
            this.f25783h.m31436a(interfaceC14298b, c8360nM31552e);
        }
        return c8360nM31552e;
    }

    /* renamed from: i */
    public final C8360n m31556i(C8358l c8358l, boolean z11, long j11) {
        if (!z11) {
            return null;
        }
        C8360n c8360nM31554g = m31554g(c8358l);
        if (c8360nM31554g != null) {
            if (f25775i) {
                m31547j("Loaded resource from active resources", j11, c8358l);
            }
            return c8360nM31554g;
        }
        C8360n c8360nM31555h = m31555h(c8358l);
        if (c8360nM31555h == null) {
            return null;
        }
        if (f25775i) {
            m31547j("Loaded resource from cache", j11, c8358l);
        }
        return c8360nM31555h;
    }

    /* renamed from: k */
    public void m31557k(InterfaceC8365s interfaceC8365s) {
        if (!(interfaceC8365s instanceof C8360n)) {
            throw new IllegalArgumentException("Cannot release anything but an EngineResource");
        }
        ((C8360n) interfaceC8365s).m31591e();
    }

    /* renamed from: l */
    public final d m31558l(C8301e c8301e, Object obj, InterfaceC14298b interfaceC14298b, int i11, int i12, Class cls, Class cls2, Priority priority, AbstractC8354h abstractC8354h, Map map, boolean z11, boolean z12, C14301e c14301e, boolean z13, boolean z14, boolean z15, boolean z16, InterfaceC8449h interfaceC8449h, Executor executor, C8358l c8358l, long j11) {
        C8356j c8356jM31594a = this.f25776a.m31594a(c8358l, z16);
        if (c8356jM31594a != null) {
            c8356jM31594a.m31566a(interfaceC8449h, executor);
            if (f25775i) {
                m31547j("Added to existing load", j11, c8358l);
            }
            return new d(interfaceC8449h, c8356jM31594a);
        }
        C8356j c8356jM31562a = this.f25779d.m31562a(c8358l, z13, z14, z15, z16);
        DecodeJob decodeJobM31559a = this.f25782g.m31559a(c8301e, obj, c8358l, interfaceC14298b, i11, i12, cls, cls2, priority, abstractC8354h, map, z11, z12, z16, c14301e, c8356jM31562a);
        this.f25776a.m31596c(c8358l, c8356jM31562a);
        c8356jM31562a.m31566a(interfaceC8449h, executor);
        c8356jM31562a.m31579s(decodeJobM31559a);
        if (f25775i) {
            m31547j("Started new load", j11, c8358l);
        }
        return new d(interfaceC8449h, c8356jM31562a);
    }

    public C8355i(InterfaceC14970h interfaceC14970h, InterfaceC14963a.a aVar, ExecutorServiceC15209a executorServiceC15209a, ExecutorServiceC15209a executorServiceC15209a2, ExecutorServiceC15209a executorServiceC15209a3, ExecutorServiceC15209a executorServiceC15209a4, C8362p c8362p, C8359m c8359m, C8334a c8334a, b bVar, a aVar2, C8368v c8368v, boolean z11) {
        this.f25778c = interfaceC14970h;
        c cVar = new c(aVar);
        this.f25781f = cVar;
        C8334a c8334a2 = c8334a == null ? new C8334a(z11) : c8334a;
        this.f25783h = c8334a2;
        c8334a2.m31441f(this);
        this.f25777b = c8359m == null ? new C8359m() : c8359m;
        this.f25776a = c8362p == null ? new C8362p() : c8362p;
        this.f25779d = bVar == null ? new b(executorServiceC15209a, executorServiceC15209a2, executorServiceC15209a3, executorServiceC15209a4, this, this) : bVar;
        this.f25782g = aVar2 == null ? new a(cVar) : aVar2;
        this.f25780e = c8368v == null ? new C8368v() : c8368v;
        interfaceC14970h.mo52370c(this);
    }
}
