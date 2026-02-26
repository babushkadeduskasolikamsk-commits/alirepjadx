package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Arrays;
import java.util.LinkedHashMap;
import p255h2.C15012c;

/* renamed from: androidx.constraintlayout.motion.widget.p */
/* loaded from: classes3.dex */
public class C1451p implements Comparable {

    /* renamed from: p */
    public static String[] f5102p = {"position", "x", "y", "width", "height", "pathRotate"};

    /* renamed from: a */
    public C15012c f5103a;

    /* renamed from: c */
    public float f5105c;

    /* renamed from: d */
    public float f5106d;

    /* renamed from: e */
    public float f5107e;

    /* renamed from: f */
    public float f5108f;

    /* renamed from: g */
    public float f5109g;

    /* renamed from: h */
    public float f5110h;

    /* renamed from: b */
    public int f5104b = 0;

    /* renamed from: i */
    public float f5111i = Float.NaN;

    /* renamed from: j */
    public float f5112j = Float.NaN;

    /* renamed from: k */
    public int f5113k = AbstractC1438c.f5018a;

    /* renamed from: l */
    public LinkedHashMap f5114l = new LinkedHashMap();

    /* renamed from: m */
    public int f5115m = 0;

    /* renamed from: n */
    public double[] f5116n = new double[18];

    /* renamed from: o */
    public double[] f5117o = new double[18];

    /* renamed from: a */
    public void m5792a(C1496a.a aVar) {
        this.f5103a = C15012c.m52466c(aVar.f5796c.f5866c);
        C1496a.c cVar = aVar.f5796c;
        this.f5113k = cVar.f5867d;
        this.f5111i = cVar.f5870g;
        this.f5104b = cVar.f5868e;
        this.f5112j = aVar.f5795b.f5875e;
        for (String str : aVar.f5799f.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) aVar.f5799f.get(str);
            if (constraintAttribute.m6374c() != ConstraintAttribute.AttributeType.STRING_TYPE) {
                this.f5114l.put(str, constraintAttribute);
            }
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(C1451p c1451p) {
        return Float.compare(this.f5106d, c1451p.f5106d);
    }

    /* renamed from: c */
    public final boolean m5794c(float f11, float f12) {
        return (Float.isNaN(f11) || Float.isNaN(f12)) ? Float.isNaN(f11) != Float.isNaN(f12) : Math.abs(f11 - f12) > 1.0E-6f;
    }

    /* renamed from: e */
    public void m5795e(C1451p c1451p, boolean[] zArr, String[] strArr, boolean z11) {
        zArr[0] = zArr[0] | m5794c(this.f5106d, c1451p.f5106d);
        zArr[1] = zArr[1] | m5794c(this.f5107e, c1451p.f5107e) | z11;
        zArr[2] = z11 | m5794c(this.f5108f, c1451p.f5108f) | zArr[2];
        zArr[3] = zArr[3] | m5794c(this.f5109g, c1451p.f5109g);
        zArr[4] = m5794c(this.f5110h, c1451p.f5110h) | zArr[4];
    }

    /* renamed from: i */
    public void m5796i(double[] dArr, int[] iArr) {
        float[] fArr = {this.f5106d, this.f5107e, this.f5108f, this.f5109g, this.f5110h, this.f5111i};
        int i11 = 0;
        for (int i12 : iArr) {
            if (i12 < 6) {
                dArr[i11] = fArr[r1];
                i11++;
            }
        }
    }

    /* renamed from: j */
    public void m5797j(int[] iArr, double[] dArr, float[] fArr, int i11) {
        float f11 = this.f5107e;
        float f12 = this.f5108f;
        float f13 = this.f5109g;
        float f14 = this.f5110h;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f15 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                f11 = f15;
            } else if (i13 == 2) {
                f12 = f15;
            } else if (i13 == 3) {
                f13 = f15;
            } else if (i13 == 4) {
                f14 = f15;
            }
        }
        fArr[i11] = f11 + (f13 / 2.0f) + 0.0f;
        fArr[i11 + 1] = f12 + (f14 / 2.0f) + 0.0f;
    }

    /* renamed from: k */
    public int m5798k(String str, double[] dArr, int i11) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f5114l.get(str);
        if (constraintAttribute.m6377f() == 1) {
            dArr[i11] = constraintAttribute.m6375d();
            return 1;
        }
        int iM6377f = constraintAttribute.m6377f();
        constraintAttribute.m6376e(new float[iM6377f]);
        int i12 = 0;
        while (i12 < iM6377f) {
            dArr[i11] = r1[i12];
            i12++;
            i11++;
        }
        return iM6377f;
    }

    /* renamed from: l */
    public int m5799l(String str) {
        return ((ConstraintAttribute) this.f5114l.get(str)).m6377f();
    }

    /* renamed from: m */
    public void m5800m(int[] iArr, double[] dArr, float[] fArr, int i11) {
        float f11 = this.f5107e;
        float f12 = this.f5108f;
        float f13 = this.f5109g;
        float f14 = this.f5110h;
        for (int i12 = 0; i12 < iArr.length; i12++) {
            float f15 = (float) dArr[i12];
            int i13 = iArr[i12];
            if (i13 == 1) {
                f11 = f15;
            } else if (i13 == 2) {
                f12 = f15;
            } else if (i13 == 3) {
                f13 = f15;
            } else if (i13 == 4) {
                f14 = f15;
            }
        }
        float f16 = f13 + f11;
        float f17 = f14 + f12;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i11] = f11 + 0.0f;
        fArr[i11 + 1] = f12 + 0.0f;
        fArr[i11 + 2] = f16 + 0.0f;
        fArr[i11 + 3] = f12 + 0.0f;
        fArr[i11 + 4] = f16 + 0.0f;
        int i14 = i11 + 6;
        fArr[i11 + 5] = f17 + 0.0f;
        fArr[i14] = f11 + 0.0f;
        fArr[i11 + 7] = f17 + 0.0f;
    }

    /* renamed from: n */
    public boolean m5801n(String str) {
        return this.f5114l.containsKey(str);
    }

    /* renamed from: o */
    public void m5802o(float f11, float f12, float f13, float f14) {
        this.f5107e = f11;
        this.f5108f = f12;
        this.f5109g = f13;
        this.f5110h = f14;
    }

    /* renamed from: p */
    public void m5803p(float f11, float f12, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        float f16 = 0.0f;
        for (int i11 = 0; i11 < iArr.length; i11++) {
            float f17 = (float) dArr[i11];
            double d11 = dArr2[i11];
            int i12 = iArr[i11];
            if (i12 == 1) {
                f13 = f17;
            } else if (i12 == 2) {
                f15 = f17;
            } else if (i12 == 3) {
                f14 = f17;
            } else if (i12 == 4) {
                f16 = f17;
            }
        }
        float f18 = f13 - ((0.0f * f14) / 2.0f);
        float f19 = f15 - ((0.0f * f16) / 2.0f);
        fArr[0] = (f18 * (1.0f - f11)) + (((f14 * 1.0f) + f18) * f11) + 0.0f;
        fArr[1] = (f19 * (1.0f - f12)) + (((f16 * 1.0f) + f19) * f12) + 0.0f;
    }

    /* renamed from: q */
    public void m5804q(View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f11;
        float f12;
        float f13 = this.f5107e;
        float f14 = this.f5108f;
        float f15 = this.f5109g;
        float f16 = this.f5110h;
        if (iArr.length != 0 && this.f5116n.length <= iArr[iArr.length - 1]) {
            int i11 = iArr[iArr.length - 1] + 1;
            this.f5116n = new double[i11];
            this.f5117o = new double[i11];
        }
        Arrays.fill(this.f5116n, Double.NaN);
        int i12 = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            double[] dArr4 = this.f5116n;
            int i14 = iArr[i13];
            dArr4[i14] = dArr[i13];
            this.f5117o[i14] = dArr2[i13];
        }
        float f17 = Float.NaN;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f21 = 0.0f;
        float f22 = 0.0f;
        while (true) {
            double[] dArr5 = this.f5116n;
            if (i12 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i12]) && (dArr3 == null || dArr3[i12] == 0.0d)) {
                f11 = f17;
                f12 = f13;
            } else {
                double d11 = dArr3 != null ? dArr3[i12] : 0.0d;
                if (!Double.isNaN(this.f5116n[i12])) {
                    d11 = this.f5116n[i12] + d11;
                }
                f11 = f17;
                float f23 = (float) d11;
                f12 = f13;
                float f24 = (float) this.f5117o[i12];
                if (i12 != 1) {
                    if (i12 == 2) {
                        f21 = f24;
                        f13 = f12;
                        f14 = f23;
                    } else if (i12 == 3) {
                        f19 = f24;
                        f13 = f12;
                        f15 = f23;
                    } else if (i12 == 4) {
                        f22 = f24;
                        f13 = f12;
                        f16 = f23;
                    } else if (i12 == 5) {
                        f13 = f12;
                        f17 = f23;
                    }
                    f17 = f11;
                } else {
                    f17 = f11;
                    f18 = f24;
                    f13 = f23;
                }
                i12++;
            }
            f13 = f12;
            f17 = f11;
            i12++;
        }
        float f25 = f17;
        float f26 = f13;
        if (!Float.isNaN(f25)) {
            view.setRotation((float) ((Float.isNaN(Float.NaN) ? 0.0f : Float.NaN) + f25 + Math.toDegrees(Math.atan2(f21 + (f22 / 2.0f), f18 + (f19 / 2.0f)))));
        } else if (!Float.isNaN(Float.NaN)) {
            view.setRotation(Float.NaN);
        }
        float f27 = f26 + 0.5f;
        int i15 = (int) f27;
        float f28 = f14 + 0.5f;
        int i16 = (int) f28;
        int i17 = (int) (f27 + f15);
        int i18 = (int) (f28 + f16);
        int i19 = i17 - i15;
        int i21 = i18 - i16;
        if (i19 != view.getMeasuredWidth() || i21 != view.getMeasuredHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i19, UCCore.VERIFY_POLICY_QUICK), View.MeasureSpec.makeMeasureSpec(i21, UCCore.VERIFY_POLICY_QUICK));
        }
        view.layout(i15, i16, i17, i18);
    }
}
