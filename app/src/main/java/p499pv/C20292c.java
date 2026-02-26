package p499pv;

import androidx.collection.C1377a;
import com.bumptech.glide.load.engine.C8353g;
import com.bumptech.glide.load.engine.C8363q;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import p439nv.C19521g;
import tv.C21944j;

/* renamed from: pv.c */
/* loaded from: classes.dex */
public class C20292c {

    /* renamed from: c */
    public static final C8363q f59727c = new C8363q(Object.class, Object.class, Object.class, Collections.singletonList(new C8353g(Object.class, Object.class, Object.class, Collections.EMPTY_LIST, new C19521g(), null)), null);

    /* renamed from: a */
    public final C1377a f59728a = new C1377a();

    /* renamed from: b */
    public final AtomicReference f59729b = new AtomicReference();

    /* renamed from: a */
    public C8363q m64955a(Class cls, Class cls2, Class cls3) {
        C8363q c8363q;
        C21944j c21944jM64956b = m64956b(cls, cls2, cls3);
        synchronized (this.f59728a) {
            c8363q = (C8363q) this.f59728a.get(c21944jM64956b);
        }
        this.f59729b.set(c21944jM64956b);
        return c8363q;
    }

    /* renamed from: b */
    public final C21944j m64956b(Class cls, Class cls2, Class cls3) {
        C21944j c21944j = (C21944j) this.f59729b.getAndSet(null);
        if (c21944j == null) {
            c21944j = new C21944j();
        }
        c21944j.m70049a(cls, cls2, cls3);
        return c21944j;
    }

    /* renamed from: c */
    public boolean m64957c(C8363q c8363q) {
        return f59727c.equals(c8363q);
    }

    /* renamed from: d */
    public void m64958d(Class cls, Class cls2, Class cls3, C8363q c8363q) {
        synchronized (this.f59728a) {
            C1377a c1377a = this.f59728a;
            C21944j c21944j = new C21944j(cls, cls2, cls3);
            if (c8363q == null) {
                c8363q = f59727c;
            }
            c1377a.put(c21944j, c8363q);
        }
    }
}
