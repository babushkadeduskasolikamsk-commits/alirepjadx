package androidx.constraintlayout.solver;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;
import p286i2.AbstractC15292b;
import p286i2.C15291a;

/* renamed from: androidx.constraintlayout.solver.c */
/* loaded from: classes.dex */
public class C1458c {

    /* renamed from: r */
    public static boolean f5248r = false;

    /* renamed from: s */
    public static boolean f5249s = true;

    /* renamed from: t */
    public static boolean f5250t = true;

    /* renamed from: u */
    public static boolean f5251u = true;

    /* renamed from: v */
    public static boolean f5252v = false;

    /* renamed from: w */
    public static int f5253w = 1000;

    /* renamed from: x */
    public static long f5254x;

    /* renamed from: y */
    public static long f5255y;

    /* renamed from: d */
    public a f5259d;

    /* renamed from: g */
    public C1457b[] f5262g;

    /* renamed from: n */
    public final C15291a f5269n;

    /* renamed from: q */
    public a f5272q;

    /* renamed from: a */
    public boolean f5256a = false;

    /* renamed from: b */
    public int f5257b = 0;

    /* renamed from: c */
    public HashMap f5258c = null;

    /* renamed from: e */
    public int f5260e = 32;

    /* renamed from: f */
    public int f5261f = 32;

    /* renamed from: h */
    public boolean f5263h = false;

    /* renamed from: i */
    public boolean f5264i = false;

    /* renamed from: j */
    public boolean[] f5265j = new boolean[32];

    /* renamed from: k */
    public int f5266k = 1;

    /* renamed from: l */
    public int f5267l = 0;

    /* renamed from: m */
    public int f5268m = 32;

    /* renamed from: o */
    public SolverVariable[] f5270o = new SolverVariable[f5253w];

    /* renamed from: p */
    public int f5271p = 0;

    /* renamed from: androidx.constraintlayout.solver.c$a */
    public interface a {
        /* renamed from: a */
        void mo5948a(a aVar);

        /* renamed from: b */
        void mo5949b(SolverVariable solverVariable);

        /* renamed from: c */
        SolverVariable mo5950c(C1458c c1458c, boolean[] zArr);

        void clear();

        SolverVariable getKey();

        boolean isEmpty();
    }

    /* renamed from: androidx.constraintlayout.solver.c$b */
    /* loaded from: classes3.dex */
    public class b extends C1457b {
        public b(C15291a c15291a) {
            this.f5246e = new C1460e(this, c15291a);
        }
    }

    public C1458c() {
        this.f5262g = null;
        this.f5262g = new C1457b[32];
        m5978C();
        C15291a c15291a = new C15291a();
        this.f5269n = c15291a;
        this.f5259d = new C1459d(c15291a);
        if (f5252v) {
            this.f5272q = new b(c15291a);
        } else {
            this.f5272q = new C1457b(c15291a);
        }
    }

    /* renamed from: s */
    public static C1457b m5974s(C1458c c1458c, SolverVariable solverVariable, SolverVariable solverVariable2, float f11) {
        return c1458c.m5997r().m5957j(solverVariable, solverVariable2, f11);
    }

    /* renamed from: w */
    public static AbstractC15292b m5975w() {
        return null;
    }

    /* renamed from: A */
    public void m5976A(a aVar) {
        m5999u(aVar);
        m5977B(aVar, false);
        m5993n();
    }

    /* renamed from: B */
    public final int m5977B(a aVar, boolean z11) {
        for (int i11 = 0; i11 < this.f5266k; i11++) {
            this.f5265j[i11] = false;
        }
        boolean z12 = false;
        int i12 = 0;
        while (!z12) {
            i12++;
            if (i12 < this.f5266k * 2) {
                if (aVar.getKey() != null) {
                    this.f5265j[aVar.getKey().f5215c] = true;
                }
                SolverVariable solverVariableMo5950c = aVar.mo5950c(this, this.f5265j);
                if (solverVariableMo5950c != null) {
                    boolean[] zArr = this.f5265j;
                    int i13 = solverVariableMo5950c.f5215c;
                    if (!zArr[i13]) {
                        zArr[i13] = true;
                    }
                }
                if (solverVariableMo5950c != null) {
                    float f11 = Float.MAX_VALUE;
                    int i14 = -1;
                    for (int i15 = 0; i15 < this.f5267l; i15++) {
                        C1457b c1457b = this.f5262g[i15];
                        if (c1457b.f5242a.f5222j != SolverVariable.Type.UNRESTRICTED && !c1457b.f5247f && c1457b.m5967t(solverVariableMo5950c)) {
                            float fMo5936d = c1457b.f5246e.mo5936d(solverVariableMo5950c);
                            if (fMo5936d < 0.0f) {
                                float f12 = (-c1457b.f5243b) / fMo5936d;
                                if (f12 < f11) {
                                    i14 = i15;
                                    f11 = f12;
                                }
                            }
                        }
                    }
                    if (i14 > -1) {
                        C1457b c1457b2 = this.f5262g[i14];
                        c1457b2.f5242a.f5216d = -1;
                        c1457b2.m5971x(solverVariableMo5950c);
                        SolverVariable solverVariable = c1457b2.f5242a;
                        solverVariable.f5216d = i14;
                        solverVariable.m5932g(this, c1457b2);
                    }
                } else {
                    z12 = true;
                }
            }
            return i12;
        }
        return i12;
    }

    /* renamed from: C */
    public final void m5978C() {
        int i11 = 0;
        if (f5252v) {
            while (i11 < this.f5267l) {
                C1457b c1457b = this.f5262g[i11];
                if (c1457b != null) {
                    this.f5269n.f45231a.mo53206a(c1457b);
                }
                this.f5262g[i11] = null;
                i11++;
            }
            return;
        }
        while (i11 < this.f5267l) {
            C1457b c1457b2 = this.f5262g[i11];
            if (c1457b2 != null) {
                this.f5269n.f45232b.mo53206a(c1457b2);
            }
            this.f5262g[i11] = null;
            i11++;
        }
    }

    /* renamed from: D */
    public void m5979D() {
        C15291a c15291a;
        int i11 = 0;
        while (true) {
            c15291a = this.f5269n;
            SolverVariable[] solverVariableArr = c15291a.f45234d;
            if (i11 >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i11];
            if (solverVariable != null) {
                solverVariable.m5929d();
            }
            i11++;
        }
        c15291a.f45233c.mo53208c(this.f5270o, this.f5271p);
        this.f5271p = 0;
        Arrays.fill(this.f5269n.f45234d, (Object) null);
        HashMap map = this.f5258c;
        if (map != null) {
            map.clear();
        }
        this.f5257b = 0;
        this.f5259d.clear();
        this.f5266k = 1;
        for (int i12 = 0; i12 < this.f5267l; i12++) {
            C1457b c1457b = this.f5262g[i12];
            if (c1457b != null) {
                c1457b.f5244c = false;
            }
        }
        m5978C();
        this.f5267l = 0;
        if (f5252v) {
            this.f5272q = new b(this.f5269n);
        } else {
            this.f5272q = new C1457b(this.f5269n);
        }
    }

    /* renamed from: a */
    public final SolverVariable m5980a(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f5269n.f45233c.mo53207b();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.m5931f(type, str);
        } else {
            solverVariable.m5929d();
            solverVariable.m5931f(type, str);
        }
        int i11 = this.f5271p;
        int i12 = f5253w;
        if (i11 >= i12) {
            int i13 = i12 * 2;
            f5253w = i13;
            this.f5270o = (SolverVariable[]) Arrays.copyOf(this.f5270o, i13);
        }
        SolverVariable[] solverVariableArr = this.f5270o;
        int i14 = this.f5271p;
        this.f5271p = i14 + 1;
        solverVariableArr[i14] = solverVariable;
        return solverVariable;
    }

    /* renamed from: b */
    public void m5981b(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f11, int i11) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable solverVariableM5996q = m5996q(constraintWidget.mo6124p(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable solverVariableM5996q2 = m5996q(constraintWidget.mo6124p(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable solverVariableM5996q3 = m5996q(constraintWidget.mo6124p(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable solverVariableM5996q4 = m5996q(constraintWidget.mo6124p(type4));
        SolverVariable solverVariableM5996q5 = m5996q(constraintWidget2.mo6124p(type));
        SolverVariable solverVariableM5996q6 = m5996q(constraintWidget2.mo6124p(type2));
        SolverVariable solverVariableM5996q7 = m5996q(constraintWidget2.mo6124p(type3));
        SolverVariable solverVariableM5996q8 = m5996q(constraintWidget2.mo6124p(type4));
        C1457b c1457bM5997r = m5997r();
        double d11 = f11;
        double d12 = i11;
        c1457bM5997r.m5964q(solverVariableM5996q2, solverVariableM5996q4, solverVariableM5996q6, solverVariableM5996q8, (float) (Math.sin(d11) * d12));
        m5983d(c1457bM5997r);
        C1457b c1457bM5997r2 = m5997r();
        c1457bM5997r2.m5964q(solverVariableM5996q, solverVariableM5996q3, solverVariableM5996q5, solverVariableM5996q7, (float) (Math.cos(d11) * d12));
        m5983d(c1457bM5997r2);
    }

    /* renamed from: c */
    public void m5982c(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, float f11, SolverVariable solverVariable3, SolverVariable solverVariable4, int i12, int i13) {
        C1457b c1457bM5997r = m5997r();
        c1457bM5997r.m5955h(solverVariable, solverVariable2, i11, f11, solverVariable3, solverVariable4, i12);
        if (i13 != 8) {
            c1457bM5997r.m5951d(this, i13);
        }
        m5983d(c1457bM5997r);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5983d(androidx.constraintlayout.solver.C1457b r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L4
            goto L8a
        L4:
            int r0 = r5.f5267l
            r1 = 1
            int r0 = r0 + r1
            int r2 = r5.f5268m
            if (r0 >= r2) goto L13
            int r0 = r5.f5266k
            int r0 = r0 + r1
            int r2 = r5.f5261f
            if (r0 < r2) goto L16
        L13:
            r5.m6002y()
        L16:
            boolean r0 = r6.f5247f
            r2 = 0
            if (r0 != 0) goto L85
            r6.m5947D(r5)
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L25
            goto L8a
        L25:
            r6.m5965r()
            boolean r0 = r6.m5953f(r5)
            if (r0 == 0) goto L7c
            androidx.constraintlayout.solver.SolverVariable r0 = r5.m5995p()
            r6.f5242a = r0
            int r3 = r5.f5267l
            r5.m5991l(r6)
            int r4 = r5.f5267l
            int r3 = r3 + r1
            if (r4 != r3) goto L7c
            androidx.constraintlayout.solver.c$a r2 = r5.f5272q
            r2.mo5948a(r6)
            androidx.constraintlayout.solver.c$a r2 = r5.f5272q
            r5.m5977B(r2, r1)
            int r2 = r0.f5216d
            r3 = -1
            if (r2 != r3) goto L7d
            androidx.constraintlayout.solver.SolverVariable r2 = r6.f5242a
            if (r2 != r0) goto L5a
            androidx.constraintlayout.solver.SolverVariable r0 = r6.m5969v(r0)
            if (r0 == 0) goto L5a
            r6.m5971x(r0)
        L5a:
            boolean r0 = r6.f5247f
            if (r0 != 0) goto L63
            androidx.constraintlayout.solver.SolverVariable r0 = r6.f5242a
            r0.m5932g(r5, r6)
        L63:
            boolean r0 = androidx.constraintlayout.solver.C1458c.f5252v
            if (r0 == 0) goto L6f
            i2.a r0 = r5.f5269n
            i2.c r0 = r0.f45231a
            r0.mo53206a(r6)
            goto L76
        L6f:
            i2.a r0 = r5.f5269n
            i2.c r0 = r0.f45232b
            r0.mo53206a(r6)
        L76:
            int r0 = r5.f5267l
            int r0 = r0 - r1
            r5.f5267l = r0
            goto L7d
        L7c:
            r1 = 0
        L7d:
            boolean r0 = r6.m5966s()
            if (r0 != 0) goto L84
            goto L8a
        L84:
            r2 = r1
        L85:
            if (r2 != 0) goto L8a
            r5.m5991l(r6)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.C1458c.m5983d(androidx.constraintlayout.solver.b):void");
    }

    /* renamed from: e */
    public C1457b m5984e(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, int i12) {
        if (f5249s && i12 == 8 && solverVariable2.f5219g && solverVariable.f5216d == -1) {
            solverVariable.m5930e(this, solverVariable2.f5218f + i11);
            return null;
        }
        C1457b c1457bM5997r = m5997r();
        c1457bM5997r.m5961n(solverVariable, solverVariable2, i11);
        if (i12 != 8) {
            c1457bM5997r.m5951d(this, i12);
        }
        m5983d(c1457bM5997r);
        return c1457bM5997r;
    }

    /* renamed from: f */
    public void m5985f(SolverVariable solverVariable, int i11) {
        if (f5249s && solverVariable.f5216d == -1) {
            float f11 = i11;
            solverVariable.m5930e(this, f11);
            for (int i12 = 0; i12 < this.f5257b + 1; i12++) {
                SolverVariable solverVariable2 = this.f5269n.f45234d[i12];
                if (solverVariable2 != null && solverVariable2.f5226n && solverVariable2.f5227o == solverVariable.f5215c) {
                    solverVariable2.m5930e(this, solverVariable2.f5228p + f11);
                }
            }
            return;
        }
        int i13 = solverVariable.f5216d;
        if (i13 == -1) {
            C1457b c1457bM5997r = m5997r();
            c1457bM5997r.m5956i(solverVariable, i11);
            m5983d(c1457bM5997r);
            return;
        }
        C1457b c1457b = this.f5262g[i13];
        if (c1457b.f5247f) {
            c1457b.f5243b = i11;
            return;
        }
        if (c1457b.f5246e.mo5940h() == 0) {
            c1457b.f5247f = true;
            c1457b.f5243b = i11;
        } else {
            C1457b c1457bM5997r2 = m5997r();
            c1457bM5997r2.m5960m(solverVariable, i11);
            m5983d(c1457bM5997r2);
        }
    }

    /* renamed from: g */
    public void m5986g(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, boolean z11) {
        C1457b c1457bM5997r = m5997r();
        SolverVariable solverVariableM5998t = m5998t();
        solverVariableM5998t.f5217e = 0;
        c1457bM5997r.m5962o(solverVariable, solverVariable2, solverVariableM5998t, i11);
        m5983d(c1457bM5997r);
    }

    /* renamed from: h */
    public void m5987h(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, int i12) {
        C1457b c1457bM5997r = m5997r();
        SolverVariable solverVariableM5998t = m5998t();
        solverVariableM5998t.f5217e = 0;
        c1457bM5997r.m5962o(solverVariable, solverVariable2, solverVariableM5998t, i11);
        if (i12 != 8) {
            m5992m(c1457bM5997r, (int) (c1457bM5997r.f5246e.mo5936d(solverVariableM5998t) * (-1.0f)), i12);
        }
        m5983d(c1457bM5997r);
    }

    /* renamed from: i */
    public void m5988i(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, boolean z11) {
        C1457b c1457bM5997r = m5997r();
        SolverVariable solverVariableM5998t = m5998t();
        solverVariableM5998t.f5217e = 0;
        c1457bM5997r.m5963p(solverVariable, solverVariable2, solverVariableM5998t, i11);
        m5983d(c1457bM5997r);
    }

    /* renamed from: j */
    public void m5989j(SolverVariable solverVariable, SolverVariable solverVariable2, int i11, int i12) {
        C1457b c1457bM5997r = m5997r();
        SolverVariable solverVariableM5998t = m5998t();
        solverVariableM5998t.f5217e = 0;
        c1457bM5997r.m5963p(solverVariable, solverVariable2, solverVariableM5998t, i11);
        if (i12 != 8) {
            m5992m(c1457bM5997r, (int) (c1457bM5997r.f5246e.mo5936d(solverVariableM5998t) * (-1.0f)), i12);
        }
        m5983d(c1457bM5997r);
    }

    /* renamed from: k */
    public void m5990k(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f11, int i11) {
        C1457b c1457bM5997r = m5997r();
        c1457bM5997r.m5958k(solverVariable, solverVariable2, solverVariable3, solverVariable4, f11);
        if (i11 != 8) {
            c1457bM5997r.m5951d(this, i11);
        }
        m5983d(c1457bM5997r);
    }

    /* renamed from: l */
    public final void m5991l(C1457b c1457b) {
        int i11;
        if (f5250t && c1457b.f5247f) {
            c1457b.f5242a.m5930e(this, c1457b.f5243b);
        } else {
            C1457b[] c1457bArr = this.f5262g;
            int i12 = this.f5267l;
            c1457bArr[i12] = c1457b;
            SolverVariable solverVariable = c1457b.f5242a;
            solverVariable.f5216d = i12;
            this.f5267l = i12 + 1;
            solverVariable.m5932g(this, c1457b);
        }
        if (f5250t && this.f5256a) {
            int i13 = 0;
            while (i13 < this.f5267l) {
                if (this.f5262g[i13] == null) {
                    System.out.println("WTF");
                }
                C1457b c1457b2 = this.f5262g[i13];
                if (c1457b2 != null && c1457b2.f5247f) {
                    c1457b2.f5242a.m5930e(this, c1457b2.f5243b);
                    if (f5252v) {
                        this.f5269n.f45231a.mo53206a(c1457b2);
                    } else {
                        this.f5269n.f45232b.mo53206a(c1457b2);
                    }
                    this.f5262g[i13] = null;
                    int i14 = i13 + 1;
                    int i15 = i14;
                    while (true) {
                        i11 = this.f5267l;
                        if (i14 >= i11) {
                            break;
                        }
                        C1457b[] c1457bArr2 = this.f5262g;
                        int i16 = i14 - 1;
                        C1457b c1457b3 = c1457bArr2[i14];
                        c1457bArr2[i16] = c1457b3;
                        SolverVariable solverVariable2 = c1457b3.f5242a;
                        if (solverVariable2.f5216d == i14) {
                            solverVariable2.f5216d = i16;
                        }
                        i15 = i14;
                        i14++;
                    }
                    if (i15 < i11) {
                        this.f5262g[i15] = null;
                    }
                    this.f5267l = i11 - 1;
                    i13--;
                }
                i13++;
            }
            this.f5256a = false;
        }
    }

    /* renamed from: m */
    public void m5992m(C1457b c1457b, int i11, int i12) {
        c1457b.m5952e(m5994o(i12, null), i11);
    }

    /* renamed from: n */
    public final void m5993n() {
        for (int i11 = 0; i11 < this.f5267l; i11++) {
            C1457b c1457b = this.f5262g[i11];
            c1457b.f5242a.f5218f = c1457b.f5243b;
        }
    }

    /* renamed from: o */
    public SolverVariable m5994o(int i11, String str) {
        if (this.f5266k + 1 >= this.f5261f) {
            m6002y();
        }
        SolverVariable solverVariableM5980a = m5980a(SolverVariable.Type.ERROR, str);
        int i12 = this.f5257b + 1;
        this.f5257b = i12;
        this.f5266k++;
        solverVariableM5980a.f5215c = i12;
        solverVariableM5980a.f5217e = i11;
        this.f5269n.f45234d[i12] = solverVariableM5980a;
        this.f5259d.mo5949b(solverVariableM5980a);
        return solverVariableM5980a;
    }

    /* renamed from: p */
    public SolverVariable m5995p() {
        if (this.f5266k + 1 >= this.f5261f) {
            m6002y();
        }
        SolverVariable solverVariableM5980a = m5980a(SolverVariable.Type.SLACK, null);
        int i11 = this.f5257b + 1;
        this.f5257b = i11;
        this.f5266k++;
        solverVariableM5980a.f5215c = i11;
        this.f5269n.f45234d[i11] = solverVariableM5980a;
        return solverVariableM5980a;
    }

    /* renamed from: q */
    public SolverVariable m5996q(Object obj) {
        SolverVariable solverVariableM6028i = null;
        if (obj == null) {
            return null;
        }
        if (this.f5266k + 1 >= this.f5261f) {
            m6002y();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariableM6028i = constraintAnchor.m6028i();
            if (solverVariableM6028i == null) {
                constraintAnchor.m6038s(this.f5269n);
                solverVariableM6028i = constraintAnchor.m6028i();
            }
            int i11 = solverVariableM6028i.f5215c;
            if (i11 != -1 && i11 <= this.f5257b && this.f5269n.f45234d[i11] != null) {
                return solverVariableM6028i;
            }
            if (i11 != -1) {
                solverVariableM6028i.m5929d();
            }
            int i12 = this.f5257b + 1;
            this.f5257b = i12;
            this.f5266k++;
            solverVariableM6028i.f5215c = i12;
            solverVariableM6028i.f5222j = SolverVariable.Type.UNRESTRICTED;
            this.f5269n.f45234d[i12] = solverVariableM6028i;
        }
        return solverVariableM6028i;
    }

    /* renamed from: r */
    public C1457b m5997r() {
        C1457b c1457b;
        if (f5252v) {
            c1457b = (C1457b) this.f5269n.f45231a.mo53207b();
            if (c1457b == null) {
                c1457b = new b(this.f5269n);
                f5255y++;
            } else {
                c1457b.m5972y();
            }
        } else {
            c1457b = (C1457b) this.f5269n.f45232b.mo53207b();
            if (c1457b == null) {
                c1457b = new C1457b(this.f5269n);
                f5254x++;
            } else {
                c1457b.m5972y();
            }
        }
        SolverVariable.m5926b();
        return c1457b;
    }

    /* renamed from: t */
    public SolverVariable m5998t() {
        if (this.f5266k + 1 >= this.f5261f) {
            m6002y();
        }
        SolverVariable solverVariableM5980a = m5980a(SolverVariable.Type.SLACK, null);
        int i11 = this.f5257b + 1;
        this.f5257b = i11;
        this.f5266k++;
        solverVariableM5980a.f5215c = i11;
        this.f5269n.f45234d[i11] = solverVariableM5980a;
        return solverVariableM5980a;
    }

    /* renamed from: u */
    public final int m5999u(a aVar) {
        for (int i11 = 0; i11 < this.f5267l; i11++) {
            C1457b c1457b = this.f5262g[i11];
            if (c1457b.f5242a.f5222j != SolverVariable.Type.UNRESTRICTED) {
                float f11 = 0.0f;
                if (c1457b.f5243b < 0.0f) {
                    boolean z11 = false;
                    int i12 = 0;
                    while (!z11) {
                        i12++;
                        float f12 = Float.MAX_VALUE;
                        int i13 = 0;
                        int i14 = -1;
                        int i15 = -1;
                        int i16 = 0;
                        while (true) {
                            if (i13 >= this.f5267l) {
                                break;
                            }
                            C1457b c1457b2 = this.f5262g[i13];
                            if (c1457b2.f5242a.f5222j != SolverVariable.Type.UNRESTRICTED && !c1457b2.f5247f && c1457b2.f5243b < f11) {
                                if (f5251u) {
                                    int iMo5940h = c1457b2.f5246e.mo5940h();
                                    int i17 = 0;
                                    while (i17 < iMo5940h) {
                                        SolverVariable solverVariableMo5933a = c1457b2.f5246e.mo5933a(i17);
                                        float fMo5936d = c1457b2.f5246e.mo5936d(solverVariableMo5933a);
                                        if (fMo5936d > f11) {
                                            for (int i18 = 0; i18 < 9; i18++) {
                                                float f13 = solverVariableMo5933a.f5220h[i18] / fMo5936d;
                                                if ((f13 < f12 && i18 == i16) || i18 > i16) {
                                                    i16 = i18;
                                                    i15 = solverVariableMo5933a.f5215c;
                                                    i14 = i13;
                                                    f12 = f13;
                                                }
                                            }
                                        }
                                        i17++;
                                        f11 = 0.0f;
                                    }
                                } else {
                                    for (int i19 = 1; i19 < this.f5266k; i19++) {
                                        SolverVariable solverVariable = this.f5269n.f45234d[i19];
                                        float fMo5936d2 = c1457b2.f5246e.mo5936d(solverVariable);
                                        if (fMo5936d2 > 0.0f) {
                                            for (int i21 = 0; i21 < 9; i21++) {
                                                float f14 = solverVariable.f5220h[i21] / fMo5936d2;
                                                if ((f14 < f12 && i21 == i16) || i21 > i16) {
                                                    i16 = i21;
                                                    i14 = i13;
                                                    i15 = i19;
                                                    f12 = f14;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i13++;
                            f11 = 0.0f;
                        }
                        if (i14 != -1) {
                            C1457b c1457b3 = this.f5262g[i14];
                            c1457b3.f5242a.f5216d = -1;
                            c1457b3.m5971x(this.f5269n.f45234d[i15]);
                            SolverVariable solverVariable2 = c1457b3.f5242a;
                            solverVariable2.f5216d = i14;
                            solverVariable2.m5932g(this, c1457b3);
                        } else {
                            z11 = true;
                        }
                        if (i12 > this.f5266k / 2) {
                            z11 = true;
                        }
                        f11 = 0.0f;
                    }
                    return i12;
                }
            }
        }
        return 0;
    }

    /* renamed from: v */
    public C15291a m6000v() {
        return this.f5269n;
    }

    /* renamed from: x */
    public int m6001x(Object obj) {
        SolverVariable solverVariableM6028i = ((ConstraintAnchor) obj).m6028i();
        if (solverVariableM6028i != null) {
            return (int) (solverVariableM6028i.f5218f + 0.5f);
        }
        return 0;
    }

    /* renamed from: y */
    public final void m6002y() {
        int i11 = this.f5260e * 2;
        this.f5260e = i11;
        this.f5262g = (C1457b[]) Arrays.copyOf(this.f5262g, i11);
        C15291a c15291a = this.f5269n;
        c15291a.f45234d = (SolverVariable[]) Arrays.copyOf(c15291a.f45234d, this.f5260e);
        int i12 = this.f5260e;
        this.f5265j = new boolean[i12];
        this.f5261f = i12;
        this.f5268m = i12;
    }

    /* renamed from: z */
    public void m6003z() {
        if (this.f5259d.isEmpty()) {
            m5993n();
            return;
        }
        if (!this.f5263h && !this.f5264i) {
            m5976A(this.f5259d);
            return;
        }
        for (int i11 = 0; i11 < this.f5267l; i11++) {
            if (!this.f5262g[i11].f5247f) {
                m5976A(this.f5259d);
                return;
            }
        }
        m5993n();
    }
}
