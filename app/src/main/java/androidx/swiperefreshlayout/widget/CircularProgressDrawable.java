package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.util.AbstractC1614i;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.KotlinVersion;
import p422n3.C19370b;

/* loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: g */
    public static final Interpolator f10039g = new LinearInterpolator();

    /* renamed from: h */
    public static final Interpolator f10040h = new C19370b();

    /* renamed from: i */
    public static final int[] f10041i = {UCExtension.EXTEND_INPUT_TYPE_MASK};

    /* renamed from: a */
    public final C2806c f10042a;

    /* renamed from: b */
    public float f10043b;

    /* renamed from: c */
    public Resources f10044c;

    /* renamed from: d */
    public Animator f10045d;

    /* renamed from: e */
    public float f10046e;

    /* renamed from: f */
    public boolean f10047f;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface ProgressDrawableSize {
    }

    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$a */
    public class C2804a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ C2806c f10048a;

        public C2804a(C2806c c2806c) {
            this.f10048a = c2806c;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressDrawable.this.m13186g(fFloatValue, this.f10048a);
            CircularProgressDrawable.this.m13181b(fFloatValue, this.f10048a, false);
            CircularProgressDrawable.this.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$b */
    public class C2805b implements Animator.AnimatorListener {

        /* renamed from: a */
        public final /* synthetic */ C2806c f10050a;

        public C2805b(C2806c c2806c) {
            this.f10050a = c2806c;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            CircularProgressDrawable.this.m13181b(1.0f, this.f10050a, true);
            this.f10050a.m13199M();
            this.f10050a.m13221v();
            CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
            if (!circularProgressDrawable.f10047f) {
                circularProgressDrawable.f10046e += 1.0f;
                return;
            }
            circularProgressDrawable.f10047f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f10050a.m13195I(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CircularProgressDrawable.this.f10046e = 0.0f;
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.CircularProgressDrawable$c */
    public static class C2806c {

        /* renamed from: a */
        public final RectF f10052a = new RectF();

        /* renamed from: b */
        public final Paint f10053b;

        /* renamed from: c */
        public final Paint f10054c;

        /* renamed from: d */
        public final Paint f10055d;

        /* renamed from: e */
        public float f10056e;

        /* renamed from: f */
        public float f10057f;

        /* renamed from: g */
        public float f10058g;

        /* renamed from: h */
        public float f10059h;

        /* renamed from: i */
        public int[] f10060i;

        /* renamed from: j */
        public int f10061j;

        /* renamed from: k */
        public float f10062k;

        /* renamed from: l */
        public float f10063l;

        /* renamed from: m */
        public float f10064m;

        /* renamed from: n */
        public boolean f10065n;

        /* renamed from: o */
        public Path f10066o;

        /* renamed from: p */
        public float f10067p;

        /* renamed from: q */
        public float f10068q;

        /* renamed from: r */
        public int f10069r;

        /* renamed from: s */
        public int f10070s;

        /* renamed from: t */
        public int f10071t;

        /* renamed from: u */
        public int f10072u;

        public C2806c() {
            Paint paint = new Paint();
            this.f10053b = paint;
            Paint paint2 = new Paint();
            this.f10054c = paint2;
            Paint paint3 = new Paint();
            this.f10055d = paint3;
            this.f10056e = 0.0f;
            this.f10057f = 0.0f;
            this.f10058g = 0.0f;
            this.f10059h = 5.0f;
            this.f10067p = 1.0f;
            this.f10071t = KotlinVersion.MAX_COMPONENT_VALUE;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        /* renamed from: A */
        public void m13187A(int i11) {
            this.f10055d.setColor(i11);
        }

        /* renamed from: B */
        public void m13188B(float f11) {
            this.f10068q = f11;
        }

        /* renamed from: C */
        public void m13189C(int i11) {
            this.f10072u = i11;
        }

        /* renamed from: D */
        public void m13190D(ColorFilter colorFilter) {
            this.f10053b.setColorFilter(colorFilter);
        }

        /* renamed from: E */
        public void m13191E(int i11) {
            this.f10061j = i11;
            this.f10072u = this.f10060i[i11];
        }

        /* renamed from: F */
        public void m13192F(int[] iArr) {
            this.f10060i = iArr;
            m13191E(0);
        }

        /* renamed from: G */
        public void m13193G(float f11) {
            this.f10057f = f11;
        }

        /* renamed from: H */
        public void m13194H(float f11) {
            this.f10058g = f11;
        }

        /* renamed from: I */
        public void m13195I(boolean z11) {
            if (this.f10065n != z11) {
                this.f10065n = z11;
            }
        }

        /* renamed from: J */
        public void m13196J(float f11) {
            this.f10056e = f11;
        }

        /* renamed from: K */
        public void m13197K(Paint.Cap cap) {
            this.f10053b.setStrokeCap(cap);
        }

        /* renamed from: L */
        public void m13198L(float f11) {
            this.f10059h = f11;
            this.f10053b.setStrokeWidth(f11);
        }

        /* renamed from: M */
        public void m13199M() {
            this.f10062k = this.f10056e;
            this.f10063l = this.f10057f;
            this.f10064m = this.f10058g;
        }

        /* renamed from: a */
        public void m13200a(Canvas canvas, Rect rect) {
            RectF rectF = this.f10052a;
            float f11 = this.f10068q;
            float fMin = (this.f10059h / 2.0f) + f11;
            if (f11 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f10069r * this.f10067p) / 2.0f, this.f10059h / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f12 = this.f10056e;
            float f13 = this.f10058g;
            float f14 = (f12 + f13) * 360.0f;
            float f15 = ((this.f10057f + f13) * 360.0f) - f14;
            this.f10053b.setColor(this.f10072u);
            this.f10053b.setAlpha(this.f10071t);
            float f16 = this.f10059h / 2.0f;
            rectF.inset(f16, f16);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f10055d);
            float f17 = -f16;
            rectF.inset(f17, f17);
            canvas.drawArc(rectF, f14, f15, false, this.f10053b);
            m13201b(canvas, f14, f15, rectF);
        }

        /* renamed from: b */
        public void m13201b(Canvas canvas, float f11, float f12, RectF rectF) {
            if (this.f10065n) {
                Path path = this.f10066o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f10066o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f13 = (this.f10069r * this.f10067p) / 2.0f;
                this.f10066o.moveTo(0.0f, 0.0f);
                this.f10066o.lineTo(this.f10069r * this.f10067p, 0.0f);
                Path path3 = this.f10066o;
                float f14 = this.f10069r;
                float f15 = this.f10067p;
                path3.lineTo((f14 * f15) / 2.0f, this.f10070s * f15);
                this.f10066o.offset((fMin + rectF.centerX()) - f13, rectF.centerY() + (this.f10059h / 2.0f));
                this.f10066o.close();
                this.f10054c.setColor(this.f10072u);
                this.f10054c.setAlpha(this.f10071t);
                canvas.save();
                canvas.rotate(f11 + f12, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f10066o, this.f10054c);
                canvas.restore();
            }
        }

        /* renamed from: c */
        public int m13202c() {
            return this.f10071t;
        }

        /* renamed from: d */
        public float m13203d() {
            return this.f10070s;
        }

        /* renamed from: e */
        public float m13204e() {
            return this.f10067p;
        }

        /* renamed from: f */
        public float m13205f() {
            return this.f10069r;
        }

        /* renamed from: g */
        public int m13206g() {
            return this.f10055d.getColor();
        }

        /* renamed from: h */
        public float m13207h() {
            return this.f10068q;
        }

        /* renamed from: i */
        public int[] m13208i() {
            return this.f10060i;
        }

        /* renamed from: j */
        public float m13209j() {
            return this.f10057f;
        }

        /* renamed from: k */
        public int m13210k() {
            return this.f10060i[m13211l()];
        }

        /* renamed from: l */
        public int m13211l() {
            return (this.f10061j + 1) % this.f10060i.length;
        }

        /* renamed from: m */
        public float m13212m() {
            return this.f10058g;
        }

        /* renamed from: n */
        public boolean m13213n() {
            return this.f10065n;
        }

        /* renamed from: o */
        public float m13214o() {
            return this.f10056e;
        }

        /* renamed from: p */
        public int m13215p() {
            return this.f10060i[this.f10061j];
        }

        /* renamed from: q */
        public float m13216q() {
            return this.f10063l;
        }

        /* renamed from: r */
        public float m13217r() {
            return this.f10064m;
        }

        /* renamed from: s */
        public float m13218s() {
            return this.f10062k;
        }

        /* renamed from: t */
        public Paint.Cap m13219t() {
            return this.f10053b.getStrokeCap();
        }

        /* renamed from: u */
        public float m13220u() {
            return this.f10059h;
        }

        /* renamed from: v */
        public void m13221v() {
            m13191E(m13211l());
        }

        /* renamed from: w */
        public void m13222w() {
            this.f10062k = 0.0f;
            this.f10063l = 0.0f;
            this.f10064m = 0.0f;
            m13196J(0.0f);
            m13193G(0.0f);
            m13194H(0.0f);
        }

        /* renamed from: x */
        public void m13223x(int i11) {
            this.f10071t = i11;
        }

        /* renamed from: y */
        public void m13224y(float f11, float f12) {
            this.f10069r = (int) f11;
            this.f10070s = (int) f12;
        }

        /* renamed from: z */
        public void m13225z(float f11) {
            if (f11 != this.f10067p) {
                this.f10067p = f11;
            }
        }
    }

    public CircularProgressDrawable(Context context) {
        this.f10044c = ((Context) AbstractC1614i.m7168g(context)).getResources();
        C2806c c2806c = new C2806c();
        this.f10042a = c2806c;
        c2806c.m13192F(f10041i);
        setStrokeWidth(2.5f);
        m13185f();
    }

    private float getRotation() {
        return this.f10043b;
    }

    private void setRotation(float f11) {
        this.f10043b = f11;
    }

    /* renamed from: a */
    public final void m13180a(float f11, C2806c c2806c) {
        m13186g(f11, c2806c);
        float fFloor = (float) (Math.floor(c2806c.m13217r() / 0.8f) + 1.0d);
        c2806c.m13196J(c2806c.m13218s() + (((c2806c.m13216q() - 0.01f) - c2806c.m13218s()) * f11));
        c2806c.m13193G(c2806c.m13216q());
        c2806c.m13194H(c2806c.m13217r() + ((fFloor - c2806c.m13217r()) * f11));
    }

    /* renamed from: b */
    public void m13181b(float f11, C2806c c2806c, boolean z11) {
        float interpolation;
        float interpolation2;
        if (this.f10047f) {
            m13180a(f11, c2806c);
            return;
        }
        if (f11 != 1.0f || z11) {
            float fM13217r = c2806c.m13217r();
            if (f11 < 0.5f) {
                interpolation = c2806c.m13218s();
                interpolation2 = (f10040h.getInterpolation(f11 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fM13218s = c2806c.m13218s() + 0.79f;
                interpolation = fM13218s - (((1.0f - f10040h.getInterpolation((f11 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fM13218s;
            }
            float f12 = fM13217r + (0.20999998f * f11);
            float f13 = (f11 + this.f10046e) * 216.0f;
            c2806c.m13196J(interpolation);
            c2806c.m13193G(interpolation2);
            c2806c.m13194H(f12);
            setRotation(f13);
        }
    }

    /* renamed from: c */
    public final int m13182c(float f11, int i11, int i12) {
        return ((((i11 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) + ((int) ((((i12 >> 24) & KotlinVersion.MAX_COMPONENT_VALUE) - r0) * f11))) << 24) | ((((i11 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) + ((int) ((((i12 >> 16) & KotlinVersion.MAX_COMPONENT_VALUE) - r1) * f11))) << 16) | ((((i11 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) + ((int) ((((i12 >> 8) & KotlinVersion.MAX_COMPONENT_VALUE) - r2) * f11))) << 8) | ((i11 & KotlinVersion.MAX_COMPONENT_VALUE) + ((int) (f11 * ((i12 & KotlinVersion.MAX_COMPONENT_VALUE) - r8))));
    }

    /* renamed from: d */
    public final void m13183d(float f11, float f12, float f13, float f14) {
        C2806c c2806c = this.f10042a;
        float f15 = this.f10044c.getDisplayMetrics().density;
        c2806c.m13198L(f12 * f15);
        c2806c.m13188B(f11 * f15);
        c2806c.m13191E(0);
        c2806c.m13224y(f13 * f15, f14 * f15);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f10043b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f10042a.m13200a(canvas, bounds);
        canvas.restore();
    }

    /* renamed from: e */
    public void m13184e(float f11, float f12) {
        this.f10042a.m13196J(f11);
        this.f10042a.m13193G(f12);
        invalidateSelf();
    }

    /* renamed from: f */
    public final void m13185f() {
        C2806c c2806c = this.f10042a;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new C2804a(c2806c));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(f10039g);
        valueAnimatorOfFloat.addListener(new C2805b(c2806c));
        this.f10045d = valueAnimatorOfFloat;
    }

    /* renamed from: g */
    public void m13186g(float f11, C2806c c2806c) {
        if (f11 > 0.75f) {
            c2806c.m13189C(m13182c((f11 - 0.75f) / 0.25f, c2806c.m13215p(), c2806c.m13210k()));
        } else {
            c2806c.m13189C(c2806c.m13215p());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10042a.m13202c();
    }

    public boolean getArrowEnabled() {
        return this.f10042a.m13213n();
    }

    public float getArrowHeight() {
        return this.f10042a.m13203d();
    }

    public float getArrowScale() {
        return this.f10042a.m13204e();
    }

    public float getArrowWidth() {
        return this.f10042a.m13205f();
    }

    public int getBackgroundColor() {
        return this.f10042a.m13206g();
    }

    public float getCenterRadius() {
        return this.f10042a.m13207h();
    }

    @NonNull
    public int[] getColorSchemeColors() {
        return this.f10042a.m13208i();
    }

    public float getEndTrim() {
        return this.f10042a.m13209j();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public float getProgressRotation() {
        return this.f10042a.m13212m();
    }

    public float getStartTrim() {
        return this.f10042a.m13214o();
    }

    @NonNull
    public Paint.Cap getStrokeCap() {
        return this.f10042a.m13219t();
    }

    public float getStrokeWidth() {
        return this.f10042a.m13220u();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f10045d.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f10042a.m13223x(i11);
        invalidateSelf();
    }

    public void setArrowEnabled(boolean z11) {
        this.f10042a.m13195I(z11);
        invalidateSelf();
    }

    public void setArrowScale(float f11) {
        this.f10042a.m13225z(f11);
        invalidateSelf();
    }

    public void setBackgroundColor(int i11) {
        this.f10042a.m13187A(i11);
        invalidateSelf();
    }

    public void setCenterRadius(float f11) {
        this.f10042a.m13188B(f11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10042a.m13190D(colorFilter);
        invalidateSelf();
    }

    public void setColorSchemeColors(@NonNull int... iArr) {
        this.f10042a.m13192F(iArr);
        this.f10042a.m13191E(0);
        invalidateSelf();
    }

    public void setProgressRotation(float f11) {
        this.f10042a.m13194H(f11);
        invalidateSelf();
    }

    public void setStrokeCap(@NonNull Paint.Cap cap) {
        this.f10042a.m13197K(cap);
        invalidateSelf();
    }

    public void setStrokeWidth(float f11) {
        this.f10042a.m13198L(f11);
        invalidateSelf();
    }

    public void setStyle(int i11) {
        if (i11 == 0) {
            m13183d(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            m13183d(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f10045d.cancel();
        this.f10042a.m13199M();
        if (this.f10042a.m13209j() != this.f10042a.m13214o()) {
            this.f10047f = true;
            this.f10045d.setDuration(666L);
            this.f10045d.start();
        } else {
            this.f10042a.m13191E(0);
            this.f10042a.m13222w();
            this.f10045d.setDuration(1332L);
            this.f10045d.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f10045d.cancel();
        setRotation(0.0f);
        this.f10042a.m13195I(false);
        this.f10042a.m13191E(0);
        this.f10042a.m13222w();
        invalidateSelf();
    }
}
