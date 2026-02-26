package io.appmetrica.analytics.impl;

import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.Xj */
/* loaded from: classes6.dex */
public final class C16064Xj {

    /* renamed from: a */
    public final C16348j5 f47097a;

    /* renamed from: b */
    public final C16040Wj f47098b;

    /* renamed from: c */
    public final C16323i5 f47099c;

    /* renamed from: d */
    public final C15644G9 f47100d;

    /* renamed from: e */
    public final AbstractC16292h f47101e;

    /* renamed from: f */
    public final AbstractC16292h f47102f;

    /* renamed from: g */
    public C15729Jj f47103g;

    /* renamed from: h */
    public int f47104h = 0;

    public C16064Xj(C16348j5 c16348j5, C16040Wj c16040Wj, C16323i5 c16323i5, C16127aa c16127aa, C15856P2 c15856p2, C15644G9 c15644g9) {
        this.f47097a = c16348j5;
        this.f47099c = c16323i5;
        this.f47101e = c16127aa;
        this.f47102f = c15856p2;
        this.f47098b = c16040Wj;
        this.f47100d = c15644g9;
    }

    /* renamed from: a */
    public final synchronized long m54449a() {
        C15729Jj c15729Jj;
        c15729Jj = this.f47103g;
        return c15729Jj == null ? 10000000000L : c15729Jj.f46357d - 1;
    }

    /* renamed from: b */
    public final synchronized C15729Jj m54452b(C15954T5 c15954t5) {
        try {
            if (this.f47104h == 0) {
                C15729Jj c15729JjM54908b = this.f47101e.m54908b();
                if (c15729JjM54908b != null) {
                    if (c15729JjM54908b.m53933a(c15954t5.f46875i)) {
                        this.f47103g = c15729JjM54908b;
                        this.f47104h = 3;
                    } else {
                        m54451a(c15729JjM54908b, c15954t5);
                    }
                }
                C15729Jj c15729JjM54908b2 = this.f47102f.m54908b();
                if (c15729JjM54908b2 != null) {
                    if (c15729JjM54908b2.m53933a(c15954t5.f46875i)) {
                        this.f47103g = c15729JjM54908b2;
                        this.f47104h = 2;
                    } else {
                        m54451a(c15729JjM54908b2, c15954t5);
                    }
                }
                this.f47103g = null;
                this.f47104h = 1;
            }
            if (this.f47104h != 1) {
                C15729Jj c15729Jj = this.f47103g;
                if (c15729Jj != null) {
                    if (!c15729Jj.m53933a(c15954t5.f46875i)) {
                        m54451a(c15729Jj, c15954t5);
                    }
                }
                this.f47104h = 1;
                this.f47103g = null;
            }
            int iM53881a = AbstractC15692I7.m53881a(this.f47104h);
            if (iM53881a == 1) {
                C15729Jj c15729Jj2 = this.f47103g;
                long j11 = c15954t5.f46875i;
                c15729Jj2.f46362i = j11;
                C16137ak c16137ak = c15729Jj2.f46355b;
                c16137ak.m54587a(C16137ak.f47331d, Long.valueOf(j11));
                c16137ak.m54589b();
                return this.f47103g;
            }
            if (iM53881a == 2) {
                return this.f47103g;
            }
            C16408lf c16408lf = this.f47097a.f47965n;
            if (c16408lf.f46585b) {
                c16408lf.m54080a(4, "Start background session");
            }
            this.f47104h = 2;
            long j12 = c15954t5.f46875i;
            AbstractC16292h abstractC16292h = this.f47102f;
            C15753Kj c15753Kj = new C15753Kj(j12, c15954t5.f46876j);
            abstractC16292h.getClass();
            C15729Jj c15729JjM54905a = abstractC16292h.m54905a(c15753Kj);
            if (this.f47097a.f47973v.m55604c()) {
                C16323i5 c16323i5 = this.f47099c;
                c16323i5.f47876a.f47966o.m54955a(C15954T5.m54249a(c15954t5, this.f47100d), m54448a(c15729JjM54905a, c15954t5.f46875i));
            } else {
                int i11 = c15954t5.f46870d;
                EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
                if (i11 == 6145) {
                    C16323i5 c16323i52 = this.f47099c;
                    c16323i52.f47876a.f47966o.m54955a(c15954t5, m54448a(c15729JjM54905a, j12));
                    C16323i5 c16323i53 = this.f47099c;
                    c16323i53.f47876a.f47966o.m54955a(C15954T5.m54249a(c15954t5, this.f47100d), m54448a(c15729JjM54905a, j12));
                }
            }
            this.f47103g = c15729JjM54905a;
            return c15729JjM54905a;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final synchronized void m54453c(C15954T5 c15954t5) {
        try {
            if (this.f47104h == 0) {
                C15729Jj c15729JjM54908b = this.f47101e.m54908b();
                if (c15729JjM54908b != null) {
                    if (c15729JjM54908b.m53933a(c15954t5.f46875i)) {
                        this.f47103g = c15729JjM54908b;
                        this.f47104h = 3;
                    } else {
                        m54451a(c15729JjM54908b, c15954t5);
                    }
                }
                C15729Jj c15729JjM54908b2 = this.f47102f.m54908b();
                if (c15729JjM54908b2 != null) {
                    if (c15729JjM54908b2.m53933a(c15954t5.f46875i)) {
                        this.f47103g = c15729JjM54908b2;
                        this.f47104h = 2;
                    } else {
                        m54451a(c15729JjM54908b2, c15954t5);
                    }
                }
                this.f47103g = null;
                this.f47104h = 1;
            }
            int iM53881a = AbstractC15692I7.m53881a(this.f47104h);
            if (iM53881a == 0) {
                this.f47103g = m54450a(c15954t5);
            } else if (iM53881a == 1) {
                m54451a(this.f47103g, c15954t5);
                this.f47103g = m54450a(c15954t5);
            } else if (iM53881a == 2) {
                C15729Jj c15729Jj = this.f47103g;
                if (c15729Jj != null) {
                    if (c15729Jj.m53933a(c15954t5.f46875i)) {
                        C15729Jj c15729Jj2 = this.f47103g;
                        long j11 = c15954t5.f46875i;
                        c15729Jj2.f46362i = j11;
                        C16137ak c16137ak = c15729Jj2.f46355b;
                        c16137ak.m54587a(C16137ak.f47331d, Long.valueOf(j11));
                        c16137ak.m54589b();
                    } else {
                        m54451a(c15729Jj, c15954t5);
                    }
                }
                this.f47103g = m54450a(c15954t5);
            }
        } finally {
        }
    }

    /* renamed from: a */
    public final C15729Jj m54450a(C15954T5 c15954t5) {
        C16408lf c16408lf = this.f47097a.f47965n;
        if (c16408lf.f46585b) {
            c16408lf.m54080a(4, "Start foreground session");
        }
        long j11 = c15954t5.f46875i;
        AbstractC16292h abstractC16292h = this.f47101e;
        C15753Kj c15753Kj = new C15753Kj(j11, c15954t5.f46876j);
        abstractC16292h.getClass();
        C15729Jj c15729JjM54905a = abstractC16292h.m54905a(c15753Kj);
        this.f47104h = 3;
        this.f47097a.f47968q.m55206b();
        C16323i5 c16323i5 = this.f47099c;
        c16323i5.f47876a.f47966o.m54955a(C15954T5.m54249a(c15954t5, this.f47100d), m54448a(c15729JjM54905a, j11));
        return c15729JjM54905a;
    }

    /* renamed from: a */
    public final void m54451a(C15729Jj c15729Jj, C15954T5 c15954t5) {
        if (c15729Jj.f46360g && c15729Jj.f46357d > 0) {
            C16323i5 c16323i5 = this.f47099c;
            C15954T5 c15954t5M54250a = C15954T5.m54250a(c15954t5, EnumC15935Sa.EVENT_TYPE_ALIVE);
            C16112Zj c16112Zj = new C16112Zj();
            c16112Zj.f47263a = c15729Jj.f46357d;
            c16112Zj.f47266d = c15729Jj.f46356c.f46544a;
            long andIncrement = c15729Jj.f46359f.getAndIncrement();
            C16137ak c16137ak = c15729Jj.f46355b;
            c16137ak.m54587a(C16137ak.f47334g, Long.valueOf(c15729Jj.f46359f.get()));
            c16137ak.m54589b();
            c16112Zj.f47264b = andIncrement;
            c16112Zj.f47265c = TimeUnit.MILLISECONDS.toSeconds(Math.max(c15729Jj.f46362i - c15729Jj.f46358e, c15729Jj.f46363j));
            c16323i5.f47876a.f47966o.m54955a(c15954t5M54250a, c16112Zj);
            if (c15729Jj.f46360g) {
                c15729Jj.f46360g = false;
                C16137ak c16137ak2 = c15729Jj.f46355b;
                c16137ak2.m54587a(C16137ak.f47336i, Boolean.FALSE);
                c16137ak2.m54589b();
            }
        }
        C16408lf c16408lf = this.f47097a.f47965n;
        if (c16408lf.f46585b) {
            int iOrdinal = c15729Jj.f46356c.f46544a.ordinal();
            if (iOrdinal == 0) {
                c16408lf.m54080a(4, "Finish foreground session");
            } else if (iOrdinal == 1) {
                c16408lf.m54080a(4, "Finish background session");
            }
        }
        synchronized (c15729Jj) {
            C16137ak c16137ak3 = c15729Jj.f46355b;
            c16137ak3.getClass();
            c16137ak3.f47339c = new C16031Wa();
            c16137ak3.m54589b();
            c15729Jj.f46361h = null;
        }
    }

    /* renamed from: a */
    public static C16112Zj m54448a(C15729Jj c15729Jj, long j11) {
        C16112Zj c16112Zj = new C16112Zj();
        c16112Zj.f47263a = c15729Jj.f46357d;
        long andIncrement = c15729Jj.f46359f.getAndIncrement();
        C16137ak c16137ak = c15729Jj.f46355b;
        c16137ak.m54587a(C16137ak.f47334g, Long.valueOf(c15729Jj.f46359f.get()));
        c16137ak.m54589b();
        c16112Zj.f47264b = andIncrement;
        C16137ak c16137ak2 = c15729Jj.f46355b;
        long j12 = j11 - c15729Jj.f46358e;
        c15729Jj.f46363j = j12;
        c16137ak2.m54587a(C16137ak.f47332e, Long.valueOf(j12));
        c16112Zj.f47265c = TimeUnit.MILLISECONDS.toSeconds(c15729Jj.f46363j);
        c16112Zj.f47266d = c15729Jj.f46356c.f46544a;
        return c16112Zj;
    }
}
