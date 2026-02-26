package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.C1452q;
import androidx.constraintlayout.solver.widgets.AbstractC1485h;
import androidx.constraintlayout.solver.widgets.C1463a;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.C1482e;
import androidx.constraintlayout.solver.widgets.C1483f;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.core.view.InterfaceC1702s;
import com.p125uc.webview.export.extension.UCExtension;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import p255h2.C15016g;
import p319j2.C17384b;
import p319j2.InterfaceC17383a;
import p352k2.AbstractC17649d;
import p352k2.C17646a;
import p352k2.C17650e;

/* loaded from: classes3.dex */
public class MotionLayout extends ConstraintLayout implements InterfaceC1702s {

    /* renamed from: c1 */
    public static boolean f4899c1;

    /* renamed from: A */
    public int f4900A;

    /* renamed from: A0 */
    public float f4901A0;

    /* renamed from: B */
    public int f4902B;

    /* renamed from: B0 */
    public boolean f4903B0;

    /* renamed from: C */
    public int f4904C;

    /* renamed from: C0 */
    public ArrayList f4905C0;

    /* renamed from: D */
    public int f4906D;

    /* renamed from: D0 */
    public ArrayList f4907D0;

    /* renamed from: E */
    public int f4908E;

    /* renamed from: E0 */
    public ArrayList f4909E0;

    /* renamed from: F */
    public boolean f4910F;

    /* renamed from: F0 */
    public int f4911F0;

    /* renamed from: G */
    public HashMap f4912G;

    /* renamed from: G0 */
    public long f4913G0;

    /* renamed from: H */
    public long f4914H;

    /* renamed from: H0 */
    public float f4915H0;

    /* renamed from: I */
    public float f4916I;

    /* renamed from: I0 */
    public int f4917I0;

    /* renamed from: J */
    public float f4918J;

    /* renamed from: J0 */
    public float f4919J0;

    /* renamed from: K */
    public float f4920K;

    /* renamed from: K0 */
    public boolean f4921K0;

    /* renamed from: L */
    public long f4922L;

    /* renamed from: L0 */
    public boolean f4923L0;

    /* renamed from: M */
    public float f4924M;

    /* renamed from: M0 */
    public int f4925M0;

    /* renamed from: N */
    public boolean f4926N;

    /* renamed from: N0 */
    public int f4927N0;

    /* renamed from: O */
    public boolean f4928O;

    /* renamed from: O0 */
    public int f4929O0;

    /* renamed from: P */
    public boolean f4930P;

    /* renamed from: P0 */
    public int f4931P0;

    /* renamed from: Q */
    public InterfaceC1435i f4932Q;

    /* renamed from: Q0 */
    public int f4933Q0;

    /* renamed from: R */
    public float f4934R;

    /* renamed from: R0 */
    public int f4935R0;

    /* renamed from: S */
    public float f4936S;

    /* renamed from: S0 */
    public float f4937S0;

    /* renamed from: T0 */
    public C1440e f4938T0;

    /* renamed from: U0 */
    public boolean f4939U0;

    /* renamed from: V */
    public int f4940V;

    /* renamed from: V0 */
    public C1434h f4941V0;

    /* renamed from: W */
    public C1430d f4942W;

    /* renamed from: W0 */
    public TransitionState f4943W0;

    /* renamed from: X0 */
    public C1431e f4944X0;

    /* renamed from: Y0 */
    public boolean f4945Y0;

    /* renamed from: Z0 */
    public RectF f4946Z0;

    /* renamed from: a1 */
    public View f4947a1;

    /* renamed from: b1 */
    public ArrayList f4948b1;

    /* renamed from: c0 */
    public boolean f4949c0;

    /* renamed from: k0 */
    public C15016g f4950k0;

    /* renamed from: p0 */
    public C1429c f4951p0;

    /* renamed from: q0 */
    public C1437b f4952q0;

    /* renamed from: r0 */
    public boolean f4953r0;

    /* renamed from: s0 */
    public int f4954s0;

    /* renamed from: t0 */
    public int f4955t0;

    /* renamed from: u0 */
    public int f4956u0;

    /* renamed from: v0 */
    public int f4957v0;

    /* renamed from: w0 */
    public boolean f4958w0;

    /* renamed from: x */
    public C1452q f4959x;

    /* renamed from: x0 */
    public float f4960x0;

    /* renamed from: y */
    public Interpolator f4961y;

    /* renamed from: y0 */
    public float f4962y0;

    /* renamed from: z */
    public float f4963z;

    /* renamed from: z0 */
    public long f4964z0;

    public enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$a */
    public class RunnableC1427a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ View f4965a;

        public RunnableC1427a(View view) {
            this.f4965a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4965a.setNestedScrollingEnabled(true);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$b */
    public static /* synthetic */ class C1428b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4967a;

        static {
            int[] iArr = new int[TransitionState.values().length];
            f4967a = iArr;
            try {
                iArr[TransitionState.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4967a[TransitionState.SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4967a[TransitionState.MOVING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4967a[TransitionState.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$c */
    public class C1429c extends AbstractInterpolatorC1450o {

        /* renamed from: a */
        public float f4968a = 0.0f;

        /* renamed from: b */
        public float f4969b = 0.0f;

        /* renamed from: c */
        public float f4970c;

        public C1429c() {
        }

        @Override // androidx.constraintlayout.motion.widget.AbstractInterpolatorC1450o
        /* renamed from: a */
        public float mo5707a() {
            return MotionLayout.this.f4963z;
        }

        /* renamed from: b */
        public void m5708b(float f11, float f12, float f13) {
            this.f4968a = f11;
            this.f4969b = f12;
            this.f4970c = f13;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            float f12;
            float f13;
            float f14 = this.f4968a;
            if (f14 > 0.0f) {
                float f15 = this.f4970c;
                if (f14 / f15 < f11) {
                    f11 = f14 / f15;
                }
                MotionLayout.this.f4963z = f14 - (f15 * f11);
                f12 = (f14 * f11) - (((f15 * f11) * f11) / 2.0f);
                f13 = this.f4969b;
            } else {
                float f16 = this.f4970c;
                if ((-f14) / f16 < f11) {
                    f11 = (-f14) / f16;
                }
                MotionLayout.this.f4963z = (f16 * f11) + f14;
                f12 = (f14 * f11) + (((f16 * f11) * f11) / 2.0f);
                f13 = this.f4969b;
            }
            return f12 + f13;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$d */
    public class C1430d {

        /* renamed from: a */
        public float[] f4972a;

        /* renamed from: b */
        public int[] f4973b;

        /* renamed from: c */
        public float[] f4974c;

        /* renamed from: d */
        public Path f4975d;

        /* renamed from: e */
        public Paint f4976e;

        /* renamed from: f */
        public Paint f4977f;

        /* renamed from: g */
        public Paint f4978g;

        /* renamed from: h */
        public Paint f4979h;

        /* renamed from: i */
        public Paint f4980i;

        /* renamed from: j */
        public float[] f4981j;

        /* renamed from: p */
        public DashPathEffect f4987p;

        /* renamed from: q */
        public int f4988q;

        /* renamed from: t */
        public int f4991t;

        /* renamed from: k */
        public final int f4982k = -21965;

        /* renamed from: l */
        public final int f4983l = -2067046;

        /* renamed from: m */
        public final int f4984m = -13391360;

        /* renamed from: n */
        public final int f4985n = 1996488704;

        /* renamed from: o */
        public final int f4986o = 10;

        /* renamed from: r */
        public Rect f4989r = new Rect();

        /* renamed from: s */
        public boolean f4990s = false;

        public C1430d() {
            this.f4991t = 1;
            Paint paint = new Paint();
            this.f4976e = paint;
            paint.setAntiAlias(true);
            this.f4976e.setColor(-21965);
            this.f4976e.setStrokeWidth(2.0f);
            Paint paint2 = this.f4976e;
            Paint.Style style = Paint.Style.STROKE;
            paint2.setStyle(style);
            Paint paint3 = new Paint();
            this.f4977f = paint3;
            paint3.setAntiAlias(true);
            this.f4977f.setColor(-2067046);
            this.f4977f.setStrokeWidth(2.0f);
            this.f4977f.setStyle(style);
            Paint paint4 = new Paint();
            this.f4978g = paint4;
            paint4.setAntiAlias(true);
            this.f4978g.setColor(-13391360);
            this.f4978g.setStrokeWidth(2.0f);
            this.f4978g.setStyle(style);
            Paint paint5 = new Paint();
            this.f4979h = paint5;
            paint5.setAntiAlias(true);
            this.f4979h.setColor(-13391360);
            this.f4979h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f4981j = new float[8];
            Paint paint6 = new Paint();
            this.f4980i = paint6;
            paint6.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f4987p = dashPathEffect;
            this.f4978g.setPathEffect(dashPathEffect);
            this.f4974c = new float[100];
            this.f4973b = new int[50];
            if (this.f4990s) {
                this.f4976e.setStrokeWidth(8.0f);
                this.f4980i.setStrokeWidth(8.0f);
                this.f4977f.setStrokeWidth(8.0f);
                this.f4991t = 4;
            }
        }

        /* renamed from: a */
        public void m5709a(Canvas canvas, HashMap map, int i11, int i12) {
            if (map == null || map.size() == 0) {
                return;
            }
            canvas.save();
            if (!MotionLayout.this.isInEditMode() && (i12 & 1) == 2) {
                String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.f4904C) + StringUtils.PROCESS_POSTFIX_DELIMITER + MotionLayout.this.getProgress();
                canvas.drawText(str, 10.0f, MotionLayout.this.getHeight() - 30, this.f4979h);
                canvas.drawText(str, 11.0f, MotionLayout.this.getHeight() - 29, this.f4976e);
            }
            for (C1449n c1449n : map.values()) {
                int iM5778g = c1449n.m5778g();
                if (i12 > 0 && iM5778g == 0) {
                    iM5778g = 1;
                }
                if (iM5778g != 0) {
                    this.f4988q = c1449n.m5773b(this.f4974c, this.f4973b);
                    if (iM5778g >= 1) {
                        int i13 = i11 / 16;
                        float[] fArr = this.f4972a;
                        if (fArr == null || fArr.length != i13 * 2) {
                            this.f4972a = new float[i13 * 2];
                            this.f4975d = new Path();
                        }
                        int i14 = this.f4991t;
                        canvas.translate(i14, i14);
                        this.f4976e.setColor(1996488704);
                        this.f4980i.setColor(1996488704);
                        this.f4977f.setColor(1996488704);
                        this.f4978g.setColor(1996488704);
                        c1449n.m5774c(this.f4972a, i13);
                        m5710b(canvas, iM5778g, this.f4988q, c1449n);
                        this.f4976e.setColor(-21965);
                        this.f4977f.setColor(-2067046);
                        this.f4980i.setColor(-2067046);
                        this.f4978g.setColor(-13391360);
                        int i15 = this.f4991t;
                        canvas.translate(-i15, -i15);
                        m5710b(canvas, iM5778g, this.f4988q, c1449n);
                        if (iM5778g == 5) {
                            m5718j(canvas, c1449n);
                        }
                    }
                }
            }
            canvas.restore();
        }

        /* renamed from: b */
        public void m5710b(Canvas canvas, int i11, int i12, C1449n c1449n) {
            if (i11 == 4) {
                m5712d(canvas);
            }
            if (i11 == 2) {
                m5715g(canvas);
            }
            if (i11 == 3) {
                m5713e(canvas);
            }
            m5711c(canvas);
            m5719k(canvas, i11, i12, c1449n);
        }

        /* renamed from: c */
        public final void m5711c(Canvas canvas) {
            canvas.drawLines(this.f4972a, this.f4976e);
        }

        /* renamed from: d */
        public final void m5712d(Canvas canvas) {
            boolean z11 = false;
            boolean z12 = false;
            for (int i11 = 0; i11 < this.f4988q; i11++) {
                int i12 = this.f4973b[i11];
                if (i12 == 1) {
                    z11 = true;
                }
                if (i12 == 2) {
                    z12 = true;
                }
            }
            if (z11) {
                m5715g(canvas);
            }
            if (z12) {
                m5713e(canvas);
            }
        }

        /* renamed from: e */
        public final void m5713e(Canvas canvas) {
            float[] fArr = this.f4972a;
            float f11 = fArr[0];
            float f12 = fArr[1];
            float f13 = fArr[fArr.length - 2];
            float f14 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f11, f13), Math.max(f12, f14), Math.max(f11, f13), Math.max(f12, f14), this.f4978g);
            canvas.drawLine(Math.min(f11, f13), Math.min(f12, f14), Math.min(f11, f13), Math.max(f12, f14), this.f4978g);
        }

        /* renamed from: f */
        public final void m5714f(Canvas canvas, float f11, float f12) {
            float[] fArr = this.f4972a;
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr[fArr.length - 2];
            float f16 = fArr[fArr.length - 1];
            float fMin = Math.min(f13, f15);
            float fMax = Math.max(f14, f16);
            float fMin2 = f11 - Math.min(f13, f15);
            float fMax2 = Math.max(f14, f16) - f12;
            String str = "" + (((int) (((fMin2 * 100.0f) / Math.abs(f15 - f13)) + 0.5d)) / 100.0f);
            m5720l(str, this.f4979h);
            canvas.drawText(str, ((fMin2 / 2.0f) - (this.f4989r.width() / 2)) + fMin, f12 - 20.0f, this.f4979h);
            canvas.drawLine(f11, f12, Math.min(f13, f15), f12, this.f4978g);
            String str2 = "" + (((int) (((fMax2 * 100.0f) / Math.abs(f16 - f14)) + 0.5d)) / 100.0f);
            m5720l(str2, this.f4979h);
            canvas.drawText(str2, f11 + 5.0f, fMax - ((fMax2 / 2.0f) - (this.f4989r.height() / 2)), this.f4979h);
            canvas.drawLine(f11, f12, f11, Math.max(f14, f16), this.f4978g);
        }

        /* renamed from: g */
        public final void m5715g(Canvas canvas) {
            float[] fArr = this.f4972a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f4978g);
        }

        /* renamed from: h */
        public final void m5716h(Canvas canvas, float f11, float f12) {
            float[] fArr = this.f4972a;
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr[fArr.length - 2];
            float f16 = fArr[fArr.length - 1];
            float fHypot = (float) Math.hypot(f13 - f15, f14 - f16);
            float f17 = f15 - f13;
            float f18 = f16 - f14;
            float f19 = (((f11 - f13) * f17) + ((f12 - f14) * f18)) / (fHypot * fHypot);
            float f21 = f13 + (f17 * f19);
            float f22 = f14 + (f19 * f18);
            Path path = new Path();
            path.moveTo(f11, f12);
            path.lineTo(f21, f22);
            float fHypot2 = (float) Math.hypot(f21 - f11, f22 - f12);
            String str = "" + (((int) ((fHypot2 * 100.0f) / fHypot)) / 100.0f);
            m5720l(str, this.f4979h);
            canvas.drawTextOnPath(str, path, (fHypot2 / 2.0f) - (this.f4989r.width() / 2), -20.0f, this.f4979h);
            canvas.drawLine(f11, f12, f21, f22, this.f4978g);
        }

        /* renamed from: i */
        public final void m5717i(Canvas canvas, float f11, float f12, int i11, int i12) {
            String str = "" + (((int) ((((f11 - (i11 / 2)) * 100.0f) / (MotionLayout.this.getWidth() - i11)) + 0.5d)) / 100.0f);
            m5720l(str, this.f4979h);
            canvas.drawText(str, ((f11 / 2.0f) - (this.f4989r.width() / 2)) + 0.0f, f12 - 20.0f, this.f4979h);
            canvas.drawLine(f11, f12, Math.min(0.0f, 1.0f), f12, this.f4978g);
            String str2 = "" + (((int) ((((f12 - (i12 / 2)) * 100.0f) / (MotionLayout.this.getHeight() - i12)) + 0.5d)) / 100.0f);
            m5720l(str2, this.f4979h);
            canvas.drawText(str2, 5.0f + f11, 0.0f - ((f12 / 2.0f) - (this.f4989r.height() / 2)), this.f4979h);
            canvas.drawLine(f11, f12, f11, Math.max(0.0f, 1.0f), this.f4978g);
        }

        /* renamed from: j */
        public final void m5718j(Canvas canvas, C1449n c1449n) {
            this.f4975d.reset();
            for (int i11 = 0; i11 <= 50; i11++) {
                c1449n.m5775d(i11 / 50, this.f4981j, 0);
                Path path = this.f4975d;
                float[] fArr = this.f4981j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f4975d;
                float[] fArr2 = this.f4981j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f4975d;
                float[] fArr3 = this.f4981j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f4975d;
                float[] fArr4 = this.f4981j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f4975d.close();
            }
            this.f4976e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f4975d, this.f4976e);
            canvas.translate(-2.0f, -2.0f);
            this.f4976e.setColor(-65536);
            canvas.drawPath(this.f4975d, this.f4976e);
        }

        /* renamed from: k */
        public final void m5719k(Canvas canvas, int i11, int i12, C1449n c1449n) {
            int width;
            int height;
            View view = c1449n.f5076a;
            if (view != null) {
                width = view.getWidth();
                height = c1449n.f5076a.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            for (int i13 = 1; i13 < i12 - 1; i13++) {
                if (i11 != 4 || this.f4973b[i13 - 1] != 0) {
                    float[] fArr = this.f4974c;
                    int i14 = i13 * 2;
                    float f11 = fArr[i14];
                    float f12 = fArr[i14 + 1];
                    this.f4975d.reset();
                    this.f4975d.moveTo(f11, f12 + 10.0f);
                    this.f4975d.lineTo(f11 + 10.0f, f12);
                    this.f4975d.lineTo(f11, f12 - 10.0f);
                    this.f4975d.lineTo(f11 - 10.0f, f12);
                    this.f4975d.close();
                    int i15 = i13 - 1;
                    c1449n.m5781j(i15);
                    if (i11 == 4) {
                        int i16 = this.f4973b[i15];
                        if (i16 == 1) {
                            m5716h(canvas, f11 - 0.0f, f12 - 0.0f);
                        } else if (i16 == 2) {
                            m5714f(canvas, f11 - 0.0f, f12 - 0.0f);
                        } else if (i16 == 3) {
                            m5717i(canvas, f11 - 0.0f, f12 - 0.0f, width, height);
                        }
                        canvas.drawPath(this.f4975d, this.f4980i);
                    }
                    if (i11 == 2) {
                        m5716h(canvas, f11 - 0.0f, f12 - 0.0f);
                    }
                    if (i11 == 3) {
                        m5714f(canvas, f11 - 0.0f, f12 - 0.0f);
                    }
                    if (i11 == 6) {
                        m5717i(canvas, f11 - 0.0f, f12 - 0.0f, width, height);
                    }
                    canvas.drawPath(this.f4975d, this.f4980i);
                }
            }
            float[] fArr2 = this.f4972a;
            if (fArr2.length > 1) {
                canvas.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f4977f);
                float[] fArr3 = this.f4972a;
                canvas.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f4977f);
            }
        }

        /* renamed from: l */
        public void m5720l(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f4989r);
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$e */
    public class C1431e {

        /* renamed from: a */
        public C1481d f4993a = new C1481d();

        /* renamed from: b */
        public C1481d f4994b = new C1481d();

        /* renamed from: c */
        public C1496a f4995c = null;

        /* renamed from: d */
        public C1496a f4996d = null;

        /* renamed from: e */
        public int f4997e;

        /* renamed from: f */
        public int f4998f;

        public C1431e() {
        }

        /* renamed from: a */
        public void m5721a() {
            int childCount = MotionLayout.this.getChildCount();
            MotionLayout.this.f4912G.clear();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = MotionLayout.this.getChildAt(i11);
                MotionLayout.this.f4912G.put(childAt, new C1449n(childAt));
            }
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt2 = MotionLayout.this.getChildAt(i12);
                C1449n c1449n = (C1449n) MotionLayout.this.f4912G.get(childAt2);
                if (c1449n != null) {
                    if (this.f4995c != null) {
                        ConstraintWidget constraintWidgetM5723c = m5723c(this.f4993a, childAt2);
                        if (constraintWidgetM5723c != null) {
                            c1449n.m5789r(constraintWidgetM5723c, this.f4995c);
                        } else if (MotionLayout.this.f4940V != 0) {
                            Log.e("MotionLayout", AbstractC1436a.m5744a() + "no widget for  " + AbstractC1436a.m5746c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                    if (this.f4996d != null) {
                        ConstraintWidget constraintWidgetM5723c2 = m5723c(this.f4994b, childAt2);
                        if (constraintWidgetM5723c2 != null) {
                            c1449n.m5786o(constraintWidgetM5723c2, this.f4996d);
                        } else if (MotionLayout.this.f4940V != 0) {
                            Log.e("MotionLayout", AbstractC1436a.m5744a() + "no widget for  " + AbstractC1436a.m5746c(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                }
            }
        }

        /* renamed from: b */
        public void m5722b(C1481d c1481d, C1481d c1481d2) {
            ArrayList arrayListM56584e1 = c1481d.m56584e1();
            HashMap map = new HashMap();
            map.put(c1481d, c1481d2);
            c1481d2.m56584e1().clear();
            c1481d2.mo6118m(c1481d, map);
            Iterator it = arrayListM56584e1.iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                ConstraintWidget c1463a = constraintWidget instanceof C1463a ? new C1463a() : constraintWidget instanceof C1483f ? new C1483f() : constraintWidget instanceof C1482e ? new C1482e() : constraintWidget instanceof InterfaceC17383a ? new C17384b() : new ConstraintWidget();
                c1481d2.m56583a(c1463a);
                map.put(constraintWidget, c1463a);
            }
            Iterator it2 = arrayListM56584e1.iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it2.next();
                ((ConstraintWidget) map.get(constraintWidget2)).mo6118m(constraintWidget2, map);
            }
        }

        /* renamed from: c */
        public ConstraintWidget m5723c(C1481d c1481d, View view) {
            if (c1481d.m6132t() == view) {
                return c1481d;
            }
            ArrayList arrayListM56584e1 = c1481d.m56584e1();
            int size = arrayListM56584e1.size();
            for (int i11 = 0; i11 < size; i11++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) arrayListM56584e1.get(i11);
                if (constraintWidget.m6132t() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* renamed from: d */
        public void m5724d(C1481d c1481d, C1496a c1496a, C1496a c1496a2) {
            this.f4995c = c1496a;
            this.f4996d = c1496a2;
            this.f4993a = new C1481d();
            this.f4994b = new C1481d();
            this.f4993a.m6243I1(MotionLayout.this.f5671c.m6262v1());
            this.f4994b.m6243I1(MotionLayout.this.f5671c.m6262v1());
            this.f4993a.m56586h1();
            this.f4994b.m56586h1();
            m5722b(MotionLayout.this.f5671c, this.f4993a);
            m5722b(MotionLayout.this.f5671c, this.f4994b);
            if (MotionLayout.this.f4920K > 0.5d) {
                if (c1496a != null) {
                    m5729i(this.f4993a, c1496a);
                }
                m5729i(this.f4994b, c1496a2);
            } else {
                m5729i(this.f4994b, c1496a2);
                if (c1496a != null) {
                    m5729i(this.f4993a, c1496a);
                }
            }
            this.f4993a.m6245K1(MotionLayout.this.m6405r());
            this.f4993a.m6247M1();
            this.f4994b.m6245K1(MotionLayout.this.m6405r());
            this.f4994b.m6247M1();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    C1481d c1481d2 = this.f4993a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    c1481d2.m6048D0(dimensionBehaviour);
                    this.f4994b.m6048D0(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    C1481d c1481d3 = this.f4993a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    c1481d3.m6082U0(dimensionBehaviour2);
                    this.f4994b.m6082U0(dimensionBehaviour2);
                }
            }
        }

        /* renamed from: e */
        public boolean m5725e(int i11, int i12) {
            return (i11 == this.f4997e && i12 == this.f4998f) ? false : true;
        }

        /* renamed from: f */
        public void m5726f(int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int mode2 = View.MeasureSpec.getMode(i12);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f4933Q0 = mode;
            motionLayout.f4935R0 = mode2;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            MotionLayout motionLayout2 = MotionLayout.this;
            if (motionLayout2.f4902B == motionLayout2.getStartState()) {
                MotionLayout.this.m6408v(this.f4994b, optimizationLevel, i11, i12);
                if (this.f4995c != null) {
                    MotionLayout.this.m6408v(this.f4993a, optimizationLevel, i11, i12);
                }
            } else {
                if (this.f4995c != null) {
                    MotionLayout.this.m6408v(this.f4993a, optimizationLevel, i11, i12);
                }
                MotionLayout.this.m6408v(this.f4994b, optimizationLevel, i11, i12);
            }
            boolean z11 = true;
            if (!(MotionLayout.this.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
                MotionLayout motionLayout3 = MotionLayout.this;
                motionLayout3.f4933Q0 = mode;
                motionLayout3.f4935R0 = mode2;
                if (motionLayout3.f4902B == motionLayout3.getStartState()) {
                    MotionLayout.this.m6408v(this.f4994b, optimizationLevel, i11, i12);
                    if (this.f4995c != null) {
                        MotionLayout.this.m6408v(this.f4993a, optimizationLevel, i11, i12);
                    }
                } else {
                    if (this.f4995c != null) {
                        MotionLayout.this.m6408v(this.f4993a, optimizationLevel, i11, i12);
                    }
                    MotionLayout.this.m6408v(this.f4994b, optimizationLevel, i11, i12);
                }
                MotionLayout.this.f4925M0 = this.f4993a.m6081U();
                MotionLayout.this.f4927N0 = this.f4993a.m6142y();
                MotionLayout.this.f4929O0 = this.f4994b.m6081U();
                MotionLayout.this.f4931P0 = this.f4994b.m6142y();
                MotionLayout motionLayout4 = MotionLayout.this;
                motionLayout4.f4923L0 = (motionLayout4.f4925M0 == motionLayout4.f4929O0 && motionLayout4.f4927N0 == motionLayout4.f4931P0) ? false : true;
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            int i13 = motionLayout5.f4925M0;
            int i14 = motionLayout5.f4927N0;
            int i15 = motionLayout5.f4933Q0;
            if (i15 == Integer.MIN_VALUE || i15 == 0) {
                i13 = (int) (i13 + (motionLayout5.f4937S0 * (motionLayout5.f4929O0 - i13)));
            }
            int i16 = motionLayout5.f4935R0;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i14 = (int) (i14 + (motionLayout5.f4937S0 * (motionLayout5.f4931P0 - i14)));
            }
            boolean z12 = this.f4993a.m6239D1() || this.f4994b.m6239D1();
            if (!this.f4993a.m6237B1() && !this.f4994b.m6237B1()) {
                z11 = false;
            }
            MotionLayout.this.m6407u(i11, i12, i13, i14, z12, z11);
        }

        /* renamed from: g */
        public void m5727g() {
            m5726f(MotionLayout.this.f4906D, MotionLayout.this.f4908E);
            MotionLayout.this.m5700r0();
        }

        /* renamed from: h */
        public void m5728h(int i11, int i12) {
            this.f4997e = i11;
            this.f4998f = i12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: i */
        public final void m5729i(C1481d c1481d, C1496a c1496a) {
            SparseArray sparseArray = new SparseArray();
            Constraints.C1495a c1495a = new Constraints.C1495a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, c1481d);
            sparseArray.put(MotionLayout.this.getId(), c1481d);
            Iterator it = c1481d.m56584e1().iterator();
            while (it.hasNext()) {
                ConstraintWidget constraintWidget = (ConstraintWidget) it.next();
                sparseArray.put(((View) constraintWidget.m6132t()).getId(), constraintWidget);
            }
            Iterator it2 = c1481d.m56584e1().iterator();
            while (it2.hasNext()) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) it2.next();
                View view = (View) constraintWidget2.m6132t();
                c1496a.m6442g(view.getId(), c1495a);
                constraintWidget2.m6090Y0(c1496a.m6428B(view.getId()));
                constraintWidget2.m6145z0(c1496a.m6458w(view.getId()));
                if (view instanceof ConstraintHelper) {
                    c1496a.m6440e((ConstraintHelper) view, constraintWidget2, c1495a, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).m6394w();
                    }
                }
                c1495a.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.m6397e(false, view, constraintWidget2, c1495a, sparseArray);
                if (c1496a.m6427A(view.getId()) == 1) {
                    constraintWidget2.m6088X0(view.getVisibility());
                } else {
                    constraintWidget2.m6088X0(c1496a.m6461z(view.getId()));
                }
            }
            Iterator it3 = c1481d.m56584e1().iterator();
            while (it3.hasNext()) {
                ConstraintWidget constraintWidget3 = (ConstraintWidget) it3.next();
                if (constraintWidget3 instanceof AbstractC1485h) {
                    ConstraintHelper constraintHelper = (ConstraintHelper) constraintWidget3.m6132t();
                    InterfaceC17383a interfaceC17383a = (InterfaceC17383a) constraintWidget3;
                    constraintHelper.m6392u(c1481d, interfaceC17383a, sparseArray);
                    ((AbstractC1485h) interfaceC17383a).m6338h1();
                }
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$f */
    public interface InterfaceC1432f {
        /* renamed from: l */
        void mo5730l();

        /* renamed from: m */
        void mo5731m(MotionEvent motionEvent);

        /* renamed from: n */
        float mo5732n();

        /* renamed from: o */
        float mo5733o();

        /* renamed from: p */
        void mo5734p(int i11);
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$g */
    public static class C1433g implements InterfaceC1432f {

        /* renamed from: b */
        public static C1433g f5000b = new C1433g();

        /* renamed from: a */
        public VelocityTracker f5001a;

        /* renamed from: a */
        public static C1433g m5735a() {
            f5000b.f5001a = VelocityTracker.obtain();
            return f5000b;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1432f
        /* renamed from: l */
        public void mo5730l() {
            VelocityTracker velocityTracker = this.f5001a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f5001a = null;
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1432f
        /* renamed from: m */
        public void mo5731m(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f5001a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1432f
        /* renamed from: n */
        public float mo5732n() {
            VelocityTracker velocityTracker = this.f5001a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1432f
        /* renamed from: o */
        public float mo5733o() {
            VelocityTracker velocityTracker = this.f5001a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        @Override // androidx.constraintlayout.motion.widget.MotionLayout.InterfaceC1432f
        /* renamed from: p */
        public void mo5734p(int i11) {
            VelocityTracker velocityTracker = this.f5001a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i11);
            }
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$h */
    public class C1434h {

        /* renamed from: a */
        public float f5002a = Float.NaN;

        /* renamed from: b */
        public float f5003b = Float.NaN;

        /* renamed from: c */
        public int f5004c = -1;

        /* renamed from: d */
        public int f5005d = -1;

        /* renamed from: e */
        public final String f5006e = "motion.progress";

        /* renamed from: f */
        public final String f5007f = "motion.velocity";

        /* renamed from: g */
        public final String f5008g = "motion.StartState";

        /* renamed from: h */
        public final String f5009h = "motion.EndState";

        public C1434h() {
        }

        /* renamed from: a */
        public void m5736a() {
            int i11 = this.f5004c;
            if (i11 != -1 || this.f5005d != -1) {
                if (i11 == -1) {
                    MotionLayout.this.m5705v0(this.f5005d);
                } else {
                    int i12 = this.f5005d;
                    if (i12 == -1) {
                        MotionLayout.this.m5698p0(i11, -1, -1);
                    } else {
                        MotionLayout.this.m5699q0(i11, i12);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (Float.isNaN(this.f5003b)) {
                if (Float.isNaN(this.f5002a)) {
                    return;
                }
                MotionLayout.this.setProgress(this.f5002a);
            } else {
                MotionLayout.this.m5697o0(this.f5002a, this.f5003b);
                this.f5002a = Float.NaN;
                this.f5003b = Float.NaN;
                this.f5004c = -1;
                this.f5005d = -1;
            }
        }

        /* renamed from: b */
        public Bundle m5737b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f5002a);
            bundle.putFloat("motion.velocity", this.f5003b);
            bundle.putInt("motion.StartState", this.f5004c);
            bundle.putInt("motion.EndState", this.f5005d);
            return bundle;
        }

        /* renamed from: c */
        public void m5738c() {
            this.f5005d = MotionLayout.this.f4904C;
            this.f5004c = MotionLayout.this.f4900A;
            this.f5003b = MotionLayout.this.getVelocity();
            this.f5002a = MotionLayout.this.getProgress();
        }

        /* renamed from: d */
        public void m5739d(int i11) {
            this.f5005d = i11;
        }

        /* renamed from: e */
        public void m5740e(float f11) {
            this.f5002a = f11;
        }

        /* renamed from: f */
        public void m5741f(int i11) {
            this.f5004c = i11;
        }

        /* renamed from: g */
        public void m5742g(Bundle bundle) {
            this.f5002a = bundle.getFloat("motion.progress");
            this.f5003b = bundle.getFloat("motion.velocity");
            this.f5004c = bundle.getInt("motion.StartState");
            this.f5005d = bundle.getInt("motion.EndState");
        }

        /* renamed from: h */
        public void m5743h(float f11) {
            this.f5003b = f11;
        }
    }

    /* renamed from: androidx.constraintlayout.motion.widget.MotionLayout$i */
    public interface InterfaceC1435i {
        /* renamed from: a */
        void mo5650a(MotionLayout motionLayout, int i11, int i12, float f11);

        /* renamed from: b */
        void mo5651b(MotionLayout motionLayout, int i11);

        /* renamed from: c */
        void mo5652c(MotionLayout motionLayout, int i11, int i12);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f4963z = 0.0f;
        this.f4900A = -1;
        this.f4902B = -1;
        this.f4904C = -1;
        this.f4906D = 0;
        this.f4908E = 0;
        this.f4910F = true;
        this.f4912G = new HashMap();
        this.f4914H = 0L;
        this.f4916I = 1.0f;
        this.f4918J = 0.0f;
        this.f4920K = 0.0f;
        this.f4924M = 0.0f;
        this.f4928O = false;
        this.f4930P = false;
        this.f4940V = 0;
        this.f4949c0 = false;
        this.f4950k0 = new C15016g();
        this.f4951p0 = new C1429c();
        this.f4953r0 = true;
        this.f4958w0 = false;
        this.f4903B0 = false;
        this.f4905C0 = null;
        this.f4907D0 = null;
        this.f4909E0 = null;
        this.f4911F0 = 0;
        this.f4913G0 = -1L;
        this.f4915H0 = 0.0f;
        this.f4917I0 = 0;
        this.f4919J0 = 0.0f;
        this.f4921K0 = false;
        this.f4923L0 = false;
        this.f4938T0 = new C1440e();
        this.f4939U0 = false;
        this.f4943W0 = TransitionState.UNDEFINED;
        this.f4944X0 = new C1431e();
        this.f4945Y0 = false;
        this.f4946Z0 = new RectF();
        this.f4947a1 = null;
        this.f4948b1 = new ArrayList();
        m5691i0(attributeSet);
    }

    /* renamed from: x0 */
    public static boolean m5677x0(float f11, float f12, float f13) {
        if (f11 > 0.0f) {
            float f14 = f11 / f13;
            return f12 + ((f11 * f14) - (((f13 * f14) * f14) / 2.0f)) > 1.0f;
        }
        float f15 = (-f11) / f13;
        return f12 + ((f11 * f15) + (((f13 * f15) * f15) / 2.0f)) < 0.0f;
    }

    /* renamed from: V */
    public void m5678V(float f11) {
        if (this.f4959x == null) {
            return;
        }
        float f12 = this.f4920K;
        float f13 = this.f4918J;
        if (f12 != f13 && this.f4926N) {
            this.f4920K = f13;
        }
        float f14 = this.f4920K;
        if (f14 == f11) {
            return;
        }
        this.f4949c0 = false;
        this.f4924M = f11;
        this.f4916I = r0.m5834m() / 1000.0f;
        setProgress(this.f4924M);
        this.f4961y = this.f4959x.m5837p();
        this.f4926N = false;
        this.f4914H = getNanoTime();
        this.f4928O = true;
        this.f4918J = f14;
        this.f4920K = f14;
        invalidate();
    }

    /* renamed from: W */
    public final void m5679W() {
        C1452q c1452q = this.f4959x;
        if (c1452q == null) {
            Log.e("MotionLayout", "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int iM5845x = c1452q.m5845x();
        C1452q c1452q2 = this.f4959x;
        m5680X(iM5845x, c1452q2.m5830i(c1452q2.m5845x()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator it = this.f4959x.m5833l().iterator();
        while (it.hasNext()) {
            C1452q.b bVar = (C1452q.b) it.next();
            C1452q.b bVar2 = this.f4959x.f5120c;
            m5681Y(bVar);
            int iM5868B = bVar.m5868B();
            int iM5879z = bVar.m5879z();
            String strM5745b = AbstractC1436a.m5745b(getContext(), iM5868B);
            String strM5745b2 = AbstractC1436a.m5745b(getContext(), iM5879z);
            if (sparseIntArray.get(iM5868B) == iM5879z) {
                Log.e("MotionLayout", "CHECK: two transitions with the same start and end " + strM5745b + "->" + strM5745b2);
            }
            if (sparseIntArray2.get(iM5879z) == iM5868B) {
                Log.e("MotionLayout", "CHECK: you can't have reverse transitions" + strM5745b + "->" + strM5745b2);
            }
            sparseIntArray.put(iM5868B, iM5879z);
            sparseIntArray2.put(iM5879z, iM5868B);
            if (this.f4959x.m5830i(iM5868B) == null) {
                Log.e("MotionLayout", " no such constraintSetStart " + strM5745b);
            }
            if (this.f4959x.m5830i(iM5879z) == null) {
                Log.e("MotionLayout", " no such constraintSetEnd " + strM5745b);
            }
        }
    }

    /* renamed from: X */
    public final void m5680X(int i11, C1496a c1496a) {
        AbstractC1436a.m5745b(getContext(), i11);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (c1496a.m6457v(childAt.getId()) == null) {
                AbstractC1436a.m5746c(childAt);
            }
        }
        int[] iArrM6459x = c1496a.m6459x();
        for (int i13 = 0; i13 < iArrM6459x.length; i13++) {
            int i14 = iArrM6459x[i13];
            AbstractC1436a.m5745b(getContext(), i14);
            findViewById(iArrM6459x[i13]);
            c1496a.m6458w(i14);
            c1496a.m6428B(i14);
        }
    }

    /* renamed from: Y */
    public final void m5681Y(C1452q.b bVar) {
        bVar.m5874u(getContext());
        bVar.m5878y();
        if (bVar.m5868B() == bVar.m5879z()) {
            Log.e("MotionLayout", "CHECK: start and end constraint set should not be the same!");
        }
    }

    /* renamed from: Z */
    public final void m5682Z() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C1449n c1449n = (C1449n) this.f4912G.get(childAt);
            if (c1449n != null) {
                c1449n.m5788q(childAt);
            }
        }
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: a */
    public void mo1819a(View view, View view2, int i11, int i12) {
    }

    /* renamed from: a0 */
    public void m5683a0(boolean z11) {
        float f11;
        boolean z12;
        int i11;
        float interpolation;
        boolean z13;
        if (this.f4922L == -1) {
            this.f4922L = getNanoTime();
        }
        float f12 = this.f4920K;
        if (f12 > 0.0f && f12 < 1.0f) {
            this.f4902B = -1;
        }
        boolean z14 = false;
        if (this.f4903B0 || (this.f4928O && (z11 || this.f4924M != f12))) {
            float fSignum = Math.signum(this.f4924M - f12);
            long nanoTime = getNanoTime();
            Interpolator interpolator = this.f4961y;
            if (interpolator instanceof AbstractInterpolatorC1450o) {
                f11 = 0.0f;
            } else {
                f11 = (((nanoTime - this.f4922L) * fSignum) * 1.0E-9f) / this.f4916I;
                this.f4963z = f11;
            }
            float f13 = this.f4920K + f11;
            if (this.f4926N) {
                f13 = this.f4924M;
            }
            if ((fSignum <= 0.0f || f13 < this.f4924M) && (fSignum > 0.0f || f13 > this.f4924M)) {
                z12 = false;
            } else {
                f13 = this.f4924M;
                this.f4928O = false;
                z12 = true;
            }
            this.f4920K = f13;
            this.f4918J = f13;
            this.f4922L = nanoTime;
            if (interpolator != null && !z12) {
                if (this.f4949c0) {
                    interpolation = interpolator.getInterpolation((nanoTime - this.f4914H) * 1.0E-9f);
                    this.f4920K = interpolation;
                    this.f4922L = nanoTime;
                    Interpolator interpolator2 = this.f4961y;
                    if (interpolator2 instanceof AbstractInterpolatorC1450o) {
                        float fMo5707a = ((AbstractInterpolatorC1450o) interpolator2).mo5707a();
                        this.f4963z = fMo5707a;
                        if (Math.abs(fMo5707a) * this.f4916I <= 1.0E-5f) {
                            this.f4928O = false;
                        }
                        if (fMo5707a > 0.0f && interpolation >= 1.0f) {
                            this.f4920K = 1.0f;
                            this.f4928O = false;
                            interpolation = 1.0f;
                        }
                        if (fMo5707a < 0.0f && interpolation <= 0.0f) {
                            this.f4920K = 0.0f;
                            this.f4928O = false;
                            f13 = 0.0f;
                        }
                    }
                } else {
                    interpolation = interpolator.getInterpolation(f13);
                    Interpolator interpolator3 = this.f4961y;
                    if (interpolator3 instanceof AbstractInterpolatorC1450o) {
                        this.f4963z = ((AbstractInterpolatorC1450o) interpolator3).mo5707a();
                    } else {
                        this.f4963z = ((interpolator3.getInterpolation(f13 + f11) - interpolation) * fSignum) / f11;
                    }
                }
                f13 = interpolation;
            }
            if (Math.abs(this.f4963z) > 1.0E-5f) {
                setState(TransitionState.MOVING);
            }
            if ((fSignum > 0.0f && f13 >= this.f4924M) || (fSignum <= 0.0f && f13 <= this.f4924M)) {
                f13 = this.f4924M;
                this.f4928O = false;
            }
            if (f13 >= 1.0f || f13 <= 0.0f) {
                this.f4928O = false;
                setState(TransitionState.FINISHED);
            }
            int childCount = getChildCount();
            this.f4903B0 = false;
            long nanoTime2 = getNanoTime();
            this.f4937S0 = f13;
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = getChildAt(i12);
                C1449n c1449n = (C1449n) this.f4912G.get(childAt);
                if (c1449n != null) {
                    this.f4903B0 |= c1449n.m5784m(childAt, f13, nanoTime2, this.f4938T0);
                }
            }
            boolean z15 = (fSignum > 0.0f && f13 >= this.f4924M) || (fSignum <= 0.0f && f13 <= this.f4924M);
            if (!this.f4903B0 && !this.f4928O && z15) {
                setState(TransitionState.FINISHED);
            }
            if (this.f4923L0) {
                requestLayout();
            }
            this.f4903B0 = (!z15) | this.f4903B0;
            if (f13 <= 0.0f && (i11 = this.f4900A) != -1 && this.f4902B != i11) {
                this.f4902B = i11;
                this.f4959x.m5830i(i11).m6438c(this);
                setState(TransitionState.FINISHED);
                z14 = true;
            }
            if (f13 >= 1.0d) {
                int i13 = this.f4902B;
                int i14 = this.f4904C;
                if (i13 != i14) {
                    this.f4902B = i14;
                    this.f4959x.m5830i(i14).m6438c(this);
                    setState(TransitionState.FINISHED);
                    z14 = true;
                }
            }
            if (this.f4903B0 || this.f4928O) {
                invalidate();
            } else if ((fSignum > 0.0f && f13 == 1.0f) || (fSignum < 0.0f && f13 == 0.0f)) {
                setState(TransitionState.FINISHED);
            }
            if ((!this.f4903B0 && this.f4928O && fSignum > 0.0f && f13 == 1.0f) || (fSignum < 0.0f && f13 == 0.0f)) {
                m5694l0();
            }
        }
        float f14 = this.f4920K;
        if (f14 < 1.0f) {
            if (f14 <= 0.0f) {
                int i15 = this.f4902B;
                int i16 = this.f4900A;
                z13 = i15 == i16 ? z14 : true;
                this.f4902B = i16;
            }
            this.f4945Y0 |= z14;
            if (z14 && !this.f4939U0) {
                requestLayout();
            }
            this.f4918J = this.f4920K;
        }
        int i17 = this.f4902B;
        int i18 = this.f4904C;
        z13 = i17 == i18 ? z14 : true;
        this.f4902B = i18;
        z14 = z13;
        this.f4945Y0 |= z14;
        if (z14) {
            requestLayout();
        }
        this.f4918J = this.f4920K;
    }

    /* renamed from: b0 */
    public final void m5684b0() {
        boolean z11;
        float fSignum = Math.signum(this.f4924M - this.f4920K);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.f4961y;
        float interpolation = this.f4920K + (!(interpolator instanceof C15016g) ? (((nanoTime - this.f4922L) * fSignum) * 1.0E-9f) / this.f4916I : 0.0f);
        if (this.f4926N) {
            interpolation = this.f4924M;
        }
        if ((fSignum <= 0.0f || interpolation < this.f4924M) && (fSignum > 0.0f || interpolation > this.f4924M)) {
            z11 = false;
        } else {
            interpolation = this.f4924M;
            z11 = true;
        }
        if (interpolator != null && !z11) {
            interpolation = this.f4949c0 ? interpolator.getInterpolation((nanoTime - this.f4914H) * 1.0E-9f) : interpolator.getInterpolation(interpolation);
        }
        if ((fSignum > 0.0f && interpolation >= this.f4924M) || (fSignum <= 0.0f && interpolation <= this.f4924M)) {
            interpolation = this.f4924M;
        }
        float f11 = interpolation;
        this.f4937S0 = f11;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            C1449n c1449n = (C1449n) this.f4912G.get(childAt);
            if (c1449n != null) {
                c1449n.m5784m(childAt, f11, nanoTime2, this.f4938T0);
            }
        }
        if (this.f4923L0) {
            requestLayout();
        }
    }

    /* renamed from: c0 */
    public final void m5685c0() {
        ArrayList arrayList;
        if ((this.f4932Q == null && ((arrayList = this.f4909E0) == null || arrayList.isEmpty())) || this.f4919J0 == this.f4918J) {
            return;
        }
        if (this.f4917I0 != -1) {
            InterfaceC1435i interfaceC1435i = this.f4932Q;
            if (interfaceC1435i != null) {
                interfaceC1435i.mo5652c(this, this.f4900A, this.f4904C);
            }
            ArrayList arrayList2 = this.f4909E0;
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1435i) it.next()).mo5652c(this, this.f4900A, this.f4904C);
                }
            }
            this.f4921K0 = true;
        }
        this.f4917I0 = -1;
        float f11 = this.f4918J;
        this.f4919J0 = f11;
        InterfaceC1435i interfaceC1435i2 = this.f4932Q;
        if (interfaceC1435i2 != null) {
            interfaceC1435i2.mo5650a(this, this.f4900A, this.f4904C, f11);
        }
        ArrayList arrayList3 = this.f4909E0;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1435i) it2.next()).mo5650a(this, this.f4900A, this.f4904C, this.f4918J);
            }
        }
        this.f4921K0 = true;
    }

    /* renamed from: d0 */
    public void m5686d0() {
        int iIntValue;
        ArrayList arrayList;
        if ((this.f4932Q != null || ((arrayList = this.f4909E0) != null && !arrayList.isEmpty())) && this.f4917I0 == -1) {
            this.f4917I0 = this.f4902B;
            if (this.f4948b1.isEmpty()) {
                iIntValue = -1;
            } else {
                iIntValue = ((Integer) this.f4948b1.get(r0.size() - 1)).intValue();
            }
            int i11 = this.f4902B;
            if (iIntValue != i11 && i11 != -1) {
                this.f4948b1.add(Integer.valueOf(i11));
            }
        }
        m5695m0();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m5683a0(false);
        super.dispatchDraw(canvas);
        if (this.f4959x == null) {
            return;
        }
        if ((this.f4940V & 1) == 1 && !isInEditMode()) {
            this.f4911F0++;
            long nanoTime = getNanoTime();
            long j11 = this.f4913G0;
            if (j11 != -1) {
                if (nanoTime - j11 > 200000000) {
                    this.f4915H0 = ((int) ((this.f4911F0 / (r5 * 1.0E-9f)) * 100.0f)) / 100.0f;
                    this.f4911F0 = 0;
                    this.f4913G0 = nanoTime;
                }
            } else {
                this.f4913G0 = nanoTime;
            }
            Paint paint = new Paint();
            paint.setTextSize(42.0f);
            String str = this.f4915H0 + " fps " + AbstractC1436a.m5747d(this, this.f4900A) + " -> ";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(AbstractC1436a.m5747d(this, this.f4904C));
            sb2.append(" (progress: ");
            sb2.append(((int) (getProgress() * 1000.0f)) / 10.0f);
            sb2.append(" ) state=");
            int i11 = this.f4902B;
            sb2.append(i11 == -1 ? "undefined" : AbstractC1436a.m5747d(this, i11));
            String string = sb2.toString();
            paint.setColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
            canvas.drawText(string, 11.0f, getHeight() - 29, paint);
            paint.setColor(-7864184);
            canvas.drawText(string, 10.0f, getHeight() - 30, paint);
        }
        if (this.f4940V > 1) {
            if (this.f4942W == null) {
                this.f4942W = new C1430d();
            }
            this.f4942W.m5709a(canvas, this.f4912G, this.f4959x.m5834m(), this.f4940V);
        }
    }

    /* renamed from: e0 */
    public void m5687e0(int i11, float f11, float f12, float f13, float[] fArr) throws Resources.NotFoundException {
        HashMap map = this.f4912G;
        View viewM6402l = m6402l(i11);
        C1449n c1449n = (C1449n) map.get(viewM6402l);
        if (c1449n != null) {
            c1449n.m5777f(f11, f12, f13, fArr);
            float y11 = viewM6402l.getY();
            this.f4934R = f11;
            this.f4936S = y11;
            return;
        }
        if (viewM6402l != null) {
            viewM6402l.getContext().getResources().getResourceName(i11);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i11);
    }

    /* renamed from: f0 */
    public C1452q.b m5688f0(int i11) {
        return this.f4959x.m5846y(i11);
    }

    /* renamed from: g0 */
    public void m5689g0(View view, float f11, float f12, float[] fArr, int i11) {
        float interpolation;
        float[] fArr2;
        float fMo5707a = this.f4963z;
        float f13 = this.f4920K;
        if (this.f4961y != null) {
            float fSignum = Math.signum(this.f4924M - f13);
            float interpolation2 = this.f4961y.getInterpolation(this.f4920K + 1.0E-5f);
            interpolation = this.f4961y.getInterpolation(this.f4920K);
            fMo5707a = (fSignum * ((interpolation2 - interpolation) / 1.0E-5f)) / this.f4916I;
        } else {
            interpolation = f13;
        }
        Interpolator interpolator = this.f4961y;
        if (interpolator instanceof AbstractInterpolatorC1450o) {
            fMo5707a = ((AbstractInterpolatorC1450o) interpolator).mo5707a();
        }
        C1449n c1449n = (C1449n) this.f4912G.get(view);
        if ((i11 & 1) == 0) {
            fArr2 = fArr;
            c1449n.m5782k(interpolation, view.getWidth(), view.getHeight(), f11, f12, fArr2);
        } else {
            fArr2 = fArr;
            c1449n.m5777f(interpolation, f11, f12, fArr2);
        }
        if (i11 < 2) {
            fArr2[0] = fArr2[0] * fMo5707a;
            fArr2[1] = fArr2[1] * fMo5707a;
        }
    }

    public int[] getConstraintSetIds() {
        C1452q c1452q = this.f4959x;
        if (c1452q == null) {
            return null;
        }
        return c1452q.m5832k();
    }

    public int getCurrentState() {
        return this.f4902B;
    }

    public ArrayList<C1452q.b> getDefinedTransitions() {
        C1452q c1452q = this.f4959x;
        if (c1452q == null) {
            return null;
        }
        return c1452q.m5833l();
    }

    public C1437b getDesignTool() {
        if (this.f4952q0 == null) {
            this.f4952q0 = new C1437b(this);
        }
        return this.f4952q0;
    }

    public int getEndState() {
        return this.f4904C;
    }

    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.f4920K;
    }

    public int getStartState() {
        return this.f4900A;
    }

    public float getTargetPosition() {
        return this.f4924M;
    }

    public Bundle getTransitionState() {
        if (this.f4941V0 == null) {
            this.f4941V0 = new C1434h();
        }
        this.f4941V0.m5738c();
        return this.f4941V0.m5737b();
    }

    public long getTransitionTimeMs() {
        if (this.f4959x != null) {
            this.f4916I = r0.m5834m() / 1000.0f;
        }
        return (long) (this.f4916I * 1000.0f);
    }

    public float getVelocity() {
        return this.f4963z;
    }

    /* renamed from: h0 */
    public final boolean m5690h0(float f11, float f12, View view, MotionEvent motionEvent) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                if (m5690h0(view.getLeft() + f11, view.getTop() + f12, viewGroup.getChildAt(i11), motionEvent)) {
                    return true;
                }
            }
        }
        this.f4946Z0.set(view.getLeft() + f11, view.getTop() + f12, f11 + view.getRight(), f12 + view.getBottom());
        if (motionEvent.getAction() == 0) {
            if (this.f4946Z0.contains(motionEvent.getX(), motionEvent.getY()) && view.onTouchEvent(motionEvent)) {
                return true;
            }
        } else if (view.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    /* renamed from: i0 */
    public final void m5691i0(AttributeSet attributeSet) {
        C1452q c1452q;
        f4899c1 = isInEditMode();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52245h5);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            boolean z11 = true;
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52269k5) {
                    this.f4959x = new C1452q(getContext(), this, typedArrayObtainStyledAttributes.getResourceId(index, -1));
                } else if (index == AbstractC17649d.f52261j5) {
                    this.f4902B = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                } else if (index == AbstractC17649d.f52285m5) {
                    this.f4924M = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                    this.f4928O = true;
                } else if (index == AbstractC17649d.f52253i5) {
                    z11 = typedArrayObtainStyledAttributes.getBoolean(index, z11);
                } else if (index == AbstractC17649d.f52293n5) {
                    if (this.f4940V == 0) {
                        this.f4940V = typedArrayObtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                    }
                } else if (index == AbstractC17649d.f52277l5) {
                    this.f4940V = typedArrayObtainStyledAttributes.getInt(index, 0);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            if (this.f4959x == null) {
                Log.e("MotionLayout", "WARNING NO app:layoutDescription tag");
            }
            if (!z11) {
                this.f4959x = null;
            }
        }
        if (this.f4940V != 0) {
            m5679W();
        }
        if (this.f4902B != -1 || (c1452q = this.f4959x) == null) {
            return;
        }
        this.f4902B = c1452q.m5845x();
        this.f4900A = this.f4959x.m5845x();
        this.f4904C = this.f4959x.m5835n();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: j */
    public void mo1828j(View view, int i11) {
        C1452q c1452q = this.f4959x;
        if (c1452q == null) {
            return;
        }
        float f11 = this.f4960x0;
        float f12 = this.f4901A0;
        c1452q.m5816G(f11 / f12, this.f4962y0 / f12);
    }

    /* renamed from: j0 */
    public boolean m5692j0() {
        return this.f4910F;
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: k */
    public void mo1829k(View view, int i11, int i12, int[] iArr, int i13) {
        C1452q.b bVar;
        C1455t c1455tM5869C;
        int iM5918k;
        C1452q c1452q = this.f4959x;
        if (c1452q == null || (bVar = c1452q.f5120c) == null || !bVar.m5870D()) {
            return;
        }
        C1452q.b bVar2 = this.f4959x.f5120c;
        if (bVar2 == null || !bVar2.m5870D() || (c1455tM5869C = bVar2.m5869C()) == null || (iM5918k = c1455tM5869C.m5918k()) == -1 || view.getId() == iM5918k) {
            C1452q c1452q2 = this.f4959x;
            if (c1452q2 != null && c1452q2.m5841t()) {
                float f11 = this.f4918J;
                if ((f11 == 1.0f || f11 == 0.0f) && view.canScrollVertically(-1)) {
                    return;
                }
            }
            if (bVar2.m5869C() != null && (this.f4959x.f5120c.m5869C().m5911d() & 1) != 0) {
                float fM5842u = this.f4959x.m5842u(i11, i12);
                float f12 = this.f4920K;
                if ((f12 <= 0.0f && fM5842u < 0.0f) || (f12 >= 1.0f && fM5842u > 0.0f)) {
                    view.setNestedScrollingEnabled(false);
                    view.post(new RunnableC1427a(view));
                    return;
                }
            }
            float f13 = this.f4918J;
            long nanoTime = getNanoTime();
            float f14 = i11;
            this.f4960x0 = f14;
            float f15 = i12;
            this.f4962y0 = f15;
            this.f4901A0 = (float) ((nanoTime - this.f4964z0) * 1.0E-9d);
            this.f4964z0 = nanoTime;
            this.f4959x.m5815F(f14, f15);
            if (f13 != this.f4918J) {
                iArr[0] = i11;
                iArr[1] = i12;
            }
            m5683a0(false);
            if (iArr[0] == 0 && iArr[1] == 0) {
                return;
            }
            this.f4958w0 = true;
        }
    }

    /* renamed from: k0 */
    public InterfaceC1432f m5693k0() {
        return C1433g.m5735a();
    }

    /* renamed from: l0 */
    public void m5694l0() {
        C1452q c1452q = this.f4959x;
        if (c1452q == null) {
            return;
        }
        if (c1452q.m5827f(this, this.f4902B)) {
            requestLayout();
            return;
        }
        int i11 = this.f4902B;
        if (i11 != -1) {
            this.f4959x.m5826e(this, i11);
        }
        if (this.f4959x.m5825Q()) {
            this.f4959x.m5824O();
        }
    }

    @Override // androidx.core.view.InterfaceC1702s
    /* renamed from: m */
    public void mo1831m(View view, int i11, int i12, int i13, int i14, int i15, int[] iArr) {
        if (this.f4958w0 || i11 != 0 || i12 != 0) {
            iArr[0] = iArr[0] + i13;
            iArr[1] = iArr[1] + i14;
        }
        this.f4958w0 = false;
    }

    /* renamed from: m0 */
    public final void m5695m0() {
        ArrayList arrayList;
        if (this.f4932Q == null && ((arrayList = this.f4909E0) == null || arrayList.isEmpty())) {
            return;
        }
        this.f4921K0 = false;
        Iterator it = this.f4948b1.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            InterfaceC1435i interfaceC1435i = this.f4932Q;
            if (interfaceC1435i != null) {
                interfaceC1435i.mo5651b(this, num.intValue());
            }
            ArrayList arrayList2 = this.f4909E0;
            if (arrayList2 != null) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC1435i) it2.next()).mo5651b(this, num.intValue());
                }
            }
        }
        this.f4948b1.clear();
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: n */
    public void mo1832n(View view, int i11, int i12, int i13, int i14, int i15) {
    }

    /* renamed from: n0 */
    public void m5696n0() {
        this.f4944X0.m5727g();
        invalidate();
    }

    @Override // androidx.core.view.InterfaceC1700r
    /* renamed from: o */
    public boolean mo1833o(View view, View view2, int i11, int i12) {
        C1452q.b bVar;
        C1452q c1452q = this.f4959x;
        return (c1452q == null || (bVar = c1452q.f5120c) == null || bVar.m5869C() == null || (this.f4959x.f5120c.m5869C().m5911d() & 2) != 0) ? false : true;
    }

    /* renamed from: o0 */
    public void m5697o0(float f11, float f12) {
        if (isAttachedToWindow()) {
            setProgress(f11);
            setState(TransitionState.MOVING);
            this.f4963z = f12;
            m5678V(1.0f);
            return;
        }
        if (this.f4941V0 == null) {
            this.f4941V0 = new C1434h();
        }
        this.f4941V0.m5740e(f11);
        this.f4941V0.m5743h(f12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        C1452q.b bVar;
        int i11;
        super.onAttachedToWindow();
        C1452q c1452q = this.f4959x;
        if (c1452q != null && (i11 = this.f4902B) != -1) {
            C1496a c1496aM5830i = c1452q.m5830i(i11);
            this.f4959x.m5819J(this);
            if (c1496aM5830i != null) {
                c1496aM5830i.m6439d(this);
            }
            this.f4900A = this.f4902B;
        }
        m5694l0();
        C1434h c1434h = this.f4941V0;
        if (c1434h != null) {
            c1434h.m5736a();
            return;
        }
        C1452q c1452q2 = this.f4959x;
        if (c1452q2 == null || (bVar = c1452q2.f5120c) == null || bVar.m5877x() != 4) {
            return;
        }
        m5703t0();
        setState(TransitionState.SETUP);
        setState(TransitionState.MOVING);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        C1452q.b bVar;
        C1455t c1455tM5869C;
        int iM5918k;
        RectF rectFM5917j;
        C1452q c1452q = this.f4959x;
        if (c1452q != null && this.f4910F && (bVar = c1452q.f5120c) != null && bVar.m5870D() && (c1455tM5869C = bVar.m5869C()) != null && ((motionEvent.getAction() != 0 || (rectFM5917j = c1455tM5869C.m5917j(this, new RectF())) == null || rectFM5917j.contains(motionEvent.getX(), motionEvent.getY())) && (iM5918k = c1455tM5869C.m5918k()) != -1)) {
            View view = this.f4947a1;
            if (view == null || view.getId() != iM5918k) {
                this.f4947a1 = findViewById(iM5918k);
            }
            if (this.f4947a1 != null) {
                this.f4946Z0.set(r0.getLeft(), this.f4947a1.getTop(), this.f4947a1.getRight(), this.f4947a1.getBottom());
                if (this.f4946Z0.contains(motionEvent.getX(), motionEvent.getY()) && !m5690h0(0.0f, 0.0f, this.f4947a1, motionEvent)) {
                    return onTouchEvent(motionEvent);
                }
            }
        }
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) throws Throwable {
        MotionLayout motionLayout;
        this.f4939U0 = true;
        try {
            if (this.f4959x == null) {
                super.onLayout(z11, i11, i12, i13, i14);
                this.f4939U0 = false;
                return;
            }
            motionLayout = this;
            int i15 = i13 - i11;
            int i16 = i14 - i12;
            try {
                if (motionLayout.f4956u0 != i15 || motionLayout.f4957v0 != i16) {
                    m5696n0();
                    m5683a0(true);
                }
                motionLayout.f4956u0 = i15;
                motionLayout.f4957v0 = i16;
                motionLayout.f4954s0 = i15;
                motionLayout.f4955t0 = i16;
                motionLayout.f4939U0 = false;
            } catch (Throwable th2) {
                th = th2;
                Throwable th3 = th;
                motionLayout.f4939U0 = false;
                throw th3;
            }
        } catch (Throwable th4) {
            th = th4;
            motionLayout = this;
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f4959x == null) {
            super.onMeasure(i11, i12);
            return;
        }
        boolean z11 = false;
        boolean z12 = (this.f4906D == i11 && this.f4908E == i12) ? false : true;
        if (this.f4945Y0) {
            this.f4945Y0 = false;
            m5694l0();
            m5695m0();
            z12 = true;
        }
        if (this.f5676h) {
            z12 = true;
        }
        this.f4906D = i11;
        this.f4908E = i12;
        int iM5845x = this.f4959x.m5845x();
        int iM5835n = this.f4959x.m5835n();
        if ((z12 || this.f4944X0.m5725e(iM5845x, iM5835n)) && this.f4900A != -1) {
            super.onMeasure(i11, i12);
            this.f4944X0.m5724d(this.f5671c, this.f4959x.m5830i(iM5845x), this.f4959x.m5830i(iM5835n));
            this.f4944X0.m5727g();
            this.f4944X0.m5728h(iM5845x, iM5835n);
        } else {
            z11 = true;
        }
        if (this.f4923L0 || z11) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int iM6081U = this.f5671c.m6081U() + getPaddingLeft() + getPaddingRight();
            int iM6142y = this.f5671c.m6142y() + paddingTop;
            int i13 = this.f4933Q0;
            if (i13 == Integer.MIN_VALUE || i13 == 0) {
                iM6081U = (int) (this.f4925M0 + (this.f4937S0 * (this.f4929O0 - r7)));
                requestLayout();
            }
            int i14 = this.f4935R0;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                iM6142y = (int) (this.f4927N0 + (this.f4937S0 * (this.f4931P0 - r7)));
                requestLayout();
            }
            setMeasuredDimension(iM6081U, iM6142y);
        }
        m5684b0();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f11, float f12, boolean z11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f11, float f12) {
        return false;
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i11) {
        C1452q c1452q = this.f4959x;
        if (c1452q != null) {
            c1452q.m5821L(m6405r());
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        C1452q c1452q = this.f4959x;
        if (c1452q == null || !this.f4910F || !c1452q.m5825Q()) {
            return super.onTouchEvent(motionEvent);
        }
        C1452q.b bVar = this.f4959x.f5120c;
        if (bVar != null && !bVar.m5870D()) {
            return super.onTouchEvent(motionEvent);
        }
        this.f4959x.m5817H(motionEvent, getCurrentState(), this);
        return true;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f4909E0 == null) {
                this.f4909E0 = new ArrayList();
            }
            this.f4909E0.add(motionHelper);
            if (motionHelper.m5654y()) {
                if (this.f4905C0 == null) {
                    this.f4905C0 = new ArrayList();
                }
                this.f4905C0.add(motionHelper);
            }
            if (motionHelper.m5653x()) {
                if (this.f4907D0 == null) {
                    this.f4907D0 = new ArrayList();
                }
                this.f4907D0.add(motionHelper);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList arrayList = this.f4905C0;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList arrayList2 = this.f4907D0;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    /* renamed from: p0 */
    public void m5698p0(int i11, int i12, int i13) {
        setState(TransitionState.SETUP);
        this.f4902B = i11;
        this.f4900A = -1;
        this.f4904C = -1;
        C17646a c17646a = this.f5679k;
        if (c17646a != null) {
            c17646a.m57516d(i11, i12, i13);
            return;
        }
        C1452q c1452q = this.f4959x;
        if (c1452q != null) {
            c1452q.m5830i(i11).m6439d(this);
        }
    }

    /* renamed from: q0 */
    public void m5699q0(int i11, int i12) {
        if (!isAttachedToWindow()) {
            if (this.f4941V0 == null) {
                this.f4941V0 = new C1434h();
            }
            this.f4941V0.m5741f(i11);
            this.f4941V0.m5739d(i12);
            return;
        }
        C1452q c1452q = this.f4959x;
        if (c1452q != null) {
            this.f4900A = i11;
            this.f4904C = i12;
            c1452q.m5822M(i11, i12);
            this.f4944X0.m5724d(this.f5671c, this.f4959x.m5830i(i11), this.f4959x.m5830i(i12));
            m5696n0();
            this.f4920K = 0.0f;
            m5704u0();
        }
    }

    /* renamed from: r0 */
    public final void m5700r0() {
        int childCount = getChildCount();
        this.f4944X0.m5721a();
        this.f4928O = true;
        int width = getWidth();
        int height = getHeight();
        int iM5829h = this.f4959x.m5829h();
        int i11 = 0;
        if (iM5829h != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                C1449n c1449n = (C1449n) this.f4912G.get(getChildAt(i12));
                if (c1449n != null) {
                    c1449n.m5787p(iM5829h);
                }
            }
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            C1449n c1449n2 = (C1449n) this.f4912G.get(getChildAt(i13));
            if (c1449n2 != null) {
                this.f4959x.m5838q(c1449n2);
                c1449n2.m5791t(width, height, this.f4916I, getNanoTime());
            }
        }
        float fM5844w = this.f4959x.m5844w();
        if (fM5844w != 0.0f) {
            boolean z11 = ((double) fM5844w) < 0.0d;
            float fAbs = Math.abs(fM5844w);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMin2 = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            for (int i14 = 0; i14 < childCount; i14++) {
                C1449n c1449n3 = (C1449n) this.f4912G.get(getChildAt(i14));
                if (!Float.isNaN(c1449n3.f5086k)) {
                    for (int i15 = 0; i15 < childCount; i15++) {
                        C1449n c1449n4 = (C1449n) this.f4912G.get(getChildAt(i15));
                        if (!Float.isNaN(c1449n4.f5086k)) {
                            fMin = Math.min(fMin, c1449n4.f5086k);
                            fMax = Math.max(fMax, c1449n4.f5086k);
                        }
                    }
                    while (i11 < childCount) {
                        C1449n c1449n5 = (C1449n) this.f4912G.get(getChildAt(i11));
                        if (!Float.isNaN(c1449n5.f5086k)) {
                            c1449n5.f5088m = 1.0f / (1.0f - fAbs);
                            if (z11) {
                                c1449n5.f5087l = fAbs - (((fMax - c1449n5.f5086k) / (fMax - fMin)) * fAbs);
                            } else {
                                c1449n5.f5087l = fAbs - (((c1449n5.f5086k - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i11++;
                    }
                    return;
                }
                float fM5779h = c1449n3.m5779h();
                float fM5780i = c1449n3.m5780i();
                float f11 = z11 ? fM5780i - fM5779h : fM5780i + fM5779h;
                fMin2 = Math.min(fMin2, f11);
                fMax2 = Math.max(fMax2, f11);
            }
            while (i11 < childCount) {
                C1449n c1449n6 = (C1449n) this.f4912G.get(getChildAt(i11));
                float fM5779h2 = c1449n6.m5779h();
                float fM5780i2 = c1449n6.m5780i();
                float f12 = z11 ? fM5780i2 - fM5779h2 : fM5780i2 + fM5779h2;
                c1449n6.f5088m = 1.0f / (1.0f - fAbs);
                c1449n6.f5087l = fAbs - (((f12 - fMin2) * fAbs) / (fMax2 - fMin2));
                i11++;
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        C1452q c1452q;
        C1452q.b bVar;
        if (this.f4923L0 || this.f4902B != -1 || (c1452q = this.f4959x) == null || (bVar = c1452q.f5120c) == null || bVar.m5867A() != 0) {
            super.requestLayout();
        }
    }

    /* renamed from: s0 */
    public void m5701s0(int i11, float f11, float f12) {
        if (this.f4959x == null || this.f4920K == f11) {
            return;
        }
        this.f4949c0 = true;
        this.f4914H = getNanoTime();
        float fM5834m = this.f4959x.m5834m() / 1000.0f;
        this.f4916I = fM5834m;
        this.f4924M = f11;
        this.f4928O = true;
        if (i11 == 0 || i11 == 1 || i11 == 2) {
            float f13 = i11 == 1 ? 0.0f : i11 == 2 ? 1.0f : f11;
            this.f4950k0.m52481c(this.f4920K, f13, f12, fM5834m, this.f4959x.m5839r(), this.f4959x.m5840s());
            int i12 = this.f4902B;
            this.f4924M = f13;
            this.f4902B = i12;
            this.f4961y = this.f4950k0;
        } else if (i11 == 4) {
            this.f4951p0.m5708b(f12, this.f4920K, this.f4959x.m5839r());
            this.f4961y = this.f4951p0;
        } else if (i11 == 5) {
            if (m5677x0(f12, this.f4920K, this.f4959x.m5839r())) {
                this.f4951p0.m5708b(f12, this.f4920K, this.f4959x.m5839r());
                this.f4961y = this.f4951p0;
            } else {
                this.f4950k0.m52481c(this.f4920K, f11, f12, this.f4916I, this.f4959x.m5839r(), this.f4959x.m5840s());
                this.f4963z = 0.0f;
                int i13 = this.f4902B;
                this.f4924M = f11;
                this.f4902B = i13;
                this.f4961y = this.f4950k0;
            }
        }
        this.f4926N = false;
        this.f4914H = getNanoTime();
        invalidate();
    }

    public void setDebugMode(int i11) {
        this.f4940V = i11;
        invalidate();
    }

    public void setInteractionEnabled(boolean z11) {
        this.f4910F = z11;
    }

    public void setInterpolatedProgress(float f11) {
        if (this.f4959x != null) {
            setState(TransitionState.MOVING);
            Interpolator interpolatorM5837p = this.f4959x.m5837p();
            if (interpolatorM5837p != null) {
                setProgress(interpolatorM5837p.getInterpolation(f11));
                return;
            }
        }
        setProgress(f11);
    }

    public void setOnHide(float f11) {
        ArrayList arrayList = this.f4907D0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((MotionHelper) this.f4907D0.get(i11)).setProgress(f11);
            }
        }
    }

    public void setOnShow(float f11) {
        ArrayList arrayList = this.f4905C0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((MotionHelper) this.f4905C0.get(i11)).setProgress(f11);
            }
        }
    }

    public void setProgress(float f11) {
        if (f11 >= 0.0f) {
            int i11 = (f11 > 1.0f ? 1 : (f11 == 1.0f ? 0 : -1));
        }
        if (!isAttachedToWindow()) {
            if (this.f4941V0 == null) {
                this.f4941V0 = new C1434h();
            }
            this.f4941V0.m5740e(f11);
            return;
        }
        if (f11 <= 0.0f) {
            this.f4902B = this.f4900A;
            if (this.f4920K == 0.0f) {
                setState(TransitionState.FINISHED);
            }
        } else if (f11 >= 1.0f) {
            this.f4902B = this.f4904C;
            if (this.f4920K == 1.0f) {
                setState(TransitionState.FINISHED);
            }
        } else {
            this.f4902B = -1;
            setState(TransitionState.MOVING);
        }
        if (this.f4959x == null) {
            return;
        }
        this.f4926N = true;
        this.f4924M = f11;
        this.f4918J = f11;
        this.f4922L = -1L;
        this.f4914H = -1L;
        this.f4961y = null;
        this.f4928O = true;
        invalidate();
    }

    public void setScene(C1452q c1452q) {
        this.f4959x = c1452q;
        c1452q.m5821L(m6405r());
        m5696n0();
    }

    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState == transitionState2 && this.f4902B == -1) {
            return;
        }
        TransitionState transitionState3 = this.f4943W0;
        this.f4943W0 = transitionState;
        TransitionState transitionState4 = TransitionState.MOVING;
        if (transitionState3 == transitionState4 && transitionState == transitionState4) {
            m5685c0();
        }
        int i11 = C1428b.f4967a[transitionState3.ordinal()];
        if (i11 != 1 && i11 != 2) {
            if (i11 == 3 && transitionState == transitionState2) {
                m5686d0();
                return;
            }
            return;
        }
        if (transitionState == transitionState4) {
            m5685c0();
        }
        if (transitionState == transitionState2) {
            m5686d0();
        }
    }

    public void setTransition(int i11) {
        if (this.f4959x != null) {
            C1452q.b bVarM5688f0 = m5688f0(i11);
            this.f4900A = bVarM5688f0.m5868B();
            this.f4904C = bVarM5688f0.m5879z();
            if (!isAttachedToWindow()) {
                if (this.f4941V0 == null) {
                    this.f4941V0 = new C1434h();
                }
                this.f4941V0.m5741f(this.f4900A);
                this.f4941V0.m5739d(this.f4904C);
                return;
            }
            int i12 = this.f4902B;
            float f11 = i12 == this.f4900A ? 0.0f : i12 == this.f4904C ? 1.0f : Float.NaN;
            this.f4959x.m5823N(bVarM5688f0);
            this.f4944X0.m5724d(this.f5671c, this.f4959x.m5830i(this.f4900A), this.f4959x.m5830i(this.f4904C));
            m5696n0();
            this.f4920K = Float.isNaN(f11) ? 0.0f : f11;
            if (!Float.isNaN(f11)) {
                setProgress(f11);
            } else {
                AbstractC1436a.m5744a();
                m5704u0();
            }
        }
    }

    public void setTransitionDuration(int i11) {
        C1452q c1452q = this.f4959x;
        if (c1452q == null) {
            Log.e("MotionLayout", "MotionScene not defined");
        } else {
            c1452q.m5820K(i11);
        }
    }

    public void setTransitionListener(InterfaceC1435i interfaceC1435i) {
        this.f4932Q = interfaceC1435i;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f4941V0 == null) {
            this.f4941V0 = new C1434h();
        }
        this.f4941V0.m5742g(bundle);
        if (isAttachedToWindow()) {
            this.f4941V0.m5736a();
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    /* renamed from: t */
    public void mo5702t(int i11) {
        this.f5679k = null;
    }

    /* renamed from: t0 */
    public void m5703t0() {
        m5678V(1.0f);
    }

    @Override // android.view.View
    public String toString() {
        Context context = getContext();
        return AbstractC1436a.m5745b(context, this.f4900A) + "->" + AbstractC1436a.m5745b(context, this.f4904C) + " (pos:" + this.f4920K + " Dpos/Dt:" + this.f4963z;
    }

    /* renamed from: u0 */
    public void m5704u0() {
        m5678V(0.0f);
    }

    /* renamed from: v0 */
    public void m5705v0(int i11) {
        if (isAttachedToWindow()) {
            m5706w0(i11, -1, -1);
            return;
        }
        if (this.f4941V0 == null) {
            this.f4941V0 = new C1434h();
        }
        this.f4941V0.m5739d(i11);
    }

    /* renamed from: w0 */
    public void m5706w0(int i11, int i12, int i13) {
        C17650e c17650e;
        int iM57520a;
        C1452q c1452q = this.f4959x;
        if (c1452q != null && (c17650e = c1452q.f5119b) != null && (iM57520a = c17650e.m57520a(this.f4902B, i11, i12, i13)) != -1) {
            i11 = iM57520a;
        }
        int i14 = this.f4902B;
        if (i14 == i11) {
            return;
        }
        if (this.f4900A == i11) {
            m5678V(0.0f);
            return;
        }
        if (this.f4904C == i11) {
            m5678V(1.0f);
            return;
        }
        this.f4904C = i11;
        if (i14 != -1) {
            m5699q0(i14, i11);
            m5678V(1.0f);
            this.f4920K = 0.0f;
            m5703t0();
            return;
        }
        this.f4949c0 = false;
        this.f4924M = 1.0f;
        this.f4918J = 0.0f;
        this.f4920K = 0.0f;
        this.f4922L = getNanoTime();
        this.f4914H = getNanoTime();
        this.f4926N = false;
        this.f4961y = null;
        this.f4916I = this.f4959x.m5834m() / 1000.0f;
        this.f4900A = -1;
        this.f4959x.m5822M(-1, this.f4904C);
        this.f4959x.m5845x();
        int childCount = getChildCount();
        this.f4912G.clear();
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            this.f4912G.put(childAt, new C1449n(childAt));
        }
        this.f4928O = true;
        this.f4944X0.m5724d(this.f5671c, null, this.f4959x.m5830i(i11));
        m5696n0();
        this.f4944X0.m5721a();
        m5682Z();
        int width = getWidth();
        int height = getHeight();
        for (int i16 = 0; i16 < childCount; i16++) {
            C1449n c1449n = (C1449n) this.f4912G.get(getChildAt(i16));
            this.f4959x.m5838q(c1449n);
            c1449n.m5791t(width, height, this.f4916I, getNanoTime());
        }
        float fM5844w = this.f4959x.m5844w();
        if (fM5844w != 0.0f) {
            float fMin = Float.MAX_VALUE;
            float fMax = -3.4028235E38f;
            for (int i17 = 0; i17 < childCount; i17++) {
                C1449n c1449n2 = (C1449n) this.f4912G.get(getChildAt(i17));
                float fM5780i = c1449n2.m5780i() + c1449n2.m5779h();
                fMin = Math.min(fMin, fM5780i);
                fMax = Math.max(fMax, fM5780i);
            }
            for (int i18 = 0; i18 < childCount; i18++) {
                C1449n c1449n3 = (C1449n) this.f4912G.get(getChildAt(i18));
                float fM5779h = c1449n3.m5779h();
                float fM5780i2 = c1449n3.m5780i();
                c1449n3.f5088m = 1.0f / (1.0f - fM5844w);
                c1449n3.f5087l = fM5844w - ((((fM5779h + fM5780i2) - fMin) * fM5844w) / (fMax - fMin));
            }
        }
        this.f4918J = 0.0f;
        this.f4920K = 0.0f;
        this.f4928O = true;
        invalidate();
    }

    public void setTransition(C1452q.b bVar) {
        this.f4959x.m5823N(bVar);
        setState(TransitionState.SETUP);
        if (this.f4902B == this.f4959x.m5835n()) {
            this.f4920K = 1.0f;
            this.f4918J = 1.0f;
            this.f4924M = 1.0f;
        } else {
            this.f4920K = 0.0f;
            this.f4918J = 0.0f;
            this.f4924M = 0.0f;
        }
        this.f4922L = bVar.m5871E(1) ? -1L : getNanoTime();
        int iM5845x = this.f4959x.m5845x();
        int iM5835n = this.f4959x.m5835n();
        if (iM5845x == this.f4900A && iM5835n == this.f4904C) {
            return;
        }
        this.f4900A = iM5845x;
        this.f4904C = iM5835n;
        this.f4959x.m5822M(iM5845x, iM5835n);
        this.f4944X0.m5724d(this.f5671c, this.f4959x.m5830i(this.f4900A), this.f4959x.m5830i(this.f4904C));
        this.f4944X0.m5728h(this.f4900A, this.f4904C);
        this.f4944X0.m5727g();
        m5696n0();
    }
}
