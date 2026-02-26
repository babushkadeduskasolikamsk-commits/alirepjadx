package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.widgets.AbstractC1484g;
import androidx.constraintlayout.solver.widgets.AbstractC1485h;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import p319j2.InterfaceC17383a;

/* renamed from: androidx.constraintlayout.solver.widgets.analyzer.b */
/* loaded from: classes.dex */
public class C1466b {

    /* renamed from: a */
    public final ArrayList f5428a = new ArrayList();

    /* renamed from: b */
    public a f5429b = new a();

    /* renamed from: c */
    public C1481d f5430c;

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.b$a */
    public static class a {

        /* renamed from: k */
        public static int f5431k = 0;

        /* renamed from: l */
        public static int f5432l = 1;

        /* renamed from: m */
        public static int f5433m = 2;

        /* renamed from: a */
        public ConstraintWidget.DimensionBehaviour f5434a;

        /* renamed from: b */
        public ConstraintWidget.DimensionBehaviour f5435b;

        /* renamed from: c */
        public int f5436c;

        /* renamed from: d */
        public int f5437d;

        /* renamed from: e */
        public int f5438e;

        /* renamed from: f */
        public int f5439f;

        /* renamed from: g */
        public int f5440g;

        /* renamed from: h */
        public boolean f5441h;

        /* renamed from: i */
        public boolean f5442i;

        /* renamed from: j */
        public int f5443j;
    }

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.b$b */
    public interface b {
        /* renamed from: a */
        void mo6179a();

        /* renamed from: b */
        void mo6180b(ConstraintWidget constraintWidget, a aVar);
    }

    public C1466b(C1481d c1481d) {
        this.f5430c = c1481d;
    }

    /* renamed from: a */
    public final boolean m6174a(b bVar, ConstraintWidget constraintWidget, int i11) {
        this.f5429b.f5434a = constraintWidget.m6043B();
        this.f5429b.f5435b = constraintWidget.m6075R();
        this.f5429b.f5436c = constraintWidget.m6081U();
        this.f5429b.f5437d = constraintWidget.m6142y();
        a aVar = this.f5429b;
        aVar.f5442i = false;
        aVar.f5443j = i11;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = aVar.f5434a;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z11 = dimensionBehaviour == dimensionBehaviour2;
        boolean z12 = aVar.f5435b == dimensionBehaviour2;
        boolean z13 = z11 && constraintWidget.f5345Y > 0.0f;
        boolean z14 = z12 && constraintWidget.f5345Y > 0.0f;
        if (z13 && constraintWidget.f5381r[0] == 4) {
            aVar.f5434a = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        if (z14 && constraintWidget.f5381r[1] == 4) {
            aVar.f5435b = ConstraintWidget.DimensionBehaviour.FIXED;
        }
        bVar.mo6180b(constraintWidget, aVar);
        constraintWidget.m6090Y0(this.f5429b.f5438e);
        constraintWidget.m6145z0(this.f5429b.f5439f);
        constraintWidget.m6143y0(this.f5429b.f5441h);
        constraintWidget.m6123o0(this.f5429b.f5440g);
        a aVar2 = this.f5429b;
        aVar2.f5443j = a.f5431k;
        return aVar2.f5442i;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00a0 A[SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6175b(androidx.constraintlayout.solver.widgets.C1481d r13) {
        /*
            r12 = this;
            java.util.ArrayList r0 = r13.f50352N0
            int r0 = r0.size()
            r1 = 64
            boolean r1 = r13.m6241G1(r1)
            androidx.constraintlayout.solver.widgets.analyzer.b$b r2 = r13.m6262v1()
            r3 = 0
            r4 = 0
        L12:
            if (r4 >= r0) goto La4
            java.util.ArrayList r5 = r13.f50352N0
            java.lang.Object r5 = r5.get(r4)
            androidx.constraintlayout.solver.widgets.ConstraintWidget r5 = (androidx.constraintlayout.solver.widgets.ConstraintWidget) r5
            boolean r6 = r5 instanceof androidx.constraintlayout.solver.widgets.C1483f
            if (r6 == 0) goto L22
            goto La0
        L22:
            boolean r6 = r5 instanceof androidx.constraintlayout.solver.widgets.C1463a
            if (r6 == 0) goto L28
            goto La0
        L28:
            boolean r6 = r5.m6105f0()
            if (r6 == 0) goto L30
            goto La0
        L30:
            if (r1 == 0) goto L47
            androidx.constraintlayout.solver.widgets.analyzer.k r6 = r5.f5355e
            if (r6 == 0) goto L47
            androidx.constraintlayout.solver.widgets.analyzer.m r7 = r5.f5357f
            if (r7 == 0) goto L47
            androidx.constraintlayout.solver.widgets.analyzer.f r6 = r6.f5421e
            boolean r6 = r6.f5414j
            if (r6 == 0) goto L47
            androidx.constraintlayout.solver.widgets.analyzer.f r6 = r7.f5421e
            boolean r6 = r6.f5414j
            if (r6 == 0) goto L47
            goto La0
        L47:
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r6 = r5.m6136v(r3)
            r7 = 1
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r8 = r5.m6136v(r7)
            androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour r9 = androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT
            if (r6 != r9) goto L60
            int r10 = r5.f5377p
            if (r10 == r7) goto L60
            if (r8 != r9) goto L60
            int r10 = r5.f5379q
            if (r10 == r7) goto L60
            r10 = 1
            goto L61
        L60:
            r10 = 0
        L61:
            if (r10 != 0) goto L97
            boolean r11 = r13.m6241G1(r7)
            if (r11 == 0) goto L97
            boolean r11 = r5 instanceof androidx.constraintlayout.solver.widgets.AbstractC1485h
            if (r11 != 0) goto L97
            if (r6 != r9) goto L7c
            int r11 = r5.f5377p
            if (r11 != 0) goto L7c
            if (r8 == r9) goto L7c
            boolean r11 = r5.m6097c0()
            if (r11 != 0) goto L7c
            r10 = 1
        L7c:
            if (r8 != r9) goto L8b
            int r11 = r5.f5379q
            if (r11 != 0) goto L8b
            if (r6 == r9) goto L8b
            boolean r11 = r5.m6097c0()
            if (r11 != 0) goto L8b
            r10 = 1
        L8b:
            if (r6 == r9) goto L8f
            if (r8 != r9) goto L97
        L8f:
            float r6 = r5.f5345Y
            r8 = 0
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L97
            goto L98
        L97:
            r7 = r10
        L98:
            if (r7 == 0) goto L9b
            goto La0
        L9b:
            int r6 = androidx.constraintlayout.solver.widgets.analyzer.C1466b.a.f5431k
            r12.m6174a(r2, r5, r6)
        La0:
            int r4 = r4 + 1
            goto L12
        La4:
            r2.mo6179a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.C1466b.m6175b(androidx.constraintlayout.solver.widgets.d):void");
    }

    /* renamed from: c */
    public final void m6176c(C1481d c1481d, String str, int i11, int i12) {
        int iM6059J = c1481d.m6059J();
        int iM6057I = c1481d.m6057I();
        c1481d.m6070O0(0);
        c1481d.m6068N0(0);
        c1481d.m6090Y0(i11);
        c1481d.m6145z0(i12);
        c1481d.m6070O0(iM6059J);
        c1481d.m6068N0(iM6057I);
        this.f5430c.mo6248f1();
    }

    /* renamed from: d */
    public long m6177d(C1481d c1481d, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        boolean zM6261u1;
        int i21;
        long j11;
        boolean z11;
        boolean z12;
        boolean z13;
        int i22;
        int i23;
        int i24;
        boolean z14;
        int i25;
        boolean z15;
        b bVarM6262v1 = c1481d.m6262v1();
        int size = c1481d.f50352N0.size();
        int iM6081U = c1481d.m6081U();
        int iM6142y = c1481d.m6142y();
        boolean zM6334b = AbstractC1484g.m6334b(i11, 128);
        boolean z16 = zM6334b || AbstractC1484g.m6334b(i11, 64);
        if (z16) {
            for (int i26 = 0; i26 < size; i26++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) c1481d.f50352N0.get(i26);
                ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = constraintWidget.m6043B();
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                boolean z17 = (dimensionBehaviourM6043B == dimensionBehaviour) && (constraintWidget.m6075R() == dimensionBehaviour) && constraintWidget.m6138w() > 0.0f;
                if ((constraintWidget.m6097c0() && z17) || ((constraintWidget.m6103e0() && z17) || (constraintWidget instanceof AbstractC1485h) || constraintWidget.m6097c0() || constraintWidget.m6103e0())) {
                    z16 = false;
                    break;
                }
            }
        }
        if (z16) {
            boolean z18 = C1458c.f5248r;
        }
        boolean z19 = z16 & ((i14 == 1073741824 && i16 == 1073741824) || zM6334b);
        if (z19) {
            int iMin = Math.min(c1481d.m6055H(), i15);
            int iMin2 = Math.min(c1481d.m6053G(), i17);
            if (i14 == 1073741824 && c1481d.m6081U() != iMin) {
                c1481d.m6090Y0(iMin);
                c1481d.m6266z1();
            }
            if (i16 == 1073741824 && c1481d.m6142y() != iMin2) {
                c1481d.m6145z0(iMin2);
                c1481d.m6266z1();
            }
            if (i14 == 1073741824 && i16 == 1073741824) {
                zM6261u1 = c1481d.m6259s1(zM6334b);
                i21 = 2;
            } else {
                boolean zM6260t1 = c1481d.m6260t1(zM6334b);
                if (i14 == 1073741824) {
                    zM6260t1 &= c1481d.m6261u1(zM6334b, 0);
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                if (i16 == 1073741824) {
                    zM6261u1 = c1481d.m6261u1(zM6334b, 1) & zM6260t1;
                    i21++;
                } else {
                    zM6261u1 = zM6260t1;
                }
            }
            if (zM6261u1) {
                c1481d.mo6098c1(i14 == 1073741824, i16 == 1073741824);
            }
        } else {
            zM6261u1 = false;
            i21 = 0;
        }
        if (zM6261u1 && i21 == 2) {
            return 0L;
        }
        int iM6263w1 = c1481d.m6263w1();
        if (size > 0) {
            m6175b(c1481d);
        }
        m6178e(c1481d);
        int size2 = this.f5428a.size();
        if (size > 0) {
            m6176c(c1481d, "First pass", iM6081U, iM6142y);
        }
        if (size2 > 0) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B2 = c1481d.m6043B();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            boolean z21 = dimensionBehaviourM6043B2 == dimensionBehaviour2;
            boolean z22 = c1481d.m6075R() == dimensionBehaviour2;
            int iMax = Math.max(c1481d.m6081U(), this.f5430c.m6059J());
            j11 = 0;
            int iMax2 = Math.max(c1481d.m6142y(), this.f5430c.m6057I());
            int i27 = 0;
            boolean zM6347r1 = false;
            while (i27 < size2) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.f5428a.get(i27);
                if (constraintWidget2 instanceof AbstractC1485h) {
                    int iM6081U2 = constraintWidget2.m6081U();
                    z14 = z19;
                    int iM6142y2 = constraintWidget2.m6142y();
                    i25 = i27;
                    boolean zM6174a = m6174a(bVarM6262v1, constraintWidget2, a.f5432l) | zM6347r1;
                    int iM6081U3 = constraintWidget2.m6081U();
                    int iM6142y3 = constraintWidget2.m6142y();
                    if (iM6081U3 != iM6081U2) {
                        constraintWidget2.m6090Y0(iM6081U3);
                        if (z21 && constraintWidget2.m6067N() > iMax) {
                            iMax = Math.max(iMax, constraintWidget2.m6067N() + constraintWidget2.mo6124p(ConstraintAnchor.Type.RIGHT).m6025f());
                        }
                        z15 = true;
                    } else {
                        z15 = zM6174a;
                    }
                    if (iM6142y3 != iM6142y2) {
                        constraintWidget2.m6145z0(iM6142y3);
                        if (z22 && constraintWidget2.m6130s() > iMax2) {
                            iMax2 = Math.max(iMax2, constraintWidget2.m6130s() + constraintWidget2.mo6124p(ConstraintAnchor.Type.BOTTOM).m6025f());
                        }
                        z15 = true;
                    }
                    zM6347r1 = z15 | ((AbstractC1485h) constraintWidget2).m6347r1();
                } else {
                    z14 = z19;
                    i25 = i27;
                }
                i27 = i25 + 1;
                z19 = z14;
            }
            boolean z23 = z19;
            int i28 = 0;
            while (i28 < 2) {
                int i29 = 0;
                while (i29 < size2) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) this.f5428a.get(i29);
                    if ((!(constraintWidget3 instanceof InterfaceC17383a) || (constraintWidget3 instanceof AbstractC1485h)) && !(constraintWidget3 instanceof C1483f)) {
                        z13 = z22;
                        if (constraintWidget3.m6079T() != 8 && ((!z23 || !constraintWidget3.f5355e.f5421e.f5414j || !constraintWidget3.f5357f.f5421e.f5414j) && !(constraintWidget3 instanceof AbstractC1485h))) {
                            int iM6081U4 = constraintWidget3.m6081U();
                            int iM6142y4 = constraintWidget3.m6142y();
                            i22 = i29;
                            int iM6126q = constraintWidget3.m6126q();
                            int i31 = a.f5432l;
                            i23 = size2;
                            if (i28 == 1) {
                                i31 = a.f5433m;
                            }
                            boolean zM6174a2 = m6174a(bVarM6262v1, constraintWidget3, i31) | zM6347r1;
                            int iM6081U5 = constraintWidget3.m6081U();
                            i24 = i28;
                            int iM6142y5 = constraintWidget3.m6142y();
                            if (iM6081U5 != iM6081U4) {
                                constraintWidget3.m6090Y0(iM6081U5);
                                if (z21 && constraintWidget3.m6067N() > iMax) {
                                    iMax = Math.max(iMax, constraintWidget3.m6067N() + constraintWidget3.mo6124p(ConstraintAnchor.Type.RIGHT).m6025f());
                                }
                                zM6174a2 = true;
                            }
                            if (iM6142y5 != iM6142y4) {
                                constraintWidget3.m6145z0(iM6142y5);
                                if (z13 && constraintWidget3.m6130s() > iMax2) {
                                    iMax2 = Math.max(iMax2, constraintWidget3.m6130s() + constraintWidget3.mo6124p(ConstraintAnchor.Type.BOTTOM).m6025f());
                                }
                                zM6174a2 = true;
                            }
                            zM6347r1 = (!constraintWidget3.m6087X() || iM6126q == constraintWidget3.m6126q()) ? zM6174a2 : true;
                        }
                        i29 = i22 + 1;
                        z22 = z13;
                        size2 = i23;
                        i28 = i24;
                    } else {
                        z13 = z22;
                    }
                    i24 = i28;
                    i22 = i29;
                    i23 = size2;
                    i29 = i22 + 1;
                    z22 = z13;
                    size2 = i23;
                    i28 = i24;
                }
                int i32 = i28;
                boolean z24 = z22;
                int i33 = size2;
                if (!zM6347r1) {
                    break;
                }
                m6176c(c1481d, "intermediate pass", iM6081U, iM6142y);
                i28 = i32 + 1;
                z22 = z24;
                size2 = i33;
                zM6347r1 = false;
            }
            if (zM6347r1) {
                m6176c(c1481d, "2nd pass", iM6081U, iM6142y);
                if (c1481d.m6081U() < iMax) {
                    c1481d.m6090Y0(iMax);
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c1481d.m6142y() < iMax2) {
                    c1481d.m6145z0(iMax2);
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (z12) {
                    m6176c(c1481d, "3rd pass", iM6081U, iM6142y);
                }
            }
        } else {
            j11 = 0;
        }
        c1481d.m6244J1(iM6263w1);
        return j11;
    }

    /* renamed from: e */
    public void m6178e(C1481d c1481d) {
        this.f5428a.clear();
        int size = c1481d.f50352N0.size();
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) c1481d.f50352N0.get(i11);
            ConstraintWidget.DimensionBehaviour dimensionBehaviourM6043B = constraintWidget.m6043B();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviourM6043B == dimensionBehaviour || constraintWidget.m6075R() == dimensionBehaviour) {
                this.f5428a.add(constraintWidget);
            }
        }
        c1481d.m6266z1();
    }
}
