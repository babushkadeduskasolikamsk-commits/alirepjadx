package androidx.recyclerview.widget;

import androidx.collection.C1390g0;
import androidx.collection.C1399m;
import androidx.core.util.C1612g;
import androidx.core.util.InterfaceC1611f;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.z */
/* loaded from: classes.dex */
public class C2619z {

    /* renamed from: a */
    public final C1390g0 f9559a = new C1390g0();

    /* renamed from: b */
    public final C1399m f9560b = new C1399m();

    /* renamed from: androidx.recyclerview.widget.z$a */
    public static class a {

        /* renamed from: d */
        public static InterfaceC1611f f9561d = new C1612g(20);

        /* renamed from: a */
        public int f9562a;

        /* renamed from: b */
        public RecyclerView.ItemAnimator.C2554b f9563b;

        /* renamed from: c */
        public RecyclerView.ItemAnimator.C2554b f9564c;

        /* renamed from: a */
        public static void m12530a() {
            while (f9561d.mo7160b() != null) {
            }
        }

        /* renamed from: b */
        public static a m12531b() {
            a aVar = (a) f9561d.mo7160b();
            return aVar == null ? new a() : aVar;
        }

        /* renamed from: c */
        public static void m12532c(a aVar) {
            aVar.f9562a = 0;
            aVar.f9563b = null;
            aVar.f9564c = null;
            f9561d.mo7159a(aVar);
        }
    }

    /* renamed from: androidx.recyclerview.widget.z$b */
    public interface b {
        /* renamed from: a */
        void mo11940a(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2);

        /* renamed from: b */
        void mo11941b(RecyclerView.AbstractC2584z abstractC2584z);

        /* renamed from: c */
        void mo11942c(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2);

        /* renamed from: d */
        void mo11943d(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b, RecyclerView.ItemAnimator.C2554b c2554b2);
    }

    /* renamed from: a */
    public void m12513a(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b) {
        a aVarM12531b = (a) this.f9559a.get(abstractC2584z);
        if (aVarM12531b == null) {
            aVarM12531b = a.m12531b();
            this.f9559a.put(abstractC2584z, aVarM12531b);
        }
        aVarM12531b.f9562a |= 2;
        aVarM12531b.f9563b = c2554b;
    }

    /* renamed from: b */
    public void m12514b(RecyclerView.AbstractC2584z abstractC2584z) {
        a aVarM12531b = (a) this.f9559a.get(abstractC2584z);
        if (aVarM12531b == null) {
            aVarM12531b = a.m12531b();
            this.f9559a.put(abstractC2584z, aVarM12531b);
        }
        aVarM12531b.f9562a |= 1;
    }

    /* renamed from: c */
    public void m12515c(long j11, RecyclerView.AbstractC2584z abstractC2584z) {
        this.f9560b.mo5566m(j11, abstractC2584z);
    }

    /* renamed from: d */
    public void m12516d(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b) {
        a aVarM12531b = (a) this.f9559a.get(abstractC2584z);
        if (aVarM12531b == null) {
            aVarM12531b = a.m12531b();
            this.f9559a.put(abstractC2584z, aVarM12531b);
        }
        aVarM12531b.f9564c = c2554b;
        aVarM12531b.f9562a |= 8;
    }

    /* renamed from: e */
    public void m12517e(RecyclerView.AbstractC2584z abstractC2584z, RecyclerView.ItemAnimator.C2554b c2554b) {
        a aVarM12531b = (a) this.f9559a.get(abstractC2584z);
        if (aVarM12531b == null) {
            aVarM12531b = a.m12531b();
            this.f9559a.put(abstractC2584z, aVarM12531b);
        }
        aVarM12531b.f9563b = c2554b;
        aVarM12531b.f9562a |= 4;
    }

    /* renamed from: f */
    public void m12518f() {
        this.f9559a.clear();
        this.f9560b.m5559c();
    }

    /* renamed from: g */
    public RecyclerView.AbstractC2584z m12519g(long j11) {
        return (RecyclerView.AbstractC2584z) this.f9560b.m5562f(j11);
    }

    /* renamed from: h */
    public boolean m12520h(RecyclerView.AbstractC2584z abstractC2584z) {
        a aVar = (a) this.f9559a.get(abstractC2584z);
        return (aVar == null || (aVar.f9562a & 1) == 0) ? false : true;
    }

    /* renamed from: i */
    public boolean m12521i(RecyclerView.AbstractC2584z abstractC2584z) {
        a aVar = (a) this.f9559a.get(abstractC2584z);
        return (aVar == null || (aVar.f9562a & 4) == 0) ? false : true;
    }

    /* renamed from: j */
    public void m12522j() {
        a.m12530a();
    }

    /* renamed from: k */
    public void m12523k(RecyclerView.AbstractC2584z abstractC2584z) {
        m12528p(abstractC2584z);
    }

    /* renamed from: l */
    public final RecyclerView.ItemAnimator.C2554b m12524l(RecyclerView.AbstractC2584z abstractC2584z, int i11) {
        a aVar;
        RecyclerView.ItemAnimator.C2554b c2554b;
        int iM5516d = this.f9559a.m5516d(abstractC2584z);
        if (iM5516d >= 0 && (aVar = (a) this.f9559a.m5522j(iM5516d)) != null) {
            int i12 = aVar.f9562a;
            if ((i12 & i11) != 0) {
                int i13 = (~i11) & i12;
                aVar.f9562a = i13;
                if (i11 == 4) {
                    c2554b = aVar.f9563b;
                } else {
                    if (i11 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    c2554b = aVar.f9564c;
                }
                if ((i13 & 12) == 0) {
                    this.f9559a.mo5520h(iM5516d);
                    a.m12532c(aVar);
                }
                return c2554b;
            }
        }
        return null;
    }

    /* renamed from: m */
    public RecyclerView.ItemAnimator.C2554b m12525m(RecyclerView.AbstractC2584z abstractC2584z) {
        return m12524l(abstractC2584z, 8);
    }

    /* renamed from: n */
    public RecyclerView.ItemAnimator.C2554b m12526n(RecyclerView.AbstractC2584z abstractC2584z) {
        return m12524l(abstractC2584z, 4);
    }

    /* renamed from: o */
    public void m12527o(b bVar) {
        for (int size = this.f9559a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC2584z abstractC2584z = (RecyclerView.AbstractC2584z) this.f9559a.m5518f(size);
            a aVar = (a) this.f9559a.mo5520h(size);
            int i11 = aVar.f9562a;
            if ((i11 & 3) == 3) {
                bVar.mo11941b(abstractC2584z);
            } else if ((i11 & 1) != 0) {
                RecyclerView.ItemAnimator.C2554b c2554b = aVar.f9563b;
                if (c2554b == null) {
                    bVar.mo11941b(abstractC2584z);
                } else {
                    bVar.mo11942c(abstractC2584z, c2554b, aVar.f9564c);
                }
            } else if ((i11 & 14) == 14) {
                bVar.mo11940a(abstractC2584z, aVar.f9563b, aVar.f9564c);
            } else if ((i11 & 12) == 12) {
                bVar.mo11943d(abstractC2584z, aVar.f9563b, aVar.f9564c);
            } else if ((i11 & 4) != 0) {
                bVar.mo11942c(abstractC2584z, aVar.f9563b, null);
            } else if ((i11 & 8) != 0) {
                bVar.mo11940a(abstractC2584z, aVar.f9563b, aVar.f9564c);
            }
            a.m12532c(aVar);
        }
    }

    /* renamed from: p */
    public void m12528p(RecyclerView.AbstractC2584z abstractC2584z) {
        a aVar = (a) this.f9559a.get(abstractC2584z);
        if (aVar == null) {
            return;
        }
        aVar.f9562a &= -2;
    }

    /* renamed from: q */
    public void m12529q(RecyclerView.AbstractC2584z abstractC2584z) {
        int iM5569p = this.f9560b.m5569p() - 1;
        while (true) {
            if (iM5569p < 0) {
                break;
            }
            if (abstractC2584z == this.f9560b.m5570q(iM5569p)) {
                this.f9560b.m5568o(iM5569p);
                break;
            }
            iM5569p--;
        }
        a aVar = (a) this.f9559a.remove(abstractC2584z);
        if (aVar != null) {
            a.m12532c(aVar);
        }
    }
}
