package androidx.recyclerview.widget;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.i */
/* loaded from: classes3.dex */
public abstract class AbstractC2602i {

    /* renamed from: a */
    public static final Comparator f9429a = new a();

    /* renamed from: androidx.recyclerview.widget.i$a */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(d dVar, d dVar2) {
            return dVar.f9432a - dVar2.f9432a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$b */
    public static abstract class b {
        /* renamed from: a */
        public abstract boolean mo11343a(int i11, int i12);

        /* renamed from: b */
        public abstract boolean mo11344b(int i11, int i12);

        /* renamed from: c */
        public abstract Object mo11345c(int i11, int i12);

        /* renamed from: d */
        public abstract int mo11346d();

        /* renamed from: e */
        public abstract int mo11347e();
    }

    /* renamed from: androidx.recyclerview.widget.i$c */
    public static class c {

        /* renamed from: a */
        public final int[] f9430a;

        /* renamed from: b */
        public final int f9431b;

        public c(int i11) {
            int[] iArr = new int[i11];
            this.f9430a = iArr;
            this.f9431b = iArr.length / 2;
        }

        /* renamed from: a */
        public int[] m12359a() {
            return this.f9430a;
        }

        /* renamed from: b */
        public int m12360b(int i11) {
            return this.f9430a[i11 + this.f9431b];
        }

        /* renamed from: c */
        public void m12361c(int i11, int i12) {
            this.f9430a[i11 + this.f9431b] = i12;
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$d */
    public static class d {

        /* renamed from: a */
        public final int f9432a;

        /* renamed from: b */
        public final int f9433b;

        /* renamed from: c */
        public final int f9434c;

        public d(int i11, int i12, int i13) {
            this.f9432a = i11;
            this.f9433b = i12;
            this.f9434c = i13;
        }

        /* renamed from: a */
        public int m12362a() {
            return this.f9432a + this.f9434c;
        }

        /* renamed from: b */
        public int m12363b() {
            return this.f9433b + this.f9434c;
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$e */
    public static class e {

        /* renamed from: a */
        public final List f9435a;

        /* renamed from: b */
        public final int[] f9436b;

        /* renamed from: c */
        public final int[] f9437c;

        /* renamed from: d */
        public final b f9438d;

        /* renamed from: e */
        public final int f9439e;

        /* renamed from: f */
        public final int f9440f;

        /* renamed from: g */
        public final boolean f9441g;

        public e(b bVar, List list, int[] iArr, int[] iArr2, boolean z11) {
            this.f9435a = list;
            this.f9436b = iArr;
            this.f9437c = iArr2;
            Arrays.fill(iArr, 0);
            Arrays.fill(iArr2, 0);
            this.f9438d = bVar;
            this.f9439e = bVar.mo11347e();
            this.f9440f = bVar.mo11346d();
            this.f9441g = z11;
            m12365a();
            m12369e();
        }

        /* renamed from: g */
        public static g m12364g(Collection collection, int i11, boolean z11) {
            g gVar;
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    gVar = null;
                    break;
                }
                gVar = (g) it.next();
                if (gVar.f9442a == i11 && gVar.f9444c == z11) {
                    it.remove();
                    break;
                }
            }
            while (it.hasNext()) {
                g gVar2 = (g) it.next();
                if (z11) {
                    gVar2.f9443b--;
                } else {
                    gVar2.f9443b++;
                }
            }
            return gVar;
        }

        /* renamed from: a */
        public final void m12365a() {
            d dVar = this.f9435a.isEmpty() ? null : (d) this.f9435a.get(0);
            if (dVar == null || dVar.f9432a != 0 || dVar.f9433b != 0) {
                this.f9435a.add(0, new d(0, 0, 0));
            }
            this.f9435a.add(new d(this.f9439e, this.f9440f, 0));
        }

        /* renamed from: b */
        public int m12366b(int i11) {
            if (i11 >= 0 && i11 < this.f9439e) {
                int i12 = this.f9436b[i11];
                if ((i12 & 15) == 0) {
                    return -1;
                }
                return i12 >> 4;
            }
            throw new IndexOutOfBoundsException("Index out of bounds - passed position = " + i11 + ", old list size = " + this.f9439e);
        }

        /* renamed from: c */
        public void m12367c(InterfaceC2609p interfaceC2609p) {
            int i11;
            C2598e c2598e = interfaceC2609p instanceof C2598e ? (C2598e) interfaceC2609p : new C2598e(interfaceC2609p);
            int i12 = this.f9439e;
            ArrayDeque arrayDeque = new ArrayDeque();
            int i13 = this.f9439e;
            int i14 = this.f9440f;
            for (int size = this.f9435a.size() - 1; size >= 0; size--) {
                d dVar = (d) this.f9435a.get(size);
                int iM12362a = dVar.m12362a();
                int iM12363b = dVar.m12363b();
                while (true) {
                    if (i13 <= iM12362a) {
                        break;
                    }
                    i13--;
                    int i15 = this.f9436b[i13];
                    if ((i15 & 12) != 0) {
                        int i16 = i15 >> 4;
                        g gVarM12364g = m12364g(arrayDeque, i16, false);
                        if (gVarM12364g != null) {
                            int i17 = (i12 - gVarM12364g.f9443b) - 1;
                            c2598e.mo11353d(i13, i17);
                            if ((i15 & 4) != 0) {
                                c2598e.mo11352c(i17, 1, this.f9438d.mo11345c(i13, i16));
                            }
                        } else {
                            arrayDeque.add(new g(i13, (i12 - i13) - 1, true));
                        }
                    } else {
                        c2598e.mo11351b(i13, 1);
                        i12--;
                    }
                }
                while (i14 > iM12363b) {
                    i14--;
                    int i18 = this.f9437c[i14];
                    if ((i18 & 12) != 0) {
                        int i19 = i18 >> 4;
                        g gVarM12364g2 = m12364g(arrayDeque, i19, true);
                        if (gVarM12364g2 == null) {
                            arrayDeque.add(new g(i14, i12 - i13, false));
                        } else {
                            c2598e.mo11353d((i12 - gVarM12364g2.f9443b) - 1, i13);
                            if ((i18 & 4) != 0) {
                                c2598e.mo11352c(i13, 1, this.f9438d.mo11345c(i19, i14));
                            }
                        }
                    } else {
                        c2598e.mo11350a(i13, 1);
                        i12++;
                    }
                }
                int i21 = dVar.f9432a;
                int i22 = dVar.f9433b;
                for (i11 = 0; i11 < dVar.f9434c; i11++) {
                    if ((this.f9436b[i21] & 15) == 2) {
                        c2598e.mo11352c(i21, 1, this.f9438d.mo11345c(i21, i22));
                    }
                    i21++;
                    i22++;
                }
                i13 = dVar.f9432a;
                i14 = dVar.f9433b;
            }
            c2598e.m12280e();
        }

        /* renamed from: d */
        public final void m12368d(int i11) {
            int size = this.f9435a.size();
            int iM12363b = 0;
            for (int i12 = 0; i12 < size; i12++) {
                d dVar = (d) this.f9435a.get(i12);
                while (iM12363b < dVar.f9433b) {
                    if (this.f9437c[iM12363b] == 0 && this.f9438d.mo11344b(i11, iM12363b)) {
                        int i13 = this.f9438d.mo11343a(i11, iM12363b) ? 8 : 4;
                        this.f9436b[i11] = (iM12363b << 4) | i13;
                        this.f9437c[iM12363b] = (i11 << 4) | i13;
                        return;
                    }
                    iM12363b++;
                }
                iM12363b = dVar.m12363b();
            }
        }

        /* renamed from: e */
        public final void m12369e() {
            for (d dVar : this.f9435a) {
                for (int i11 = 0; i11 < dVar.f9434c; i11++) {
                    int i12 = dVar.f9432a + i11;
                    int i13 = dVar.f9433b + i11;
                    int i14 = this.f9438d.mo11343a(i12, i13) ? 1 : 2;
                    this.f9436b[i12] = (i13 << 4) | i14;
                    this.f9437c[i13] = (i12 << 4) | i14;
                }
            }
            if (this.f9441g) {
                m12370f();
            }
        }

        /* renamed from: f */
        public final void m12370f() {
            int iM12362a = 0;
            for (d dVar : this.f9435a) {
                while (iM12362a < dVar.f9432a) {
                    if (this.f9436b[iM12362a] == 0) {
                        m12368d(iM12362a);
                    }
                    iM12362a++;
                }
                iM12362a = dVar.m12362a();
            }
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$f */
    public static abstract class f {
        /* renamed from: a */
        public abstract boolean mo12371a(Object obj, Object obj2);

        /* renamed from: b */
        public abstract boolean mo12372b(Object obj, Object obj2);

        /* renamed from: c */
        public Object m12373c(Object obj, Object obj2) {
            return null;
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$g */
    public static class g {

        /* renamed from: a */
        public int f9442a;

        /* renamed from: b */
        public int f9443b;

        /* renamed from: c */
        public boolean f9444c;

        public g(int i11, int i12, boolean z11) {
            this.f9442a = i11;
            this.f9443b = i12;
            this.f9444c = z11;
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$h */
    public static class h {

        /* renamed from: a */
        public int f9445a;

        /* renamed from: b */
        public int f9446b;

        /* renamed from: c */
        public int f9447c;

        /* renamed from: d */
        public int f9448d;

        public h() {
        }

        /* renamed from: a */
        public int m12374a() {
            return this.f9448d - this.f9447c;
        }

        /* renamed from: b */
        public int m12375b() {
            return this.f9446b - this.f9445a;
        }

        public h(int i11, int i12, int i13, int i14) {
            this.f9445a = i11;
            this.f9446b = i12;
            this.f9447c = i13;
            this.f9448d = i14;
        }
    }

    /* renamed from: androidx.recyclerview.widget.i$i */
    public static class i {

        /* renamed from: a */
        public int f9449a;

        /* renamed from: b */
        public int f9450b;

        /* renamed from: c */
        public int f9451c;

        /* renamed from: d */
        public int f9452d;

        /* renamed from: e */
        public boolean f9453e;

        /* renamed from: a */
        public int m12376a() {
            return Math.min(this.f9451c - this.f9449a, this.f9452d - this.f9450b);
        }

        /* renamed from: b */
        public boolean m12377b() {
            return this.f9452d - this.f9450b != this.f9451c - this.f9449a;
        }

        /* renamed from: c */
        public boolean m12378c() {
            return this.f9452d - this.f9450b > this.f9451c - this.f9449a;
        }

        /* renamed from: d */
        public d m12379d() {
            if (m12377b()) {
                return this.f9453e ? new d(this.f9449a, this.f9450b, m12376a()) : m12378c() ? new d(this.f9449a, this.f9450b + 1, m12376a()) : new d(this.f9449a + 1, this.f9450b, m12376a());
            }
            int i11 = this.f9449a;
            return new d(i11, this.f9450b, this.f9451c - i11);
        }
    }

    /* renamed from: a */
    public static i m12353a(h hVar, b bVar, c cVar, c cVar2, int i11) {
        int iM12360b;
        int i12;
        int i13;
        boolean z11 = (hVar.m12375b() - hVar.m12374a()) % 2 == 0;
        int iM12375b = hVar.m12375b() - hVar.m12374a();
        int i14 = -i11;
        for (int i15 = i14; i15 <= i11; i15 += 2) {
            if (i15 == i14 || (i15 != i11 && cVar2.m12360b(i15 + 1) < cVar2.m12360b(i15 - 1))) {
                iM12360b = cVar2.m12360b(i15 + 1);
                i12 = iM12360b;
            } else {
                iM12360b = cVar2.m12360b(i15 - 1);
                i12 = iM12360b - 1;
            }
            int i16 = hVar.f9448d - ((hVar.f9446b - i12) - i15);
            int i17 = (i11 == 0 || i12 != iM12360b) ? i16 : i16 + 1;
            while (i12 > hVar.f9445a && i16 > hVar.f9447c && bVar.mo11344b(i12 - 1, i16 - 1)) {
                i12--;
                i16--;
            }
            cVar2.m12361c(i15, i12);
            if (z11 && (i13 = iM12375b - i15) >= i14 && i13 <= i11 && cVar.m12360b(i13) >= i12) {
                i iVar = new i();
                iVar.f9449a = i12;
                iVar.f9450b = i16;
                iVar.f9451c = iM12360b;
                iVar.f9452d = i17;
                iVar.f9453e = true;
                return iVar;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static e m12354b(b bVar) {
        return m12355c(bVar, true);
    }

    /* renamed from: c */
    public static e m12355c(b bVar, boolean z11) {
        int iMo11347e = bVar.mo11347e();
        int iMo11346d = bVar.mo11346d();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new h(0, iMo11347e, 0, iMo11346d));
        int i11 = ((((iMo11347e + iMo11346d) + 1) / 2) * 2) + 1;
        c cVar = new c(i11);
        c cVar2 = new c(i11);
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            h hVar = (h) arrayList2.remove(arrayList2.size() - 1);
            i iVarM12357e = m12357e(hVar, bVar, cVar, cVar2);
            if (iVarM12357e != null) {
                if (iVarM12357e.m12376a() > 0) {
                    arrayList.add(iVarM12357e.m12379d());
                }
                h hVar2 = arrayList3.isEmpty() ? new h() : (h) arrayList3.remove(arrayList3.size() - 1);
                hVar2.f9445a = hVar.f9445a;
                hVar2.f9447c = hVar.f9447c;
                hVar2.f9446b = iVarM12357e.f9449a;
                hVar2.f9448d = iVarM12357e.f9450b;
                arrayList2.add(hVar2);
                hVar.f9446b = hVar.f9446b;
                hVar.f9448d = hVar.f9448d;
                hVar.f9445a = iVarM12357e.f9451c;
                hVar.f9447c = iVarM12357e.f9452d;
                arrayList2.add(hVar);
            } else {
                arrayList3.add(hVar);
            }
        }
        Collections.sort(arrayList, f9429a);
        return new e(bVar, arrayList, cVar.m12359a(), cVar2.m12359a(), z11);
    }

    /* renamed from: d */
    public static i m12356d(h hVar, b bVar, c cVar, c cVar2, int i11) {
        int iM12360b;
        int i12;
        int i13;
        boolean z11 = Math.abs(hVar.m12375b() - hVar.m12374a()) % 2 == 1;
        int iM12375b = hVar.m12375b() - hVar.m12374a();
        int i14 = -i11;
        for (int i15 = i14; i15 <= i11; i15 += 2) {
            if (i15 == i14 || (i15 != i11 && cVar.m12360b(i15 + 1) > cVar.m12360b(i15 - 1))) {
                iM12360b = cVar.m12360b(i15 + 1);
                i12 = iM12360b;
            } else {
                iM12360b = cVar.m12360b(i15 - 1);
                i12 = iM12360b + 1;
            }
            int i16 = (hVar.f9447c + (i12 - hVar.f9445a)) - i15;
            int i17 = (i11 == 0 || i12 != iM12360b) ? i16 : i16 - 1;
            while (i12 < hVar.f9446b && i16 < hVar.f9448d && bVar.mo11344b(i12, i16)) {
                i12++;
                i16++;
            }
            cVar.m12361c(i15, i12);
            if (z11 && (i13 = iM12375b - i15) >= i14 + 1 && i13 <= i11 - 1 && cVar2.m12360b(i13) <= i12) {
                i iVar = new i();
                iVar.f9449a = iM12360b;
                iVar.f9450b = i17;
                iVar.f9451c = i12;
                iVar.f9452d = i16;
                iVar.f9453e = false;
                return iVar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public static i m12357e(h hVar, b bVar, c cVar, c cVar2) {
        if (hVar.m12375b() >= 1 && hVar.m12374a() >= 1) {
            int iM12375b = ((hVar.m12375b() + hVar.m12374a()) + 1) / 2;
            cVar.m12361c(1, hVar.f9445a);
            cVar2.m12361c(1, hVar.f9446b);
            for (int i11 = 0; i11 < iM12375b; i11++) {
                i iVarM12356d = m12356d(hVar, bVar, cVar, cVar2, i11);
                if (iVarM12356d != null) {
                    return iVarM12356d;
                }
                i iVarM12353a = m12353a(hVar, bVar, cVar, cVar2, i11);
                if (iVarM12353a != null) {
                    return iVarM12353a;
                }
            }
        }
        return null;
    }
}
