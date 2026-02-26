package p473ou;

import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.C20522d;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;

/* renamed from: ou.d */
/* loaded from: classes.dex */
public abstract class AbstractC19974d implements InterfaceC20520b {

    /* renamed from: b */
    public final int f58673b;

    /* renamed from: d */
    public InterfaceC20519a f58675d;

    /* renamed from: e */
    public C20522d f58676e;

    /* renamed from: f */
    public d f58677f;

    /* renamed from: g */
    public InterfaceC19975e f58678g;

    /* renamed from: h */
    public volatile Object f58679h;

    /* renamed from: a */
    public int f58672a = 2;

    /* renamed from: i */
    public volatile int f58680i = 0;

    /* renamed from: j */
    public boolean f58681j = true;

    /* renamed from: k */
    public final ThreadLocal f58682k = new a();

    /* renamed from: c */
    public final AbstractC20524f.a f58674c = new b();

    /* renamed from: ou.d$a */
    public class a extends ThreadLocal {
        public a() {
        }

        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean initialValue() {
            return null;
        }
    }

    /* renamed from: ou.d$b */
    public class b implements AbstractC20524f.e {
        public b() {
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            AbstractC19974d.this.f58682k.set(Boolean.TRUE);
            AbstractC19974d.this.mo50144k(bVar);
            return null;
        }

        @Override // p532qu.AbstractC20524f.e
        /* renamed from: b */
        public int mo64239b() {
            return AbstractC19974d.this.f58672a;
        }
    }

    /* renamed from: ou.d$c */
    /* loaded from: classes4.dex */
    public class c implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC19975e f58685a;

        public c(InterfaceC19975e interfaceC19975e) {
            this.f58685a = interfaceC19975e;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            this.f58685a.mo15326a(AbstractC19974d.this);
            return null;
        }
    }

    /* renamed from: ou.d$d */
    public static final class d extends C20522d.a {
        public d(int i11, boolean z11) {
            super(i11, z11);
        }
    }

    public AbstractC19974d(int i11) {
        this.f58673b = i11;
    }

    /* renamed from: e */
    public void m64225e() {
        InterfaceC20519a interfaceC20519a = this.f58675d;
        if (interfaceC20519a == null || !this.f58681j) {
            return;
        }
        interfaceC20519a.cancel();
    }

    /* renamed from: f */
    public final AbstractC19974d m64226f() {
        if (this.f58680i != 0) {
            int i11 = this.f58680i;
            if (i11 == 1) {
                throw new IllegalStateException("Cannot execute task: the task is already running.");
            }
            if (i11 == 2 || i11 == 3 || i11 == 4) {
                throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
            }
        }
        this.f58680i = 1;
        m64233n();
        return this;
    }

    /* renamed from: g */
    public final AbstractC19974d m64227g(InterfaceC19975e interfaceC19975e) {
        m64235p(interfaceC19975e);
        return m64226f();
    }

    /* renamed from: h */
    public final Object m64228h() {
        return this.f58679h;
    }

    /* renamed from: i */
    public final int m64229i() {
        return this.f58673b;
    }

    /* renamed from: j */
    public final int m64230j() {
        return this.f58680i;
    }

    /* renamed from: k */
    public abstract void mo50144k(AbstractC20524f.b bVar);

    /* renamed from: l */
    public final void m64231l(AbstractC20524f.a aVar, InterfaceC20520b interfaceC20520b) {
        C20522d c20522dM65574b = this.f58676e;
        d dVar = this.f58677f;
        if (c20522dM65574b == null) {
            c20522dM65574b = AbstractC20523e.m65574b();
        }
        if (dVar == null) {
            throw new RuntimeException("priority should be specified before execution");
        }
        this.f58675d = c20522dM65574b.m65569d(aVar, interfaceC20520b, dVar);
    }

    /* renamed from: m */
    public final void m64232m(boolean z11, Object obj) {
        this.f58680i = z11 ? 2 : 3;
        InterfaceC20519a interfaceC20519a = this.f58675d;
        if (interfaceC20519a != null && interfaceC20519a.isCancelled()) {
            this.f58680i = 4;
        }
        this.f58679h = obj;
        InterfaceC19975e interfaceC19975e = this.f58678g;
        if (interfaceC19975e == null) {
            return;
        }
        Boolean bool = (Boolean) this.f58682k.get();
        if (bool == null || !bool.booleanValue()) {
            m64231l(new c(interfaceC19975e), null);
        } else {
            interfaceC19975e.mo15326a(this);
        }
    }

    /* renamed from: n */
    public final void m64233n() {
        m64231l(this.f58674c, this);
    }

    /* renamed from: o */
    public final void m64234o(boolean z11, Object obj) {
        m64232m(z11, obj);
    }

    /* renamed from: p */
    public final AbstractC19974d m64235p(InterfaceC19975e interfaceC19975e) {
        this.f58678g = interfaceC19975e;
        return this;
    }

    /* renamed from: q */
    public final AbstractC19974d m64236q(d dVar) {
        this.f58677f = dVar;
        return this;
    }

    /* renamed from: r */
    public final AbstractC19974d m64237r(C20522d c20522d) {
        this.f58676e = c20522d;
        return this;
    }

    @Override // p532qu.InterfaceC20520b
    /* renamed from: a */
    public void mo29984a(InterfaceC20519a interfaceC20519a) {
    }
}
