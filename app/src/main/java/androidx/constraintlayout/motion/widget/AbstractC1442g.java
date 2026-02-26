package androidx.constraintlayout.motion.widget;

import android.support.v4.media.AbstractC0272a;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintAttribute;
import com.taobao.orange.model.NameSpaceDO;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import p255h2.AbstractC15011b;
import p255h2.C15015f;

/* renamed from: androidx.constraintlayout.motion.widget.g */
/* loaded from: classes3.dex */
public abstract class AbstractC1442g {

    /* renamed from: a */
    public AbstractC15011b f5020a;

    /* renamed from: b */
    public d f5021b;

    /* renamed from: c */
    public ConstraintAttribute f5022c;

    /* renamed from: d */
    public String f5023d;

    /* renamed from: e */
    public int f5024e = 0;

    /* renamed from: f */
    public int f5025f = 0;

    /* renamed from: g */
    public ArrayList f5026g = new ArrayList();

    /* renamed from: androidx.constraintlayout.motion.widget.g$a */
    public class a implements Comparator {
        public a() {
        }

        /* renamed from: a */
        public int m5757a(p pVar, p pVar2) {
            throw null;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            AbstractC0272a.m854a(obj);
            AbstractC0272a.m854a(obj2);
            return m5757a(null, null);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$b */
    public static class b extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setAlpha(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$c */
    public static class c extends AbstractC1442g {

        /* renamed from: h */
        public float[] f5028h = new float[1];

        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            this.f5028h[0] = m5751a(f11);
            this.f5022c.m6378i(view, this.f5028h);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$d */
    public static class d {

        /* renamed from: a */
        public final int f5029a;

        /* renamed from: c */
        public float[] f5031c;

        /* renamed from: d */
        public double[] f5032d;

        /* renamed from: e */
        public float[] f5033e;

        /* renamed from: f */
        public float[] f5034f;

        /* renamed from: g */
        public float[] f5035g;

        /* renamed from: h */
        public int f5036h;

        /* renamed from: i */
        public AbstractC15011b f5037i;

        /* renamed from: j */
        public double[] f5038j;

        /* renamed from: k */
        public double[] f5039k;

        /* renamed from: l */
        public float f5040l;

        /* renamed from: b */
        public C15015f f5030b = new C15015f();

        /* renamed from: m */
        public HashMap f5041m = new HashMap();

        public d(int i11, int i12, int i13) {
            this.f5036h = i11;
            this.f5029a = i12;
            this.f5030b.m52479g(i11);
            this.f5031c = new float[i13];
            this.f5032d = new double[i13];
            this.f5033e = new float[i13];
            this.f5034f = new float[i13];
            this.f5035g = new float[i13];
        }

        /* renamed from: a */
        public double m5758a(float f11) {
            AbstractC15011b abstractC15011b = this.f5037i;
            if (abstractC15011b != null) {
                double d11 = f11;
                abstractC15011b.mo52451g(d11, this.f5039k);
                this.f5037i.mo52448d(d11, this.f5038j);
            } else {
                double[] dArr = this.f5039k;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
            }
            double d12 = f11;
            double dM52477e = this.f5030b.m52477e(d12);
            double dM52476d = this.f5030b.m52476d(d12);
            double[] dArr2 = this.f5039k;
            return dArr2[0] + (dM52477e * dArr2[1]) + (dM52476d * this.f5038j[1]);
        }

        /* renamed from: b */
        public double m5759b(float f11) {
            AbstractC15011b abstractC15011b = this.f5037i;
            if (abstractC15011b != null) {
                abstractC15011b.mo52448d(f11, this.f5038j);
            } else {
                double[] dArr = this.f5038j;
                dArr[0] = this.f5034f[0];
                dArr[1] = this.f5031c[0];
            }
            return this.f5038j[0] + (this.f5030b.m52477e(f11) * this.f5038j[1]);
        }

        /* renamed from: c */
        public void m5760c(float f11) {
            this.f5040l = f11;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f5032d.length, 2);
            float[] fArr = this.f5031c;
            this.f5038j = new double[fArr.length + 1];
            this.f5039k = new double[fArr.length + 1];
            if (this.f5032d[0] > 0.0d) {
                this.f5030b.m52473a(0.0d, this.f5033e[0]);
            }
            double[] dArr2 = this.f5032d;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f5030b.m52473a(1.0d, this.f5033e[length]);
            }
            for (int i11 = 0; i11 < dArr.length; i11++) {
                dArr[i11][0] = this.f5034f[i11];
                int i12 = 0;
                while (true) {
                    if (i12 < this.f5031c.length) {
                        dArr[i12][1] = r4[i12];
                        i12++;
                    }
                }
                this.f5030b.m52473a(this.f5032d[i11], this.f5033e[i11]);
            }
            this.f5030b.m52478f();
            double[] dArr3 = this.f5032d;
            if (dArr3.length > 1) {
                this.f5037i = AbstractC15011b.m52464a(0, dArr3, dArr);
            } else {
                this.f5037i = null;
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$e */
    public static class e extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setElevation(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$f */
    public static class f extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
        }

        /* renamed from: h */
        public void m5761h(View view, float f11, double d11, double d12) {
            view.setRotation(m5751a(f11) + ((float) Math.toDegrees(Math.atan2(d12, d11))));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$g */
    public static class g extends AbstractC1442g {

        /* renamed from: h */
        public boolean f5042h = false;

        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(m5751a(f11));
                return;
            }
            if (this.f5042h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.f5042h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(m5751a(f11)));
                } catch (IllegalAccessException e11) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e11);
                } catch (InvocationTargetException e12) {
                    Log.e("KeyCycleOscillator", "unable to setProgress", e12);
                }
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$h */
    public static class h extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setRotation(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$i */
    public static class i extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setRotationX(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$j */
    public static class j extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setRotationY(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$k */
    public static class k extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setScaleX(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$l */
    public static class l extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setScaleY(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$m */
    public static class m extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setTranslationX(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$n */
    public static class n extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setTranslationY(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$o */
    public static class o extends AbstractC1442g {
        @Override // androidx.constraintlayout.motion.widget.AbstractC1442g
        /* renamed from: d */
        public void mo5753d(View view, float f11) {
            view.setTranslationZ(m5751a(f11));
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.g$p */
    public static class p {
    }

    /* renamed from: c */
    public static AbstractC1442g m5750c(String str) {
        if (str.startsWith(NameSpaceDO.TYPE_CUSTOM)) {
            return new c();
        }
        switch (str) {
            case "rotationX":
                return new i();
            case "rotationY":
                return new j();
            case "translationX":
                return new m();
            case "translationY":
                return new n();
            case "translationZ":
                return new o();
            case "progress":
                return new g();
            case "scaleX":
                return new k();
            case "scaleY":
                return new l();
            case "waveVariesBy":
                return new b();
            case "rotation":
                return new h();
            case "elevation":
                return new e();
            case "transitionPathRotate":
                return new f();
            case "alpha":
                return new b();
            case "waveOffset":
                return new b();
            default:
                return null;
        }
    }

    /* renamed from: a */
    public float m5751a(float f11) {
        return (float) this.f5021b.m5759b(f11);
    }

    /* renamed from: b */
    public float m5752b(float f11) {
        return (float) this.f5021b.m5758a(f11);
    }

    /* renamed from: d */
    public abstract void mo5753d(View view, float f11);

    /* renamed from: e */
    public void m5754e(String str) {
        this.f5023d = str;
    }

    /* renamed from: f */
    public void m5755f(float f11) {
        int size = this.f5026g.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f5026g, new a());
        double[] dArr = new double[size];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 2);
        this.f5021b = new d(this.f5024e, this.f5025f, size);
        Iterator it = this.f5026g.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
        this.f5021b.m5760c(f11);
        this.f5020a = AbstractC15011b.m52464a(0, dArr, dArr2);
    }

    /* renamed from: g */
    public boolean m5756g() {
        return this.f5025f == 1;
    }

    public String toString() {
        String str = this.f5023d;
        new DecimalFormat("##.##");
        Iterator it = this.f5026g.iterator();
        if (!it.hasNext()) {
            return str;
        }
        AbstractC0272a.m854a(it.next());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("[");
        throw null;
    }
}
