package p499pv;

import androidx.collection.C1377a;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import tv.C21944j;

/* renamed from: pv.d */
/* loaded from: classes.dex */
public class C20293d {

    /* renamed from: a */
    public final AtomicReference f59730a = new AtomicReference();

    /* renamed from: b */
    public final C1377a f59731b = new C1377a();

    /* renamed from: a */
    public List m64959a(Class cls, Class cls2, Class cls3) {
        List list;
        C21944j c21944j = (C21944j) this.f59730a.getAndSet(null);
        if (c21944j == null) {
            c21944j = new C21944j(cls, cls2, cls3);
        } else {
            c21944j.m70049a(cls, cls2, cls3);
        }
        synchronized (this.f59731b) {
            list = (List) this.f59731b.get(c21944j);
        }
        this.f59730a.set(c21944j);
        return list;
    }

    /* renamed from: b */
    public void m64960b(Class cls, Class cls2, Class cls3, List list) {
        synchronized (this.f59731b) {
            this.f59731b.put(new C21944j(cls, cls2, cls3), list);
        }
    }
}
