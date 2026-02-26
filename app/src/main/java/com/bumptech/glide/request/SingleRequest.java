package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.C8300d;
import com.bumptech.glide.C8301e;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.load.engine.C8355i;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import p197ev.C14301e;
import p197ev.InterfaceC14298b;
import p315j$.util.Objects;
import p375kv.AbstractC18785d;
import p533qv.InterfaceC20533h;
import p533qv.InterfaceC20534i;
import p591rv.InterfaceC21306e;
import p659uv.AbstractC22288b;
import p659uv.AbstractC22289c;
import tv.AbstractC21941g;
import tv.AbstractC21946l;

/* loaded from: classes.dex */
public final class SingleRequest implements InterfaceC8445d, InterfaceC20533h, InterfaceC8449h {

    /* renamed from: E */
    public static final boolean f26043E = Log.isLoggable("GlideRequest", 2);

    /* renamed from: A */
    public int f26044A;

    /* renamed from: B */
    public int f26045B;

    /* renamed from: C */
    public boolean f26046C;

    /* renamed from: D */
    public RuntimeException f26047D;

    /* renamed from: a */
    public int f26048a;

    /* renamed from: b */
    public final String f26049b;

    /* renamed from: c */
    public final AbstractC22289c f26050c;

    /* renamed from: d */
    public final Object f26051d;

    /* renamed from: e */
    public final InterfaceC8447f f26052e;

    /* renamed from: f */
    public final RequestCoordinator f26053f;

    /* renamed from: g */
    public final Context f26054g;

    /* renamed from: h */
    public final C8301e f26055h;

    /* renamed from: i */
    public final Object f26056i;

    /* renamed from: j */
    public final Class f26057j;

    /* renamed from: k */
    public final AbstractC8442a f26058k;

    /* renamed from: l */
    public final int f26059l;

    /* renamed from: m */
    public final int f26060m;

    /* renamed from: n */
    public final Priority f26061n;

    /* renamed from: o */
    public final InterfaceC20534i f26062o;

    /* renamed from: p */
    public final List f26063p;

    /* renamed from: q */
    public final InterfaceC21306e f26064q;

    /* renamed from: r */
    public final Executor f26065r;

    /* renamed from: s */
    public InterfaceC8365s f26066s;

    /* renamed from: t */
    public C8355i.d f26067t;

    /* renamed from: u */
    public long f26068u;

    /* renamed from: v */
    public volatile C8355i f26069v;

    /* renamed from: w */
    public Status f26070w;

    /* renamed from: x */
    public Drawable f26071x;

    /* renamed from: y */
    public Drawable f26072y;

    /* renamed from: z */
    public Drawable f26073z;

    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, C8301e c8301e, Object obj, Object obj2, Class cls, AbstractC8442a abstractC8442a, int i11, int i12, Priority priority, InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, List list, RequestCoordinator requestCoordinator, C8355i c8355i, InterfaceC21306e interfaceC21306e, Executor executor) {
        this.f26049b = f26043E ? String.valueOf(super.hashCode()) : null;
        this.f26050c = AbstractC22289c.m70974a();
        this.f26051d = obj;
        this.f26054g = context;
        this.f26055h = c8301e;
        this.f26056i = obj2;
        this.f26057j = cls;
        this.f26058k = abstractC8442a;
        this.f26059l = i11;
        this.f26060m = i12;
        this.f26061n = priority;
        this.f26062o = interfaceC20534i;
        this.f26052e = interfaceC8447f;
        this.f26063p = list;
        this.f26053f = requestCoordinator;
        this.f26069v = c8355i;
        this.f26064q = interfaceC21306e;
        this.f26065r = executor;
        this.f26070w = Status.PENDING;
        if (this.f26047D == null && c8301e.m31241g().m31244a(C8300d.d.class)) {
            this.f26047D = new RuntimeException("Glide request origin trace");
        }
    }

    /* renamed from: u */
    public static int m31810u(int i11, float f11) {
        return i11 == Integer.MIN_VALUE ? i11 : Math.round(f11 * i11);
    }

    /* renamed from: x */
    public static SingleRequest m31811x(Context context, C8301e c8301e, Object obj, Object obj2, Class cls, AbstractC8442a abstractC8442a, int i11, int i12, Priority priority, InterfaceC20534i interfaceC20534i, InterfaceC8447f interfaceC8447f, List list, RequestCoordinator requestCoordinator, C8355i c8355i, InterfaceC21306e interfaceC21306e, Executor executor) {
        return new SingleRequest(context, c8301e, obj, obj2, cls, abstractC8442a, i11, i12, priority, interfaceC20534i, interfaceC8447f, list, requestCoordinator, c8355i, interfaceC21306e, executor);
    }

    /* renamed from: A */
    public final void m31812A() {
        if (m31822k()) {
            Drawable drawableM31827p = this.f26056i == null ? m31827p() : null;
            if (drawableM31827p == null) {
                drawableM31827p = m31826o();
            }
            if (drawableM31827p == null) {
                drawableM31827p = m31828q();
            }
            this.f26062o.mo31332i(drawableM31827p);
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: a */
    public boolean mo31804a() {
        boolean z11;
        synchronized (this.f26051d) {
            z11 = this.f26070w == Status.COMPLETE;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8449h
    /* renamed from: b */
    public void mo31813b(InterfaceC8365s interfaceC8365s, DataSource dataSource, boolean z11) {
        this.f26050c.mo70976c();
        InterfaceC8365s interfaceC8365s2 = null;
        try {
            synchronized (this.f26051d) {
                try {
                    this.f26067t = null;
                    if (interfaceC8365s == null) {
                        mo31814c(new GlideException("Expected to receive a Resource<R> with an object of " + this.f26057j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = interfaceC8365s.get();
                    try {
                        if (obj == null || !this.f26057j.isAssignableFrom(obj.getClass())) {
                            this.f26066s = null;
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Expected to receive an object of ");
                            sb2.append(this.f26057j);
                            sb2.append(" but instead got ");
                            sb2.append(obj != null ? obj.getClass() : "");
                            sb2.append("{");
                            sb2.append(obj);
                            sb2.append("} inside Resource{");
                            sb2.append(interfaceC8365s);
                            sb2.append("}.");
                            sb2.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                            mo31814c(new GlideException(sb2.toString()));
                        } else if (m31823l()) {
                            m31835z(interfaceC8365s, obj, dataSource, z11);
                            return;
                        } else {
                            this.f26066s = null;
                            this.f26070w = Status.COMPLETE;
                            AbstractC22288b.m70973f("GlideRequest", this.f26048a);
                        }
                        this.f26069v.m31557k(interfaceC8365s);
                    } catch (Throwable th2) {
                        interfaceC8365s2 = interfaceC8365s;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (interfaceC8365s2 != null) {
                this.f26069v.m31557k(interfaceC8365s2);
            }
            throw th4;
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8449h
    /* renamed from: c */
    public void mo31814c(GlideException glideException) {
        m31834y(glideException, 5);
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public void clear() {
        synchronized (this.f26051d) {
            try {
                m31820i();
                this.f26050c.mo70976c();
                Status status = this.f26070w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                m31824m();
                InterfaceC8365s interfaceC8365s = this.f26066s;
                if (interfaceC8365s != null) {
                    this.f26066s = null;
                } else {
                    interfaceC8365s = null;
                }
                if (m31821j()) {
                    this.f26062o.mo28296e(m31828q());
                }
                AbstractC22288b.m70973f("GlideRequest", this.f26048a);
                this.f26070w = status2;
                if (interfaceC8365s != null) {
                    this.f26069v.m31557k(interfaceC8365s);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p533qv.InterfaceC20533h
    /* renamed from: d */
    public void mo31815d(int i11, int i12) throws Throwable {
        Priority priority;
        AbstractC8354h abstractC8354hM31889r;
        Map mapM31845I;
        boolean zM31857V;
        boolean zM31853Q;
        C14301e c14301eM31901y;
        boolean zM31851O;
        boolean zM31847K;
        boolean zM31846J;
        boolean zM31900x;
        Executor executor;
        SingleRequest singleRequest = this;
        singleRequest.f26050c.mo70976c();
        Object obj = singleRequest.f26051d;
        synchronized (obj) {
            try {
                try {
                    boolean z11 = f26043E;
                    if (z11) {
                        singleRequest.m31831t("Got onSizeReady in " + AbstractC21941g.m70044a(singleRequest.f26068u));
                    }
                    if (singleRequest.f26070w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        singleRequest.f26070w = status;
                        float fM31843G = singleRequest.f26058k.m31843G();
                        singleRequest.f26044A = m31810u(i11, fM31843G);
                        singleRequest.f26045B = m31810u(i12, fM31843G);
                        if (z11) {
                            singleRequest.m31831t("finished setup for calling load in " + AbstractC21941g.m70044a(singleRequest.f26068u));
                        }
                        try {
                            C8355i c8355i = singleRequest.f26069v;
                            C8301e c8301e = singleRequest.f26055h;
                            try {
                                Object obj2 = singleRequest.f26056i;
                                InterfaceC14298b interfaceC14298bM31842F = singleRequest.f26058k.m31842F();
                                try {
                                    int i13 = singleRequest.f26044A;
                                    int i14 = singleRequest.f26045B;
                                    Class clsM31841E = singleRequest.f26058k.m31841E();
                                    Class cls = singleRequest.f26057j;
                                    try {
                                        priority = singleRequest.f26061n;
                                        abstractC8354hM31889r = singleRequest.f26058k.m31889r();
                                        mapM31845I = singleRequest.f26058k.m31845I();
                                        zM31857V = singleRequest.f26058k.m31857V();
                                        zM31853Q = singleRequest.f26058k.m31853Q();
                                        c14301eM31901y = singleRequest.f26058k.m31901y();
                                        zM31851O = singleRequest.f26058k.m31851O();
                                        zM31847K = singleRequest.f26058k.m31847K();
                                        zM31846J = singleRequest.f26058k.m31846J();
                                        zM31900x = singleRequest.f26058k.m31900x();
                                        executor = singleRequest.f26065r;
                                        singleRequest = obj;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        singleRequest = obj;
                                    }
                                    try {
                                        singleRequest.f26067t = c8355i.m31553f(c8301e, obj2, interfaceC14298bM31842F, i13, i14, clsM31841E, cls, priority, abstractC8354hM31889r, mapM31845I, zM31857V, zM31853Q, c14301eM31901y, zM31851O, zM31847K, zM31846J, zM31900x, singleRequest, executor);
                                        if (singleRequest.f26070w != status) {
                                            singleRequest.f26067t = null;
                                        }
                                        if (z11) {
                                            singleRequest.m31831t("finished onSizeReady in " + AbstractC21941g.m70044a(singleRequest.f26068u));
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        throw th;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    singleRequest = obj;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                singleRequest = obj;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            singleRequest = obj;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    singleRequest = obj;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: e */
    public boolean mo31816e() {
        boolean z11;
        synchronized (this.f26051d) {
            z11 = this.f26070w == Status.CLEARED;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8449h
    /* renamed from: f */
    public Object mo31817f() {
        this.f26050c.mo70976c();
        return this.f26051d;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: g */
    public boolean mo31818g(InterfaceC8445d interfaceC8445d) {
        int i11;
        int i12;
        Object obj;
        Class cls;
        AbstractC8442a abstractC8442a;
        Priority priority;
        int size;
        int i13;
        int i14;
        Object obj2;
        Class cls2;
        AbstractC8442a abstractC8442a2;
        Priority priority2;
        int size2;
        if (!(interfaceC8445d instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.f26051d) {
            try {
                i11 = this.f26059l;
                i12 = this.f26060m;
                obj = this.f26056i;
                cls = this.f26057j;
                abstractC8442a = this.f26058k;
                priority = this.f26061n;
                List list = this.f26063p;
                size = list != null ? list.size() : 0;
            } finally {
            }
        }
        SingleRequest singleRequest = (SingleRequest) interfaceC8445d;
        synchronized (singleRequest.f26051d) {
            try {
                i13 = singleRequest.f26059l;
                i14 = singleRequest.f26060m;
                obj2 = singleRequest.f26056i;
                cls2 = singleRequest.f26057j;
                abstractC8442a2 = singleRequest.f26058k;
                priority2 = singleRequest.f26061n;
                List list2 = singleRequest.f26063p;
                size2 = list2 != null ? list2.size() : 0;
            } finally {
            }
        }
        return i11 == i13 && i12 == i14 && AbstractC21946l.m70058d(obj, obj2) && cls.equals(cls2) && AbstractC21946l.m70057c(abstractC8442a, abstractC8442a2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    /* renamed from: h */
    public void mo31819h() {
        synchronized (this.f26051d) {
            try {
                m31820i();
                this.f26050c.mo70976c();
                this.f26068u = AbstractC21941g.m70045b();
                Object obj = this.f26056i;
                if (obj == null) {
                    if (AbstractC21946l.m70076v(this.f26059l, this.f26060m)) {
                        this.f26044A = this.f26059l;
                        this.f26045B = this.f26060m;
                    }
                    m31834y(new GlideException("Received null model"), m31827p() == null ? 5 : 3);
                    return;
                }
                Status status = this.f26070w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    mo31813b(this.f26066s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                m31825n(obj);
                this.f26048a = AbstractC22288b.m70969b("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f26070w = status3;
                if (AbstractC21946l.m70076v(this.f26059l, this.f26060m)) {
                    mo31815d(this.f26059l, this.f26060m);
                } else {
                    this.f26062o.mo31912h(this);
                }
                Status status4 = this.f26070w;
                if ((status4 == status2 || status4 == status3) && m31822k()) {
                    this.f26062o.mo31910d(m31828q());
                }
                if (f26043E) {
                    m31831t("finished run method in " + AbstractC21941g.m70044a(this.f26068u));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final void m31820i() {
        if (this.f26046C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public boolean isComplete() {
        boolean z11;
        synchronized (this.f26051d) {
            z11 = this.f26070w == Status.COMPLETE;
        }
        return z11;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public boolean isRunning() {
        boolean z11;
        synchronized (this.f26051d) {
            try {
                Status status = this.f26070w;
                z11 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } finally {
            }
        }
        return z11;
    }

    /* renamed from: j */
    public final boolean m31821j() {
        RequestCoordinator requestCoordinator = this.f26053f;
        return requestCoordinator == null || requestCoordinator.mo31809i(this);
    }

    /* renamed from: k */
    public final boolean m31822k() {
        RequestCoordinator requestCoordinator = this.f26053f;
        return requestCoordinator == null || requestCoordinator.mo31805b(this);
    }

    /* renamed from: l */
    public final boolean m31823l() {
        RequestCoordinator requestCoordinator = this.f26053f;
        return requestCoordinator == null || requestCoordinator.mo31806c(this);
    }

    /* renamed from: m */
    public final void m31824m() {
        m31820i();
        this.f26050c.mo70976c();
        this.f26062o.mo31913k(this);
        C8355i.d dVar = this.f26067t;
        if (dVar != null) {
            dVar.m31564a();
            this.f26067t = null;
        }
    }

    /* renamed from: n */
    public final void m31825n(Object obj) {
        List<InterfaceC8447f> list = this.f26063p;
        if (list == null) {
            return;
        }
        for (InterfaceC8447f interfaceC8447f : list) {
        }
    }

    /* renamed from: o */
    public final Drawable m31826o() {
        if (this.f26071x == null) {
            Drawable drawableM31894u = this.f26058k.m31894u();
            this.f26071x = drawableM31894u;
            if (drawableM31894u == null && this.f26058k.m31891s() > 0) {
                this.f26071x = m31830s(this.f26058k.m31891s());
            }
        }
        return this.f26071x;
    }

    /* renamed from: p */
    public final Drawable m31827p() {
        if (this.f26073z == null) {
            Drawable drawableM31896v = this.f26058k.m31896v();
            this.f26073z = drawableM31896v;
            if (drawableM31896v == null && this.f26058k.m31898w() > 0) {
                this.f26073z = m31830s(this.f26058k.m31898w());
            }
        }
        return this.f26073z;
    }

    @Override // com.bumptech.glide.request.InterfaceC8445d
    public void pause() {
        synchronized (this.f26051d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: q */
    public final Drawable m31828q() {
        if (this.f26072y == null) {
            Drawable drawableM31838B = this.f26058k.m31838B();
            this.f26072y = drawableM31838B;
            if (drawableM31838B == null && this.f26058k.m31839C() > 0) {
                this.f26072y = m31830s(this.f26058k.m31839C());
            }
        }
        return this.f26072y;
    }

    /* renamed from: r */
    public final boolean m31829r() {
        RequestCoordinator requestCoordinator = this.f26053f;
        return requestCoordinator == null || !requestCoordinator.getRoot().mo31804a();
    }

    /* renamed from: s */
    public final Drawable m31830s(int i11) {
        return AbstractC18785d.m60446a(this.f26054g, i11, this.f26058k.m31844H() != null ? this.f26058k.m31844H() : this.f26054g.getTheme());
    }

    /* renamed from: t */
    public final void m31831t(String str) {
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f26051d) {
            obj = this.f26056i;
            cls = this.f26057j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    /* renamed from: v */
    public final void m31832v() {
        RequestCoordinator requestCoordinator = this.f26053f;
        if (requestCoordinator != null) {
            requestCoordinator.mo31807d(this);
        }
    }

    /* renamed from: w */
    public final void m31833w() {
        RequestCoordinator requestCoordinator = this.f26053f;
        if (requestCoordinator != null) {
            requestCoordinator.mo31808f(this);
        }
    }

    /* renamed from: y */
    public final void m31834y(GlideException glideException, int i11) {
        boolean zMo17583c;
        this.f26050c.mo70976c();
        synchronized (this.f26051d) {
            try {
                glideException.setOrigin(this.f26047D);
                int iM31242h = this.f26055h.m31242h();
                if (iM31242h <= i11) {
                    Objects.toString(this.f26056i);
                    if (iM31242h <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.f26067t = null;
                this.f26070w = Status.FAILED;
                m31832v();
                boolean z11 = true;
                this.f26046C = true;
                try {
                    List list = this.f26063p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        zMo17583c = false;
                        while (it.hasNext()) {
                            zMo17583c |= ((InterfaceC8447f) it.next()).mo17583c(glideException, this.f26056i, this.f26062o, m31829r());
                        }
                    } else {
                        zMo17583c = false;
                    }
                    InterfaceC8447f interfaceC8447f = this.f26052e;
                    if (interfaceC8447f == null || !interfaceC8447f.mo17583c(glideException, this.f26056i, this.f26062o, m31829r())) {
                        z11 = false;
                    }
                    if (!(zMo17583c | z11)) {
                        m31812A();
                    }
                    this.f26046C = false;
                    AbstractC22288b.m70973f("GlideRequest", this.f26048a);
                } catch (Throwable th2) {
                    this.f26046C = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* renamed from: z */
    public final void m31835z(InterfaceC8365s interfaceC8365s, Object obj, DataSource dataSource, boolean z11) {
        boolean zMo17584j;
        boolean zM31829r = m31829r();
        this.f26070w = Status.COMPLETE;
        this.f26066s = interfaceC8365s;
        if (this.f26055h.m31242h() <= 3) {
            obj.getClass();
            Objects.toString(dataSource);
            Objects.toString(this.f26056i);
            AbstractC21941g.m70044a(this.f26068u);
        }
        m31833w();
        boolean z12 = true;
        this.f26046C = true;
        try {
            List list = this.f26063p;
            if (list != null) {
                Iterator it = list.iterator();
                zMo17584j = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    DataSource dataSource2 = dataSource;
                    zMo17584j |= ((InterfaceC8447f) it.next()).mo17584j(obj2, this.f26056i, this.f26062o, dataSource2, zM31829r);
                    obj = obj2;
                    dataSource = dataSource2;
                }
            } else {
                zMo17584j = false;
            }
            Object obj3 = obj;
            DataSource dataSource3 = dataSource;
            InterfaceC8447f interfaceC8447f = this.f26052e;
            if (interfaceC8447f == null || !interfaceC8447f.mo17584j(obj3, this.f26056i, this.f26062o, dataSource3, zM31829r)) {
                z12 = false;
            }
            if (!(z12 | zMo17584j)) {
                this.f26062o.mo28297f(obj3, this.f26064q.mo32749a(dataSource3, zM31829r));
            }
            this.f26046C = false;
            AbstractC22288b.m70973f("GlideRequest", this.f26048a);
        } catch (Throwable th2) {
            this.f26046C = false;
            throw th2;
        }
    }
}
