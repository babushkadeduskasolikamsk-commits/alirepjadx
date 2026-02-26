package androidx.recyclerview.widget;

import androidx.core.util.C1612g;
import androidx.core.util.InterfaceC1611f;
import androidx.recyclerview.widget.C2611r;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.a */
/* loaded from: classes.dex */
public final class C2593a implements C2611r.a {

    /* renamed from: a */
    public InterfaceC1611f f9310a;

    /* renamed from: b */
    public final ArrayList f9311b;

    /* renamed from: c */
    public final ArrayList f9312c;

    /* renamed from: d */
    public final a f9313d;

    /* renamed from: e */
    public Runnable f9314e;

    /* renamed from: f */
    public final boolean f9315f;

    /* renamed from: g */
    public final C2611r f9316g;

    /* renamed from: h */
    public int f9317h;

    /* renamed from: androidx.recyclerview.widget.a$a */
    public interface a {
        /* renamed from: a */
        void mo11955a(int i11, int i12);

        /* renamed from: b */
        void mo11956b(b bVar);

        /* renamed from: c */
        void mo11957c(b bVar);

        /* renamed from: d */
        void mo11958d(int i11, int i12);

        /* renamed from: e */
        void mo11959e(int i11, int i12, Object obj);

        /* renamed from: f */
        RecyclerView.AbstractC2584z mo11960f(int i11);

        /* renamed from: g */
        void mo11961g(int i11, int i12);

        /* renamed from: h */
        void mo11962h(int i11, int i12);
    }

    /* renamed from: androidx.recyclerview.widget.a$b */
    public static final class b {

        /* renamed from: a */
        public int f9318a;

        /* renamed from: b */
        public int f9319b;

        /* renamed from: c */
        public Object f9320c;

        /* renamed from: d */
        public int f9321d;

        public b(int i11, int i12, int i13, Object obj) {
            this.f9318a = i11;
            this.f9319b = i12;
            this.f9321d = i13;
            this.f9320c = obj;
        }

        /* renamed from: a */
        public String m12263a() {
            int i11 = this.f9318a;
            return i11 != 1 ? i11 != 2 ? i11 != 4 ? i11 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i11 = this.f9318a;
            if (i11 != bVar.f9318a) {
                return false;
            }
            if (i11 == 8 && Math.abs(this.f9321d - this.f9319b) == 1 && this.f9321d == bVar.f9319b && this.f9319b == bVar.f9321d) {
                return true;
            }
            if (this.f9321d != bVar.f9321d || this.f9319b != bVar.f9319b) {
                return false;
            }
            Object obj2 = this.f9320c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f9320c)) {
                    return false;
                }
            } else if (bVar.f9320c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f9318a * 31) + this.f9319b) * 31) + this.f9321d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m12263a() + ",s:" + this.f9319b + "c:" + this.f9321d + ",p:" + this.f9320c + "]";
        }
    }

    public C2593a(a aVar) {
        this(aVar, false);
    }

    @Override // androidx.recyclerview.widget.C2611r.a
    /* renamed from: a */
    public b mo12237a(int i11, int i12, int i13, Object obj) {
        b bVar = (b) this.f9310a.mo7160b();
        if (bVar == null) {
            return new b(i11, i12, i13, obj);
        }
        bVar.f9318a = i11;
        bVar.f9319b = i12;
        bVar.f9321d = i13;
        bVar.f9320c = obj;
        return bVar;
    }

    @Override // androidx.recyclerview.widget.C2611r.a
    /* renamed from: b */
    public void mo12238b(b bVar) {
        if (this.f9315f) {
            return;
        }
        bVar.f9320c = null;
        this.f9310a.mo7159a(bVar);
    }

    /* renamed from: c */
    public final void m12239c(b bVar) {
        m12258v(bVar);
    }

    /* renamed from: d */
    public final void m12240d(b bVar) {
        m12258v(bVar);
    }

    /* renamed from: e */
    public int m12241e(int i11) {
        int size = this.f9311b.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = (b) this.f9311b.get(i12);
            int i13 = bVar.f9318a;
            if (i13 != 1) {
                if (i13 == 2) {
                    int i14 = bVar.f9319b;
                    if (i14 <= i11) {
                        int i15 = bVar.f9321d;
                        if (i14 + i15 > i11) {
                            return -1;
                        }
                        i11 -= i15;
                    } else {
                        continue;
                    }
                } else if (i13 == 8) {
                    int i16 = bVar.f9319b;
                    if (i16 == i11) {
                        i11 = bVar.f9321d;
                    } else {
                        if (i16 < i11) {
                            i11--;
                        }
                        if (bVar.f9321d <= i11) {
                            i11++;
                        }
                    }
                }
            } else if (bVar.f9319b <= i11) {
                i11 += bVar.f9321d;
            }
        }
        return i11;
    }

    /* renamed from: f */
    public final void m12242f(b bVar) {
        boolean z11;
        char c11;
        int i11 = bVar.f9319b;
        int i12 = bVar.f9321d + i11;
        char c12 = 65535;
        int i13 = i11;
        int i14 = 0;
        while (i13 < i12) {
            if (this.f9313d.mo11960f(i13) != null || m12244h(i13)) {
                if (c12 == 0) {
                    m12247k(mo12237a(2, i11, i14, null));
                    z11 = true;
                } else {
                    z11 = false;
                }
                c11 = 1;
            } else {
                if (c12 == 1) {
                    m12258v(mo12237a(2, i11, i14, null));
                    z11 = true;
                } else {
                    z11 = false;
                }
                c11 = 0;
            }
            if (z11) {
                i13 -= i14;
                i12 -= i14;
                i14 = 1;
            } else {
                i14++;
            }
            i13++;
            c12 = c11;
        }
        if (i14 != bVar.f9321d) {
            mo12238b(bVar);
            bVar = mo12237a(2, i11, i14, null);
        }
        if (c12 == 0) {
            m12247k(bVar);
        } else {
            m12258v(bVar);
        }
    }

    /* renamed from: g */
    public final void m12243g(b bVar) {
        int i11 = bVar.f9319b;
        int i12 = bVar.f9321d + i11;
        int i13 = i11;
        char c11 = 65535;
        int i14 = 0;
        while (i11 < i12) {
            if (this.f9313d.mo11960f(i11) != null || m12244h(i11)) {
                if (c11 == 0) {
                    m12247k(mo12237a(4, i13, i14, bVar.f9320c));
                    i13 = i11;
                    i14 = 0;
                }
                c11 = 1;
            } else {
                if (c11 == 1) {
                    m12258v(mo12237a(4, i13, i14, bVar.f9320c));
                    i13 = i11;
                    i14 = 0;
                }
                c11 = 0;
            }
            i14++;
            i11++;
        }
        if (i14 != bVar.f9321d) {
            Object obj = bVar.f9320c;
            mo12238b(bVar);
            bVar = mo12237a(4, i13, i14, obj);
        }
        if (c11 == 0) {
            m12247k(bVar);
        } else {
            m12258v(bVar);
        }
    }

    /* renamed from: h */
    public final boolean m12244h(int i11) {
        int size = this.f9312c.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = (b) this.f9312c.get(i12);
            int i13 = bVar.f9318a;
            if (i13 == 8) {
                if (m12250n(bVar.f9321d, i12 + 1) == i11) {
                    return true;
                }
            } else if (i13 == 1) {
                int i14 = bVar.f9319b;
                int i15 = bVar.f9321d + i14;
                while (i14 < i15) {
                    if (m12250n(i14, i12 + 1) == i11) {
                        return true;
                    }
                    i14++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m12245i() {
        int size = this.f9312c.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f9313d.mo11957c((b) this.f9312c.get(i11));
        }
        m12260x(this.f9312c);
        this.f9317h = 0;
    }

    /* renamed from: j */
    public void m12246j() {
        m12245i();
        int size = this.f9311b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f9311b.get(i11);
            int i12 = bVar.f9318a;
            if (i12 == 1) {
                this.f9313d.mo11957c(bVar);
                this.f9313d.mo11961g(bVar.f9319b, bVar.f9321d);
            } else if (i12 == 2) {
                this.f9313d.mo11957c(bVar);
                this.f9313d.mo11962h(bVar.f9319b, bVar.f9321d);
            } else if (i12 == 4) {
                this.f9313d.mo11957c(bVar);
                this.f9313d.mo11959e(bVar.f9319b, bVar.f9321d, bVar.f9320c);
            } else if (i12 == 8) {
                this.f9313d.mo11957c(bVar);
                this.f9313d.mo11955a(bVar.f9319b, bVar.f9321d);
            }
            Runnable runnable = this.f9314e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m12260x(this.f9311b);
        this.f9317h = 0;
    }

    /* renamed from: k */
    public final void m12247k(b bVar) {
        int i11;
        int i12 = bVar.f9318a;
        if (i12 == 1 || i12 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM12262z = m12262z(bVar.f9319b, i12);
        int i13 = bVar.f9319b;
        int i14 = bVar.f9318a;
        if (i14 == 2) {
            i11 = 0;
        } else {
            if (i14 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i11 = 1;
        }
        int i15 = 1;
        for (int i16 = 1; i16 < bVar.f9321d; i16++) {
            int iM12262z2 = m12262z(bVar.f9319b + (i11 * i16), bVar.f9318a);
            int i17 = bVar.f9318a;
            if (i17 == 2 ? iM12262z2 != iM12262z : !(i17 == 4 && iM12262z2 == iM12262z + 1)) {
                b bVarMo12237a = mo12237a(i17, iM12262z, i15, bVar.f9320c);
                m12248l(bVarMo12237a, i13);
                mo12238b(bVarMo12237a);
                if (bVar.f9318a == 4) {
                    i13 += i15;
                }
                iM12262z = iM12262z2;
                i15 = 1;
            } else {
                i15++;
            }
        }
        Object obj = bVar.f9320c;
        mo12238b(bVar);
        if (i15 > 0) {
            b bVarMo12237a2 = mo12237a(bVar.f9318a, iM12262z, i15, obj);
            m12248l(bVarMo12237a2, i13);
            mo12238b(bVarMo12237a2);
        }
    }

    /* renamed from: l */
    public void m12248l(b bVar, int i11) {
        this.f9313d.mo11956b(bVar);
        int i12 = bVar.f9318a;
        if (i12 == 2) {
            this.f9313d.mo11962h(i11, bVar.f9321d);
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f9313d.mo11959e(i11, bVar.f9321d, bVar.f9320c);
        }
    }

    /* renamed from: m */
    public int m12249m(int i11) {
        return m12250n(i11, 0);
    }

    /* renamed from: n */
    public int m12250n(int i11, int i12) {
        int size = this.f9312c.size();
        while (i12 < size) {
            b bVar = (b) this.f9312c.get(i12);
            int i13 = bVar.f9318a;
            if (i13 == 8) {
                int i14 = bVar.f9319b;
                if (i14 == i11) {
                    i11 = bVar.f9321d;
                } else {
                    if (i14 < i11) {
                        i11--;
                    }
                    if (bVar.f9321d <= i11) {
                        i11++;
                    }
                }
            } else {
                int i15 = bVar.f9319b;
                if (i15 > i11) {
                    continue;
                } else if (i13 == 2) {
                    int i16 = bVar.f9321d;
                    if (i11 < i15 + i16) {
                        return -1;
                    }
                    i11 -= i16;
                } else if (i13 == 1) {
                    i11 += bVar.f9321d;
                }
            }
            i12++;
        }
        return i11;
    }

    /* renamed from: o */
    public boolean m12251o(int i11) {
        return (i11 & this.f9317h) != 0;
    }

    /* renamed from: p */
    public boolean m12252p() {
        return this.f9311b.size() > 0;
    }

    /* renamed from: q */
    public boolean m12253q() {
        return (this.f9312c.isEmpty() || this.f9311b.isEmpty()) ? false : true;
    }

    /* renamed from: r */
    public boolean m12254r(int i11, int i12, Object obj) {
        if (i12 < 1) {
            return false;
        }
        this.f9311b.add(mo12237a(4, i11, i12, obj));
        this.f9317h |= 4;
        return this.f9311b.size() == 1;
    }

    /* renamed from: s */
    public boolean m12255s(int i11, int i12) {
        if (i12 < 1) {
            return false;
        }
        this.f9311b.add(mo12237a(1, i11, i12, null));
        this.f9317h |= 1;
        return this.f9311b.size() == 1;
    }

    /* renamed from: t */
    public boolean m12256t(int i11, int i12, int i13) {
        if (i11 == i12) {
            return false;
        }
        if (i13 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f9311b.add(mo12237a(8, i11, i12, null));
        this.f9317h |= 8;
        return this.f9311b.size() == 1;
    }

    /* renamed from: u */
    public boolean m12257u(int i11, int i12) {
        if (i12 < 1) {
            return false;
        }
        this.f9311b.add(mo12237a(2, i11, i12, null));
        this.f9317h |= 2;
        return this.f9311b.size() == 1;
    }

    /* renamed from: v */
    public final void m12258v(b bVar) {
        this.f9312c.add(bVar);
        int i11 = bVar.f9318a;
        if (i11 == 1) {
            this.f9313d.mo11961g(bVar.f9319b, bVar.f9321d);
            return;
        }
        if (i11 == 2) {
            this.f9313d.mo11958d(bVar.f9319b, bVar.f9321d);
            return;
        }
        if (i11 == 4) {
            this.f9313d.mo11959e(bVar.f9319b, bVar.f9321d, bVar.f9320c);
        } else {
            if (i11 == 8) {
                this.f9313d.mo11955a(bVar.f9319b, bVar.f9321d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* renamed from: w */
    public void m12259w() {
        this.f9316g.m12446b(this.f9311b);
        int size = this.f9311b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f9311b.get(i11);
            int i12 = bVar.f9318a;
            if (i12 == 1) {
                m12239c(bVar);
            } else if (i12 == 2) {
                m12242f(bVar);
            } else if (i12 == 4) {
                m12243g(bVar);
            } else if (i12 == 8) {
                m12240d(bVar);
            }
            Runnable runnable = this.f9314e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f9311b.clear();
    }

    /* renamed from: x */
    public void m12260x(List list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            mo12238b((b) list.get(i11));
        }
        list.clear();
    }

    /* renamed from: y */
    public void m12261y() {
        m12260x(this.f9311b);
        m12260x(this.f9312c);
        this.f9317h = 0;
    }

    /* renamed from: z */
    public final int m12262z(int i11, int i12) {
        int i13;
        int i14;
        for (int size = this.f9312c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f9312c.get(size);
            int i15 = bVar.f9318a;
            if (i15 == 8) {
                int i16 = bVar.f9319b;
                int i17 = bVar.f9321d;
                if (i16 < i17) {
                    i14 = i16;
                    i13 = i17;
                } else {
                    i13 = i16;
                    i14 = i17;
                }
                if (i11 < i14 || i11 > i13) {
                    if (i11 < i16) {
                        if (i12 == 1) {
                            bVar.f9319b = i16 + 1;
                            bVar.f9321d = i17 + 1;
                        } else if (i12 == 2) {
                            bVar.f9319b = i16 - 1;
                            bVar.f9321d = i17 - 1;
                        }
                    }
                } else if (i14 == i16) {
                    if (i12 == 1) {
                        bVar.f9321d = i17 + 1;
                    } else if (i12 == 2) {
                        bVar.f9321d = i17 - 1;
                    }
                    i11++;
                } else {
                    if (i12 == 1) {
                        bVar.f9319b = i16 + 1;
                    } else if (i12 == 2) {
                        bVar.f9319b = i16 - 1;
                    }
                    i11--;
                }
            } else {
                int i18 = bVar.f9319b;
                if (i18 <= i11) {
                    if (i15 == 1) {
                        i11 -= bVar.f9321d;
                    } else if (i15 == 2) {
                        i11 += bVar.f9321d;
                    }
                } else if (i12 == 1) {
                    bVar.f9319b = i18 + 1;
                } else if (i12 == 2) {
                    bVar.f9319b = i18 - 1;
                }
            }
        }
        for (int size2 = this.f9312c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f9312c.get(size2);
            if (bVar2.f9318a == 8) {
                int i19 = bVar2.f9321d;
                if (i19 == bVar2.f9319b || i19 < 0) {
                    this.f9312c.remove(size2);
                    mo12238b(bVar2);
                }
            } else if (bVar2.f9321d <= 0) {
                this.f9312c.remove(size2);
                mo12238b(bVar2);
            }
        }
        return i11;
    }

    public C2593a(a aVar, boolean z11) {
        this.f9310a = new C1612g(30);
        this.f9311b = new ArrayList();
        this.f9312c = new ArrayList();
        this.f9317h = 0;
        this.f9313d = aVar;
        this.f9315f = z11;
        this.f9316g = new C2611r(this);
    }
}
