package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import l10.AbstractC18834a;

/* renamed from: com.google.android.material.carousel.b */
/* loaded from: classes5.dex */
public final class C10841b {

    /* renamed from: a */
    public final float f33082a;

    /* renamed from: b */
    public final List f33083b;

    /* renamed from: c */
    public final int f33084c;

    /* renamed from: d */
    public final int f33085d;

    /* renamed from: com.google.android.material.carousel.b$b */
    public static final class b {

        /* renamed from: a */
        public final float f33086a;

        /* renamed from: b */
        public final float f33087b;

        /* renamed from: d */
        public c f33089d;

        /* renamed from: e */
        public c f33090e;

        /* renamed from: c */
        public final List f33088c = new ArrayList();

        /* renamed from: f */
        public int f33091f = -1;

        /* renamed from: g */
        public int f33092g = -1;

        /* renamed from: h */
        public float f33093h = 0.0f;

        /* renamed from: i */
        public int f33094i = -1;

        public b(float f11, float f12) {
            this.f33086a = f11;
            this.f33087b = f12;
        }

        /* renamed from: i */
        public static float m38423i(float f11, float f12, int i11, int i12) {
            return (f11 - (i11 * f12)) + (i12 * f12);
        }

        /* renamed from: a */
        public b m38424a(float f11, float f12, float f13) {
            return m38427d(f11, f12, f13, false, true);
        }

        /* renamed from: b */
        public b m38425b(float f11, float f12, float f13) {
            return m38426c(f11, f12, f13, false);
        }

        /* renamed from: c */
        public b m38426c(float f11, float f12, float f13, boolean z11) {
            return m38427d(f11, f12, f13, z11, false);
        }

        /* renamed from: d */
        public b m38427d(float f11, float f12, float f13, boolean z11, boolean z12) {
            b bVar;
            float f14;
            float f15;
            float f16;
            boolean z13;
            boolean z14;
            float f17;
            float fAbs;
            float f18 = f13 / 2.0f;
            float f19 = f11 - f18;
            float f21 = f18 + f11;
            float f22 = this.f33087b;
            if (f21 > f22) {
                fAbs = Math.abs(f21 - Math.max(f21 - f13, f22));
            } else {
                if (f19 >= 0.0f) {
                    bVar = this;
                    f14 = f11;
                    f15 = f12;
                    f16 = f13;
                    z13 = z11;
                    z14 = z12;
                    f17 = 0.0f;
                    return bVar.m38428e(f14, f15, f16, z13, z14, f17);
                }
                fAbs = Math.abs(f19 - Math.min(f19 + f13, 0.0f));
            }
            bVar = this;
            f14 = f11;
            f15 = f12;
            f16 = f13;
            z13 = z11;
            z14 = z12;
            f17 = fAbs;
            return bVar.m38428e(f14, f15, f16, z13, z14, f17);
        }

        /* renamed from: e */
        public b m38428e(float f11, float f12, float f13, boolean z11, boolean z12, float f14) {
            if (f13 <= 0.0f) {
                return this;
            }
            if (z12) {
                if (z11) {
                    throw new IllegalArgumentException("Anchor keylines cannot be focal.");
                }
                int i11 = this.f33094i;
                if (i11 != -1 && i11 != 0) {
                    throw new IllegalArgumentException("Anchor keylines must be either the first or last keyline.");
                }
                this.f33094i = this.f33088c.size();
            }
            c cVar = new c(Float.MIN_VALUE, f11, f12, f13, z12, f14);
            if (z11) {
                if (this.f33089d == null) {
                    this.f33089d = cVar;
                    this.f33091f = this.f33088c.size();
                }
                if (this.f33092g != -1 && this.f33088c.size() - this.f33092g > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f13 != this.f33089d.f33098d) {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
                this.f33090e = cVar;
                this.f33092g = this.f33088c.size();
            } else {
                if (this.f33089d == null && cVar.f33098d < this.f33093h) {
                    throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
                }
                if (this.f33090e != null && cVar.f33098d > this.f33093h) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f33093h = cVar.f33098d;
            this.f33088c.add(cVar);
            return this;
        }

        /* renamed from: f */
        public b m38429f(float f11, float f12, float f13, int i11) {
            return m38430g(f11, f12, f13, i11, false);
        }

        /* renamed from: g */
        public b m38430g(float f11, float f12, float f13, int i11, boolean z11) {
            if (i11 > 0 && f13 > 0.0f) {
                for (int i12 = 0; i12 < i11; i12++) {
                    m38426c((i12 * f13) + f11, f12, f13, z11);
                }
            }
            return this;
        }

        /* renamed from: h */
        public C10841b m38431h() {
            if (this.f33089d == null) {
                throw new IllegalStateException("There must be a keyline marked as focal.");
            }
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < this.f33088c.size(); i11++) {
                c cVar = (c) this.f33088c.get(i11);
                arrayList.add(new c(m38423i(this.f33089d.f33096b, this.f33086a, this.f33091f, i11), cVar.f33096b, cVar.f33097c, cVar.f33098d, cVar.f33099e, cVar.f33100f));
            }
            return new C10841b(this.f33086a, arrayList, this.f33091f, this.f33092g);
        }
    }

    /* renamed from: com.google.android.material.carousel.b$c */
    public static final class c {

        /* renamed from: a */
        public final float f33095a;

        /* renamed from: b */
        public final float f33096b;

        /* renamed from: c */
        public final float f33097c;

        /* renamed from: d */
        public final float f33098d;

        /* renamed from: e */
        public final boolean f33099e;

        /* renamed from: f */
        public final float f33100f;

        public c(float f11, float f12, float f13, float f14) {
            this(f11, f12, f13, f14, false, 0.0f);
        }

        /* renamed from: a */
        public static c m38432a(c cVar, c cVar2, float f11) {
            return new c(AbstractC18834a.m60534a(cVar.f33095a, cVar2.f33095a, f11), AbstractC18834a.m60534a(cVar.f33096b, cVar2.f33096b, f11), AbstractC18834a.m60534a(cVar.f33097c, cVar2.f33097c, f11), AbstractC18834a.m60534a(cVar.f33098d, cVar2.f33098d, f11));
        }

        public c(float f11, float f12, float f13, float f14, boolean z11, float f15) {
            this.f33095a = f11;
            this.f33096b = f12;
            this.f33097c = f13;
            this.f33098d = f14;
            this.f33099e = z11;
            this.f33100f = f15;
        }
    }

    /* renamed from: l */
    public static C10841b m38410l(C10841b c10841b, C10841b c10841b2, float f11) {
        if (c10841b.m38417f() != c10841b2.m38417f()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
        }
        List listM38418g = c10841b.m38418g();
        List listM38418g2 = c10841b2.m38418g();
        if (listM38418g.size() != listM38418g2.size()) {
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < c10841b.m38418g().size(); i11++) {
            arrayList.add(c.m38432a((c) listM38418g.get(i11), (c) listM38418g2.get(i11), f11));
        }
        return new C10841b(c10841b.m38417f(), arrayList, AbstractC18834a.m60536c(c10841b.m38413b(), c10841b2.m38413b(), f11), AbstractC18834a.m60536c(c10841b.m38420i(), c10841b2.m38420i(), f11));
    }

    /* renamed from: m */
    public static C10841b m38411m(C10841b c10841b, float f11) {
        b bVar = new b(c10841b.m38417f(), f11);
        float f12 = (f11 - c10841b.m38421j().f33096b) - (c10841b.m38421j().f33098d / 2.0f);
        int size = c10841b.m38418g().size() - 1;
        while (size >= 0) {
            c cVar = (c) c10841b.m38418g().get(size);
            bVar.m38427d((cVar.f33098d / 2.0f) + f12, cVar.f33097c, cVar.f33098d, size >= c10841b.m38413b() && size <= c10841b.m38420i(), cVar.f33099e);
            f12 += cVar.f33098d;
            size--;
        }
        return bVar.m38431h();
    }

    /* renamed from: a */
    public c m38412a() {
        return (c) this.f33083b.get(this.f33084c);
    }

    /* renamed from: b */
    public int m38413b() {
        return this.f33084c;
    }

    /* renamed from: c */
    public c m38414c() {
        return (c) this.f33083b.get(0);
    }

    /* renamed from: d */
    public c m38415d() {
        for (int i11 = 0; i11 < this.f33083b.size(); i11++) {
            c cVar = (c) this.f33083b.get(i11);
            if (!cVar.f33099e) {
                return cVar;
            }
        }
        return null;
    }

    /* renamed from: e */
    public List m38416e() {
        return this.f33083b.subList(this.f33084c, this.f33085d + 1);
    }

    /* renamed from: f */
    public float m38417f() {
        return this.f33082a;
    }

    /* renamed from: g */
    public List m38418g() {
        return this.f33083b;
    }

    /* renamed from: h */
    public c m38419h() {
        return (c) this.f33083b.get(this.f33085d);
    }

    /* renamed from: i */
    public int m38420i() {
        return this.f33085d;
    }

    /* renamed from: j */
    public c m38421j() {
        return (c) this.f33083b.get(r0.size() - 1);
    }

    /* renamed from: k */
    public c m38422k() {
        for (int size = this.f33083b.size() - 1; size >= 0; size--) {
            c cVar = (c) this.f33083b.get(size);
            if (!cVar.f33099e) {
                return cVar;
            }
        }
        return null;
    }

    public C10841b(float f11, List list, int i11, int i12) {
        this.f33082a = f11;
        this.f33083b = Collections.unmodifiableList(list);
        this.f33084c = i11;
        this.f33085d = i12;
    }
}
