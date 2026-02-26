package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.Arrays;
import p255h2.AbstractC15011b;

/* renamed from: androidx.constraintlayout.motion.widget.r */
/* loaded from: classes3.dex */
public abstract class AbstractC1453r {

    /* renamed from: a */
    public AbstractC15011b f5161a;

    /* renamed from: b */
    public int[] f5162b = new int[10];

    /* renamed from: c */
    public float[] f5163c = new float[10];

    /* renamed from: d */
    public int f5164d;

    /* renamed from: e */
    public String f5165e;

    /* renamed from: androidx.constraintlayout.motion.widget.r$a */
    public static class a extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setAlpha(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$b */
    public static class b extends AbstractC1453r {

        /* renamed from: f */
        public String f5166f;

        /* renamed from: g */
        public SparseArray f5167g;

        /* renamed from: h */
        public float[] f5168h;

        public b(String str, SparseArray sparseArray) {
            this.f5166f = str.split(",")[1];
            this.f5167g = sparseArray;
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: e */
        public void mo5887e(int i11, float f11) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f5161a.mo52449e(f11, this.f5168h);
            ((ConstraintAttribute) this.f5167g.valueAt(0)).m6378i(view, this.f5168h);
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: h */
        public void mo5890h(int i11) {
            int size = this.f5167g.size();
            int iM6377f = ((ConstraintAttribute) this.f5167g.valueAt(0)).m6377f();
            double[] dArr = new double[size];
            this.f5168h = new float[iM6377f];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, iM6377f);
            for (int i12 = 0; i12 < size; i12++) {
                int iKeyAt = this.f5167g.keyAt(i12);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f5167g.valueAt(i12);
                dArr[i12] = iKeyAt * 0.01d;
                constraintAttribute.m6376e(this.f5168h);
                int i13 = 0;
                while (true) {
                    if (i13 < this.f5168h.length) {
                        dArr2[i12][i13] = r6[i13];
                        i13++;
                    }
                }
            }
            this.f5161a = AbstractC15011b.m52464a(i11, dArr, dArr2);
        }

        /* renamed from: i */
        public void m5891i(int i11, ConstraintAttribute constraintAttribute) {
            this.f5167g.append(i11, constraintAttribute);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$c */
    public static class c extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setElevation(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$d */
    public static class d extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
        }

        /* renamed from: i */
        public void m5892i(View view, float f11, double d11, double d12) {
            view.setRotation(m5885a(f11) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$e */
    public static class e extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setPivotX(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$f */
    public static class f extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setPivotY(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$g */
    public static class g extends AbstractC1453r {

        /* renamed from: f */
        public boolean f5169f = false;

        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m5885a(f11));
                return;
            }
            if (this.f5169f) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f5169f = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m5885a(f11)));
                } catch (IllegalAccessException e11) {
                    Log.e("SplineSet", "unable to setProgress", e11);
                } catch (InvocationTargetException e12) {
                    Log.e("SplineSet", "unable to setProgress", e12);
                }
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$h */
    public static class h extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setRotation(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$i */
    public static class i extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setRotationX(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$j */
    public static class j extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setRotationY(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$k */
    public static class k extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setScaleX(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$l */
    public static class l extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setScaleY(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$m */
    public static class m {
        /* renamed from: a */
        public static void m5893a(int[] iArr, float[] fArr, int i11, int i12) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i12;
            iArr2[1] = i11;
            int i13 = 2;
            while (i13 > 0) {
                int i14 = iArr2[i13 - 1];
                int i15 = i13 - 2;
                int i16 = iArr2[i15];
                if (i14 < i16) {
                    int iM5894b = m5894b(iArr, fArr, i14, i16);
                    iArr2[i15] = iM5894b - 1;
                    iArr2[i13 - 1] = i14;
                    int i17 = i13 + 1;
                    iArr2[i13] = i16;
                    i13 += 2;
                    iArr2[i17] = iM5894b + 1;
                } else {
                    i13 = i15;
                }
            }
        }

        /* renamed from: b */
        public static int m5894b(int[] iArr, float[] fArr, int i11, int i12) {
            int i13 = iArr[i12];
            int i14 = i11;
            while (i11 < i12) {
                if (iArr[i11] <= i13) {
                    m5895c(iArr, fArr, i14, i11);
                    i14++;
                }
                i11++;
            }
            m5895c(iArr, fArr, i14, i12);
            return i14;
        }

        /* renamed from: c */
        public static void m5895c(int[] iArr, float[] fArr, int i11, int i12) {
            int i13 = iArr[i11];
            iArr[i11] = iArr[i12];
            iArr[i12] = i13;
            float f11 = fArr[i11];
            fArr[i11] = fArr[i12];
            fArr[i12] = f11;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$n */
    public static class n extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setTranslationX(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$o */
    public static class o extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setTranslationY(m5885a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.r$p */
    public static class p extends AbstractC1453r {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1453r
        /* renamed from: f */
        public void mo5888f(View view, float f11) {
            view.setTranslationZ(m5885a(f11));
        }
    }

    /* renamed from: c */
    public static AbstractC1453r m5883c(String str, SparseArray sparseArray) {
        return new b(str, sparseArray);
    }

    /* renamed from: d */
    public static AbstractC1453r m5884d(String str) {
        str.getClass();
        switch (str) {
        }
        return new a();
    }

    /* renamed from: a */
    public float m5885a(float f11) {
        return (float) this.f5161a.mo52447c(f11, 0);
    }

    /* renamed from: b */
    public float m5886b(float f11) {
        return (float) this.f5161a.mo52450f(f11, 0);
    }

    /* renamed from: e */
    public void mo5887e(int i11, float f11) {
        int[] iArr = this.f5162b;
        if (iArr.length < this.f5164d + 1) {
            this.f5162b = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f5163c;
            this.f5163c = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f5162b;
        int i12 = this.f5164d;
        iArr2[i12] = i11;
        this.f5163c[i12] = f11;
        this.f5164d = i12 + 1;
    }

    /* renamed from: f */
    public abstract void mo5888f(View view, float f11);

    /* renamed from: g */
    public void m5889g(String str) {
        this.f5165e = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo5890h(int r10) {
        /*
            r9 = this;
            int r0 = r9.f5164d
            if (r0 != 0) goto L5
            return
        L5:
            int[] r1 = r9.f5162b
            float[] r2 = r9.f5163c
            r3 = 1
            int r0 = r0 - r3
            r4 = 0
            androidx.constraintlayout.motion.widget.AbstractC1453r.m.m5893a(r1, r2, r4, r0)
            r0 = 1
            r1 = 1
        L11:
            int r2 = r9.f5164d
            if (r0 >= r2) goto L24
            int[] r2 = r9.f5162b
            int r5 = r0 + (-1)
            r5 = r2[r5]
            r2 = r2[r0]
            if (r5 == r2) goto L21
            int r1 = r1 + 1
        L21:
            int r0 = r0 + 1
            goto L11
        L24:
            double[] r0 = new double[r1]
            r2 = 2
            int[] r2 = new int[r2]
            r2[r3] = r3
            r2[r4] = r1
            java.lang.Class r1 = java.lang.Double.TYPE
            java.lang.Object r1 = java.lang.reflect.Array.newInstance(r1, r2)
            double[][] r1 = (double[][]) r1
            r2 = 0
            r3 = 0
        L37:
            int r5 = r9.f5164d
            if (r2 >= r5) goto L64
            if (r2 <= 0) goto L48
            int[] r5 = r9.f5162b
            r6 = r5[r2]
            int r7 = r2 + (-1)
            r5 = r5[r7]
            if (r6 != r5) goto L48
            goto L61
        L48:
            int[] r5 = r9.f5162b
            r5 = r5[r2]
            double r5 = (double) r5
            r7 = 4576918229304087675(0x3f847ae147ae147b, double:0.01)
            double r5 = r5 * r7
            r0[r3] = r5
            r5 = r1[r3]
            float[] r6 = r9.f5163c
            r6 = r6[r2]
            double r6 = (double) r6
            r5[r4] = r6
            int r3 = r3 + 1
        L61:
            int r2 = r2 + 1
            goto L37
        L64:
            h2.b r10 = p255h2.AbstractC15011b.m52464a(r10, r0, r1)
            r9.f5161a = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.AbstractC1453r.mo5890h(int):void");
    }

    public String toString() {
        String str = this.f5165e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i11 = 0; i11 < this.f5164d; i11++) {
            str = str + "[" + this.f5162b[i11] + " , " + decimalFormat.format(this.f5163c[i11]) + "] ";
        }
        return str;
    }
}
