package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.analyzer.C1466b;
import androidx.constraintlayout.solver.widgets.analyzer.C1469e;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import p319j2.AbstractC17385c;

/* renamed from: androidx.constraintlayout.solver.widgets.d */
/* loaded from: classes.dex */
public class C1481d extends AbstractC17385c {

    /* renamed from: T0 */
    public int f5512T0;

    /* renamed from: U0 */
    public int f5513U0;

    /* renamed from: V0 */
    public int f5514V0;

    /* renamed from: W0 */
    public int f5515W0;

    /* renamed from: O0 */
    public C1466b f5507O0 = new C1466b(this);

    /* renamed from: P0 */
    public C1469e f5508P0 = new C1469e(this);

    /* renamed from: Q0 */
    public C1466b.b f5509Q0 = null;

    /* renamed from: R0 */
    public boolean f5510R0 = false;

    /* renamed from: S0 */
    public C1458c f5511S0 = new C1458c();

    /* renamed from: X0 */
    public int f5516X0 = 0;

    /* renamed from: Y0 */
    public int f5517Y0 = 0;

    /* renamed from: Z0 */
    public C1480c[] f5518Z0 = new C1480c[4];

    /* renamed from: a1 */
    public C1480c[] f5519a1 = new C1480c[4];

    /* renamed from: b1 */
    public boolean f5520b1 = false;

    /* renamed from: c1 */
    public boolean f5521c1 = false;

    /* renamed from: d1 */
    public boolean f5522d1 = false;

    /* renamed from: e1 */
    public int f5523e1 = 0;

    /* renamed from: f1 */
    public int f5524f1 = 0;

    /* renamed from: g1 */
    public int f5525g1 = 257;

    /* renamed from: h1 */
    public boolean f5526h1 = false;

    /* renamed from: i1 */
    public boolean f5527i1 = false;

    /* renamed from: j1 */
    public boolean f5528j1 = false;

    /* renamed from: k1 */
    public int f5529k1 = 0;

    /* renamed from: l1 */
    public WeakReference f5530l1 = null;

    /* renamed from: m1 */
    public WeakReference f5531m1 = null;

    /* renamed from: n1 */
    public WeakReference f5532n1 = null;

    /* renamed from: o1 */
    public WeakReference f5533o1 = null;

    /* renamed from: p1 */
    public C1466b.a f5534p1 = new C1466b.a();

    /* renamed from: F1 */
    public static boolean m6235F1(ConstraintWidget constraintWidget, C1466b.b bVar, C1466b.a aVar, int i11) {
        int i12;
        int i13;
        if (bVar == null) {
            return false;
        }
        aVar.f5434a = constraintWidget.m6043B();
        aVar.f5435b = constraintWidget.m6075R();
        aVar.f5436c = constraintWidget.m6081U();
        aVar.f5437d = constraintWidget.m6142y();
        aVar.f5442i = false;
        aVar.f5443j = i11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f5434a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z11 = dimensionBehaviour == dimensionBehaviour2;
        boolean z12 = aVar.f5435b == dimensionBehaviour2;
        boolean z13 = z11 && constraintWidget.f5345Y > 0.0f;
        boolean z14 = z12 && constraintWidget.f5345Y > 0.0f;
        if (z11 && constraintWidget.m6089Y(0) && constraintWidget.f5377p == 0 && !z13) {
            aVar.f5434a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z12 && constraintWidget.f5379q == 0) {
                aVar.f5434a = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z11 = false;
        }
        if (z12 && constraintWidget.m6089Y(1) && constraintWidget.f5379q == 0 && !z14) {
            aVar.f5435b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z11 && constraintWidget.f5377p == 0) {
                aVar.f5435b = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z12 = false;
        }
        if (constraintWidget.mo6109h0()) {
            aVar.f5434a = ConstraintWidget.DimensionBehaviour.FIXED;
            z11 = false;
        }
        if (constraintWidget.mo6111i0()) {
            aVar.f5435b = ConstraintWidget.DimensionBehaviour.FIXED;
            z12 = false;
        }
        if (z13) {
            if (constraintWidget.f5381r[0] == 4) {
                aVar.f5434a = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z12) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = aVar.f5435b;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i13 = aVar.f5437d;
                } else {
                    aVar.f5434a = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.mo6180b(constraintWidget, aVar);
                    i13 = aVar.f5439f;
                }
                aVar.f5434a = dimensionBehaviour4;
                int i14 = constraintWidget.f5346Z;
                if (i14 == 0 || i14 == -1) {
                    aVar.f5436c = (int) (constraintWidget.m6138w() * i13);
                } else {
                    aVar.f5436c = (int) (constraintWidget.m6138w() / i13);
                }
            }
        }
        if (z14) {
            if (constraintWidget.f5381r[1] == 4) {
                aVar.f5435b = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z11) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = aVar.f5434a;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i12 = aVar.f5436c;
                } else {
                    aVar.f5435b = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    bVar.mo6180b(constraintWidget, aVar);
                    i12 = aVar.f5438e;
                }
                aVar.f5435b = dimensionBehaviour6;
                int i15 = constraintWidget.f5346Z;
                if (i15 == 0 || i15 == -1) {
                    aVar.f5437d = (int) (i12 / constraintWidget.m6138w());
                } else {
                    aVar.f5437d = (int) (i12 * constraintWidget.m6138w());
                }
            }
        }
        bVar.mo6180b(constraintWidget, aVar);
        constraintWidget.m6090Y0(aVar.f5438e);
        constraintWidget.m6145z0(aVar.f5439f);
        constraintWidget.m6143y0(aVar.f5441h);
        constraintWidget.m6123o0(aVar.f5440g);
        aVar.f5443j = C1466b.a.f5431k;
        return aVar.f5442i;
    }

    /* renamed from: A1 */
    public void m6236A1() {
        this.f5508P0.m6194k();
    }

    /* renamed from: B1 */
    public boolean m6237B1() {
        return this.f5528j1;
    }

    /* renamed from: C1 */
    public boolean m6238C1() {
        return this.f5510R0;
    }

    /* renamed from: D1 */
    public boolean m6239D1() {
        return this.f5527i1;
    }

    /* renamed from: E1 */
    public long m6240E1(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this.f5512T0 = i18;
        this.f5513U0 = i19;
        return this.f5507O0.m6177d(this, i11, i18, i19, i12, i13, i14, i15, i16, i17);
    }

    /* renamed from: G1 */
    public boolean m6241G1(int i11) {
        return (this.f5525g1 & i11) == i11;
    }

    /* renamed from: H1 */
    public final void m6242H1() {
        this.f5516X0 = 0;
        this.f5517Y0 = 0;
    }

    /* renamed from: I1 */
    public void m6243I1(C1466b.b bVar) {
        this.f5509Q0 = bVar;
        this.f5508P0.m6197n(bVar);
    }

    /* renamed from: J1 */
    public void m6244J1(int i11) {
        this.f5525g1 = i11;
        C1458c.f5248r = m6241G1(512);
    }

    /* renamed from: K1 */
    public void m6245K1(boolean z11) {
        this.f5510R0 = z11;
    }

    /* renamed from: L1 */
    public void m6246L1(C1458c c1458c, boolean[] zArr) {
        zArr[2] = false;
        boolean zM6241G1 = m6241G1(64);
        mo6101d1(c1458c, zM6241G1);
        int size = this.f50352N0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((ConstraintWidget) this.f50352N0.get(i11)).mo6101d1(c1458c, zM6241G1);
        }
    }

    /* renamed from: M1 */
    public void m6247M1() {
        this.f5507O0.m6178e(this);
    }

    @Override // androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: c1 */
    public void mo6098c1(boolean z11, boolean z12) {
        super.mo6098c1(z11, z12);
        int size = this.f50352N0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((ConstraintWidget) this.f50352N0.get(i11)).mo6098c1(z11, z12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0307 A[PHI: r0 r13
  0x0307: PHI (r0v20 boolean) = (r0v19 boolean), (r0v22 boolean), (r0v22 boolean), (r0v22 boolean) binds: [B:148:0x02c9, B:157:0x02ef, B:158:0x02f1, B:160:0x02f7] A[DONT_GENERATE, DONT_INLINE]
  0x0307: PHI (r13v9 boolean) = (r13v8 boolean), (r13v11 boolean), (r13v11 boolean), (r13v11 boolean) binds: [B:148:0x02c9, B:157:0x02ef, B:158:0x02f1, B:160:0x02f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v14 */
    @Override // p319j2.AbstractC17385c
    /* renamed from: f1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6248f1() {
        /*
            Method dump skipped, instructions count: 806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.C1481d.mo6248f1():void");
    }

    /* renamed from: i1 */
    public void m6249i1(ConstraintWidget constraintWidget, int i11) {
        if (i11 == 0) {
            m6251k1(constraintWidget);
        } else if (i11 == 1) {
            m6256p1(constraintWidget);
        }
    }

    /* renamed from: j1 */
    public boolean m6250j1(C1458c c1458c) {
        C1481d c1481d;
        C1458c c1458c2;
        boolean zM6241G1 = m6241G1(64);
        mo6106g(c1458c, zM6241G1);
        int size = this.f50352N0.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f50352N0.get(i11);
            constraintWidget.m6054G0(0, false);
            constraintWidget.m6054G0(1, false);
            if (constraintWidget instanceof C1463a) {
                z11 = true;
            }
        }
        if (z11) {
            for (int i12 = 0; i12 < size; i12++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.f50352N0.get(i12);
                if (constraintWidget2 instanceof C1463a) {
                    ((C1463a) constraintWidget2).m6151l1();
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) this.f50352N0.get(i13);
            if (constraintWidget3.m6104f()) {
                constraintWidget3.mo6106g(c1458c, zM6241G1);
            }
        }
        if (C1458c.f5248r) {
            HashSet hashSet = new HashSet();
            for (int i14 = 0; i14 < size; i14++) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) this.f50352N0.get(i14);
                if (!constraintWidget4.m6104f()) {
                    hashSet.add(constraintWidget4);
                }
            }
            c1481d = this;
            c1458c2 = c1458c;
            c1481d.m6102e(this, c1458c2, hashSet, m6043B() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget5 = (ConstraintWidget) it.next();
                AbstractC1484g.m6333a(this, c1458c2, constraintWidget5);
                constraintWidget5.mo6106g(c1458c2, zM6241G1);
            }
        } else {
            c1481d = this;
            c1458c2 = c1458c;
            for (int i15 = 0; i15 < size; i15++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) c1481d.f50352N0.get(i15);
                if (constraintWidget6 instanceof C1481d) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f5341U;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.m6048D0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.m6082U0(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.mo6106g(c1458c2, zM6241G1);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.m6048D0(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.m6082U0(dimensionBehaviour2);
                    }
                } else {
                    AbstractC1484g.m6333a(this, c1458c2, constraintWidget6);
                    if (!constraintWidget6.m6104f()) {
                        constraintWidget6.mo6106g(c1458c2, zM6241G1);
                    }
                }
            }
        }
        if (c1481d.f5516X0 > 0) {
            AbstractC1479b.m6231b(this, c1458c2, null, 0);
        }
        if (c1481d.f5517Y0 > 0) {
            AbstractC1479b.m6231b(this, c1458c2, null, 1);
        }
        return true;
    }

    @Override // p319j2.AbstractC17385c, androidx.constraintlayout.solver.widgets.ConstraintWidget
    /* renamed from: k0 */
    public void mo6115k0() {
        this.f5511S0.m5979D();
        this.f5512T0 = 0;
        this.f5514V0 = 0;
        this.f5513U0 = 0;
        this.f5515W0 = 0;
        this.f5526h1 = false;
        super.mo6115k0();
    }

    /* renamed from: k1 */
    public final void m6251k1(ConstraintWidget constraintWidget) {
        int i11 = this.f5516X0 + 1;
        C1480c[] c1480cArr = this.f5519a1;
        if (i11 >= c1480cArr.length) {
            this.f5519a1 = (C1480c[]) Arrays.copyOf(c1480cArr, c1480cArr.length * 2);
        }
        this.f5519a1[this.f5516X0] = new C1480c(constraintWidget, 0, m6238C1());
        this.f5516X0++;
    }

    /* renamed from: l1 */
    public void m6252l1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f5533o1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m6024e() > ((ConstraintAnchor) this.f5533o1.get()).m6024e()) {
            this.f5533o1 = new WeakReference(constraintAnchor);
        }
    }

    /* renamed from: m1 */
    public void m6253m1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f5531m1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m6024e() > ((ConstraintAnchor) this.f5531m1.get()).m6024e()) {
            this.f5531m1 = new WeakReference(constraintAnchor);
        }
    }

    /* renamed from: n1 */
    public final void m6254n1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f5511S0.m5987h(solverVariable, this.f5511S0.m5996q(constraintAnchor), 0, 5);
    }

    /* renamed from: o1 */
    public final void m6255o1(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f5511S0.m5987h(this.f5511S0.m5996q(constraintAnchor), solverVariable, 0, 5);
    }

    /* renamed from: p1 */
    public final void m6256p1(ConstraintWidget constraintWidget) {
        int i11 = this.f5517Y0 + 1;
        C1480c[] c1480cArr = this.f5518Z0;
        if (i11 >= c1480cArr.length) {
            this.f5518Z0 = (C1480c[]) Arrays.copyOf(c1480cArr, c1480cArr.length * 2);
        }
        this.f5518Z0[this.f5517Y0] = new C1480c(constraintWidget, 1, m6238C1());
        this.f5517Y0++;
    }

    /* renamed from: q1 */
    public void m6257q1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f5532n1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m6024e() > ((ConstraintAnchor) this.f5532n1.get()).m6024e()) {
            this.f5532n1 = new WeakReference(constraintAnchor);
        }
    }

    /* renamed from: r1 */
    public void m6258r1(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f5530l1;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m6024e() > ((ConstraintAnchor) this.f5530l1.get()).m6024e()) {
            this.f5530l1 = new WeakReference(constraintAnchor);
        }
    }

    /* renamed from: s1 */
    public boolean m6259s1(boolean z11) {
        return this.f5508P0.m6189f(z11);
    }

    /* renamed from: t1 */
    public boolean m6260t1(boolean z11) {
        return this.f5508P0.m6190g(z11);
    }

    /* renamed from: u1 */
    public boolean m6261u1(boolean z11, int i11) {
        return this.f5508P0.m6191h(z11, i11);
    }

    /* renamed from: v1 */
    public C1466b.b m6262v1() {
        return this.f5509Q0;
    }

    /* renamed from: w1 */
    public int m6263w1() {
        return this.f5525g1;
    }

    /* renamed from: x1 */
    public C1458c m6264x1() {
        return this.f5511S0;
    }

    /* renamed from: y1 */
    public boolean m6265y1() {
        return false;
    }

    /* renamed from: z1 */
    public void m6266z1() {
        this.f5508P0.m6193j();
    }
}
