package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import p255h2.AbstractC15011b;

/* renamed from: androidx.constraintlayout.motion.widget.s */
/* loaded from: classes3.dex */
public abstract class AbstractC1454s {

    /* renamed from: k */
    public static float f5170k = 6.2831855f;

    /* renamed from: a */
    public AbstractC15011b f5171a;

    /* renamed from: e */
    public int f5175e;

    /* renamed from: f */
    public String f5176f;

    /* renamed from: i */
    public long f5179i;

    /* renamed from: b */
    public int f5172b = 0;

    /* renamed from: c */
    public int[] f5173c = new int[10];

    /* renamed from: d */
    public float[][] f5174d = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 10, 3);

    /* renamed from: g */
    public float[] f5177g = new float[3];

    /* renamed from: h */
    public boolean f5178h = false;

    /* renamed from: j */
    public float f5180j = Float.NaN;

    /* renamed from: androidx.constraintlayout.motion.widget.s$a */
    public static class a extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setAlpha(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$b */
    public static class b extends AbstractC1454s {

        /* renamed from: l */
        public String f5181l;

        /* renamed from: m */
        public SparseArray f5182m;

        /* renamed from: n */
        public SparseArray f5183n = new SparseArray();

        /* renamed from: o */
        public float[] f5184o;

        /* renamed from: p */
        public float[] f5185p;

        public b(String str, SparseArray sparseArray) {
            this.f5181l = str.split(",")[1];
            this.f5182m = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f5171a.mo52449e(f11, this.f5184o);
            float[] fArr = this.f5184o;
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            long j12 = j11 - this.f5179i;
            if (Float.isNaN(this.f5180j)) {
                float fM5748a = c1440e.m5748a(view, this.f5181l, 0);
                this.f5180j = fM5748a;
                if (Float.isNaN(fM5748a)) {
                    this.f5180j = 0.0f;
                }
            }
            float f14 = (float) ((this.f5180j + ((j12 * 1.0E-9d) * f12)) % 1.0d);
            this.f5180j = f14;
            this.f5179i = j11;
            float fM5898a = m5898a(f14);
            this.f5178h = false;
            int i11 = 0;
            while (true) {
                float[] fArr2 = this.f5185p;
                if (i11 >= fArr2.length) {
                    break;
                }
                boolean z11 = this.f5178h;
                float f15 = this.f5184o[i11];
                this.f5178h = z11 | (((double) f15) != 0.0d);
                fArr2[i11] = (f15 * fM5898a) + f13;
                i11++;
            }
            ((ConstraintAttribute) this.f5182m.valueAt(0)).m6378i(view, this.f5185p);
            if (f12 != 0.0f) {
                this.f5178h = true;
            }
            return this.f5178h;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: h */
        public void mo5903h(int i11) {
            int size = this.f5182m.size();
            int iM6377f = ((ConstraintAttribute) this.f5182m.valueAt(0)).m6377f();
            double[] dArr = new double[size];
            int i12 = iM6377f + 2;
            this.f5184o = new float[i12];
            this.f5185p = new float[iM6377f];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i12);
            for (int i13 = 0; i13 < size; i13++) {
                int iKeyAt = this.f5182m.keyAt(i13);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f5182m.valueAt(i13);
                float[] fArr = (float[]) this.f5183n.valueAt(i13);
                dArr[i13] = iKeyAt * 0.01d;
                constraintAttribute.m6376e(this.f5184o);
                int i14 = 0;
                while (true) {
                    if (i14 < this.f5184o.length) {
                        dArr2[i13][i14] = r8[i14];
                        i14++;
                    }
                }
                double[] dArr3 = dArr2[i13];
                dArr3[iM6377f] = fArr[0];
                dArr3[iM6377f + 1] = fArr[1];
            }
            this.f5171a = AbstractC15011b.m52464a(i11, dArr, dArr2);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$c */
    public static class c extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setElevation(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$d */
    public static class d extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            return this.f5178h;
        }

        /* renamed from: i */
        public boolean m5904i(View view, C1440e c1440e, float f11, long j11, double d11, double d12) {
            view.setRotation(m5899b(f11, j11, view, c1440e) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$e */
    public static class e extends AbstractC1454s {

        /* renamed from: l */
        public boolean f5186l = false;

        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            e eVar;
            Method method;
            if (view instanceof MotionLayout) {
                eVar = this;
                ((MotionLayout) view).setProgress(m5899b(f11, j11, view, c1440e));
            } else {
                eVar = this;
                if (eVar.f5186l) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    eVar.f5186l = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(eVar.m5899b(f11, j11, view, c1440e)));
                    } catch (IllegalAccessException e11) {
                        Log.e("SplineSet", "unable to setProgress", e11);
                    } catch (InvocationTargetException e12) {
                        Log.e("SplineSet", "unable to setProgress", e12);
                    }
                }
            }
            return eVar.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$f */
    public static class f extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setRotation(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$g */
    public static class g extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setRotationX(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$h */
    public static class h extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setRotationY(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$i */
    public static class i extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setScaleX(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$j */
    public static class j extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setScaleY(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$k */
    public static class k {
        /* renamed from: a */
        public static void m5905a(int[] iArr, float[][] fArr, int i11, int i12) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i12;
            iArr2[1] = i11;
            int i13 = 2;
            while (i13 > 0) {
                int i14 = iArr2[i13 - 1];
                int i15 = i13 - 2;
                int i16 = iArr2[i15];
                if (i14 < i16) {
                    int iM5906b = m5906b(iArr, fArr, i14, i16);
                    iArr2[i15] = iM5906b - 1;
                    iArr2[i13 - 1] = i14;
                    int i17 = i13 + 1;
                    iArr2[i13] = i16;
                    i13 += 2;
                    iArr2[i17] = iM5906b + 1;
                } else {
                    i13 = i15;
                }
            }
        }

        /* renamed from: b */
        public static int m5906b(int[] iArr, float[][] fArr, int i11, int i12) {
            int i13 = iArr[i12];
            int i14 = i11;
            while (i11 < i12) {
                if (iArr[i11] <= i13) {
                    m5907c(iArr, fArr, i14, i11);
                    i14++;
                }
                i11++;
            }
            m5907c(iArr, fArr, i14, i12);
            return i14;
        }

        /* renamed from: c */
        public static void m5907c(int[] iArr, float[][] fArr, int i11, int i12) {
            int i13 = iArr[i11];
            iArr[i11] = iArr[i12];
            iArr[i12] = i13;
            float[] fArr2 = fArr[i11];
            fArr[i11] = fArr[i12];
            fArr[i12] = fArr2;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$l */
    public static class l extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setTranslationX(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$m */
    public static class m extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setTranslationY(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.s$n */
    public static class n extends AbstractC1454s {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1454s
        /* renamed from: e */
        public boolean mo5900e(View view, float f11, long j11, C1440e c1440e) {
            view.setTranslationZ(m5899b(f11, j11, view, c1440e));
            return this.f5178h;
        }
    }

    /* renamed from: c */
    public static AbstractC1454s m5896c(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    /* renamed from: d */
    public static AbstractC1454s m5897d(String str, long j11) {
        AbstractC1454s gVar;
        str.getClass();
        switch (str) {
            case "rotationX":
                gVar = new g();
                break;
            case "rotationY":
                gVar = new h();
                break;
            case "translationX":
                gVar = new l();
                break;
            case "translationY":
                gVar = new m();
                break;
            case "translationZ":
                gVar = new n();
                break;
            case "progress":
                gVar = new e();
                break;
            case "scaleX":
                gVar = new i();
                break;
            case "scaleY":
                gVar = new j();
                break;
            case "rotation":
                gVar = new f();
                break;
            case "elevation":
                gVar = new c();
                break;
            case "transitionPathRotate":
                gVar = new d();
                break;
            case "alpha":
                gVar = new a();
                break;
            default:
                return null;
        }
        gVar.m5901f(j11);
        return gVar;
    }

    /* renamed from: a */
    public float m5898a(float f11) {
        float fAbs;
        switch (this.f5172b) {
            case 1:
                return Math.signum(f11 * f5170k);
            case 2:
                fAbs = Math.abs(f11);
                break;
            case 3:
                return (((f11 * 2.0f) + 1.0f) % 2.0f) - 1.0f;
            case 4:
                fAbs = ((f11 * 2.0f) + 1.0f) % 2.0f;
                break;
            case 5:
                return (float) Math.cos(f11 * f5170k);
            case 6:
                float fAbs2 = 1.0f - Math.abs(((f11 * 4.0f) % 4.0f) - 2.0f);
                fAbs = fAbs2 * fAbs2;
                break;
            default:
                return (float) Math.sin(f11 * f5170k);
        }
        return 1.0f - fAbs;
    }

    /* renamed from: b */
    public float m5899b(float f11, long j11, View view, C1440e c1440e) {
        this.f5171a.mo52449e(f11, this.f5177g);
        float[] fArr = this.f5177g;
        float f12 = fArr[1];
        if (f12 == 0.0f) {
            this.f5178h = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f5180j)) {
            float fM5748a = c1440e.m5748a(view, this.f5176f, 0);
            this.f5180j = fM5748a;
            if (Float.isNaN(fM5748a)) {
                this.f5180j = 0.0f;
            }
        }
        float f13 = (float) ((this.f5180j + (((j11 - this.f5179i) * 1.0E-9d) * f12)) % 1.0d);
        this.f5180j = f13;
        c1440e.m5749b(view, this.f5176f, 0, f13);
        this.f5179i = j11;
        float f14 = this.f5177g[0];
        float fM5898a = (m5898a(this.f5180j) * f14) + this.f5177g[2];
        this.f5178h = (f14 == 0.0f && f12 == 0.0f) ? false : true;
        return fM5898a;
    }

    /* renamed from: e */
    public abstract boolean mo5900e(View view, float f11, long j11, C1440e c1440e);

    /* renamed from: f */
    public void m5901f(long j11) {
        this.f5179i = j11;
    }

    /* renamed from: g */
    public void m5902g(String str) {
        this.f5176f = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo5903h(int r12) {
        /*
            r11 = this;
            int r0 = r11.f5175e
            if (r0 != 0) goto L1d
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r0 = "Error no points added to "
            r12.append(r0)
            java.lang.String r0 = r11.f5176f
            r12.append(r0)
            java.lang.String r12 = r12.toString()
            java.lang.String r0 = "SplineSet"
            android.util.Log.e(r0, r12)
            return
        L1d:
            int[] r1 = r11.f5173c
            float[][] r2 = r11.f5174d
            r3 = 1
            int r0 = r0 - r3
            r4 = 0
            androidx.constraintlayout.motion.widget.AbstractC1454s.k.m5905a(r1, r2, r4, r0)
            r0 = 1
            r1 = 0
        L29:
            int[] r2 = r11.f5173c
            int r5 = r2.length
            if (r0 >= r5) goto L3b
            r5 = r2[r0]
            int r6 = r0 + (-1)
            r2 = r2[r6]
            if (r5 == r2) goto L38
            int r1 = r1 + 1
        L38:
            int r0 = r0 + 1
            goto L29
        L3b:
            if (r1 != 0) goto L3e
            r1 = 1
        L3e:
            double[] r0 = new double[r1]
            r2 = 2
            int[] r5 = new int[r2]
            r6 = 3
            r5[r3] = r6
            r5[r4] = r1
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r5)
            double[][] r1 = (double[][]) r1
            r5 = 0
            r6 = 0
        L52:
            int r7 = r11.f5175e
            if (r5 >= r7) goto L8b
            if (r5 <= 0) goto L63
            int[] r7 = r11.f5173c
            r8 = r7[r5]
            int r9 = r5 + (-1)
            r7 = r7[r9]
            if (r8 != r7) goto L63
            goto L88
        L63:
            int[] r7 = r11.f5173c
            r7 = r7[r5]
            double r7 = (double) r7
            r9 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r7 = r7 * r9
            r0[r6] = r7
            r7 = r1[r6]
            float[][] r8 = r11.f5174d
            r8 = r8[r5]
            r9 = r8[r4]
            double r9 = (double) r9
            r7[r4] = r9
            r9 = r8[r3]
            double r9 = (double) r9
            r7[r3] = r9
            r8 = r8[r2]
            double r8 = (double) r8
            r7[r2] = r8
            int r6 = r6 + 1
        L88:
            int r5 = r5 + 1
            goto L52
        L8b:
            h2.b r12 = p255h2.AbstractC15011b.m52464a(r12, r0, r1)
            r11.f5171a = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.AbstractC1454s.mo5903h(int):void");
    }

    public String toString() {
        String str = this.f5176f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i11 = 0; i11 < this.f5175e; i11++) {
            str = str + "[" + this.f5173c[i11] + " , " + decimalFormat.format(this.f5174d[i11]) + "] ";
        }
        return str;
    }
}
