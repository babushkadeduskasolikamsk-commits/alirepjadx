package com.google.android.material.slider;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.android.material.internal.AbstractC10943d;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.InterfaceC10942c0;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.slider.BaseSlider;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import k10.AbstractC17635c;
import k10.AbstractC17636d;
import k10.AbstractC17637e;
import k10.AbstractC17643k;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.AbstractC18834a;
import l20.C18847a;
import p007a3.C0105y;
import p176e3.AbstractC14122a;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import p695w2.AbstractC22626a;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L, T> extends View {

    /* renamed from: A */
    public int f34182A;

    /* renamed from: B */
    public int f34183B;

    /* renamed from: C */
    public int f34184C;

    /* renamed from: D */
    public int f34185D;

    /* renamed from: E */
    public int f34186E;

    /* renamed from: F */
    public float f34187F;

    /* renamed from: G */
    public MotionEvent f34188G;

    /* renamed from: H */
    public boolean f34189H;

    /* renamed from: I */
    public float f34190I;

    /* renamed from: J */
    public float f34191J;

    /* renamed from: K */
    public ArrayList f34192K;

    /* renamed from: L */
    public int f34193L;

    /* renamed from: M */
    public int f34194M;

    /* renamed from: N */
    public float f34195N;

    /* renamed from: O */
    public float[] f34196O;

    /* renamed from: P */
    public boolean f34197P;

    /* renamed from: Q */
    public int f34198Q;

    /* renamed from: R */
    public int f34199R;

    /* renamed from: S */
    public int f34200S;

    /* renamed from: V */
    public boolean f34201V;

    /* renamed from: W */
    public boolean f34202W;

    /* renamed from: a */
    public final Paint f34203a;

    /* renamed from: b */
    public final Paint f34204b;

    /* renamed from: c */
    public final Paint f34205c;

    /* renamed from: c0 */
    public boolean f34206c0;

    /* renamed from: d */
    public final Paint f34207d;

    /* renamed from: e */
    public final Paint f34208e;

    /* renamed from: f */
    public final Paint f34209f;

    /* renamed from: g */
    public final C11031d f34210g;

    /* renamed from: h */
    public final AccessibilityManager f34211h;

    /* renamed from: i */
    public RunnableC11030c f34212i;

    /* renamed from: j */
    public int f34213j;

    /* renamed from: k */
    public final List f34214k;

    /* renamed from: k0 */
    public ColorStateList f34215k0;

    /* renamed from: l */
    public final List f34216l;

    /* renamed from: m */
    public final List f34217m;

    /* renamed from: n */
    public boolean f34218n;

    /* renamed from: o */
    public ValueAnimator f34219o;

    /* renamed from: p */
    public ValueAnimator f34220p;

    /* renamed from: p0 */
    public ColorStateList f34221p0;

    /* renamed from: q */
    public final int f34222q;

    /* renamed from: q0 */
    public ColorStateList f34223q0;

    /* renamed from: r */
    public int f34224r;

    /* renamed from: r0 */
    public ColorStateList f34225r0;

    /* renamed from: s */
    public int f34226s;

    /* renamed from: s0 */
    public ColorStateList f34227s0;

    /* renamed from: t */
    public int f34228t;

    /* renamed from: t0 */
    public final MaterialShapeDrawable f34229t0;

    /* renamed from: u */
    public int f34230u;

    /* renamed from: u0 */
    public Drawable f34231u0;

    /* renamed from: v */
    public int f34232v;

    /* renamed from: v0 */
    public List f34233v0;

    /* renamed from: w */
    public int f34234w;

    /* renamed from: w0 */
    public float f34235w0;

    /* renamed from: x */
    public int f34236x;

    /* renamed from: x0 */
    public int f34237x0;

    /* renamed from: y */
    public int f34238y;

    /* renamed from: z */
    public int f34239z;

    /* renamed from: y0 */
    public static final int f34180y0 = AbstractC17644l.f51220P;

    /* renamed from: z0 */
    public static final int f34181z0 = AbstractC17635c.f50846O;

    /* renamed from: A0 */
    public static final int f34177A0 = AbstractC17635c.f50849R;

    /* renamed from: B0 */
    public static final int f34178B0 = AbstractC17635c.f50853V;

    /* renamed from: C0 */
    public static final int f34179C0 = AbstractC17635c.f50851T;

    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new C11027a();

        /* renamed from: a */
        public float f34240a;

        /* renamed from: b */
        public float f34241b;

        /* renamed from: c */
        public ArrayList f34242c;

        /* renamed from: d */
        public float f34243d;

        /* renamed from: e */
        public boolean f34244e;

        /* renamed from: com.google.android.material.slider.BaseSlider$SliderState$a */
        public class C11027a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i11) {
                return new SliderState[i11];
            }
        }

        public /* synthetic */ SliderState(Parcel parcel, C11028a c11028a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeFloat(this.f34240a);
            parcel.writeFloat(this.f34241b);
            parcel.writeList(this.f34242c);
            parcel.writeFloat(this.f34243d);
            parcel.writeBooleanArray(new boolean[]{this.f34244e});
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        public SliderState(Parcel parcel) {
            super(parcel);
            this.f34240a = parcel.readFloat();
            this.f34241b = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.f34242c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f34243d = parcel.readFloat();
            this.f34244e = parcel.createBooleanArray()[0];
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$a */
    public class C11028a implements ValueAnimator.AnimatorUpdateListener {
        public C11028a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Iterator it = BaseSlider.this.f34214k.iterator();
            while (it.hasNext()) {
                ((C18847a) it.next()).setRevealFraction(fFloatValue);
            }
            ViewCompat.m7284p0(BaseSlider.this);
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$b */
    public class C11029b extends AnimatorListenerAdapter {
        public C11029b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            InterfaceC10942c0 interfaceC10942c0M39123j = AbstractC10946e0.m39123j(BaseSlider.this);
            Iterator it = BaseSlider.this.f34214k.iterator();
            while (it.hasNext()) {
                interfaceC10942c0M39123j.mo39103b((C18847a) it.next());
            }
        }
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$d */
    public static class C11031d extends AbstractC14122a {

        /* renamed from: q */
        public final BaseSlider f34249q;

        /* renamed from: r */
        public final Rect f34250r;

        public C11031d(BaseSlider baseSlider) {
            super(baseSlider);
            this.f34250r = new Rect();
            this.f34249q = baseSlider;
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: B */
        public int mo38500B(float f11, float f12) {
            for (int i11 = 0; i11 < this.f34249q.getValues().size(); i11++) {
                this.f34249q.m39734m0(i11, this.f34250r);
                if (this.f34250r.contains((int) f11, (int) f12)) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: C */
        public void mo38501C(List list) {
            for (int i11 = 0; i11 < this.f34249q.getValues().size(); i11++) {
                list.add(Integer.valueOf(i11));
            }
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: L */
        public boolean mo38502L(int i11, int i12, Bundle bundle) {
            if (!this.f34249q.isEnabled()) {
                return false;
            }
            if (i12 != 4096 && i12 != 8192) {
                if (i12 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.f34249q.m39730k0(i11, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.f34249q.m39736n0();
                        this.f34249q.postInvalidate();
                        m49904E(i11);
                        return true;
                    }
                }
                return false;
            }
            float fM39729k = this.f34249q.m39729k(20);
            if (i12 == 8192) {
                fM39729k = -fM39729k;
            }
            if (this.f34249q.m39703N()) {
                fM39729k = -fM39729k;
            }
            if (!this.f34249q.m39730k0(i11, AbstractC22626a.m72047b(this.f34249q.getValues().get(i11).floatValue() + fM39729k, this.f34249q.getValueFrom(), this.f34249q.getValueTo()))) {
                return false;
            }
            this.f34249q.m39736n0();
            this.f34249q.postInvalidate();
            m49904E(i11);
            return true;
        }

        @Override // p176e3.AbstractC14122a
        /* renamed from: P */
        public void mo38504P(int i11, C0105y c0105y) {
            c0105y.m307b(C0105y.a.f164L);
            List<Float> values = this.f34249q.getValues();
            float fFloatValue = values.get(i11).floatValue();
            float valueFrom = this.f34249q.getValueFrom();
            float valueTo = this.f34249q.getValueTo();
            if (this.f34249q.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    c0105y.m306a(8192);
                }
                if (fFloatValue < valueTo) {
                    c0105y.m306a(4096);
                }
            }
            c0105y.m275I0(C0105y.h.m368a(1, valueFrom, valueTo, fFloatValue));
            c0105y.m331o0(SeekBar.class.getName());
            StringBuilder sb2 = new StringBuilder();
            if (this.f34249q.getContentDescription() != null) {
                sb2.append(this.f34249q.getContentDescription());
                sb2.append(",");
            }
            String strM39759z = this.f34249q.m39759z(fFloatValue);
            String string = this.f34249q.getContext().getString(AbstractC17643k.f51193o);
            if (values.size() > 1) {
                string = m39763Y(i11);
            }
            sb2.append(String.format(Locale.US, "%s, %s", string, strM39759z));
            c0105y.m338s0(sb2.toString());
            this.f34249q.m39734m0(i11, this.f34250r);
            c0105y.m321j0(this.f34250r);
        }

        /* renamed from: Y */
        public final String m39763Y(int i11) {
            return i11 == this.f34249q.getValues().size() + (-1) ? this.f34249q.getContext().getString(AbstractC17643k.f51191m) : i11 == 0 ? this.f34249q.getContext().getString(AbstractC17643k.f51192n) : "";
        }
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        super(AbstractC17651a.m57529c(context, attributeSet, i11, f34180y0), attributeSet, i11);
        this.f34214k = new ArrayList();
        this.f34216l = new ArrayList();
        this.f34217m = new ArrayList();
        this.f34218n = false;
        this.f34189H = false;
        this.f34192K = new ArrayList();
        this.f34193L = -1;
        this.f34194M = -1;
        this.f34195N = 0.0f;
        this.f34197P = true;
        this.f34202W = false;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.f34229t0 = materialShapeDrawable;
        this.f34233v0 = Collections.EMPTY_LIST;
        this.f34237x0 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f34203a = paint;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint paint2 = new Paint();
        this.f34204b = paint2;
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        Paint paint3 = new Paint(1);
        this.f34205c = paint3;
        Paint.Style style2 = Paint.Style.FILL;
        paint3.setStyle(style2);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f34207d = paint4;
        paint4.setStyle(style2);
        Paint paint5 = new Paint();
        this.f34208e = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.f34209f = paint6;
        paint6.setStyle(style);
        paint6.setStrokeCap(cap);
        m39704O(context2.getResources());
        m39717c0(context2, attributeSet, i11);
        setFocusable(true);
        setClickable(true);
        materialShapeDrawable.setShadowCompatibilityMode(2);
        this.f34222q = ViewConfiguration.get(context2).getScaledTouchSlop();
        C11031d c11031d = new C11031d(this);
        this.f34210g = c11031d;
        ViewCompat.m7196A0(this, c11031d);
        this.f34211h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    /* renamed from: B */
    public static float m39683B(ValueAnimator valueAnimator, float f11) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f11;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    /* renamed from: K */
    public static boolean m39684K(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    /* renamed from: b0 */
    public static int m39687b0(float[] fArr, float f11) {
        return Math.round(f11 * ((fArr.length / 2) - 1));
    }

    /* renamed from: A */
    public final float[] m39692A() {
        float fFloatValue = ((Float) Collections.max(getValues())).floatValue();
        float fFloatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.f34192K.size() == 1) {
            fFloatValue2 = this.f34190I;
        }
        float fM39712W = m39712W(fFloatValue2);
        float fM39712W2 = m39712W(fFloatValue);
        return m39703N() ? new float[]{fM39712W2, fM39712W} : new float[]{fM39712W, fM39712W2};
    }

    /* renamed from: C */
    public final float m39693C(int i11, float f11) {
        float minSeparation = getMinSeparation();
        if (this.f34237x0 == 0) {
            minSeparation = m39739p(minSeparation);
        }
        if (m39703N()) {
            minSeparation = -minSeparation;
        }
        int i12 = i11 + 1;
        int i13 = i11 - 1;
        return AbstractC22626a.m72047b(f11, i13 < 0 ? this.f34190I : ((Float) this.f34192K.get(i13)).floatValue() + minSeparation, i12 >= this.f34192K.size() ? this.f34191J : ((Float) this.f34192K.get(i12)).floatValue() - minSeparation);
    }

    /* renamed from: D */
    public final int m39694D(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    /* renamed from: E */
    public final float m39695E() {
        double dM39728j0 = m39728j0(this.f34235w0);
        if (m39703N()) {
            dM39728j0 = 1.0d - dM39728j0;
        }
        float f11 = this.f34191J;
        return (float) ((dM39728j0 * (f11 - r3)) + this.f34190I);
    }

    /* renamed from: F */
    public final float m39696F() {
        float f11 = this.f34235w0;
        if (m39703N()) {
            f11 = 1.0f - f11;
        }
        float f12 = this.f34191J;
        float f13 = this.f34190I;
        return (f11 * (f12 - f13)) + f13;
    }

    /* renamed from: G */
    public boolean mo39697G() {
        return false;
    }

    /* renamed from: H */
    public final Drawable m39698H(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        m39721g(drawableNewDrawable);
        return drawableNewDrawable;
    }

    /* renamed from: I */
    public final void m39699I() {
        this.f34203a.setStrokeWidth(this.f34182A);
        this.f34204b.setStrokeWidth(this.f34182A);
    }

    /* renamed from: J */
    public final boolean m39700J() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: L */
    public final boolean m39701L(float f11) {
        double dDoubleValue = new BigDecimal(Float.toString(f11)).divide(new BigDecimal(Float.toString(this.f34195N)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    /* renamed from: M */
    public final boolean m39702M(MotionEvent motionEvent) {
        return !m39684K(motionEvent) && m39700J();
    }

    /* renamed from: N */
    public final boolean m39703N() {
        return ViewCompat.m7209H(this) == 1;
    }

    /* renamed from: O */
    public final void m39704O(Resources resources) throws Resources.NotFoundException {
        this.f34236x = resources.getDimensionPixelSize(AbstractC17637e.f50960T0);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(AbstractC17637e.f50958S0);
        this.f34224r = dimensionPixelOffset;
        this.f34183B = dimensionPixelOffset;
        this.f34226s = resources.getDimensionPixelSize(AbstractC17637e.f50952P0);
        this.f34228t = resources.getDimensionPixelSize(AbstractC17637e.f50956R0);
        this.f34230u = resources.getDimensionPixelSize(AbstractC17637e.f50954Q0);
        this.f34232v = resources.getDimensionPixelSize(AbstractC17637e.f50954Q0);
        this.f34186E = resources.getDimensionPixelSize(AbstractC17637e.f50950O0);
    }

    /* renamed from: P */
    public final void m39705P() {
        if (this.f34195N <= 0.0f) {
            return;
        }
        m39742q0();
        int iMin = Math.min((int) (((this.f34191J - this.f34190I) / this.f34195N) + 1.0f), (this.f34200S / (this.f34182A * 2)) + 1);
        float[] fArr = this.f34196O;
        if (fArr == null || fArr.length != iMin * 2) {
            this.f34196O = new float[iMin * 2];
        }
        float f11 = this.f34200S / (iMin - 1);
        for (int i11 = 0; i11 < iMin * 2; i11 += 2) {
            float[] fArr2 = this.f34196O;
            fArr2[i11] = this.f34183B + ((i11 / 2.0f) * f11);
            fArr2[i11 + 1] = m39731l();
        }
    }

    /* renamed from: Q */
    public final void m39706Q(Canvas canvas, int i11, int i12) {
        Canvas canvas2;
        if (m39724h0()) {
            int iM39712W = (int) (this.f34183B + (m39712W(((Float) this.f34192K.get(this.f34194M)).floatValue()) * i11));
            if (Build.VERSION.SDK_INT < 28) {
                int i13 = this.f34185D;
                canvas2 = canvas;
                canvas2.clipRect(iM39712W - i13, i12 - i13, iM39712W + i13, i13 + i12, Region.Op.UNION);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawCircle(iM39712W, i12, this.f34185D, this.f34207d);
        }
    }

    /* renamed from: R */
    public final void m39707R(Canvas canvas) {
        if (!this.f34197P || this.f34195N <= 0.0f) {
            return;
        }
        float[] fArrM39692A = m39692A();
        int iM39687b0 = m39687b0(this.f34196O, fArrM39692A[0]);
        int iM39687b02 = m39687b0(this.f34196O, fArrM39692A[1]);
        int i11 = iM39687b0 * 2;
        canvas.drawPoints(this.f34196O, 0, i11, this.f34208e);
        int i12 = iM39687b02 * 2;
        canvas.drawPoints(this.f34196O, i11, i12 - i11, this.f34209f);
        float[] fArr = this.f34196O;
        canvas.drawPoints(fArr, i12, fArr.length - i12, this.f34208e);
    }

    /* renamed from: S */
    public final boolean m39708S() {
        int iMax = this.f34224r + Math.max(Math.max(Math.max(this.f34184C - this.f34226s, 0), Math.max((this.f34182A - this.f34228t) / 2, 0)), Math.max(Math.max(this.f34198Q - this.f34230u, 0), Math.max(this.f34199R - this.f34232v, 0)));
        if (this.f34183B == iMax) {
            return false;
        }
        this.f34183B = iMax;
        if (!ViewCompat.m7257d0(this)) {
            return true;
        }
        m39738o0(getWidth());
        return true;
    }

    /* renamed from: T */
    public final boolean m39709T() {
        int iMax = Math.max(this.f34236x, Math.max(this.f34182A + getPaddingTop() + getPaddingBottom(), (this.f34184C * 2) + getPaddingTop() + getPaddingBottom()));
        if (iMax == this.f34238y) {
            return false;
        }
        this.f34238y = iMax;
        return true;
    }

    /* renamed from: U */
    public final boolean m39710U(int i11) {
        int i12 = this.f34194M;
        int iM72049d = (int) AbstractC22626a.m72049d(i12 + i11, 0L, this.f34192K.size() - 1);
        this.f34194M = iM72049d;
        if (iM72049d == i12) {
            return false;
        }
        if (this.f34193L != -1) {
            this.f34193L = iM72049d;
        }
        m39736n0();
        postInvalidate();
        return true;
    }

    /* renamed from: V */
    public final boolean m39711V(int i11) {
        if (m39703N()) {
            i11 = i11 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i11;
        }
        return m39710U(i11);
    }

    /* renamed from: W */
    public final float m39712W(float f11) {
        float f12 = this.f34190I;
        float f13 = (f11 - f12) / (this.f34191J - f12);
        return m39703N() ? 1.0f - f13 : f13;
    }

    /* renamed from: X */
    public final Boolean m39713X(int i11, KeyEvent keyEvent) {
        if (i11 == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(m39710U(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(m39710U(-1)) : Boolean.FALSE;
        }
        if (i11 != 66) {
            if (i11 != 81) {
                if (i11 == 69) {
                    m39710U(-1);
                    return Boolean.TRUE;
                }
                if (i11 != 70) {
                    switch (i11) {
                        case 21:
                            m39711V(-1);
                            break;
                        case 22:
                            m39711V(1);
                            break;
                    }
                    return Boolean.TRUE;
                }
            }
            m39710U(1);
            return Boolean.TRUE;
        }
        this.f34193L = this.f34194M;
        postInvalidate();
        return Boolean.TRUE;
    }

    /* renamed from: Y */
    public final void m39714Y() {
        Iterator it = this.f34217m.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: Z */
    public final void m39715Z() {
        Iterator it = this.f34217m.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: a0 */
    public boolean mo39716a0() {
        if (this.f34193L != -1) {
            return true;
        }
        float fM39696F = m39696F();
        float fM39756x0 = m39756x0(fM39696F);
        this.f34193L = 0;
        float fAbs = Math.abs(((Float) this.f34192K.get(0)).floatValue() - fM39696F);
        for (int i11 = 1; i11 < this.f34192K.size(); i11++) {
            float fAbs2 = Math.abs(((Float) this.f34192K.get(i11)).floatValue() - fM39696F);
            float fM39756x02 = m39756x0(((Float) this.f34192K.get(i11)).floatValue());
            if (Float.compare(fAbs2, fAbs) > 1) {
                break;
            }
            boolean z11 = !m39703N() ? fM39756x02 - fM39756x0 >= 0.0f : fM39756x02 - fM39756x0 <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.f34193L = i11;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fM39756x02 - fM39756x0) < this.f34222q) {
                        this.f34193L = -1;
                        return false;
                    }
                    if (z11) {
                        this.f34193L = i11;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.f34193L != -1;
    }

    /* renamed from: c0 */
    public final void m39717c0(Context context, AttributeSet attributeSet, int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context, attributeSet, AbstractC17645m.f51870s9, i11, f34180y0, new int[0]);
        this.f34213j = typedArrayM39242i.getResourceId(AbstractC17645m.f51260A9, AbstractC17644l.f51223S);
        this.f34190I = typedArrayM39242i.getFloat(AbstractC17645m.f51912v9, 0.0f);
        this.f34191J = typedArrayM39242i.getFloat(AbstractC17645m.f51926w9, 1.0f);
        setValues(Float.valueOf(this.f34190I));
        this.f34195N = typedArrayM39242i.getFloat(AbstractC17645m.f51898u9, 0.0f);
        this.f34234w = (int) Math.ceil(typedArrayM39242i.getDimension(AbstractC17645m.f51274B9, (float) Math.ceil(AbstractC10946e0.m39120g(getContext(), 48))));
        boolean zHasValue = typedArrayM39242i.hasValue(AbstractC17645m.f51442N9);
        int i12 = zHasValue ? AbstractC17645m.f51442N9 : AbstractC17645m.f51470P9;
        int i13 = zHasValue ? AbstractC17645m.f51442N9 : AbstractC17645m.f51456O9;
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context, typedArrayM39242i, i12);
        if (colorStateListM49397a == null) {
            colorStateListM49397a = AbstractC19008a.m60965a(context, AbstractC17636d.f50915k);
        }
        setTrackInactiveTintList(colorStateListM49397a);
        ColorStateList colorStateListM49397a2 = AbstractC13952c.m49397a(context, typedArrayM39242i, i13);
        if (colorStateListM49397a2 == null) {
            colorStateListM49397a2 = AbstractC19008a.m60965a(context, AbstractC17636d.f50912h);
        }
        setTrackActiveTintList(colorStateListM49397a2);
        this.f34229t0.setFillColor(AbstractC13952c.m49397a(context, typedArrayM39242i, AbstractC17645m.f51288C9));
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51330F9)) {
            setThumbStrokeColor(AbstractC13952c.m49397a(context, typedArrayM39242i, AbstractC17645m.f51330F9));
        }
        setThumbStrokeWidth(typedArrayM39242i.getDimension(AbstractC17645m.f51344G9, 0.0f));
        ColorStateList colorStateListM49397a3 = AbstractC13952c.m49397a(context, typedArrayM39242i, AbstractC17645m.f51940x9);
        if (colorStateListM49397a3 == null) {
            colorStateListM49397a3 = AbstractC19008a.m60965a(context, AbstractC17636d.f50913i);
        }
        setHaloTintList(colorStateListM49397a3);
        this.f34197P = typedArrayM39242i.getBoolean(AbstractC17645m.f51428M9, true);
        boolean zHasValue2 = typedArrayM39242i.hasValue(AbstractC17645m.f51358H9);
        int i14 = zHasValue2 ? AbstractC17645m.f51358H9 : AbstractC17645m.f51386J9;
        int i15 = zHasValue2 ? AbstractC17645m.f51358H9 : AbstractC17645m.f51372I9;
        ColorStateList colorStateListM49397a4 = AbstractC13952c.m49397a(context, typedArrayM39242i, i14);
        if (colorStateListM49397a4 == null) {
            colorStateListM49397a4 = AbstractC19008a.m60965a(context, AbstractC17636d.f50914j);
        }
        setTickInactiveTintList(colorStateListM49397a4);
        ColorStateList colorStateListM49397a5 = AbstractC13952c.m49397a(context, typedArrayM39242i, i15);
        if (colorStateListM49397a5 == null) {
            colorStateListM49397a5 = AbstractC19008a.m60965a(context, AbstractC17636d.f50911g);
        }
        setTickActiveTintList(colorStateListM49397a5);
        setThumbRadius(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51316E9, 0));
        setHaloRadius(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51954y9, 0));
        setThumbElevation(typedArrayM39242i.getDimension(AbstractC17645m.f51302D9, 0.0f));
        setTrackHeight(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51484Q9, 0));
        setTickActiveRadius(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51400K9, 0));
        setTickInactiveRadius(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51414L9, 0));
        setLabelBehavior(typedArrayM39242i.getInt(AbstractC17645m.f51968z9, 0));
        if (!typedArrayM39242i.getBoolean(AbstractC17645m.f51884t9, true)) {
            setEnabled(false);
        }
        typedArrayM39242i.recycle();
    }

    /* renamed from: d0 */
    public final void m39718d0(int i11) {
        RunnableC11030c runnableC11030c = this.f34212i;
        if (runnableC11030c == null) {
            this.f34212i = new RunnableC11030c(this, null);
        } else {
            removeCallbacks(runnableC11030c);
        }
        this.f34212i.m39762a(i11);
        postDelayed(this.f34212i, 200L);
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f34210g.m49927v(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f34203a.setColor(m39694D(this.f34227s0));
        this.f34204b.setColor(m39694D(this.f34225r0));
        this.f34208e.setColor(m39694D(this.f34223q0));
        this.f34209f.setColor(m39694D(this.f34221p0));
        for (C18847a c18847a : this.f34214k) {
            if (c18847a.isStateful()) {
                c18847a.setState(getDrawableState());
            }
        }
        if (this.f34229t0.isStateful()) {
            this.f34229t0.setState(getDrawableState());
        }
        this.f34207d.setColor(m39694D(this.f34215k0));
        this.f34207d.setAlpha(63);
    }

    /* renamed from: e0 */
    public final void m39719e0(C18847a c18847a, float f11) {
        c18847a.setText(m39759z(f11));
        int iM39712W = (this.f34183B + ((int) (m39712W(f11) * this.f34200S))) - (c18847a.getIntrinsicWidth() / 2);
        int iM39731l = m39731l() - (this.f34186E + this.f34184C);
        c18847a.setBounds(iM39712W, iM39731l - c18847a.getIntrinsicHeight(), c18847a.getIntrinsicWidth() + iM39712W, iM39731l);
        Rect rect = new Rect(c18847a.getBounds());
        AbstractC10943d.m39107c(AbstractC10946e0.m39122i(this), this, rect);
        c18847a.setBounds(rect);
        AbstractC10946e0.m39123j(this).mo39102a(c18847a);
    }

    /* renamed from: f0 */
    public final void m39720f0(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.f34192K.size() == arrayList.size() && this.f34192K.equals(arrayList)) {
            return;
        }
        this.f34192K = arrayList;
        this.f34206c0 = true;
        this.f34194M = 0;
        m39736n0();
        m39735n();
        m39743r();
        postInvalidate();
    }

    /* renamed from: g */
    public final void m39721g(Drawable drawable) {
        int i11 = this.f34184C * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i11, i11);
        } else {
            float fMax = i11 / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    /* renamed from: g0 */
    public final boolean m39722g0() {
        return this.f34239z == 3;
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f34210g.m49929x();
    }

    public int getActiveThumbIndex() {
        return this.f34193L;
    }

    public int getFocusedThumbIndex() {
        return this.f34194M;
    }

    public int getHaloRadius() {
        return this.f34185D;
    }

    public ColorStateList getHaloTintList() {
        return this.f34215k0;
    }

    public int getLabelBehavior() {
        return this.f34239z;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.f34195N;
    }

    public float getThumbElevation() {
        return this.f34229t0.getElevation();
    }

    public int getThumbRadius() {
        return this.f34184C;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f34229t0.getStrokeColor();
    }

    public float getThumbStrokeWidth() {
        return this.f34229t0.getStrokeWidth();
    }

    public ColorStateList getThumbTintList() {
        return this.f34229t0.getFillColor();
    }

    public int getTickActiveRadius() {
        return this.f34198Q;
    }

    public ColorStateList getTickActiveTintList() {
        return this.f34221p0;
    }

    public int getTickInactiveRadius() {
        return this.f34199R;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f34223q0;
    }

    public ColorStateList getTickTintList() {
        if (this.f34223q0.equals(this.f34221p0)) {
            return this.f34221p0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f34225r0;
    }

    public int getTrackHeight() {
        return this.f34182A;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f34227s0;
    }

    public int getTrackSidePadding() {
        return this.f34183B;
    }

    public ColorStateList getTrackTintList() {
        if (this.f34227s0.equals(this.f34225r0)) {
            return this.f34225r0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.f34200S;
    }

    public float getValueFrom() {
        return this.f34190I;
    }

    public float getValueTo() {
        return this.f34191J;
    }

    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.f34192K);
    }

    /* renamed from: h */
    public final void m39723h(C18847a c18847a) {
        c18847a.setRelativeToView(AbstractC10946e0.m39122i(this));
    }

    /* renamed from: h0 */
    public final boolean m39724h0() {
        return this.f34201V || !(getBackground() instanceof RippleDrawable);
    }

    /* renamed from: i */
    public final Float m39725i(int i11) {
        float fM39729k = this.f34202W ? m39729k(20) : m39727j();
        if (i11 == 21) {
            if (!m39703N()) {
                fM39729k = -fM39729k;
            }
            return Float.valueOf(fM39729k);
        }
        if (i11 == 22) {
            if (m39703N()) {
                fM39729k = -fM39729k;
            }
            return Float.valueOf(fM39729k);
        }
        if (i11 == 69) {
            return Float.valueOf(-fM39729k);
        }
        if (i11 == 70 || i11 == 81) {
            return Float.valueOf(fM39729k);
        }
        return null;
    }

    /* renamed from: i0 */
    public final boolean m39726i0(float f11) {
        return m39730k0(this.f34193L, f11);
    }

    /* renamed from: j */
    public final float m39727j() {
        float f11 = this.f34195N;
        if (f11 == 0.0f) {
            return 1.0f;
        }
        return f11;
    }

    /* renamed from: j0 */
    public final double m39728j0(float f11) {
        float f12 = this.f34195N;
        if (f12 <= 0.0f) {
            return f11;
        }
        return Math.round(f11 * r0) / ((int) ((this.f34191J - this.f34190I) / f12));
    }

    /* renamed from: k */
    public final float m39729k(int i11) {
        float fM39727j = m39727j();
        return (this.f34191J - this.f34190I) / fM39727j <= i11 ? fM39727j : Math.round(r1 / r4) * fM39727j;
    }

    /* renamed from: k0 */
    public final boolean m39730k0(int i11, float f11) {
        this.f34194M = i11;
        if (Math.abs(f11 - ((Float) this.f34192K.get(i11)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.f34192K.set(i11, Float.valueOf(m39693C(i11, f11)));
        m39741q(i11);
        return true;
    }

    /* renamed from: l */
    public final int m39731l() {
        return (this.f34238y / 2) + ((this.f34239z == 1 || m39722g0()) ? ((C18847a) this.f34214k.get(0)).getIntrinsicHeight() : 0);
    }

    /* renamed from: l0 */
    public final boolean m39732l0() {
        return m39726i0(m39695E());
    }

    /* renamed from: m */
    public final ValueAnimator m39733m(boolean z11) {
        int iM217f;
        TimeInterpolator timeInterpolatorM218g;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m39683B(z11 ? this.f34220p : this.f34219o, z11 ? 0.0f : 1.0f), z11 ? 1.0f : 0.0f);
        if (z11) {
            iM217f = AbstractC0078i.m217f(getContext(), f34181z0, 83);
            timeInterpolatorM218g = AbstractC0078i.m218g(getContext(), f34178B0, AbstractC18834a.f54917e);
        } else {
            iM217f = AbstractC0078i.m217f(getContext(), f34177A0, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
            timeInterpolatorM218g = AbstractC0078i.m218g(getContext(), f34179C0, AbstractC18834a.f54915c);
        }
        valueAnimatorOfFloat.setDuration(iM217f);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorM218g);
        valueAnimatorOfFloat.addUpdateListener(new C11028a());
        return valueAnimatorOfFloat;
    }

    /* renamed from: m0 */
    public void m39734m0(int i11, Rect rect) {
        int iM39712W = this.f34183B + ((int) (m39712W(getValues().get(i11).floatValue()) * this.f34200S));
        int iM39731l = m39731l();
        int i12 = this.f34184C;
        int i13 = this.f34234w;
        if (i12 <= i13) {
            i12 = i13;
        }
        int i14 = i12 / 2;
        rect.set(iM39712W - i14, iM39731l - i14, iM39712W + i14, iM39731l + i14);
    }

    /* renamed from: n */
    public final void m39735n() {
        if (this.f34214k.size() > this.f34192K.size()) {
            List<C18847a> listSubList = this.f34214k.subList(this.f34192K.size(), this.f34214k.size());
            for (C18847a c18847a : listSubList) {
                if (ViewCompat.m7254c0(this)) {
                    m39737o(c18847a);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.f34214k.size() >= this.f34192K.size()) {
                break;
            }
            C18847a c18847aM60566N = C18847a.m60566N(getContext(), null, 0, this.f34213j);
            this.f34214k.add(c18847aM60566N);
            if (ViewCompat.m7254c0(this)) {
                m39723h(c18847aM60566N);
            }
        }
        int i11 = this.f34214k.size() != 1 ? 1 : 0;
        Iterator it = this.f34214k.iterator();
        while (it.hasNext()) {
            ((C18847a) it.next()).setStrokeWidth(i11);
        }
    }

    /* renamed from: n0 */
    public final void m39736n0() {
        if (m39724h0() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iM39712W = (int) ((m39712W(((Float) this.f34192K.get(this.f34194M)).floatValue()) * this.f34200S) + this.f34183B);
            int iM39731l = m39731l();
            int i11 = this.f34185D;
            AbstractC21672a.m69441l(background, iM39712W - i11, iM39731l - i11, iM39712W + i11, iM39731l + i11);
        }
    }

    /* renamed from: o */
    public final void m39737o(C18847a c18847a) {
        InterfaceC10942c0 interfaceC10942c0M39123j = AbstractC10946e0.m39123j(this);
        if (interfaceC10942c0M39123j != null) {
            interfaceC10942c0M39123j.mo39103b(c18847a);
            c18847a.m60571P(AbstractC10946e0.m39122i(this));
        }
    }

    /* renamed from: o0 */
    public final void m39738o0(int i11) {
        this.f34200S = Math.max(i11 - (this.f34183B * 2), 0);
        m39705P();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Iterator it = this.f34214k.iterator();
        while (it.hasNext()) {
            m39723h((C18847a) it.next());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        RunnableC11030c runnableC11030c = this.f34212i;
        if (runnableC11030c != null) {
            removeCallbacks(runnableC11030c);
        }
        this.f34218n = false;
        Iterator it = this.f34214k.iterator();
        while (it.hasNext()) {
            m39737o((C18847a) it.next());
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f34206c0) {
            m39742q0();
            m39705P();
        }
        super.onDraw(canvas);
        int iM39731l = m39731l();
        m39747t(canvas, this.f34200S, iM39731l);
        if (((Float) Collections.max(getValues())).floatValue() > this.f34190I) {
            m39745s(canvas, this.f34200S, iM39731l);
        }
        m39707R(canvas);
        if ((this.f34189H || isFocused()) && isEnabled()) {
            m39706Q(canvas, this.f34200S, iM39731l);
        }
        if ((this.f34193L != -1 || m39722g0()) && isEnabled()) {
            m39753w();
        } else {
            m39755x();
        }
        m39751v(canvas, this.f34200S, iM39731l);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z11, int i11, Rect rect) {
        super.onFocusChanged(z11, i11, rect);
        if (z11) {
            m39757y(i11);
            this.f34210g.m49916V(this.f34194M);
        } else {
            this.f34193L = -1;
            this.f34210g.m49920o(this.f34194M);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i11, keyEvent);
        }
        if (this.f34192K.size() == 1) {
            this.f34193L = 0;
        }
        if (this.f34193L == -1) {
            Boolean boolM39713X = m39713X(i11, keyEvent);
            return boolM39713X != null ? boolM39713X.booleanValue() : super.onKeyDown(i11, keyEvent);
        }
        this.f34202W |= keyEvent.isLongPress();
        Float fM39725i = m39725i(i11);
        if (fM39725i != null) {
            if (m39726i0(((Float) this.f34192K.get(this.f34193L)).floatValue() + fM39725i.floatValue())) {
                m39736n0();
                postInvalidate();
            }
            return true;
        }
        if (i11 != 23) {
            if (i11 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return m39710U(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return m39710U(-1);
                }
                return false;
            }
            if (i11 != 66) {
                return super.onKeyDown(i11, keyEvent);
            }
        }
        this.f34193L = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i11, KeyEvent keyEvent) {
        this.f34202W = false;
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, View.MeasureSpec.makeMeasureSpec(this.f34238y + ((this.f34239z == 1 || m39722g0()) ? ((C18847a) this.f34214k.get(0)).getIntrinsicHeight() : 0), UCCore.VERIFY_POLICY_QUICK));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.f34190I = sliderState.f34240a;
        this.f34191J = sliderState.f34241b;
        m39720f0(sliderState.f34242c);
        this.f34195N = sliderState.f34243d;
        if (sliderState.f34244e) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f34240a = this.f34190I;
        sliderState.f34241b = this.f34191J;
        sliderState.f34242c = new ArrayList(this.f34192K);
        sliderState.f34243d = this.f34195N;
        sliderState.f34244e = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        m39738o0(i11);
        m39736n0();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i11) {
        InterfaceC10942c0 interfaceC10942c0M39123j;
        super.onVisibilityChanged(view, i11);
        if (i11 == 0 || (interfaceC10942c0M39123j = AbstractC10946e0.m39123j(this)) == null) {
            return;
        }
        Iterator it = this.f34214k.iterator();
        while (it.hasNext()) {
            interfaceC10942c0M39123j.mo39103b((C18847a) it.next());
        }
    }

    /* renamed from: p */
    public final float m39739p(float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        float f12 = (f11 - this.f34183B) / this.f34200S;
        float f13 = this.f34190I;
        return (f12 * (f13 - this.f34191J)) + f13;
    }

    /* renamed from: p0 */
    public final void m39740p0() {
        boolean zM39709T = m39709T();
        boolean zM39708S = m39708S();
        if (zM39709T) {
            requestLayout();
        } else if (zM39708S) {
            postInvalidate();
        }
    }

    /* renamed from: q */
    public final void m39741q(int i11) {
        Iterator it = this.f34216l.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            ((Float) this.f34192K.get(i11)).floatValue();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.f34211h;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        m39718d0(i11);
    }

    /* renamed from: q0 */
    public final void m39742q0() {
        if (this.f34206c0) {
            m39748t0();
            m39750u0();
            m39746s0();
            m39752v0();
            m39744r0();
            m39758y0();
            this.f34206c0 = false;
        }
    }

    /* renamed from: r */
    public final void m39743r() {
        Iterator it = this.f34216l.iterator();
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            Iterator it2 = this.f34192K.iterator();
            if (it2.hasNext()) {
                ((Float) it2.next()).floatValue();
                throw null;
            }
        }
    }

    /* renamed from: r0 */
    public final void m39744r0() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f11 = this.f34195N;
        if (f11 <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.f34237x0 != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f34195N)));
        }
        if (minSeparation < f11 || !m39701L(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.f34195N), Float.valueOf(this.f34195N)));
        }
    }

    /* renamed from: s */
    public final void m39745s(Canvas canvas, int i11, int i12) {
        float[] fArrM39692A = m39692A();
        int i13 = this.f34183B;
        float f11 = i11;
        float f12 = i12;
        canvas.drawLine(i13 + (fArrM39692A[0] * f11), f12, i13 + (fArrM39692A[1] * f11), f12, this.f34204b);
    }

    /* renamed from: s0 */
    public final void m39746s0() {
        if (this.f34195N > 0.0f && !m39754w0(this.f34191J)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.f34195N), Float.valueOf(this.f34190I), Float.valueOf(this.f34191J)));
        }
    }

    public void setActiveThumbIndex(int i11) {
        this.f34193L = i11;
    }

    public void setCustomThumbDrawable(int i11) {
        setCustomThumbDrawable(getResources().getDrawable(i11));
    }

    public void setCustomThumbDrawablesForValues(@NonNull @DrawableRes int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            drawableArr[i11] = getResources().getDrawable(iArr[i11]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        setLayerType(z11 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i11) {
        if (i11 < 0 || i11 >= this.f34192K.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.f34194M = i11;
        this.f34210g.m49916V(i11);
        postInvalidate();
    }

    public void setHaloRadius(int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (i11 == this.f34185D) {
            return;
        }
        this.f34185D = i11;
        Drawable background = getBackground();
        if (m39724h0() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            AbstractC22329c.m71228m((RippleDrawable) background, this.f34185D);
        }
    }

    public void setHaloRadiusResource(int i11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        setHaloRadius(getResources().getDimensionPixelSize(i11));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f34215k0)) {
            return;
        }
        this.f34215k0 = colorStateList;
        Drawable background = getBackground();
        if (!m39724h0() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.f34207d.setColor(m39694D(colorStateList));
        this.f34207d.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i11) {
        if (this.f34239z != i11) {
            this.f34239z = i11;
            requestLayout();
        }
    }

    public void setLabelFormatter(InterfaceC11034a interfaceC11034a) {
    }

    public void setSeparationUnit(int i11) {
        this.f34237x0 = i11;
        this.f34206c0 = true;
        postInvalidate();
    }

    public void setStepSize(float f11) {
        if (f11 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f11), Float.valueOf(this.f34190I), Float.valueOf(this.f34191J)));
        }
        if (this.f34195N != f11) {
            this.f34195N = f11;
            this.f34206c0 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f11) {
        this.f34229t0.setElevation(f11);
    }

    public void setThumbElevationResource(int i11) {
        setThumbElevation(getResources().getDimension(i11));
    }

    public void setThumbRadius(int i11) {
        if (i11 == this.f34184C) {
            return;
        }
        this.f34184C = i11;
        this.f34229t0.setShapeAppearanceModel(C11020a.m39493a().m39544q(0, this.f34184C).m39541m());
        MaterialShapeDrawable materialShapeDrawable = this.f34229t0;
        int i12 = this.f34184C;
        materialShapeDrawable.setBounds(0, 0, i12 * 2, i12 * 2);
        Drawable drawable = this.f34231u0;
        if (drawable != null) {
            m39721g(drawable);
        }
        Iterator it = this.f34233v0.iterator();
        while (it.hasNext()) {
            m39721g((Drawable) it.next());
        }
        m39740p0();
    }

    public void setThumbRadiusResource(int i11) {
        setThumbRadius(getResources().getDimensionPixelSize(i11));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f34229t0.setStrokeColor(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i11) {
        if (i11 != 0) {
            setThumbStrokeColor(AbstractC19008a.m60965a(getContext(), i11));
        }
    }

    public void setThumbStrokeWidth(float f11) {
        this.f34229t0.setStrokeWidth(f11);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i11) {
        if (i11 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i11));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f34229t0.getFillColor())) {
            return;
        }
        this.f34229t0.setFillColor(colorStateList);
        invalidate();
    }

    public void setTickActiveRadius(int i11) {
        if (this.f34198Q != i11) {
            this.f34198Q = i11;
            this.f34209f.setStrokeWidth(i11 * 2);
            m39740p0();
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f34221p0)) {
            return;
        }
        this.f34221p0 = colorStateList;
        this.f34209f.setColor(m39694D(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i11) {
        if (this.f34199R != i11) {
            this.f34199R = i11;
            this.f34208e.setStrokeWidth(i11 * 2);
            m39740p0();
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f34223q0)) {
            return;
        }
        this.f34223q0 = colorStateList;
        this.f34208e.setColor(m39694D(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z11) {
        if (this.f34197P != z11) {
            this.f34197P = z11;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f34225r0)) {
            return;
        }
        this.f34225r0 = colorStateList;
        this.f34204b.setColor(m39694D(colorStateList));
        invalidate();
    }

    public void setTrackHeight(int i11) {
        if (this.f34182A != i11) {
            this.f34182A = i11;
            m39699I();
            m39740p0();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f34227s0)) {
            return;
        }
        this.f34227s0 = colorStateList;
        this.f34203a.setColor(m39694D(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f11) {
        this.f34190I = f11;
        this.f34206c0 = true;
        postInvalidate();
    }

    public void setValueTo(float f11) {
        this.f34191J = f11;
        this.f34206c0 = true;
        postInvalidate();
    }

    public void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        m39720f0(arrayList);
    }

    /* renamed from: t */
    public final void m39747t(Canvas canvas, int i11, int i12) {
        float[] fArrM39692A = m39692A();
        float f11 = i11;
        float f12 = this.f34183B + (fArrM39692A[1] * f11);
        if (f12 < r4 + i11) {
            float f13 = i12;
            canvas.drawLine(f12, f13, r4 + i11, f13, this.f34203a);
        }
        int i13 = this.f34183B;
        float f14 = i13 + (fArrM39692A[0] * f11);
        if (f14 > i13) {
            float f15 = i13;
            float f16 = i12;
            canvas.drawLine(f15, f16, f14, f16, this.f34203a);
        }
    }

    /* renamed from: t0 */
    public final void m39748t0() {
        if (this.f34190I >= this.f34191J) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.f34190I), Float.valueOf(this.f34191J)));
        }
    }

    /* renamed from: u */
    public final void m39749u(Canvas canvas, int i11, int i12, float f11, Drawable drawable) {
        canvas.save();
        canvas.translate((this.f34183B + ((int) (m39712W(f11) * i11))) - (drawable.getBounds().width() / 2.0f), i12 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* renamed from: u0 */
    public final void m39750u0() {
        if (this.f34191J <= this.f34190I) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.valueOf(this.f34191J), Float.valueOf(this.f34190I)));
        }
    }

    /* renamed from: v */
    public final void m39751v(Canvas canvas, int i11, int i12) {
        Canvas canvas2;
        int i13;
        int i14;
        int i15 = 0;
        while (i15 < this.f34192K.size()) {
            float fFloatValue = ((Float) this.f34192K.get(i15)).floatValue();
            Drawable drawable = this.f34231u0;
            if (drawable != null) {
                canvas2 = canvas;
                i13 = i11;
                i14 = i12;
                m39749u(canvas2, i13, i14, fFloatValue, drawable);
            } else {
                canvas2 = canvas;
                i13 = i11;
                i14 = i12;
                if (i15 < this.f34233v0.size()) {
                    m39749u(canvas2, i13, i14, fFloatValue, (Drawable) this.f34233v0.get(i15));
                } else {
                    if (!isEnabled()) {
                        canvas2.drawCircle(this.f34183B + (m39712W(fFloatValue) * i13), i14, this.f34184C, this.f34205c);
                    }
                    m39749u(canvas2, i13, i14, fFloatValue, this.f34229t0);
                }
            }
            i15++;
            canvas = canvas2;
            i11 = i13;
            i12 = i14;
        }
    }

    /* renamed from: v0 */
    public final void m39752v0() {
        Iterator it = this.f34192K.iterator();
        while (it.hasNext()) {
            Float f11 = (Float) it.next();
            if (f11.floatValue() < this.f34190I || f11.floatValue() > this.f34191J) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f11, Float.valueOf(this.f34190I), Float.valueOf(this.f34191J)));
            }
            if (this.f34195N > 0.0f && !m39754w0(f11.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f11, Float.valueOf(this.f34190I), Float.valueOf(this.f34195N), Float.valueOf(this.f34195N)));
            }
        }
    }

    /* renamed from: w */
    public final void m39753w() {
        if (this.f34239z == 2) {
            return;
        }
        if (!this.f34218n) {
            this.f34218n = true;
            ValueAnimator valueAnimatorM39733m = m39733m(true);
            this.f34219o = valueAnimatorM39733m;
            this.f34220p = null;
            valueAnimatorM39733m.start();
        }
        Iterator it = this.f34214k.iterator();
        for (int i11 = 0; i11 < this.f34192K.size() && it.hasNext(); i11++) {
            if (i11 != this.f34194M) {
                m39719e0((C18847a) it.next(), ((Float) this.f34192K.get(i11)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.f34214k.size()), Integer.valueOf(this.f34192K.size())));
        }
        m39719e0((C18847a) it.next(), ((Float) this.f34192K.get(this.f34194M)).floatValue());
    }

    /* renamed from: w0 */
    public final boolean m39754w0(float f11) {
        return m39701L(f11 - this.f34190I);
    }

    /* renamed from: x */
    public final void m39755x() {
        if (this.f34218n) {
            this.f34218n = false;
            ValueAnimator valueAnimatorM39733m = m39733m(false);
            this.f34220p = valueAnimatorM39733m;
            this.f34219o = null;
            valueAnimatorM39733m.addListener(new C11029b());
            this.f34220p.start();
        }
    }

    /* renamed from: x0 */
    public final float m39756x0(float f11) {
        return (m39712W(f11) * this.f34200S) + this.f34183B;
    }

    /* renamed from: y */
    public final void m39757y(int i11) {
        if (i11 == 1) {
            m39710U(Integer.MAX_VALUE);
            return;
        }
        if (i11 == 2) {
            m39710U(Integer.MIN_VALUE);
        } else if (i11 == 17) {
            m39711V(Integer.MAX_VALUE);
        } else {
            if (i11 != 66) {
                return;
            }
            m39711V(Integer.MIN_VALUE);
        }
    }

    /* renamed from: y0 */
    public final void m39758y0() {
        float f11 = this.f34195N;
        if (f11 == 0.0f) {
            return;
        }
        if (((int) f11) != f11) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f11));
        }
        float f12 = this.f34190I;
        if (((int) f12) != f12) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f12));
        }
        float f13 = this.f34191J;
        if (((int) f13) != f13) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f13));
        }
    }

    /* renamed from: z */
    public final String m39759z(float f11) {
        if (mo39697G()) {
            throw null;
        }
        return String.format(((float) ((int) f11)) == f11 ? "%.0f" : "%.2f", Float.valueOf(f11));
    }

    /* renamed from: com.google.android.material.slider.BaseSlider$c */
    public class RunnableC11030c implements Runnable {

        /* renamed from: a */
        public int f34247a;

        public RunnableC11030c() {
            this.f34247a = -1;
        }

        /* renamed from: a */
        public void m39762a(int i11) {
            this.f34247a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.f34210g.m49917W(this.f34247a, 4);
        }

        public /* synthetic */ RunnableC11030c(BaseSlider baseSlider, C11028a c11028a) {
            this();
        }
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        this.f34231u0 = m39698H(drawable);
        this.f34233v0.clear();
        postInvalidate();
    }

    public void setValues(@NonNull List<Float> list) {
        m39720f0(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(@NonNull Drawable... drawableArr) {
        this.f34231u0 = null;
        this.f34233v0 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.f34233v0.add(m39698H(drawable));
        }
        postInvalidate();
    }
}
