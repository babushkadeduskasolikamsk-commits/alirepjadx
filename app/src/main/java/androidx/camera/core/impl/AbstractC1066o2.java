package androidx.camera.core.impl;

import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.core.util.AbstractC1614i;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p254h1.AbstractC15002n;
import p315j$.util.Objects;

/* renamed from: androidx.camera.core.impl.o2 */
/* loaded from: classes3.dex */
public abstract class AbstractC1066o2 implements InterfaceC1124w1 {

    /* renamed from: b */
    public final AtomicReference f3787b;

    /* renamed from: a */
    public final Object f3786a = new Object();

    /* renamed from: c */
    public int f3788c = 0;

    /* renamed from: d */
    public boolean f3789d = false;

    /* renamed from: e */
    public final Map f3790e = new HashMap();

    /* renamed from: f */
    public final CopyOnWriteArraySet f3791f = new CopyOnWriteArraySet();

    /* renamed from: androidx.camera.core.impl.o2$a */
    public static abstract class a {
        /* renamed from: b */
        public static a m4227b(Throwable th2) {
            return new C1043j(th2);
        }

        /* renamed from: a */
        public abstract Throwable mo4139a();
    }

    /* renamed from: androidx.camera.core.impl.o2$b */
    public static final class b implements Runnable {

        /* renamed from: h */
        public static final Object f3792h = new Object();

        /* renamed from: a */
        public final Executor f3793a;

        /* renamed from: b */
        public final InterfaceC1124w1.a f3794b;

        /* renamed from: d */
        public final AtomicReference f3796d;

        /* renamed from: c */
        public final AtomicBoolean f3795c = new AtomicBoolean(true);

        /* renamed from: e */
        public Object f3797e = f3792h;

        /* renamed from: f */
        public int f3798f = -1;

        /* renamed from: g */
        public boolean f3799g = false;

        public b(AtomicReference atomicReference, Executor executor, InterfaceC1124w1.a aVar) {
            this.f3796d = atomicReference;
            this.f3793a = executor;
            this.f3794b = aVar;
        }

        /* renamed from: a */
        public void m4228a() {
            this.f3795c.set(false);
        }

        /* renamed from: b */
        public void m4229b(int i11) {
            synchronized (this) {
                try {
                    if (this.f3795c.get()) {
                        if (i11 <= this.f3798f) {
                            return;
                        }
                        this.f3798f = i11;
                        if (this.f3799g) {
                            return;
                        }
                        this.f3799g = true;
                        try {
                            this.f3793a.execute(this);
                        } catch (Throwable unused) {
                            synchronized (this) {
                                this.f3799g = false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                try {
                    if (!this.f3795c.get()) {
                        this.f3799g = false;
                        return;
                    }
                    Object obj = this.f3796d.get();
                    int i11 = this.f3798f;
                    while (true) {
                        if (!Objects.equals(this.f3797e, obj)) {
                            this.f3797e = obj;
                            if (obj instanceof a) {
                                this.f3794b.onError(((a) obj).mo4139a());
                            } else {
                                this.f3794b.mo4082a(obj);
                            }
                        }
                        synchronized (this) {
                            try {
                                if (i11 == this.f3798f || !this.f3795c.get()) {
                                    break;
                                }
                                obj = this.f3796d.get();
                                i11 = this.f3798f;
                            } finally {
                            }
                        }
                    }
                    this.f3799g = false;
                } finally {
                }
            }
        }
    }

    public AbstractC1066o2(Object obj, boolean z11) {
        if (!z11) {
            this.f3787b = new AtomicReference(obj);
        } else {
            AbstractC1614i.m7163b(obj instanceof Throwable, "Initial errors must be Throwable");
            this.f3787b = new AtomicReference(a.m4227b((Throwable) obj));
        }
    }

    /* renamed from: a */
    public final void m4221a(InterfaceC1124w1.a aVar) {
        b bVar = (b) this.f3790e.remove(aVar);
        if (bVar != null) {
            bVar.m4228a();
            this.f3791f.remove(bVar);
        }
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: b */
    public InterfaceFutureC11769o mo4222b() {
        Object obj = this.f3787b.get();
        return obj instanceof a ? AbstractC15002n.m52418n(((a) obj).mo4139a()) : AbstractC15002n.m52420p(obj);
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: c */
    public void mo4223c(Executor executor, InterfaceC1124w1.a aVar) {
        b bVar;
        synchronized (this.f3786a) {
            m4221a(aVar);
            bVar = new b(this.f3787b, executor, aVar);
            this.f3790e.put(aVar, bVar);
            this.f3791f.add(bVar);
        }
        bVar.m4229b(0);
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1
    /* renamed from: d */
    public void mo4224d(InterfaceC1124w1.a aVar) {
        synchronized (this.f3786a) {
            m4221a(aVar);
        }
    }

    /* renamed from: e */
    public void m4225e(Object obj) {
        m4226f(obj);
    }

    /* renamed from: f */
    public final void m4226f(Object obj) {
        Iterator it;
        int i11;
        synchronized (this.f3786a) {
            try {
                if (Objects.equals(this.f3787b.getAndSet(obj), obj)) {
                    return;
                }
                int i12 = this.f3788c + 1;
                this.f3788c = i12;
                if (this.f3789d) {
                    return;
                }
                this.f3789d = true;
                Iterator it2 = this.f3791f.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        ((b) it2.next()).m4229b(i12);
                    } else {
                        synchronized (this.f3786a) {
                            try {
                                if (this.f3788c == i12) {
                                    this.f3789d = false;
                                    return;
                                } else {
                                    it = this.f3791f.iterator();
                                    i11 = this.f3788c;
                                }
                            } finally {
                            }
                        }
                        it2 = it;
                        i12 = i11;
                    }
                }
            } finally {
            }
        }
    }
}
