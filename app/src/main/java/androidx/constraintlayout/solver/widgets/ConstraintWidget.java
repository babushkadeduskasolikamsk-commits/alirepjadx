package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.C1458c;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.analyzer.C1467c;
import androidx.constraintlayout.solver.widgets.analyzer.C1475k;
import androidx.constraintlayout.solver.widgets.analyzer.C1477m;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p286i2.C15291a;

/* loaded from: classes.dex */
public class ConstraintWidget {

    /* renamed from: M0 */
    public static float f5308M0 = 0.5f;

    /* renamed from: A0 */
    public boolean f5310A0;

    /* renamed from: B0 */
    public int f5312B0;

    /* renamed from: C0 */
    public int f5314C0;

    /* renamed from: D0 */
    public boolean f5316D0;

    /* renamed from: E0 */
    public boolean f5318E0;

    /* renamed from: F */
    public boolean f5319F;

    /* renamed from: F0 */
    public float[] f5320F0;

    /* renamed from: G0 */
    public ConstraintWidget[] f5322G0;

    /* renamed from: H0 */
    public ConstraintWidget[] f5324H0;

    /* renamed from: I0 */
    public ConstraintWidget f5326I0;

    /* renamed from: J0 */
    public ConstraintWidget f5328J0;

    /* renamed from: K0 */
    public int f5330K0;

    /* renamed from: L0 */
    public int f5332L0;

    /* renamed from: Q */
    public ConstraintAnchor f5337Q;

    /* renamed from: R */
    public ConstraintAnchor[] f5338R;

    /* renamed from: S */
    public ArrayList f5339S;

    /* renamed from: T */
    public boolean[] f5340T;

    /* renamed from: U */
    public DimensionBehaviour[] f5341U;

    /* renamed from: V */
    public ConstraintWidget f5342V;

    /* renamed from: W */
    public int f5343W;

    /* renamed from: X */
    public int f5344X;

    /* renamed from: Y */
    public float f5345Y;

    /* renamed from: Z */
    public int f5346Z;

    /* renamed from: a0 */
    public int f5348a0;

    /* renamed from: b0 */
    public int f5350b0;

    /* renamed from: c */
    public C1467c f5351c;

    /* renamed from: c0 */
    public int f5352c0;

    /* renamed from: d */
    public C1467c f5353d;

    /* renamed from: d0 */
    public int f5354d0;

    /* renamed from: e0 */
    public int f5356e0;

    /* renamed from: f0 */
    public int f5358f0;

    /* renamed from: g0 */
    public int f5360g0;

    /* renamed from: h0 */
    public int f5362h0;

    /* renamed from: i0 */
    public int f5364i0;

    /* renamed from: j0 */
    public float f5366j0;

    /* renamed from: k0 */
    public float f5368k0;

    /* renamed from: l0 */
    public Object f5370l0;

    /* renamed from: m0 */
    public int f5372m0;

    /* renamed from: n0 */
    public int f5374n0;

    /* renamed from: o0 */
    public String f5376o0;

    /* renamed from: p0 */
    public String f5378p0;

    /* renamed from: q0 */
    public int f5380q0;

    /* renamed from: r0 */
    public int f5382r0;

    /* renamed from: s0 */
    public int f5384s0;

    /* renamed from: t0 */
    public int f5386t0;

    /* renamed from: u0 */
    public boolean f5388u0;

    /* renamed from: v0 */
    public boolean f5390v0;

    /* renamed from: w0 */
    public boolean f5392w0;

    /* renamed from: x0 */
    public boolean f5394x0;

    /* renamed from: y */
    public boolean f5395y;

    /* renamed from: y0 */
    public boolean f5396y0;

    /* renamed from: z */
    public boolean f5397z;

    /* renamed from: z0 */
    public boolean f5398z0;

    /* renamed from: a */
    public boolean f5347a = false;

    /* renamed from: b */
    public WidgetRun[] f5349b = new WidgetRun[2];

    /* renamed from: e */
    public C1475k f5355e = null;

    /* renamed from: f */
    public C1477m f5357f = null;

    /* renamed from: g */
    public boolean[] f5359g = {true, true};

    /* renamed from: h */
    public boolean f5361h = false;

    /* renamed from: i */
    public boolean f5363i = true;

    /* renamed from: j */
    public boolean f5365j = false;

    /* renamed from: k */
    public boolean f5367k = true;

    /* renamed from: l */
    public boolean f5369l = false;

    /* renamed from: m */
    public boolean f5371m = false;

    /* renamed from: n */
    public int f5373n = -1;

    /* renamed from: o */
    public int f5375o = -1;

    /* renamed from: p */
    public int f5377p = 0;

    /* renamed from: q */
    public int f5379q = 0;

    /* renamed from: r */
    public int[] f5381r = new int[2];

    /* renamed from: s */
    public int f5383s = 0;

    /* renamed from: t */
    public int f5385t = 0;

    /* renamed from: u */
    public float f5387u = 1.0f;

    /* renamed from: v */
    public int f5389v = 0;

    /* renamed from: w */
    public int f5391w = 0;

    /* renamed from: x */
    public float f5393x = 1.0f;

    /* renamed from: A */
    public int f5309A = -1;

    /* renamed from: B */
    public float f5311B = 1.0f;

    /* renamed from: C */
    public int[] f5313C = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* renamed from: D */
    public float f5315D = 0.0f;

    /* renamed from: E */
    public boolean f5317E = false;

    /* renamed from: G */
    public boolean f5321G = false;

    /* renamed from: H */
    public int f5323H = 0;

    /* renamed from: I */
    public int f5325I = 0;

    /* renamed from: J */
    public ConstraintAnchor f5327J = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);

    /* renamed from: K */
    public ConstraintAnchor f5329K = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);

    /* renamed from: L */
    public ConstraintAnchor f5331L = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);

    /* renamed from: M */
    public ConstraintAnchor f5333M = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);

    /* renamed from: N */
    public ConstraintAnchor f5334N = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);

    /* renamed from: O */
    public ConstraintAnchor f5335O = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);

    /* renamed from: P */
    public ConstraintAnchor f5336P = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    /* renamed from: androidx.constraintlayout.solver.widgets.ConstraintWidget$a */
    public static /* synthetic */ class C1462a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5399a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f5400b;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f5400b = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5400b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5400b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5400b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f5399a = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5399a[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5399a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5399a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5399a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f5399a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f5399a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f5399a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f5399a[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f5337Q = constraintAnchor;
        this.f5338R = new ConstraintAnchor[]{this.f5327J, this.f5331L, this.f5329K, this.f5333M, this.f5334N, constraintAnchor};
        this.f5339S = new ArrayList();
        this.f5340T = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f5341U = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f5342V = null;
        this.f5343W = 0;
        this.f5344X = 0;
        this.f5345Y = 0.0f;
        this.f5346Z = -1;
        this.f5348a0 = 0;
        this.f5350b0 = 0;
        this.f5352c0 = 0;
        this.f5354d0 = 0;
        this.f5356e0 = 0;
        this.f5358f0 = 0;
        this.f5360g0 = 0;
        float f11 = f5308M0;
        this.f5366j0 = f11;
        this.f5368k0 = f11;
        this.f5372m0 = 0;
        this.f5374n0 = 0;
        this.f5376o0 = null;
        this.f5378p0 = null;
        this.f5310A0 = false;
        this.f5312B0 = 0;
        this.f5314C0 = 0;
        this.f5320F0 = new float[]{-1.0f, -1.0f};
        this.f5322G0 = new ConstraintWidget[]{null, null};
        this.f5324H0 = new ConstraintWidget[]{null, null};
        this.f5326I0 = null;
        this.f5328J0 = null;
        this.f5330K0 = -1;
        this.f5332L0 = -1;
        m6099d();
    }

    /* renamed from: A */
    public int m6041A() {
        return this.f5312B0;
    }

    /* renamed from: A0 */
    public void m6042A0(float f11) {
        this.f5366j0 = f11;
    }

    /* renamed from: B */
    public DimensionBehaviour m6043B() {
        return this.f5341U[0];
    }

    /* renamed from: B0 */
    public void m6044B0(int i11) {
        this.f5312B0 = i11;
    }

    /* renamed from: C */
    public int m6045C() {
        ConstraintAnchor constraintAnchor = this.f5327J;
        int i11 = constraintAnchor != null ? constraintAnchor.f5304g : 0;
        ConstraintAnchor constraintAnchor2 = this.f5331L;
        return constraintAnchor2 != null ? i11 + constraintAnchor2.f5304g : i11;
    }

    /* renamed from: C0 */
    public void m6046C0(int i11, int i12) {
        this.f5348a0 = i11;
        int i13 = i12 - i11;
        this.f5343W = i13;
        int i14 = this.f5362h0;
        if (i13 < i14) {
            this.f5343W = i14;
        }
    }

    /* renamed from: D */
    public int m6047D() {
        return this.f5323H;
    }

    /* renamed from: D0 */
    public void m6048D0(DimensionBehaviour dimensionBehaviour) {
        this.f5341U[0] = dimensionBehaviour;
    }

    /* renamed from: E */
    public int m6049E() {
        return this.f5325I;
    }

    /* renamed from: E0 */
    public void m6050E0(int i11, int i12, int i13, float f11) {
        this.f5377p = i11;
        this.f5383s = i12;
        if (i13 == Integer.MAX_VALUE) {
            i13 = 0;
        }
        this.f5385t = i13;
        this.f5387u = f11;
        if (f11 <= 0.0f || f11 >= 1.0f || i11 != 0) {
            return;
        }
        this.f5377p = 2;
    }

    /* renamed from: F */
    public int m6051F(int i11) {
        if (i11 == 0) {
            return m6081U();
        }
        if (i11 == 1) {
            return m6142y();
        }
        return 0;
    }

    /* renamed from: F0 */
    public void m6052F0(float f11) {
        this.f5320F0[0] = f11;
    }

    /* renamed from: G */
    public int m6053G() {
        return this.f5313C[1];
    }

    /* renamed from: G0 */
    public void m6054G0(int i11, boolean z11) {
        this.f5340T[i11] = z11;
    }

    /* renamed from: H */
    public int m6055H() {
        return this.f5313C[0];
    }

    /* renamed from: H0 */
    public void m6056H0(boolean z11) {
        this.f5319F = z11;
    }

    /* renamed from: I */
    public int m6057I() {
        return this.f5364i0;
    }

    /* renamed from: I0 */
    public void m6058I0(boolean z11) {
        this.f5321G = z11;
    }

    /* renamed from: J */
    public int m6059J() {
        return this.f5362h0;
    }

    /* renamed from: J0 */
    public void m6060J0(int i11, int i12) {
        this.f5323H = i11;
        this.f5325I = i12;
        m6066M0(false);
    }

    /* renamed from: K */
    public ConstraintWidget m6061K(int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i11 != 0) {
            if (i11 == 1 && (constraintAnchor2 = (constraintAnchor = this.f5333M).f5303f) != null && constraintAnchor2.f5303f == constraintAnchor) {
                return constraintAnchor2.f5301d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f5331L;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f5303f;
        if (constraintAnchor4 == null || constraintAnchor4.f5303f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f5301d;
    }

    /* renamed from: K0 */
    public void m6062K0(int i11) {
        this.f5313C[1] = i11;
    }

    /* renamed from: L */
    public ConstraintWidget m6063L() {
        return this.f5342V;
    }

    /* renamed from: L0 */
    public void m6064L0(int i11) {
        this.f5313C[0] = i11;
    }

    /* renamed from: M */
    public ConstraintWidget m6065M(int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i11 != 0) {
            if (i11 == 1 && (constraintAnchor2 = (constraintAnchor = this.f5329K).f5303f) != null && constraintAnchor2.f5303f == constraintAnchor) {
                return constraintAnchor2.f5301d;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f5327J;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f5303f;
        if (constraintAnchor4 == null || constraintAnchor4.f5303f != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f5301d;
    }

    /* renamed from: M0 */
    public void m6066M0(boolean z11) {
        this.f5363i = z11;
    }

    /* renamed from: N */
    public int m6067N() {
        return m6083V() + this.f5343W;
    }

    /* renamed from: N0 */
    public void m6068N0(int i11) {
        if (i11 < 0) {
            this.f5364i0 = 0;
        } else {
            this.f5364i0 = i11;
        }
    }

    /* renamed from: O */
    public WidgetRun m6069O(int i11) {
        if (i11 == 0) {
            return this.f5355e;
        }
        if (i11 == 1) {
            return this.f5357f;
        }
        return null;
    }

    /* renamed from: O0 */
    public void m6070O0(int i11) {
        if (i11 < 0) {
            this.f5362h0 = 0;
        } else {
            this.f5362h0 = i11;
        }
    }

    /* renamed from: P */
    public float m6071P() {
        return this.f5368k0;
    }

    /* renamed from: P0 */
    public void m6072P0(int i11, int i12) {
        this.f5348a0 = i11;
        this.f5350b0 = i12;
    }

    /* renamed from: Q */
    public int m6073Q() {
        return this.f5314C0;
    }

    /* renamed from: Q0 */
    public void m6074Q0(ConstraintWidget constraintWidget) {
        this.f5342V = constraintWidget;
    }

    /* renamed from: R */
    public DimensionBehaviour m6075R() {
        return this.f5341U[1];
    }

    /* renamed from: R0 */
    public void m6076R0(float f11) {
        this.f5368k0 = f11;
    }

    /* renamed from: S */
    public int m6077S() {
        int i11 = this.f5327J != null ? this.f5329K.f5304g : 0;
        return this.f5331L != null ? i11 + this.f5333M.f5304g : i11;
    }

    /* renamed from: S0 */
    public void m6078S0(int i11) {
        this.f5314C0 = i11;
    }

    /* renamed from: T */
    public int m6079T() {
        return this.f5374n0;
    }

    /* renamed from: T0 */
    public void m6080T0(int i11, int i12) {
        this.f5350b0 = i11;
        int i13 = i12 - i11;
        this.f5344X = i13;
        int i14 = this.f5364i0;
        if (i13 < i14) {
            this.f5344X = i14;
        }
    }

    /* renamed from: U */
    public int m6081U() {
        if (this.f5374n0 == 8) {
            return 0;
        }
        return this.f5343W;
    }

    /* renamed from: U0 */
    public void m6082U0(DimensionBehaviour dimensionBehaviour) {
        this.f5341U[1] = dimensionBehaviour;
    }

    /* renamed from: V */
    public int m6083V() {
        ConstraintWidget constraintWidget = this.f5342V;
        return (constraintWidget == null || !(constraintWidget instanceof C1481d)) ? this.f5348a0 : ((C1481d) constraintWidget).f5512T0 + this.f5348a0;
    }

    /* renamed from: V0 */
    public void m6084V0(int i11, int i12, int i13, float f11) {
        this.f5379q = i11;
        this.f5389v = i12;
        if (i13 == Integer.MAX_VALUE) {
            i13 = 0;
        }
        this.f5391w = i13;
        this.f5393x = f11;
        if (f11 <= 0.0f || f11 >= 1.0f || i11 != 0) {
            return;
        }
        this.f5379q = 2;
    }

    /* renamed from: W */
    public int m6085W() {
        ConstraintWidget constraintWidget = this.f5342V;
        return (constraintWidget == null || !(constraintWidget instanceof C1481d)) ? this.f5350b0 : ((C1481d) constraintWidget).f5513U0 + this.f5350b0;
    }

    /* renamed from: W0 */
    public void m6086W0(float f11) {
        this.f5320F0[1] = f11;
    }

    /* renamed from: X */
    public boolean m6087X() {
        return this.f5317E;
    }

    /* renamed from: X0 */
    public void m6088X0(int i11) {
        this.f5374n0 = i11;
    }

    /* renamed from: Y */
    public boolean m6089Y(int i11) {
        if (i11 == 0) {
            return (this.f5327J.f5303f != null ? 1 : 0) + (this.f5331L.f5303f != null ? 1 : 0) < 2;
        }
        return ((this.f5329K.f5303f != null ? 1 : 0) + (this.f5333M.f5303f != null ? 1 : 0)) + (this.f5334N.f5303f != null ? 1 : 0) < 2;
    }

    /* renamed from: Y0 */
    public void m6090Y0(int i11) {
        this.f5343W = i11;
        int i12 = this.f5362h0;
        if (i11 < i12) {
            this.f5343W = i12;
        }
    }

    /* renamed from: Z */
    public boolean m6091Z() {
        int size = this.f5339S.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (((ConstraintAnchor) this.f5339S.get(i11)).m6032m()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: Z0 */
    public void m6092Z0(int i11) {
        this.f5348a0 = i11;
    }

    /* renamed from: a0 */
    public void m6093a0(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i11, int i12) {
        mo6124p(type).m6021b(constraintWidget.mo6124p(type2), i11, i12, true);
    }

    /* renamed from: a1 */
    public void m6094a1(int i11) {
        this.f5350b0 = i11;
    }

    /* renamed from: b0 */
    public final boolean m6095b0(int i11) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i12 = i11 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.f5338R;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i12];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f5303f;
        return (constraintAnchor4 == null || constraintAnchor4.f5303f == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i12 + 1]).f5303f) == null || constraintAnchor2.f5303f != constraintAnchor) ? false : true;
    }

    /* renamed from: b1 */
    public void m6096b1(boolean z11, boolean z12, boolean z13, boolean z14) {
        if (this.f5309A == -1) {
            if (z13 && !z14) {
                this.f5309A = 0;
            } else if (!z13 && z14) {
                this.f5309A = 1;
                if (this.f5346Z == -1) {
                    this.f5311B = 1.0f / this.f5311B;
                }
            }
        }
        if (this.f5309A == 0 && (!this.f5329K.m6034o() || !this.f5333M.m6034o())) {
            this.f5309A = 1;
        } else if (this.f5309A == 1 && (!this.f5327J.m6034o() || !this.f5331L.m6034o())) {
            this.f5309A = 0;
        }
        if (this.f5309A == -1 && (!this.f5329K.m6034o() || !this.f5333M.m6034o() || !this.f5327J.m6034o() || !this.f5331L.m6034o())) {
            if (this.f5329K.m6034o() && this.f5333M.m6034o()) {
                this.f5309A = 0;
            } else if (this.f5327J.m6034o() && this.f5331L.m6034o()) {
                this.f5311B = 1.0f / this.f5311B;
                this.f5309A = 1;
            }
        }
        if (this.f5309A == -1) {
            int i11 = this.f5383s;
            if (i11 > 0 && this.f5389v == 0) {
                this.f5309A = 0;
            } else {
                if (i11 != 0 || this.f5389v <= 0) {
                    return;
                }
                this.f5311B = 1.0f / this.f5311B;
                this.f5309A = 1;
            }
        }
    }

    /* renamed from: c0 */
    public boolean m6097c0() {
        ConstraintAnchor constraintAnchor = this.f5327J;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f5303f;
        if (constraintAnchor2 != null && constraintAnchor2.f5303f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f5331L;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f5303f;
        return constraintAnchor4 != null && constraintAnchor4.f5303f == constraintAnchor3;
    }

    /* renamed from: c1 */
    public void mo6098c1(boolean z11, boolean z12) {
        int i11;
        int i12;
        boolean zM6168k = z11 & this.f5355e.m6168k();
        boolean zM6168k2 = z12 & this.f5357f.m6168k();
        C1475k c1475k = this.f5355e;
        int i13 = c1475k.f5424h.f5411g;
        C1477m c1477m = this.f5357f;
        int i14 = c1477m.f5424h.f5411g;
        int i15 = c1475k.f5425i.f5411g;
        int i16 = c1477m.f5425i.f5411g;
        int i17 = i16 - i14;
        if (i15 - i13 < 0 || i17 < 0 || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE || i16 == Integer.MIN_VALUE || i16 == Integer.MAX_VALUE) {
            i15 = 0;
            i13 = 0;
            i16 = 0;
            i14 = 0;
        }
        int i18 = i15 - i13;
        int i19 = i16 - i14;
        if (zM6168k) {
            this.f5348a0 = i13;
        }
        if (zM6168k2) {
            this.f5350b0 = i14;
        }
        if (this.f5374n0 == 8) {
            this.f5343W = 0;
            this.f5344X = 0;
            return;
        }
        if (zM6168k) {
            if (this.f5341U[0] == DimensionBehaviour.FIXED && i18 < (i12 = this.f5343W)) {
                i18 = i12;
            }
            this.f5343W = i18;
            int i21 = this.f5362h0;
            if (i18 < i21) {
                this.f5343W = i21;
            }
        }
        if (zM6168k2) {
            if (this.f5341U[1] == DimensionBehaviour.FIXED && i19 < (i11 = this.f5344X)) {
                i19 = i11;
            }
            this.f5344X = i19;
            int i22 = this.f5364i0;
            if (i19 < i22) {
                this.f5344X = i22;
            }
        }
    }

    /* renamed from: d */
    public final void m6099d() {
        this.f5339S.add(this.f5327J);
        this.f5339S.add(this.f5329K);
        this.f5339S.add(this.f5331L);
        this.f5339S.add(this.f5333M);
        this.f5339S.add(this.f5335O);
        this.f5339S.add(this.f5336P);
        this.f5339S.add(this.f5337Q);
        this.f5339S.add(this.f5334N);
    }

    /* renamed from: d0 */
    public boolean m6100d0() {
        return this.f5319F;
    }

    /* renamed from: d1 */
    public void mo6101d1(C1458c c1458c, boolean z11) {
        C1477m c1477m;
        C1475k c1475k;
        int iM6001x = c1458c.m6001x(this.f5327J);
        int iM6001x2 = c1458c.m6001x(this.f5329K);
        int iM6001x3 = c1458c.m6001x(this.f5331L);
        int iM6001x4 = c1458c.m6001x(this.f5333M);
        if (z11 && (c1475k = this.f5355e) != null) {
            DependencyNode dependencyNode = c1475k.f5424h;
            if (dependencyNode.f5414j) {
                DependencyNode dependencyNode2 = c1475k.f5425i;
                if (dependencyNode2.f5414j) {
                    iM6001x = dependencyNode.f5411g;
                    iM6001x3 = dependencyNode2.f5411g;
                }
            }
        }
        if (z11 && (c1477m = this.f5357f) != null) {
            DependencyNode dependencyNode3 = c1477m.f5424h;
            if (dependencyNode3.f5414j) {
                DependencyNode dependencyNode4 = c1477m.f5425i;
                if (dependencyNode4.f5414j) {
                    iM6001x2 = dependencyNode3.f5411g;
                    iM6001x4 = dependencyNode4.f5411g;
                }
            }
        }
        int i11 = iM6001x4 - iM6001x2;
        if (iM6001x3 - iM6001x < 0 || i11 < 0 || iM6001x == Integer.MIN_VALUE || iM6001x == Integer.MAX_VALUE || iM6001x2 == Integer.MIN_VALUE || iM6001x2 == Integer.MAX_VALUE || iM6001x3 == Integer.MIN_VALUE || iM6001x3 == Integer.MAX_VALUE || iM6001x4 == Integer.MIN_VALUE || iM6001x4 == Integer.MAX_VALUE) {
            iM6001x = 0;
            iM6001x4 = 0;
            iM6001x2 = 0;
            iM6001x3 = 0;
        }
        m6141x0(iM6001x, iM6001x2, iM6001x3, iM6001x4);
    }

    /* renamed from: e */
    public void m6102e(C1481d c1481d, C1458c c1458c, HashSet hashSet, int i11, boolean z11) {
        if (z11) {
            if (!hashSet.contains(this)) {
                return;
            }
            AbstractC1484g.m6333a(c1481d, c1458c, this);
            hashSet.remove(this);
            mo6106g(c1458c, c1481d.m6241G1(64));
        }
        if (i11 == 0) {
            HashSet hashSetM6023d = this.f5327J.m6023d();
            if (hashSetM6023d != null) {
                Iterator it = hashSetM6023d.iterator();
                while (it.hasNext()) {
                    ((ConstraintAnchor) it.next()).f5301d.m6102e(c1481d, c1458c, hashSet, i11, true);
                }
            }
            HashSet hashSetM6023d2 = this.f5331L.m6023d();
            if (hashSetM6023d2 != null) {
                Iterator it2 = hashSetM6023d2.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).f5301d.m6102e(c1481d, c1458c, hashSet, i11, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetM6023d3 = this.f5329K.m6023d();
        if (hashSetM6023d3 != null) {
            Iterator it3 = hashSetM6023d3.iterator();
            while (it3.hasNext()) {
                ((ConstraintAnchor) it3.next()).f5301d.m6102e(c1481d, c1458c, hashSet, i11, true);
            }
        }
        HashSet hashSetM6023d4 = this.f5333M.m6023d();
        if (hashSetM6023d4 != null) {
            Iterator it4 = hashSetM6023d4.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).f5301d.m6102e(c1481d, c1458c, hashSet, i11, true);
            }
        }
        HashSet hashSetM6023d5 = this.f5334N.m6023d();
        if (hashSetM6023d5 != null) {
            Iterator it5 = hashSetM6023d5.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).f5301d.m6102e(c1481d, c1458c, hashSet, i11, true);
            }
        }
    }

    /* renamed from: e0 */
    public boolean m6103e0() {
        ConstraintAnchor constraintAnchor = this.f5329K;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f5303f;
        if (constraintAnchor2 != null && constraintAnchor2.f5303f == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f5333M;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f5303f;
        return constraintAnchor4 != null && constraintAnchor4.f5303f == constraintAnchor3;
    }

    /* renamed from: f */
    public boolean m6104f() {
        return (this instanceof AbstractC1485h) || (this instanceof C1483f);
    }

    /* renamed from: f0 */
    public boolean m6105f0() {
        return this.f5321G;
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x054d  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6106g(androidx.constraintlayout.solver.C1458c r51, boolean r52) {
        /*
            Method dump skipped, instructions count: 1393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.mo6106g(androidx.constraintlayout.solver.c, boolean):void");
    }

    /* renamed from: g0 */
    public boolean m6107g0() {
        return this.f5363i && this.f5374n0 != 8;
    }

    /* renamed from: h */
    public boolean mo6108h() {
        return this.f5374n0 != 8;
    }

    /* renamed from: h0 */
    public boolean mo6109h0() {
        if (this.f5369l) {
            return true;
        }
        return this.f5327J.m6033n() && this.f5331L.m6033n();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0521  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a9  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m6110i(androidx.constraintlayout.solver.C1458c r31, boolean r32, boolean r33, boolean r34, boolean r35, androidx.constraintlayout.solver.SolverVariable r36, androidx.constraintlayout.solver.SolverVariable r37, androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour r38, boolean r39, androidx.constraintlayout.solver.widgets.ConstraintAnchor r40, androidx.constraintlayout.solver.widgets.ConstraintAnchor r41, int r42, int r43, int r44, int r45, float r46, boolean r47, boolean r48, boolean r49, boolean r50, boolean r51, int r52, int r53, int r54, int r55, float r56, boolean r57) {
        /*
            Method dump skipped, instructions count: 1323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.m6110i(androidx.constraintlayout.solver.c, boolean, boolean, boolean, boolean, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.SolverVariable, androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour, boolean, androidx.constraintlayout.solver.widgets.ConstraintAnchor, androidx.constraintlayout.solver.widgets.ConstraintAnchor, int, int, int, int, float, boolean, boolean, boolean, boolean, boolean, int, int, int, int, float, boolean):void");
    }

    /* renamed from: i0 */
    public boolean mo6111i0() {
        if (this.f5371m) {
            return true;
        }
        return this.f5329K.m6033n() && this.f5333M.m6033n();
    }

    /* renamed from: j */
    public void m6112j(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i11) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z11;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    m6112j(type6, constraintWidget, type2, 0);
                    m6112j(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    mo6124p(type5).m6020a(constraintWidget.mo6124p(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    m6112j(type7, constraintWidget, type2, 0);
                    m6112j(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    mo6124p(type5).m6020a(constraintWidget.mo6124p(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor constraintAnchorMo6124p = mo6124p(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor constraintAnchorMo6124p2 = mo6124p(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor constraintAnchorMo6124p3 = mo6124p(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor constraintAnchorMo6124p4 = mo6124p(type11);
            boolean z12 = true;
            if ((constraintAnchorMo6124p == null || !constraintAnchorMo6124p.m6034o()) && (constraintAnchorMo6124p2 == null || !constraintAnchorMo6124p2.m6034o())) {
                m6112j(type8, constraintWidget, type8, 0);
                m6112j(type9, constraintWidget, type9, 0);
                z11 = true;
            } else {
                z11 = false;
            }
            if ((constraintAnchorMo6124p3 == null || !constraintAnchorMo6124p3.m6034o()) && (constraintAnchorMo6124p4 == null || !constraintAnchorMo6124p4.m6034o())) {
                m6112j(type10, constraintWidget, type10, 0);
                m6112j(type11, constraintWidget, type11, 0);
            } else {
                z12 = false;
            }
            if (z11 && z12) {
                mo6124p(type5).m6020a(constraintWidget.mo6124p(type5), 0);
                return;
            }
            if (z11) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                mo6124p(type12).m6020a(constraintWidget.mo6124p(type12), 0);
                return;
            } else {
                if (z12) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    mo6124p(type13).m6020a(constraintWidget.mo6124p(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorMo6124p5 = mo6124p(type4);
            ConstraintAnchor constraintAnchorMo6124p6 = constraintWidget.mo6124p(type2);
            ConstraintAnchor constraintAnchorMo6124p7 = mo6124p(ConstraintAnchor.Type.RIGHT);
            constraintAnchorMo6124p5.m6020a(constraintAnchorMo6124p6, 0);
            constraintAnchorMo6124p7.m6020a(constraintAnchorMo6124p6, 0);
            mo6124p(type14).m6020a(constraintAnchorMo6124p6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorMo6124p8 = constraintWidget.mo6124p(type2);
            mo6124p(type3).m6020a(constraintAnchorMo6124p8, 0);
            mo6124p(ConstraintAnchor.Type.BOTTOM).m6020a(constraintAnchorMo6124p8, 0);
            mo6124p(type15).m6020a(constraintAnchorMo6124p8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            mo6124p(type16).m6020a(constraintWidget.mo6124p(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            mo6124p(type17).m6020a(constraintWidget.mo6124p(type17), 0);
            mo6124p(type14).m6020a(constraintWidget.mo6124p(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            mo6124p(type18).m6020a(constraintWidget.mo6124p(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            mo6124p(type19).m6020a(constraintWidget.mo6124p(type19), 0);
            mo6124p(type15).m6020a(constraintWidget.mo6124p(type2), 0);
            return;
        }
        ConstraintAnchor constraintAnchorMo6124p9 = mo6124p(type);
        ConstraintAnchor constraintAnchorMo6124p10 = constraintWidget.mo6124p(type2);
        if (constraintAnchorMo6124p9.m6035p(constraintAnchorMo6124p10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor constraintAnchorMo6124p11 = mo6124p(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorMo6124p12 = mo6124p(ConstraintAnchor.Type.BOTTOM);
                if (constraintAnchorMo6124p11 != null) {
                    constraintAnchorMo6124p11.m6036q();
                }
                if (constraintAnchorMo6124p12 != null) {
                    constraintAnchorMo6124p12.m6036q();
                }
                i11 = 0;
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor constraintAnchorMo6124p13 = mo6124p(type20);
                if (constraintAnchorMo6124p13 != null) {
                    constraintAnchorMo6124p13.m6036q();
                }
                ConstraintAnchor constraintAnchorMo6124p14 = mo6124p(type5);
                if (constraintAnchorMo6124p14.m6029j() != constraintAnchorMo6124p10) {
                    constraintAnchorMo6124p14.m6036q();
                }
                ConstraintAnchor constraintAnchorM6026g = mo6124p(type).m6026g();
                ConstraintAnchor constraintAnchorMo6124p15 = mo6124p(type15);
                if (constraintAnchorMo6124p15.m6034o()) {
                    constraintAnchorM6026g.m6036q();
                    constraintAnchorMo6124p15.m6036q();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor constraintAnchorMo6124p16 = mo6124p(type5);
                if (constraintAnchorMo6124p16.m6029j() != constraintAnchorMo6124p10) {
                    constraintAnchorMo6124p16.m6036q();
                }
                ConstraintAnchor constraintAnchorM6026g2 = mo6124p(type).m6026g();
                ConstraintAnchor constraintAnchorMo6124p17 = mo6124p(type14);
                if (constraintAnchorMo6124p17.m6034o()) {
                    constraintAnchorM6026g2.m6036q();
                    constraintAnchorMo6124p17.m6036q();
                }
            }
            constraintAnchorMo6124p9.m6020a(constraintAnchorMo6124p10, i11);
        }
    }

    /* renamed from: j0 */
    public boolean m6113j0() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f5341U;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    /* renamed from: k */
    public void m6114k(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i11) {
        if (constraintAnchor.m6027h() == this) {
            m6112j(constraintAnchor.m6030k(), constraintAnchor2.m6027h(), constraintAnchor2.m6030k(), i11);
        }
    }

    /* renamed from: k0 */
    public void mo6115k0() {
        this.f5327J.m6036q();
        this.f5329K.m6036q();
        this.f5331L.m6036q();
        this.f5333M.m6036q();
        this.f5334N.m6036q();
        this.f5335O.m6036q();
        this.f5336P.m6036q();
        this.f5337Q.m6036q();
        this.f5342V = null;
        this.f5315D = 0.0f;
        this.f5343W = 0;
        this.f5344X = 0;
        this.f5345Y = 0.0f;
        this.f5346Z = -1;
        this.f5348a0 = 0;
        this.f5350b0 = 0;
        this.f5356e0 = 0;
        this.f5358f0 = 0;
        this.f5360g0 = 0;
        this.f5362h0 = 0;
        this.f5364i0 = 0;
        float f11 = f5308M0;
        this.f5366j0 = f11;
        this.f5368k0 = f11;
        DimensionBehaviour[] dimensionBehaviourArr = this.f5341U;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f5370l0 = null;
        this.f5372m0 = 0;
        this.f5374n0 = 0;
        this.f5378p0 = null;
        this.f5396y0 = false;
        this.f5398z0 = false;
        this.f5312B0 = 0;
        this.f5314C0 = 0;
        this.f5316D0 = false;
        this.f5318E0 = false;
        float[] fArr = this.f5320F0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f5373n = -1;
        this.f5375o = -1;
        int[] iArr = this.f5313C;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f5377p = 0;
        this.f5379q = 0;
        this.f5387u = 1.0f;
        this.f5393x = 1.0f;
        this.f5385t = Integer.MAX_VALUE;
        this.f5391w = Integer.MAX_VALUE;
        this.f5383s = 0;
        this.f5389v = 0;
        this.f5361h = false;
        this.f5309A = -1;
        this.f5311B = 1.0f;
        this.f5310A0 = false;
        boolean[] zArr = this.f5359g;
        zArr[0] = true;
        zArr[1] = true;
        this.f5321G = false;
        boolean[] zArr2 = this.f5340T;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f5363i = true;
    }

    /* renamed from: l */
    public void m6116l(ConstraintWidget constraintWidget, float f11, int i11) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        m6093a0(type, constraintWidget, type, i11, 0);
        this.f5315D = f11;
    }

    /* renamed from: l0 */
    public void m6117l0() {
        ConstraintWidget constraintWidgetM6063L = m6063L();
        if (constraintWidgetM6063L != null && (constraintWidgetM6063L instanceof C1481d) && ((C1481d) m6063L()).m6265y1()) {
            return;
        }
        int size = this.f5339S.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((ConstraintAnchor) this.f5339S.get(i11)).m6036q();
        }
    }

    /* renamed from: m */
    public void mo6118m(ConstraintWidget constraintWidget, HashMap map) {
        this.f5373n = constraintWidget.f5373n;
        this.f5375o = constraintWidget.f5375o;
        this.f5377p = constraintWidget.f5377p;
        this.f5379q = constraintWidget.f5379q;
        int[] iArr = this.f5381r;
        int[] iArr2 = constraintWidget.f5381r;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f5383s = constraintWidget.f5383s;
        this.f5385t = constraintWidget.f5385t;
        this.f5389v = constraintWidget.f5389v;
        this.f5391w = constraintWidget.f5391w;
        this.f5393x = constraintWidget.f5393x;
        this.f5395y = constraintWidget.f5395y;
        this.f5397z = constraintWidget.f5397z;
        this.f5309A = constraintWidget.f5309A;
        this.f5311B = constraintWidget.f5311B;
        int[] iArr3 = constraintWidget.f5313C;
        this.f5313C = Arrays.copyOf(iArr3, iArr3.length);
        this.f5315D = constraintWidget.f5315D;
        this.f5317E = constraintWidget.f5317E;
        this.f5319F = constraintWidget.f5319F;
        this.f5327J.m6036q();
        this.f5329K.m6036q();
        this.f5331L.m6036q();
        this.f5333M.m6036q();
        this.f5334N.m6036q();
        this.f5335O.m6036q();
        this.f5336P.m6036q();
        this.f5337Q.m6036q();
        this.f5341U = (DimensionBehaviour[]) Arrays.copyOf(this.f5341U, 2);
        this.f5342V = this.f5342V == null ? null : (ConstraintWidget) map.get(constraintWidget.f5342V);
        this.f5343W = constraintWidget.f5343W;
        this.f5344X = constraintWidget.f5344X;
        this.f5345Y = constraintWidget.f5345Y;
        this.f5346Z = constraintWidget.f5346Z;
        this.f5348a0 = constraintWidget.f5348a0;
        this.f5350b0 = constraintWidget.f5350b0;
        this.f5352c0 = constraintWidget.f5352c0;
        this.f5354d0 = constraintWidget.f5354d0;
        this.f5356e0 = constraintWidget.f5356e0;
        this.f5358f0 = constraintWidget.f5358f0;
        this.f5360g0 = constraintWidget.f5360g0;
        this.f5362h0 = constraintWidget.f5362h0;
        this.f5364i0 = constraintWidget.f5364i0;
        this.f5366j0 = constraintWidget.f5366j0;
        this.f5368k0 = constraintWidget.f5368k0;
        this.f5370l0 = constraintWidget.f5370l0;
        this.f5372m0 = constraintWidget.f5372m0;
        this.f5374n0 = constraintWidget.f5374n0;
        this.f5376o0 = constraintWidget.f5376o0;
        this.f5378p0 = constraintWidget.f5378p0;
        this.f5380q0 = constraintWidget.f5380q0;
        this.f5382r0 = constraintWidget.f5382r0;
        this.f5384s0 = constraintWidget.f5384s0;
        this.f5386t0 = constraintWidget.f5386t0;
        this.f5388u0 = constraintWidget.f5388u0;
        this.f5390v0 = constraintWidget.f5390v0;
        this.f5392w0 = constraintWidget.f5392w0;
        this.f5394x0 = constraintWidget.f5394x0;
        this.f5396y0 = constraintWidget.f5396y0;
        this.f5398z0 = constraintWidget.f5398z0;
        this.f5312B0 = constraintWidget.f5312B0;
        this.f5314C0 = constraintWidget.f5314C0;
        this.f5316D0 = constraintWidget.f5316D0;
        this.f5318E0 = constraintWidget.f5318E0;
        float[] fArr = this.f5320F0;
        float[] fArr2 = constraintWidget.f5320F0;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.f5322G0;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.f5322G0;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.f5324H0;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.f5324H0;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.f5326I0;
        this.f5326I0 = constraintWidget2 == null ? null : (ConstraintWidget) map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.f5328J0;
        this.f5328J0 = constraintWidget3 != null ? (ConstraintWidget) map.get(constraintWidget3) : null;
    }

    /* renamed from: m0 */
    public void m6119m0() {
        this.f5369l = false;
        this.f5371m = false;
        int size = this.f5339S.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((ConstraintAnchor) this.f5339S.get(i11)).m6037r();
        }
    }

    /* renamed from: n */
    public void m6120n(C1458c c1458c) {
        c1458c.m5996q(this.f5327J);
        c1458c.m5996q(this.f5329K);
        c1458c.m5996q(this.f5331L);
        c1458c.m5996q(this.f5333M);
        if (this.f5360g0 > 0) {
            c1458c.m5996q(this.f5334N);
        }
    }

    /* renamed from: n0 */
    public void mo6121n0(C15291a c15291a) {
        this.f5327J.m6038s(c15291a);
        this.f5329K.m6038s(c15291a);
        this.f5331L.m6038s(c15291a);
        this.f5333M.m6038s(c15291a);
        this.f5334N.m6038s(c15291a);
        this.f5337Q.m6038s(c15291a);
        this.f5335O.m6038s(c15291a);
        this.f5336P.m6038s(c15291a);
    }

    /* renamed from: o */
    public void m6122o() {
        if (this.f5355e == null) {
            this.f5355e = new C1475k(this);
        }
        if (this.f5357f == null) {
            this.f5357f = new C1477m(this);
        }
    }

    /* renamed from: o0 */
    public void m6123o0(int i11) {
        this.f5360g0 = i11;
        this.f5317E = i11 > 0;
    }

    /* renamed from: p */
    public ConstraintAnchor mo6124p(ConstraintAnchor.Type type) {
        switch (C1462a.f5399a[type.ordinal()]) {
            case 1:
                return this.f5327J;
            case 2:
                return this.f5329K;
            case 3:
                return this.f5331L;
            case 4:
                return this.f5333M;
            case 5:
                return this.f5334N;
            case 6:
                return this.f5337Q;
            case 7:
                return this.f5335O;
            case 8:
                return this.f5336P;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* renamed from: p0 */
    public void m6125p0(Object obj) {
        this.f5370l0 = obj;
    }

    /* renamed from: q */
    public int m6126q() {
        return this.f5360g0;
    }

    /* renamed from: q0 */
    public void m6127q0(String str) {
        this.f5376o0 = str;
    }

    /* renamed from: r */
    public float m6128r(int i11) {
        if (i11 == 0) {
            return this.f5366j0;
        }
        if (i11 == 1) {
            return this.f5368k0;
        }
        return -1.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0087 A[PHI: r0
  0x0087: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:39:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0087 -> B:41:0x0088). Please report as a decompilation issue!!! */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m6129r0(java.lang.String r9) throws java.lang.NumberFormatException {
        /*
            r8 = this;
            r0 = 0
            if (r9 == 0) goto L91
            int r1 = r9.length()
            if (r1 != 0) goto Lb
            goto L91
        Lb:
            int r1 = r9.length()
            r2 = 44
            int r2 = r9.indexOf(r2)
            r3 = 0
            r4 = 1
            r5 = -1
            if (r2 <= 0) goto L39
            int r6 = r1 + (-1)
            if (r2 >= r6) goto L39
            java.lang.String r6 = r9.substring(r3, r2)
            java.lang.String r7 = "W"
            boolean r7 = r6.equalsIgnoreCase(r7)
            if (r7 == 0) goto L2b
            goto L36
        L2b:
            java.lang.String r3 = "H"
            boolean r3 = r6.equalsIgnoreCase(r3)
            if (r3 == 0) goto L35
            r3 = 1
            goto L36
        L35:
            r3 = -1
        L36:
            int r2 = r2 + r4
            r5 = r3
            r3 = r2
        L39:
            r2 = 58
            int r2 = r9.indexOf(r2)
            if (r2 < 0) goto L77
            int r1 = r1 - r4
            if (r2 >= r1) goto L77
            java.lang.String r1 = r9.substring(r3, r2)
            int r2 = r2 + r4
            java.lang.String r9 = r9.substring(r2)
            int r2 = r1.length()
            if (r2 <= 0) goto L87
            int r2 = r9.length()
            if (r2 <= 0) goto L87
            float r1 = java.lang.Float.parseFloat(r1)     // Catch: java.lang.NumberFormatException -> L86
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 <= 0) goto L87
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 <= 0) goto L87
            if (r5 != r4) goto L71
            float r9 = r9 / r1
            float r9 = java.lang.Math.abs(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L88
        L71:
            float r1 = r1 / r9
            float r9 = java.lang.Math.abs(r1)     // Catch: java.lang.NumberFormatException -> L86
            goto L88
        L77:
            java.lang.String r9 = r9.substring(r3)
            int r1 = r9.length()
            if (r1 <= 0) goto L87
            float r9 = java.lang.Float.parseFloat(r9)     // Catch: java.lang.NumberFormatException -> L86
            goto L88
        L86:
        L87:
            r9 = 0
        L88:
            int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r0 <= 0) goto L90
            r8.f5345Y = r9
            r8.f5346Z = r5
        L90:
            return
        L91:
            r8.f5345Y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintWidget.m6129r0(java.lang.String):void");
    }

    /* renamed from: s */
    public int m6130s() {
        return m6085W() + this.f5344X;
    }

    /* renamed from: s0 */
    public void m6131s0(int i11) {
        if (this.f5317E) {
            int i12 = i11 - this.f5360g0;
            int i13 = this.f5344X + i12;
            this.f5350b0 = i12;
            this.f5329K.m6039t(i12);
            this.f5333M.m6039t(i13);
            this.f5334N.m6039t(i11);
            this.f5371m = true;
        }
    }

    /* renamed from: t */
    public Object m6132t() {
        return this.f5370l0;
    }

    /* renamed from: t0 */
    public void m6133t0(int i11, int i12) {
        this.f5327J.m6039t(i11);
        this.f5331L.m6039t(i12);
        this.f5348a0 = i11;
        this.f5343W = i12 - i11;
        this.f5369l = true;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (this.f5378p0 != null) {
            str = "type: " + this.f5378p0 + " ";
        } else {
            str = "";
        }
        sb2.append(str);
        if (this.f5376o0 != null) {
            str2 = "id: " + this.f5376o0 + " ";
        }
        sb2.append(str2);
        sb2.append("(");
        sb2.append(this.f5348a0);
        sb2.append(AVFSCacheConstants.COMMA_SEP);
        sb2.append(this.f5350b0);
        sb2.append(") - (");
        sb2.append(this.f5343W);
        sb2.append(" x ");
        sb2.append(this.f5344X);
        sb2.append(")");
        return sb2.toString();
    }

    /* renamed from: u */
    public String m6134u() {
        return this.f5376o0;
    }

    /* renamed from: u0 */
    public void m6135u0(int i11) {
        this.f5327J.m6039t(i11);
        this.f5348a0 = i11;
    }

    /* renamed from: v */
    public DimensionBehaviour m6136v(int i11) {
        if (i11 == 0) {
            return m6043B();
        }
        if (i11 == 1) {
            return m6075R();
        }
        return null;
    }

    /* renamed from: v0 */
    public void m6137v0(int i11) {
        this.f5329K.m6039t(i11);
        this.f5350b0 = i11;
    }

    /* renamed from: w */
    public float m6138w() {
        return this.f5345Y;
    }

    /* renamed from: w0 */
    public void m6139w0(int i11, int i12) {
        this.f5329K.m6039t(i11);
        this.f5333M.m6039t(i12);
        this.f5350b0 = i11;
        this.f5344X = i12 - i11;
        if (this.f5317E) {
            this.f5334N.m6039t(i11 + this.f5360g0);
        }
        this.f5371m = true;
    }

    /* renamed from: x */
    public int m6140x() {
        return this.f5346Z;
    }

    /* renamed from: x0 */
    public void m6141x0(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17 = i13 - i11;
        int i18 = i14 - i12;
        this.f5348a0 = i11;
        this.f5350b0 = i12;
        if (this.f5374n0 == 8) {
            this.f5343W = 0;
            this.f5344X = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f5341U;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i17 < (i16 = this.f5343W)) {
            i17 = i16;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i18 < (i15 = this.f5344X)) {
            i18 = i15;
        }
        this.f5343W = i17;
        this.f5344X = i18;
        int i19 = this.f5364i0;
        if (i18 < i19) {
            this.f5344X = i19;
        }
        int i21 = this.f5362h0;
        if (i17 < i21) {
            this.f5343W = i21;
        }
    }

    /* renamed from: y */
    public int m6142y() {
        if (this.f5374n0 == 8) {
            return 0;
        }
        return this.f5344X;
    }

    /* renamed from: y0 */
    public void m6143y0(boolean z11) {
        this.f5317E = z11;
    }

    /* renamed from: z */
    public float m6144z() {
        return this.f5366j0;
    }

    /* renamed from: z0 */
    public void m6145z0(int i11) {
        this.f5344X = i11;
        int i12 = this.f5364i0;
        if (i11 < i12) {
            this.f5344X = i12;
        }
    }
}
