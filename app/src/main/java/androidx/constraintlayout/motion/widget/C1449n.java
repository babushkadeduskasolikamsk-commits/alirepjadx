package androidx.constraintlayout.motion.widget;

import android.support.v4.media.AbstractC0272a;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.AbstractC1442g;
import androidx.constraintlayout.motion.widget.AbstractC1453r;
import androidx.constraintlayout.motion.widget.AbstractC1454s;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p255h2.AbstractC15011b;
import p255h2.C15012c;
import p255h2.C15017h;

/* renamed from: androidx.constraintlayout.motion.widget.n */
/* loaded from: classes3.dex */
public class C1449n {

    /* renamed from: A */
    public AbstractC1447l[] f5074A;

    /* renamed from: a */
    public View f5076a;

    /* renamed from: b */
    public int f5077b;

    /* renamed from: c */
    public String f5078c;

    /* renamed from: i */
    public AbstractC15011b[] f5084i;

    /* renamed from: j */
    public AbstractC15011b f5085j;

    /* renamed from: n */
    public int[] f5089n;

    /* renamed from: o */
    public double[] f5090o;

    /* renamed from: p */
    public double[] f5091p;

    /* renamed from: q */
    public String[] f5092q;

    /* renamed from: r */
    public int[] f5093r;

    /* renamed from: x */
    public HashMap f5099x;

    /* renamed from: y */
    public HashMap f5100y;

    /* renamed from: z */
    public HashMap f5101z;

    /* renamed from: d */
    public int f5079d = -1;

    /* renamed from: e */
    public C1451p f5080e = new C1451p();

    /* renamed from: f */
    public C1451p f5081f = new C1451p();

    /* renamed from: g */
    public C1448m f5082g = new C1448m();

    /* renamed from: h */
    public C1448m f5083h = new C1448m();

    /* renamed from: k */
    public float f5086k = Float.NaN;

    /* renamed from: l */
    public float f5087l = 0.0f;

    /* renamed from: m */
    public float f5088m = 1.0f;

    /* renamed from: s */
    public int f5094s = 4;

    /* renamed from: t */
    public float[] f5095t = new float[4];

    /* renamed from: u */
    public ArrayList f5096u = new ArrayList();

    /* renamed from: v */
    public float[] f5097v = new float[1];

    /* renamed from: w */
    public ArrayList f5098w = new ArrayList();

    /* renamed from: B */
    public int f5075B = AbstractC1438c.f5018a;

    public C1449n(View view) {
        m5790s(view);
    }

    /* renamed from: a */
    public void m5772a(ArrayList arrayList) {
        this.f5098w.addAll(arrayList);
    }

    /* renamed from: b */
    public int m5773b(float[] fArr, int[] iArr) {
        if (fArr == null) {
            return 0;
        }
        double[] dArrMo52452h = this.f5084i[0].mo52452h();
        if (iArr != null) {
            Iterator it = this.f5096u.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                iArr[i11] = ((C1451p) it.next()).f5115m;
                i11++;
            }
        }
        int i12 = 0;
        for (double d11 : dArrMo52452h) {
            this.f5084i[0].mo52448d(d11, this.f5090o);
            this.f5080e.m5797j(this.f5089n, this.f5090o, fArr, i12);
            i12 += 2;
        }
        return i12 / 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067 A[PHI: r11
  0x0067: PHI (r11v2 float) = (r11v1 float), (r11v4 float) binds: [B:21:0x004c, B:26:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m5774c(float[] r22, int r23) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.C1449n.m5774c(float[], int):void");
    }

    /* renamed from: d */
    public void m5775d(float f11, float[] fArr, int i11) {
        this.f5084i[0].mo52448d(m5776e(f11, null), this.f5090o);
        this.f5080e.m5800m(this.f5089n, this.f5090o, fArr, i11);
    }

    /* renamed from: e */
    public final float m5776e(float f11, float[] fArr) {
        float f12 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f13 = this.f5088m;
            if (f13 != 1.0d) {
                float f14 = this.f5087l;
                if (f11 < f14) {
                    f11 = 0.0f;
                }
                if (f11 > f14 && f11 < 1.0d) {
                    f11 = (f11 - f14) * f13;
                }
            }
        }
        C15012c c15012c = this.f5080e.f5103a;
        Iterator it = this.f5096u.iterator();
        float f15 = Float.NaN;
        while (it.hasNext()) {
            C1451p c1451p = (C1451p) it.next();
            C15012c c15012c2 = c1451p.f5103a;
            if (c15012c2 != null) {
                float f16 = c1451p.f5105c;
                if (f16 < f11) {
                    c15012c = c15012c2;
                    f12 = f16;
                } else if (Float.isNaN(f15)) {
                    f15 = c1451p.f5105c;
                }
            }
        }
        if (c15012c != null) {
            float f17 = (Float.isNaN(f15) ? 1.0f : f15) - f12;
            double d11 = (f11 - f12) / f17;
            f11 = (((float) c15012c.mo52467a(d11)) * f17) + f12;
            if (fArr != null) {
                fArr[0] = (float) c15012c.mo52468b(d11);
            }
        }
        return f11;
    }

    /* renamed from: f */
    public void m5777f(float f11, float f12, float f13, float[] fArr) {
        double[] dArr;
        float fM5776e = m5776e(f11, this.f5097v);
        AbstractC15011b[] abstractC15011bArr = this.f5084i;
        int i11 = 0;
        if (abstractC15011bArr == null) {
            C1451p c1451p = this.f5081f;
            float f14 = c1451p.f5107e;
            C1451p c1451p2 = this.f5080e;
            float f15 = f14 - c1451p2.f5107e;
            float f16 = c1451p.f5108f - c1451p2.f5108f;
            float f17 = (c1451p.f5109g - c1451p2.f5109g) + f15;
            float f18 = (c1451p.f5110h - c1451p2.f5110h) + f16;
            fArr[0] = (f15 * (1.0f - f12)) + (f17 * f12);
            fArr[1] = (f16 * (1.0f - f13)) + (f18 * f13);
            return;
        }
        double d11 = fM5776e;
        abstractC15011bArr[0].mo52451g(d11, this.f5091p);
        this.f5084i[0].mo52448d(d11, this.f5090o);
        float f19 = this.f5097v[0];
        while (true) {
            dArr = this.f5091p;
            if (i11 >= dArr.length) {
                break;
            }
            dArr[i11] = dArr[i11] * f19;
            i11++;
        }
        AbstractC15011b abstractC15011b = this.f5085j;
        if (abstractC15011b == null) {
            this.f5080e.m5803p(f12, f13, fArr, this.f5089n, dArr, this.f5090o);
            return;
        }
        double[] dArr2 = this.f5090o;
        if (dArr2.length > 0) {
            abstractC15011b.mo52448d(d11, dArr2);
            this.f5085j.mo52451g(d11, this.f5091p);
            this.f5080e.m5803p(f12, f13, fArr, this.f5089n, this.f5091p, this.f5090o);
        }
    }

    /* renamed from: g */
    public int m5778g() {
        int iMax = this.f5080e.f5104b;
        Iterator it = this.f5096u.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((C1451p) it.next()).f5104b);
        }
        return Math.max(iMax, this.f5081f.f5104b);
    }

    /* renamed from: h */
    public float m5779h() {
        return this.f5081f.f5107e;
    }

    /* renamed from: i */
    public float m5780i() {
        return this.f5081f.f5108f;
    }

    /* renamed from: j */
    public C1451p m5781j(int i11) {
        return (C1451p) this.f5096u.get(i11);
    }

    /* renamed from: k */
    public void m5782k(float f11, int i11, int i12, float f12, float f13, float[] fArr) {
        float fM5776e = m5776e(f11, this.f5097v);
        HashMap map = this.f5100y;
        AbstractC1453r abstractC1453r = map == null ? null : (AbstractC1453r) map.get("translationX");
        HashMap map2 = this.f5100y;
        AbstractC1453r abstractC1453r2 = map2 == null ? null : (AbstractC1453r) map2.get("translationY");
        HashMap map3 = this.f5100y;
        AbstractC1453r abstractC1453r3 = map3 == null ? null : (AbstractC1453r) map3.get("rotation");
        HashMap map4 = this.f5100y;
        AbstractC1453r abstractC1453r4 = map4 == null ? null : (AbstractC1453r) map4.get("scaleX");
        HashMap map5 = this.f5100y;
        AbstractC1453r abstractC1453r5 = map5 == null ? null : (AbstractC1453r) map5.get("scaleY");
        HashMap map6 = this.f5101z;
        AbstractC1442g abstractC1442g = map6 == null ? null : (AbstractC1442g) map6.get("translationX");
        HashMap map7 = this.f5101z;
        AbstractC1442g abstractC1442g2 = map7 == null ? null : (AbstractC1442g) map7.get("translationY");
        HashMap map8 = this.f5101z;
        AbstractC1442g abstractC1442g3 = map8 == null ? null : (AbstractC1442g) map8.get("rotation");
        HashMap map9 = this.f5101z;
        AbstractC1442g abstractC1442g4 = map9 == null ? null : (AbstractC1442g) map9.get("scaleX");
        HashMap map10 = this.f5101z;
        AbstractC1442g abstractC1442g5 = map10 != null ? (AbstractC1442g) map10.get("scaleY") : null;
        C15017h c15017h = new C15017h();
        c15017h.m52485b();
        c15017h.m52487d(abstractC1453r3, fM5776e);
        c15017h.m52491h(abstractC1453r, abstractC1453r2, fM5776e);
        c15017h.m52489f(abstractC1453r4, abstractC1453r5, fM5776e);
        c15017h.m52486c(abstractC1442g3, fM5776e);
        c15017h.m52490g(abstractC1442g, abstractC1442g2, fM5776e);
        c15017h.m52488e(abstractC1442g4, abstractC1442g5, fM5776e);
        AbstractC15011b abstractC15011b = this.f5085j;
        if (abstractC15011b != null) {
            double[] dArr = this.f5090o;
            if (dArr.length > 0) {
                double d11 = fM5776e;
                abstractC15011b.mo52448d(d11, dArr);
                this.f5085j.mo52451g(d11, this.f5091p);
                this.f5080e.m5803p(f12, f13, fArr, this.f5089n, this.f5091p, this.f5090o);
            }
            c15017h.m52484a(f12, f13, i11, i12, fArr);
            return;
        }
        int i13 = 0;
        if (this.f5084i == null) {
            C1451p c1451p = this.f5081f;
            float f14 = c1451p.f5107e;
            C1451p c1451p2 = this.f5080e;
            float f15 = f14 - c1451p2.f5107e;
            float f16 = c1451p.f5108f - c1451p2.f5108f;
            float f17 = (c1451p.f5109g - c1451p2.f5109g) + f15;
            float f18 = f16 + (c1451p.f5110h - c1451p2.f5110h);
            fArr[0] = (f15 * (1.0f - f12)) + (f17 * f12);
            fArr[1] = (f16 * (1.0f - f13)) + (f18 * f13);
            c15017h.m52485b();
            c15017h.m52487d(abstractC1453r3, fM5776e);
            c15017h.m52491h(abstractC1453r, abstractC1453r2, fM5776e);
            c15017h.m52489f(abstractC1453r4, abstractC1453r5, fM5776e);
            c15017h.m52486c(abstractC1442g3, fM5776e);
            c15017h.m52490g(abstractC1442g, abstractC1442g2, fM5776e);
            c15017h.m52488e(abstractC1442g4, abstractC1442g5, fM5776e);
            c15017h.m52484a(f12, f13, i11, i12, fArr);
            return;
        }
        double dM5776e = m5776e(fM5776e, this.f5097v);
        this.f5084i[0].mo52451g(dM5776e, this.f5091p);
        this.f5084i[0].mo52448d(dM5776e, this.f5090o);
        float f19 = this.f5097v[0];
        while (true) {
            double[] dArr2 = this.f5091p;
            if (i13 >= dArr2.length) {
                this.f5080e.m5803p(f12, f13, fArr, this.f5089n, dArr2, this.f5090o);
                c15017h.m52484a(f12, f13, i11, i12, fArr);
                return;
            } else {
                dArr2[i13] = dArr2[i13] * f19;
                i13++;
            }
        }
    }

    /* renamed from: l */
    public final float m5783l() {
        float[] fArr = new float[2];
        float f11 = 1.0f / 99;
        double d11 = 0.0d;
        double d12 = 0.0d;
        int i11 = 0;
        float fHypot = 0.0f;
        while (i11 < 100) {
            float f12 = i11 * f11;
            double dMo52467a = f12;
            C15012c c15012c = this.f5080e.f5103a;
            Iterator it = this.f5096u.iterator();
            float f13 = Float.NaN;
            float f14 = 0.0f;
            while (it.hasNext()) {
                C1451p c1451p = (C1451p) it.next();
                C15012c c15012c2 = c1451p.f5103a;
                float f15 = f11;
                if (c15012c2 != null) {
                    float f16 = c1451p.f5105c;
                    if (f16 < f12) {
                        f14 = f16;
                        c15012c = c15012c2;
                    } else if (Float.isNaN(f13)) {
                        f13 = c1451p.f5105c;
                    }
                }
                f11 = f15;
            }
            float f17 = f11;
            if (c15012c != null) {
                if (Float.isNaN(f13)) {
                    f13 = 1.0f;
                }
                dMo52467a = (((float) c15012c.mo52467a((f12 - f14) / r16)) * (f13 - f14)) + f14;
            }
            this.f5084i[0].mo52448d(dMo52467a, this.f5090o);
            this.f5080e.m5797j(this.f5089n, this.f5090o, fArr, 0);
            if (i11 > 0) {
                fHypot = (float) (fHypot + Math.hypot(d12 - fArr[1], d11 - fArr[0]));
            }
            d11 = fArr[0];
            d12 = fArr[1];
            i11++;
            f11 = f17;
        }
        return fHypot;
    }

    /* renamed from: m */
    public boolean m5784m(View view, float f11, long j11, C1440e c1440e) {
        AbstractC1454s.d dVar;
        boolean z11;
        View view2;
        float f12;
        char c11;
        float f13;
        Iterator it;
        double d11;
        View view3 = view;
        float fM5776e = m5776e(f11, null);
        HashMap map = this.f5100y;
        if (map != null) {
            Iterator it2 = map.values().iterator();
            while (it2.hasNext()) {
                ((AbstractC1453r) it2.next()).mo5888f(view3, fM5776e);
            }
        }
        HashMap map2 = this.f5099x;
        if (map2 != null) {
            dVar = null;
            boolean zMo5900e = false;
            for (AbstractC1454s abstractC1454s : map2.values()) {
                if (abstractC1454s instanceof AbstractC1454s.d) {
                    dVar = (AbstractC1454s.d) abstractC1454s;
                } else {
                    zMo5900e |= abstractC1454s.mo5900e(view3, fM5776e, j11, c1440e);
                    view3 = view;
                }
            }
            z11 = zMo5900e;
        } else {
            dVar = null;
            z11 = false;
        }
        float f14 = fM5776e;
        AbstractC15011b[] abstractC15011bArr = this.f5084i;
        char c12 = 1;
        if (abstractC15011bArr != null) {
            double d12 = f14;
            abstractC15011bArr[0].mo52448d(d12, this.f5090o);
            this.f5084i[0].mo52451g(d12, this.f5091p);
            AbstractC15011b abstractC15011b = this.f5085j;
            if (abstractC15011b != null) {
                double[] dArr = this.f5090o;
                if (dArr.length > 0) {
                    abstractC15011b.mo52448d(d12, dArr);
                    this.f5085j.mo52451g(d12, this.f5091p);
                }
            }
            this.f5080e.m5804q(view, this.f5089n, this.f5090o, this.f5091p, null);
            HashMap map3 = this.f5100y;
            if (map3 != null) {
                Iterator it3 = map3.values().iterator();
                while (it3.hasNext()) {
                    AbstractC1453r abstractC1453r = (AbstractC1453r) it3.next();
                    if (abstractC1453r instanceof AbstractC1453r.d) {
                        double[] dArr2 = this.f5091p;
                        double d13 = dArr2[0];
                        double d14 = dArr2[c12];
                        f13 = f14;
                        it = it3;
                        d11 = d12;
                        ((AbstractC1453r.d) abstractC1453r).m5892i(view, f13, d13, d14);
                    } else {
                        f13 = f14;
                        it = it3;
                        d11 = d12;
                    }
                    f14 = f13;
                    d12 = d11;
                    it3 = it;
                    c12 = 1;
                }
            }
            double d15 = d12;
            f12 = f14;
            c11 = 1;
            if (dVar != null) {
                double[] dArr3 = this.f5091p;
                view2 = view;
                boolean zM5904i = dVar.m5904i(view2, c1440e, f12, j11, dArr3[0], dArr3[1]);
                f12 = f12;
                z11 |= zM5904i;
            } else {
                view2 = view;
            }
            int i11 = 1;
            while (true) {
                AbstractC15011b[] abstractC15011bArr2 = this.f5084i;
                if (i11 >= abstractC15011bArr2.length) {
                    break;
                }
                abstractC15011bArr2[i11].mo52449e(d15, this.f5095t);
                ((ConstraintAttribute) this.f5080e.f5114l.get(this.f5092q[i11 - 1])).m6378i(view2, this.f5095t);
                i11++;
            }
            C1448m c1448m = this.f5082g;
            if (c1448m.f5049b == 0) {
                if (f12 <= 0.0f) {
                    view2.setVisibility(c1448m.f5050c);
                } else if (f12 >= 1.0f) {
                    view2.setVisibility(this.f5083h.f5050c);
                } else if (this.f5083h.f5050c != c1448m.f5050c) {
                    view2.setVisibility(0);
                }
            }
            AbstractC1447l[] abstractC1447lArr = this.f5074A;
            if (abstractC1447lArr != null && abstractC1447lArr.length > 0) {
                AbstractC1447l abstractC1447l = abstractC1447lArr[0];
                throw null;
            }
        } else {
            view2 = view;
            f12 = f14;
            c11 = 1;
            C1451p c1451p = this.f5080e;
            float f15 = c1451p.f5107e;
            C1451p c1451p2 = this.f5081f;
            float f16 = f15 + ((c1451p2.f5107e - f15) * f12);
            float f17 = c1451p.f5108f;
            float f18 = f17 + ((c1451p2.f5108f - f17) * f12);
            float f19 = c1451p.f5109g;
            float f21 = c1451p2.f5109g;
            float f22 = c1451p.f5110h;
            float f23 = c1451p2.f5110h;
            float f24 = f16 + 0.5f;
            int i12 = (int) f24;
            float f25 = f18 + 0.5f;
            int i13 = (int) f25;
            int i14 = (int) (f24 + ((f21 - f19) * f12) + f19);
            int i15 = (int) (f25 + ((f23 - f22) * f12) + f22);
            int i16 = i14 - i12;
            int i17 = i15 - i13;
            if (f21 != f19 || f23 != f22) {
                view2.measure(View.MeasureSpec.makeMeasureSpec(i16, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(i17, UCCore.VERIFY_POLICY_QUICK));
            }
            view2.layout(i12, i13, i14, i15);
        }
        HashMap map4 = this.f5101z;
        if (map4 != null) {
            for (AbstractC1442g abstractC1442g : map4.values()) {
                if (abstractC1442g instanceof AbstractC1442g.f) {
                    double[] dArr4 = this.f5091p;
                    ((AbstractC1442g.f) abstractC1442g).m5761h(view2, f12, dArr4[0], dArr4[c11]);
                } else {
                    abstractC1442g.mo5753d(view2, f12);
                }
            }
        }
        return z11;
    }

    /* renamed from: n */
    public final void m5785n(C1451p c1451p) {
        c1451p.m5802o((int) this.f5076a.getX(), (int) this.f5076a.getY(), this.f5076a.getWidth(), this.f5076a.getHeight());
    }

    /* renamed from: o */
    public void m5786o(ConstraintWidget constraintWidget, C1496a c1496a) {
        C1451p c1451p = this.f5081f;
        c1451p.f5105c = 1.0f;
        c1451p.f5106d = 1.0f;
        m5785n(c1451p);
        this.f5081f.m5802o(constraintWidget.m6083V(), constraintWidget.m6085W(), constraintWidget.m6081U(), constraintWidget.m6142y());
        this.f5081f.m5792a(c1496a.m6460y(this.f5077b));
        this.f5083h.m5771m(constraintWidget, c1496a, this.f5077b);
    }

    /* renamed from: p */
    public void m5787p(int i11) {
        this.f5075B = i11;
    }

    /* renamed from: q */
    public void m5788q(View view) {
        C1451p c1451p = this.f5080e;
        c1451p.f5105c = 0.0f;
        c1451p.f5106d = 0.0f;
        c1451p.m5802o(view.getX(), view.getY(), view.getWidth(), view.getHeight());
        this.f5082g.m5770l(view);
    }

    /* renamed from: r */
    public void m5789r(ConstraintWidget constraintWidget, C1496a c1496a) {
        C1451p c1451p = this.f5080e;
        c1451p.f5105c = 0.0f;
        c1451p.f5106d = 0.0f;
        m5785n(c1451p);
        this.f5080e.m5802o(constraintWidget.m6083V(), constraintWidget.m6085W(), constraintWidget.m6081U(), constraintWidget.m6142y());
        C1496a.a aVarM6460y = c1496a.m6460y(this.f5077b);
        this.f5080e.m5792a(aVarM6460y);
        this.f5086k = aVarM6460y.f5796c.f5869f;
        this.f5082g.m5771m(constraintWidget, c1496a, this.f5077b);
    }

    /* renamed from: s */
    public void m5790s(View view) {
        this.f5076a = view;
        this.f5077b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C1493b) {
            this.f5078c = ((ConstraintLayout.C1493b) layoutParams).m6413a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* renamed from: t */
    public void m5791t(int i11, int i12, float f11, long j11) {
        String[] strArr;
        int i13;
        AbstractC1454s abstractC1454sM5897d;
        AbstractC1453r abstractC1453rM5884d;
        new HashSet();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashMap map = new HashMap();
        int i14 = this.f5075B;
        if (i14 != AbstractC1438c.f5018a) {
            this.f5080e.f5113k = i14;
        }
        this.f5082g.m5768j(this.f5083h, hashSet2);
        ArrayList arrayList = this.f5098w;
        Object obj = null;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                throw null;
            }
        }
        char c11 = 0;
        if (!hashSet2.isEmpty()) {
            this.f5100y = new HashMap();
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                if (str.startsWith("CUSTOM,")) {
                    SparseArray sparseArray = new SparseArray();
                    String str2 = str.split(",")[1];
                    Iterator it3 = this.f5098w.iterator();
                    if (it3.hasNext()) {
                        AbstractC0272a.m854a(it3.next());
                        throw null;
                    }
                    abstractC1453rM5884d = AbstractC1453r.m5883c(str, sparseArray);
                } else {
                    abstractC1453rM5884d = AbstractC1453r.m5884d(str);
                }
                if (abstractC1453rM5884d != null) {
                    abstractC1453rM5884d.m5889g(str);
                    this.f5100y.put(str, abstractC1453rM5884d);
                }
            }
            ArrayList arrayList2 = this.f5098w;
            if (arrayList2 != null) {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    AbstractC0272a.m854a(it4.next());
                }
            }
            this.f5082g.m5763a(this.f5100y, 0);
            this.f5083h.m5763a(this.f5100y, 100);
            for (String str3 : this.f5100y.keySet()) {
                ((AbstractC1453r) this.f5100y.get(str3)).mo5890h(map.containsKey(str3) ? ((Integer) map.get(str3)).intValue() : 0);
            }
        }
        if (!hashSet.isEmpty()) {
            if (this.f5099x == null) {
                this.f5099x = new HashMap();
            }
            Iterator it5 = hashSet.iterator();
            while (it5.hasNext()) {
                String str4 = (String) it5.next();
                if (!this.f5099x.containsKey(str4)) {
                    if (str4.startsWith("CUSTOM,")) {
                        SparseArray sparseArray2 = new SparseArray();
                        String str5 = str4.split(",")[1];
                        Iterator it6 = this.f5098w.iterator();
                        if (it6.hasNext()) {
                            AbstractC0272a.m854a(it6.next());
                            throw null;
                        }
                        abstractC1454sM5897d = AbstractC1454s.m5896c(str4, sparseArray2);
                    } else {
                        abstractC1454sM5897d = AbstractC1454s.m5897d(str4, j11);
                    }
                    if (abstractC1454sM5897d != null) {
                        abstractC1454sM5897d.m5902g(str4);
                        this.f5099x.put(str4, abstractC1454sM5897d);
                    }
                }
            }
            ArrayList arrayList3 = this.f5098w;
            if (arrayList3 != null) {
                Iterator it7 = arrayList3.iterator();
                while (it7.hasNext()) {
                    AbstractC0272a.m854a(it7.next());
                }
            }
            for (String str6 : this.f5099x.keySet()) {
                ((AbstractC1454s) this.f5099x.get(str6)).mo5903h(map.containsKey(str6) ? ((Integer) map.get(str6)).intValue() : 0);
            }
        }
        int size = this.f5096u.size();
        int i15 = size + 2;
        C1451p[] c1451pArr = new C1451p[i15];
        c1451pArr[0] = this.f5080e;
        c1451pArr[size + 1] = this.f5081f;
        if (this.f5096u.size() > 0 && this.f5079d == -1) {
            this.f5079d = 0;
        }
        Iterator it8 = this.f5096u.iterator();
        int i16 = 1;
        while (it8.hasNext()) {
            c1451pArr[i16] = (C1451p) it8.next();
            i16++;
        }
        HashSet hashSet4 = new HashSet();
        for (String str7 : this.f5081f.f5114l.keySet()) {
            if (this.f5080e.f5114l.containsKey(str7)) {
                if (!hashSet2.contains("CUSTOM," + str7)) {
                    hashSet4.add(str7);
                }
            }
        }
        String[] strArr2 = (String[]) hashSet4.toArray(new String[0]);
        this.f5092q = strArr2;
        this.f5093r = new int[strArr2.length];
        int i17 = 0;
        while (true) {
            strArr = this.f5092q;
            if (i17 >= strArr.length) {
                break;
            }
            String str8 = strArr[i17];
            this.f5093r[i17] = 0;
            int i18 = 0;
            while (true) {
                if (i18 >= i15) {
                    break;
                }
                if (c1451pArr[i18].f5114l.containsKey(str8)) {
                    int[] iArr = this.f5093r;
                    iArr[i17] = iArr[i17] + ((ConstraintAttribute) c1451pArr[i18].f5114l.get(str8)).m6377f();
                    break;
                }
                i18++;
            }
            i17++;
        }
        boolean z11 = c1451pArr[0].f5113k != AbstractC1438c.f5018a;
        int length = 18 + strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i19 = 1; i19 < i15; i19++) {
            c1451pArr[i19].m5795e(c1451pArr[i19 - 1], zArr, this.f5092q, z11);
        }
        int i21 = 0;
        for (int i22 = 1; i22 < length; i22++) {
            if (zArr[i22]) {
                i21++;
            }
        }
        int[] iArr2 = new int[i21];
        this.f5089n = iArr2;
        this.f5090o = new double[iArr2.length];
        this.f5091p = new double[iArr2.length];
        int i23 = 0;
        for (int i24 = 1; i24 < length; i24++) {
            if (zArr[i24]) {
                this.f5089n[i23] = i24;
                i23++;
            }
        }
        int i25 = 2;
        int[] iArr3 = {i15, this.f5089n.length};
        Class cls = Double.TYPE;
        double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr3);
        double[] dArr2 = new double[i15];
        for (int i26 = 0; i26 < i15; i26++) {
            c1451pArr[i26].m5796i(dArr[i26], this.f5089n);
            dArr2[i26] = c1451pArr[i26].f5105c;
        }
        int i27 = 0;
        while (true) {
            int[] iArr4 = this.f5089n;
            if (i27 >= iArr4.length) {
                break;
            }
            if (iArr4[i27] < C1451p.f5102p.length) {
                String string = C1451p.f5102p[this.f5089n[i27]] + " [";
                int i28 = 0;
                while (i28 < i15) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string);
                    int i29 = i27;
                    sb2.append(dArr[i28][i29]);
                    string = sb2.toString();
                    i28++;
                    i27 = i29;
                }
            }
            i27++;
        }
        this.f5084i = new AbstractC15011b[this.f5092q.length + 1];
        int i31 = 0;
        while (true) {
            String[] strArr3 = this.f5092q;
            if (i31 >= strArr3.length) {
                break;
            }
            String str9 = strArr3[i31];
            Object obj2 = obj;
            Object[] objArr = obj2;
            int i32 = 0;
            int i33 = 0;
            double[] dArr3 = obj2;
            while (i32 < i15) {
                dArr3 = dArr3;
                if (c1451pArr[i32].m5801n(str9)) {
                    if (objArr == null) {
                        int[] iArr5 = new int[i25];
                        iArr5[1] = c1451pArr[i32].m5799l(str9);
                        iArr5[c11] = i15;
                        objArr = (double[][]) Array.newInstance((Class<?>) cls, iArr5);
                        dArr3 = new double[i15];
                    }
                    C1451p c1451p = c1451pArr[i32];
                    i13 = i31;
                    dArr3[i33] = c1451p.f5105c;
                    c1451p.m5798k(str9, objArr[i33], 0);
                    i33++;
                } else {
                    i13 = i31;
                }
                i32++;
                i31 = i13;
                i25 = 2;
                c11 = 0;
                dArr3 = dArr3;
            }
            i31++;
            this.f5084i[i31] = AbstractC15011b.m52464a(this.f5079d, Arrays.copyOf(dArr3, i33), (double[][]) Arrays.copyOf(objArr, i33));
            i25 = 2;
            obj = null;
            c11 = 0;
        }
        this.f5084i[0] = AbstractC15011b.m52464a(this.f5079d, dArr2, dArr);
        if (c1451pArr[0].f5113k != AbstractC1438c.f5018a) {
            int[] iArr6 = new int[i15];
            double[] dArr4 = new double[i15];
            double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i15, 2);
            for (int i34 = 0; i34 < i15; i34++) {
                iArr6[i34] = c1451pArr[i34].f5113k;
                dArr4[i34] = r7.f5105c;
                double[] dArr6 = dArr5[i34];
                dArr6[0] = r7.f5107e;
                dArr6[1] = r7.f5108f;
            }
            this.f5085j = AbstractC15011b.m52465b(iArr6, dArr4, dArr5);
        }
        this.f5101z = new HashMap();
        if (this.f5098w != null) {
            Iterator it9 = hashSet3.iterator();
            float fM5783l = Float.NaN;
            while (it9.hasNext()) {
                String str10 = (String) it9.next();
                AbstractC1442g abstractC1442gM5750c = AbstractC1442g.m5750c(str10);
                if (abstractC1442gM5750c != null) {
                    if (abstractC1442gM5750c.m5756g() && Float.isNaN(fM5783l)) {
                        fM5783l = m5783l();
                    }
                    abstractC1442gM5750c.m5754e(str10);
                    this.f5101z.put(str10, abstractC1442gM5750c);
                }
            }
            Iterator it10 = this.f5098w.iterator();
            while (it10.hasNext()) {
                AbstractC0272a.m854a(it10.next());
            }
            Iterator it11 = this.f5101z.values().iterator();
            while (it11.hasNext()) {
                ((AbstractC1442g) it11.next()).m5755f(fM5783l);
            }
        }
    }

    public String toString() {
        return " start: x: " + this.f5080e.f5107e + " y: " + this.f5080e.f5108f + " end: x: " + this.f5081f.f5107e + " y: " + this.f5081f.f5108f;
    }
}
