package p315j$.util.stream;

import java.util.concurrent.CountedCompleter;
import java.util.concurrent.atomic.AtomicReference;
import p315j$.util.Spliterator;

/* renamed from: j$.util.stream.I */
/* loaded from: classes2.dex */
public final class C17140I extends AbstractC17235b {

    /* renamed from: j */
    public final C17110C f49961j;

    /* renamed from: k */
    public final boolean f49962k;

    public C17140I(C17110C c17110c, boolean z11, AbstractC17229a abstractC17229a, Spliterator spliterator) {
        super(abstractC17229a, spliterator);
        this.f49962k = z11;
        this.f49961j = c17110c;
    }

    public C17140I(C17140I c17140i, Spliterator spliterator) {
        super(c17140i, spliterator);
        this.f49962k = c17140i.f49962k;
        this.f49961j = c17140i.f49961j;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: c */
    public final AbstractC17245d mo56378c(Spliterator spliterator) {
        return new C17140I(this, spliterator);
    }

    @Override // p315j$.util.stream.AbstractC17235b
    /* renamed from: h */
    public final Object mo56379h() {
        return this.f49961j.f49905b;
    }

    @Override // p315j$.util.stream.AbstractC17245d
    /* renamed from: a */
    public final Object mo56377a() {
        AbstractC17327t1 abstractC17327t1 = this.f50146a;
        InterfaceC17139H3 interfaceC17139H3 = (InterfaceC17139H3) this.f49961j.f49907d.get();
        abstractC17327t1.mo56445E0(this.f50147b, interfaceC17139H3);
        Object obj = interfaceC17139H3.get();
        if (this.f49962k) {
            if (obj != null) {
                AbstractC17245d abstractC17245d = this;
                while (abstractC17245d != null) {
                    AbstractC17245d abstractC17245d2 = (AbstractC17245d) abstractC17245d.getCompleter();
                    if (abstractC17245d2 != null && abstractC17245d2.f50149d != abstractC17245d) {
                        m56459g();
                        return obj;
                    }
                    abstractC17245d = abstractC17245d2;
                }
                AtomicReference atomicReference = this.f50134h;
                while (!atomicReference.compareAndSet(null, obj) && atomicReference.get() == null) {
                }
                return obj;
            }
        } else if (obj != null) {
            AtomicReference atomicReference2 = this.f50134h;
            while (!atomicReference2.compareAndSet(null, obj) && atomicReference2.get() == null) {
            }
        }
        return null;
    }

    @Override // p315j$.util.stream.AbstractC17245d, java.util.concurrent.CountedCompleter
    public final void onCompletion(CountedCompleter countedCompleter) {
        if (this.f49962k) {
            C17140I c17140i = (C17140I) this.f50149d;
            C17140I c17140i2 = null;
            while (true) {
                if (c17140i != c17140i2) {
                    Object objM56460i = c17140i.m56460i();
                    if (objM56460i != null && this.f49961j.f49906c.test(objM56460i)) {
                        mo56458d(objM56460i);
                        AbstractC17245d abstractC17245d = this;
                        while (true) {
                            if (abstractC17245d != null) {
                                AbstractC17245d abstractC17245d2 = (AbstractC17245d) abstractC17245d.getCompleter();
                                if (abstractC17245d2 != null && abstractC17245d2.f50149d != abstractC17245d) {
                                    m56459g();
                                    break;
                                }
                                abstractC17245d = abstractC17245d2;
                            } else {
                                AtomicReference atomicReference = this.f50134h;
                                while (!atomicReference.compareAndSet(null, objM56460i) && atomicReference.get() == null) {
                                }
                            }
                        }
                    } else {
                        c17140i2 = c17140i;
                        c17140i = (C17140I) this.f50150e;
                    }
                } else {
                    break;
                }
            }
        }
        super.onCompletion(countedCompleter);
    }
}
