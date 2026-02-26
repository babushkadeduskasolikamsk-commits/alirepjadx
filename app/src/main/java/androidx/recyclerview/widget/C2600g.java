package androidx.recyclerview.widget;

import android.view.ViewGroup;
import androidx.core.util.AbstractC1614i;
import androidx.recyclerview.widget.C2610q;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.InterfaceC2594a0;
import androidx.recyclerview.widget.InterfaceC2618y;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.g */
/* loaded from: classes3.dex */
public class C2600g implements C2610q.b {

    /* renamed from: a */
    public final ConcatAdapter f9367a;

    /* renamed from: b */
    public final InterfaceC2594a0 f9368b;

    /* renamed from: c */
    public List f9369c = new ArrayList();

    /* renamed from: d */
    public final IdentityHashMap f9370d = new IdentityHashMap();

    /* renamed from: e */
    public List f9371e = new ArrayList();

    /* renamed from: f */
    public a f9372f = new a();

    /* renamed from: g */
    public final ConcatAdapter.Config.StableIdMode f9373g;

    /* renamed from: h */
    public final InterfaceC2618y f9374h;

    /* renamed from: androidx.recyclerview.widget.g$a */
    public static class a {

        /* renamed from: a */
        public C2610q f9375a;

        /* renamed from: b */
        public int f9376b;

        /* renamed from: c */
        public boolean f9377c;
    }

    public C2600g(ConcatAdapter concatAdapter, ConcatAdapter.Config config) {
        this.f9367a = concatAdapter;
        if (config.f9016a) {
            this.f9368b = new InterfaceC2594a0.a();
        } else {
            this.f9368b = new InterfaceC2594a0.b();
        }
        ConcatAdapter.Config.StableIdMode stableIdMode = config.f9017b;
        this.f9373g = stableIdMode;
        if (stableIdMode == ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS) {
            this.f9374h = new InterfaceC2618y.b();
        } else if (stableIdMode == ConcatAdapter.Config.StableIdMode.ISOLATED_STABLE_IDS) {
            this.f9374h = new InterfaceC2618y.a();
        } else {
            if (stableIdMode != ConcatAdapter.Config.StableIdMode.SHARED_STABLE_IDS) {
                throw new IllegalArgumentException("unknown stable id mode");
            }
            this.f9374h = new InterfaceC2618y.c();
        }
    }

    /* renamed from: A */
    public void m12309A(RecyclerView.AbstractC2584z abstractC2584z) {
        m12330r(abstractC2584z).f9529c.mo11669C(abstractC2584z);
    }

    /* renamed from: B */
    public void m12310B(RecyclerView.AbstractC2584z abstractC2584z) {
        m12330r(abstractC2584z).f9529c.mo11670D(abstractC2584z);
    }

    /* renamed from: C */
    public void m12311C(RecyclerView.AbstractC2584z abstractC2584z) {
        C2610q c2610q = (C2610q) this.f9370d.remove(abstractC2584z);
        if (c2610q != null) {
            c2610q.f9529c.mo11671E(abstractC2584z);
            return;
        }
        throw new IllegalStateException("Cannot find wrapper for " + abstractC2584z + ", seems like it is not bound by this adapter: " + this);
    }

    /* renamed from: D */
    public final void m12312D(a aVar) {
        aVar.f9377c = false;
        aVar.f9375a = null;
        aVar.f9376b = -1;
        this.f9372f = aVar;
    }

    @Override // androidx.recyclerview.widget.C2610q.b
    /* renamed from: a */
    public void mo12313a(C2610q c2610q, int i11, int i12, Object obj) {
        this.f9367a.m11893s(i11 + m12323k(c2610q), i12, obj);
    }

    @Override // androidx.recyclerview.widget.C2610q.b
    /* renamed from: b */
    public void mo12314b(C2610q c2610q, int i11, int i12) {
        this.f9367a.m11894t(i11 + m12323k(c2610q), i12);
    }

    @Override // androidx.recyclerview.widget.C2610q.b
    /* renamed from: c */
    public void mo12315c(C2610q c2610q, int i11, int i12) {
        int iM12323k = m12323k(c2610q);
        this.f9367a.m11891q(i11 + iM12323k, i12 + iM12323k);
    }

    @Override // androidx.recyclerview.widget.C2610q.b
    /* renamed from: d */
    public void mo12316d(C2610q c2610q) {
        m12321i();
    }

    @Override // androidx.recyclerview.widget.C2610q.b
    /* renamed from: e */
    public void mo12317e(C2610q c2610q) {
        this.f9367a.m11887m();
        m12321i();
    }

    @Override // androidx.recyclerview.widget.C2610q.b
    /* renamed from: f */
    public void mo12318f(C2610q c2610q, int i11, int i12) {
        this.f9367a.m11895u(i11 + m12323k(c2610q), i12);
    }

    /* renamed from: g */
    public boolean m12319g(int i11, RecyclerView.Adapter adapter) {
        if (i11 < 0 || i11 > this.f9371e.size()) {
            throw new IndexOutOfBoundsException("Index must be between 0 and " + this.f9371e.size() + ". Given:" + i11);
        }
        if (m12331s()) {
            AbstractC1614i.m7163b(adapter.m11886l(), "All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS");
        } else {
            adapter.m11886l();
        }
        if (m12325m(adapter) != null) {
            return false;
        }
        C2610q c2610q = new C2610q(adapter, this, this.f9368b, this.f9374h.mo12510a());
        this.f9371e.add(i11, c2610q);
        Iterator it = this.f9369c.iterator();
        while (it.hasNext()) {
            RecyclerView recyclerView = (RecyclerView) ((WeakReference) it.next()).get();
            if (recyclerView != null) {
                adapter.mo11675w(recyclerView);
            }
        }
        if (c2610q.m12440a() > 0) {
            this.f9367a.m11894t(m12323k(c2610q), c2610q.m12440a());
        }
        m12321i();
        return true;
    }

    /* renamed from: h */
    public boolean m12320h(RecyclerView.Adapter adapter) {
        return m12319g(this.f9371e.size(), adapter);
    }

    /* renamed from: i */
    public final void m12321i() {
        RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyM12322j = m12322j();
        if (stateRestorationPolicyM12322j != this.f9367a.m11884j()) {
            this.f9367a.m11673K(stateRestorationPolicyM12322j);
        }
    }

    /* renamed from: j */
    public final RecyclerView.Adapter.StateRestorationPolicy m12322j() {
        for (C2610q c2610q : this.f9371e) {
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicyM11884j = c2610q.f9529c.m11884j();
            RecyclerView.Adapter.StateRestorationPolicy stateRestorationPolicy = RecyclerView.Adapter.StateRestorationPolicy.PREVENT;
            if (stateRestorationPolicyM11884j == stateRestorationPolicy || (stateRestorationPolicyM11884j == RecyclerView.Adapter.StateRestorationPolicy.PREVENT_WHEN_EMPTY && c2610q.m12440a() == 0)) {
                return stateRestorationPolicy;
            }
        }
        return RecyclerView.Adapter.StateRestorationPolicy.ALLOW;
    }

    /* renamed from: k */
    public final int m12323k(C2610q c2610q) {
        C2610q c2610q2;
        Iterator it = this.f9371e.iterator();
        int iM12440a = 0;
        while (it.hasNext() && (c2610q2 = (C2610q) it.next()) != c2610q) {
            iM12440a += c2610q2.m12440a();
        }
        return iM12440a;
    }

    /* renamed from: l */
    public final a m12324l(int i11) {
        a aVar = this.f9372f;
        if (aVar.f9377c) {
            aVar = new a();
        } else {
            aVar.f9377c = true;
        }
        Iterator it = this.f9371e.iterator();
        int iM12440a = i11;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C2610q c2610q = (C2610q) it.next();
            if (c2610q.m12440a() > iM12440a) {
                aVar.f9375a = c2610q;
                aVar.f9376b = iM12440a;
                break;
            }
            iM12440a -= c2610q.m12440a();
        }
        if (aVar.f9375a != null) {
            return aVar;
        }
        throw new IllegalArgumentException("Cannot find wrapper for " + i11);
    }

    /* renamed from: m */
    public final C2610q m12325m(RecyclerView.Adapter adapter) {
        int iM12332t = m12332t(adapter);
        if (iM12332t == -1) {
            return null;
        }
        return (C2610q) this.f9371e.get(iM12332t);
    }

    /* renamed from: n */
    public long m12326n(int i11) {
        a aVarM12324l = m12324l(i11);
        long jM12441b = aVarM12324l.f9375a.m12441b(aVarM12324l.f9376b);
        m12312D(aVarM12324l);
        return jM12441b;
    }

    /* renamed from: o */
    public int m12327o(int i11) {
        a aVarM12324l = m12324l(i11);
        int iM12442c = aVarM12324l.f9375a.m12442c(aVarM12324l.f9376b);
        m12312D(aVarM12324l);
        return iM12442c;
    }

    /* renamed from: p */
    public int m12328p(RecyclerView.Adapter adapter, RecyclerView.AbstractC2584z abstractC2584z, int i11) {
        C2610q c2610q = (C2610q) this.f9370d.get(abstractC2584z);
        if (c2610q == null) {
            return -1;
        }
        int iM12323k = i11 - m12323k(c2610q);
        int iMo11122g = c2610q.f9529c.mo11122g();
        if (iM12323k >= 0 && iM12323k < iMo11122g) {
            return c2610q.f9529c.mo11674f(adapter, abstractC2584z, iM12323k);
        }
        throw new IllegalStateException("Detected inconsistent adapter updates. The local position of the view holder maps to " + iM12323k + " which is out of bounds for the adapter with size " + iMo11122g + ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:" + abstractC2584z + "adapter:" + adapter);
    }

    /* renamed from: q */
    public int m12329q() {
        Iterator it = this.f9371e.iterator();
        int iM12440a = 0;
        while (it.hasNext()) {
            iM12440a += ((C2610q) it.next()).m12440a();
        }
        return iM12440a;
    }

    /* renamed from: r */
    public final C2610q m12330r(RecyclerView.AbstractC2584z abstractC2584z) {
        C2610q c2610q = (C2610q) this.f9370d.get(abstractC2584z);
        if (c2610q != null) {
            return c2610q;
        }
        throw new IllegalStateException("Cannot find wrapper for " + abstractC2584z + ", seems like it is not bound by this adapter: " + this);
    }

    /* renamed from: s */
    public boolean m12331s() {
        return this.f9373g != ConcatAdapter.Config.StableIdMode.NO_STABLE_IDS;
    }

    /* renamed from: t */
    public final int m12332t(RecyclerView.Adapter adapter) {
        int size = this.f9371e.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((C2610q) this.f9371e.get(i11)).f9529c == adapter) {
                return i11;
            }
        }
        return -1;
    }

    /* renamed from: u */
    public final boolean m12333u(RecyclerView recyclerView) {
        Iterator it = this.f9369c.iterator();
        while (it.hasNext()) {
            if (((WeakReference) it.next()).get() == recyclerView) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: v */
    public void m12334v(RecyclerView recyclerView) {
        if (m12333u(recyclerView)) {
            return;
        }
        this.f9369c.add(new WeakReference(recyclerView));
        Iterator it = this.f9371e.iterator();
        while (it.hasNext()) {
            ((C2610q) it.next()).f9529c.mo11675w(recyclerView);
        }
    }

    /* renamed from: w */
    public void m12335w(RecyclerView.AbstractC2584z abstractC2584z, int i11) {
        a aVarM12324l = m12324l(i11);
        this.f9370d.put(abstractC2584z, aVarM12324l.f9375a);
        aVarM12324l.f9375a.m12443d(abstractC2584z, aVarM12324l.f9376b);
        m12312D(aVarM12324l);
    }

    /* renamed from: x */
    public RecyclerView.AbstractC2584z m12336x(ViewGroup viewGroup, int i11) {
        return this.f9368b.mo12264a(i11).m12444e(viewGroup, i11);
    }

    /* renamed from: y */
    public void m12337y(RecyclerView recyclerView) {
        int size = this.f9369c.size() - 1;
        while (true) {
            if (size < 0) {
                break;
            }
            WeakReference weakReference = (WeakReference) this.f9369c.get(size);
            if (weakReference.get() == null) {
                this.f9369c.remove(size);
            } else if (weakReference.get() == recyclerView) {
                this.f9369c.remove(size);
                break;
            }
            size--;
        }
        Iterator it = this.f9371e.iterator();
        while (it.hasNext()) {
            ((C2610q) it.next()).f9529c.mo11667A(recyclerView);
        }
    }

    /* renamed from: z */
    public boolean m12338z(RecyclerView.AbstractC2584z abstractC2584z) {
        C2610q c2610q = (C2610q) this.f9370d.remove(abstractC2584z);
        if (c2610q != null) {
            return c2610q.f9529c.mo11668B(abstractC2584z);
        }
        throw new IllegalStateException("Cannot find wrapper for " + abstractC2584z + ", seems like it is not bound by this adapter: " + this);
    }
}
