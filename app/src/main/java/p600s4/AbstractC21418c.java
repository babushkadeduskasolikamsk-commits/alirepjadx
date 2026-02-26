package p600s4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p543r4.InterfaceC20651a;
import p615t4.AbstractC21745g;
import p667v4.C22387u;

/* renamed from: s4.c */
/* loaded from: classes.dex */
public abstract class AbstractC21418c implements InterfaceC20651a {

    /* renamed from: a */
    public final AbstractC21745g f63405a;

    /* renamed from: b */
    public final List f63406b;

    /* renamed from: c */
    public final List f63407c;

    /* renamed from: d */
    public Object f63408d;

    /* renamed from: e */
    public a f63409e;

    /* renamed from: s4.c$a */
    public interface a {
        /* renamed from: b */
        void mo66096b(List list);

        /* renamed from: c */
        void mo66097c(List list);
    }

    public AbstractC21418c(AbstractC21745g tracker) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        this.f63405a = tracker;
        this.f63406b = new ArrayList();
        this.f63407c = new ArrayList();
    }

    @Override // p543r4.InterfaceC20651a
    /* renamed from: a */
    public void mo66090a(Object obj) {
        this.f63408d = obj;
        m68761h(this.f63409e, obj);
    }

    /* renamed from: b */
    public abstract boolean mo68753b(C22387u c22387u);

    /* renamed from: c */
    public abstract boolean mo68754c(Object obj);

    /* renamed from: d */
    public final boolean m68757d(String workSpecId) {
        Intrinsics.checkNotNullParameter(workSpecId, "workSpecId");
        Object obj = this.f63408d;
        return obj != null && mo68754c(obj) && this.f63407c.contains(workSpecId);
    }

    /* renamed from: e */
    public final void m68758e(Iterable workSpecs) {
        Intrinsics.checkNotNullParameter(workSpecs, "workSpecs");
        this.f63406b.clear();
        this.f63407c.clear();
        List list = this.f63406b;
        for (Object obj : workSpecs) {
            if (mo68753b((C22387u) obj)) {
                list.add(obj);
            }
        }
        List list2 = this.f63406b;
        List list3 = this.f63407c;
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            list3.add(((C22387u) it.next()).f66478a);
        }
        if (this.f63406b.isEmpty()) {
            this.f63405a.m69576f(this);
        } else {
            this.f63405a.m69574c(this);
        }
        m68761h(this.f63409e, this.f63408d);
    }

    /* renamed from: f */
    public final void m68759f() {
        if (this.f63406b.isEmpty()) {
            return;
        }
        this.f63406b.clear();
        this.f63405a.m69576f(this);
    }

    /* renamed from: g */
    public final void m68760g(a aVar) {
        if (this.f63409e != aVar) {
            this.f63409e = aVar;
            m68761h(aVar, this.f63408d);
        }
    }

    /* renamed from: h */
    public final void m68761h(a aVar, Object obj) {
        if (this.f63406b.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || mo68754c(obj)) {
            aVar.mo66097c(this.f63406b);
        } else {
            aVar.mo66096b(this.f63406b);
        }
    }
}
