package p287i3;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.C1390g0;
import java.util.ArrayList;

/* renamed from: i3.a */
/* loaded from: classes3.dex */
public class C15297a {

    /* renamed from: g */
    public static final ThreadLocal f45239g = new ThreadLocal();

    /* renamed from: d */
    public c f45243d;

    /* renamed from: a */
    public final C1390g0 f45240a = new C1390g0();

    /* renamed from: b */
    public final ArrayList f45241b = new ArrayList();

    /* renamed from: c */
    public final a f45242c = new a();

    /* renamed from: e */
    public long f45244e = 0;

    /* renamed from: f */
    public boolean f45245f = false;

    /* renamed from: i3.a$a */
    public class a {
        public a() {
        }

        /* renamed from: a */
        public void m53216a() {
            C15297a.this.f45244e = SystemClock.uptimeMillis();
            C15297a c15297a = C15297a.this;
            c15297a.m53212c(c15297a.f45244e);
            if (C15297a.this.f45241b.size() > 0) {
                C15297a.this.m53213e().mo53218a();
            }
        }
    }

    /* renamed from: i3.a$b */
    public interface b {
        /* renamed from: a */
        boolean mo53217a(long j11);
    }

    /* renamed from: i3.a$c */
    public static abstract class c {

        /* renamed from: a */
        public final a f45247a;

        public c(a aVar) {
            this.f45247a = aVar;
        }

        /* renamed from: a */
        public abstract void mo53218a();
    }

    /* renamed from: i3.a$d */
    public static class d extends c {

        /* renamed from: b */
        public final Choreographer f45248b;

        /* renamed from: c */
        public final Choreographer.FrameCallback f45249c;

        /* renamed from: i3.a$d$a */
        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j11) {
                d.this.f45247a.m53216a();
            }
        }

        public d(a aVar) {
            super(aVar);
            this.f45248b = Choreographer.getInstance();
            this.f45249c = new a();
        }

        @Override // p287i3.C15297a.c
        /* renamed from: a */
        public void mo53218a() {
            this.f45248b.postFrameCallback(this.f45249c);
        }
    }

    /* renamed from: d */
    public static C15297a m53209d() {
        ThreadLocal threadLocal = f45239g;
        if (threadLocal.get() == null) {
            threadLocal.set(new C15297a());
        }
        return (C15297a) threadLocal.get();
    }

    /* renamed from: a */
    public void m53210a(b bVar, long j11) {
        if (this.f45241b.size() == 0) {
            m53213e().mo53218a();
        }
        if (!this.f45241b.contains(bVar)) {
            this.f45241b.add(bVar);
        }
        if (j11 > 0) {
            this.f45240a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j11));
        }
    }

    /* renamed from: b */
    public final void m53211b() {
        if (this.f45245f) {
            for (int size = this.f45241b.size() - 1; size >= 0; size--) {
                if (this.f45241b.get(size) == null) {
                    this.f45241b.remove(size);
                }
            }
            this.f45245f = false;
        }
    }

    /* renamed from: c */
    public void m53212c(long j11) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i11 = 0; i11 < this.f45241b.size(); i11++) {
            b bVar = (b) this.f45241b.get(i11);
            if (bVar != null && m53214f(bVar, jUptimeMillis)) {
                bVar.mo53217a(j11);
            }
        }
        m53211b();
    }

    /* renamed from: e */
    public c m53213e() {
        if (this.f45243d == null) {
            this.f45243d = new d(this.f45242c);
        }
        return this.f45243d;
    }

    /* renamed from: f */
    public final boolean m53214f(b bVar, long j11) {
        Long l11 = (Long) this.f45240a.get(bVar);
        if (l11 == null) {
            return true;
        }
        if (l11.longValue() >= j11) {
            return false;
        }
        this.f45240a.remove(bVar);
        return true;
    }

    /* renamed from: g */
    public void m53215g(b bVar) {
        this.f45240a.remove(bVar);
        int iIndexOf = this.f45241b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.f45241b.set(iIndexOf, null);
            this.f45245f = true;
        }
    }
}
