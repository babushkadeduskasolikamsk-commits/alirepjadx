package com.alibaba.felin.core.pager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import java.util.Arrays;
import p422n3.C19370b;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class MaterialPagerIndicator extends View implements ViewPager.InterfaceC2847i, View.OnAttachStateChangeListener {

    /* renamed from: A */
    public final Paint f14794A;

    /* renamed from: B */
    public final Paint f14795B;

    /* renamed from: C */
    public final Path f14796C;

    /* renamed from: D */
    public final Path f14797D;

    /* renamed from: E */
    public final Path f14798E;

    /* renamed from: F */
    public final Path f14799F;

    /* renamed from: G */
    public final RectF f14800G;

    /* renamed from: H */
    public ValueAnimator f14801H;

    /* renamed from: I */
    public AnimatorSet f14802I;

    /* renamed from: J */
    public C4315f f14803J;

    /* renamed from: K */
    public C4316g[] f14804K;

    /* renamed from: L */
    public final Interpolator f14805L;

    /* renamed from: M */
    public float f14806M;

    /* renamed from: N */
    public float f14807N;

    /* renamed from: O */
    public float f14808O;

    /* renamed from: P */
    public float f14809P;

    /* renamed from: Q */
    public float f14810Q;

    /* renamed from: R */
    public float f14811R;

    /* renamed from: S */
    public float f14812S;

    /* renamed from: V */
    public float f14813V;

    /* renamed from: W */
    public ViewPager.InterfaceC2847i f14814W;

    /* renamed from: a */
    public int f14815a;

    /* renamed from: b */
    public int f14816b;

    /* renamed from: c */
    public long f14817c;

    /* renamed from: d */
    public int f14818d;

    /* renamed from: e */
    public int f14819e;

    /* renamed from: f */
    public float f14820f;

    /* renamed from: g */
    public float f14821g;

    /* renamed from: h */
    public long f14822h;

    /* renamed from: i */
    public float f14823i;

    /* renamed from: j */
    public float f14824j;

    /* renamed from: k */
    public float f14825k;

    /* renamed from: l */
    public boolean f14826l;

    /* renamed from: m */
    public ViewPager f14827m;

    /* renamed from: n */
    public int f14828n;

    /* renamed from: o */
    public int f14829o;

    /* renamed from: p */
    public int f14830p;

    /* renamed from: q */
    public float f14831q;

    /* renamed from: r */
    public boolean f14832r;

    /* renamed from: s */
    public float[] f14833s;

    /* renamed from: t */
    public float[] f14834t;

    /* renamed from: u */
    public float f14835u;

    /* renamed from: v */
    public float f14836v;

    /* renamed from: w */
    public float[] f14837w;

    /* renamed from: x */
    public boolean f14838x;

    /* renamed from: y */
    public boolean f14839y;

    /* renamed from: z */
    public final Paint f14840z;

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$a */
    public class C4310a extends DataSetObserver {
        public C4310a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (MaterialPagerIndicator.this.f14827m.getAdapter().mo17375f() > 0) {
                MaterialPagerIndicator materialPagerIndicator = MaterialPagerIndicator.this;
                materialPagerIndicator.setPageCount(materialPagerIndicator.f14827m.getAdapter().mo17375f());
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$b */
    public class C4311b extends AnimatorListenerAdapter {
        public C4311b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MaterialPagerIndicator.this.m18192F();
            MaterialPagerIndicator.this.f14839y = false;
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$c */
    public class C4312c implements ValueAnimator.AnimatorUpdateListener {
        public C4312c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            MaterialPagerIndicator.this.f14831q = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            MaterialPagerIndicator.this.f14803J.m18200a(MaterialPagerIndicator.this.f14831q);
            ViewCompat.m7284p0(MaterialPagerIndicator.this);
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$d */
    public class C4313d extends AnimatorListenerAdapter {
        public C4313d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            MaterialPagerIndicator.this.f14832r = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            MaterialPagerIndicator.this.f14832r = false;
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$e */
    public class C4314e extends AbstractC4319j {
        public C4314e(float f11) {
            super(f11);
        }

        @Override // com.alibaba.felin.core.pager.MaterialPagerIndicator.AbstractC4319j
        /* renamed from: a */
        public boolean mo18198a(float f11) {
            return f11 < this.f14866a;
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$f */
    public class C4315f extends AbstractC4317h {

        /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$f$a */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            public final /* synthetic */ MaterialPagerIndicator f14847a;

            public a(MaterialPagerIndicator materialPagerIndicator) {
                this.f14847a = materialPagerIndicator;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                MaterialPagerIndicator.this.f14835u = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewCompat.m7284p0(MaterialPagerIndicator.this);
                for (C4316g c4316g : MaterialPagerIndicator.this.f14804K) {
                    c4316g.m18200a(MaterialPagerIndicator.this.f14835u);
                }
            }
        }

        /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$f$b */
        public class b implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            public final /* synthetic */ MaterialPagerIndicator f14849a;

            public b(MaterialPagerIndicator materialPagerIndicator) {
                this.f14849a = materialPagerIndicator;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                MaterialPagerIndicator.this.f14836v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewCompat.m7284p0(MaterialPagerIndicator.this);
                for (C4316g c4316g : MaterialPagerIndicator.this.f14804K) {
                    c4316g.m18200a(MaterialPagerIndicator.this.f14836v);
                }
            }
        }

        /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$f$c */
        public class c extends AnimatorListenerAdapter {

            /* renamed from: a */
            public final /* synthetic */ MaterialPagerIndicator f14851a;

            /* renamed from: b */
            public final /* synthetic */ int[] f14852b;

            /* renamed from: c */
            public final /* synthetic */ float f14853c;

            /* renamed from: d */
            public final /* synthetic */ float f14854d;

            public c(MaterialPagerIndicator materialPagerIndicator, int[] iArr, float f11, float f12) {
                this.f14851a = materialPagerIndicator;
                this.f14852b = iArr;
                this.f14853c = f11;
                this.f14854d = f12;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                MaterialPagerIndicator.this.f14835u = -1.0f;
                MaterialPagerIndicator.this.f14836v = -1.0f;
                ViewCompat.m7284p0(MaterialPagerIndicator.this);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                MaterialPagerIndicator.this.m18197z();
                MaterialPagerIndicator.this.m18187A();
                for (int i11 : this.f14852b) {
                    MaterialPagerIndicator.this.m18194H(i11, 1.0E-5f);
                }
                MaterialPagerIndicator.this.f14835u = this.f14853c;
                MaterialPagerIndicator.this.f14836v = this.f14854d;
                ViewCompat.m7284p0(MaterialPagerIndicator.this);
            }
        }

        public C4315f(int i11, int i12, int i13, AbstractC4319j abstractC4319j) {
            float fMin;
            float f11;
            float f12;
            float f13;
            float fMax;
            float f14;
            float f15;
            float f16;
            int i14;
            int i15;
            super(abstractC4319j);
            setDuration(MaterialPagerIndicator.this.f14822h);
            setInterpolator(MaterialPagerIndicator.this.f14805L);
            if (i12 > i11) {
                fMin = Math.min(MaterialPagerIndicator.this.f14833s[i11], MaterialPagerIndicator.this.f14831q);
                f11 = MaterialPagerIndicator.this.f14820f;
            } else {
                fMin = MaterialPagerIndicator.this.f14833s[i12];
                f11 = MaterialPagerIndicator.this.f14820f;
            }
            float f17 = fMin - f11;
            if (i12 > i11) {
                f12 = MaterialPagerIndicator.this.f14833s[i12];
                f13 = MaterialPagerIndicator.this.f14820f;
            } else {
                f12 = MaterialPagerIndicator.this.f14833s[i12];
                f13 = MaterialPagerIndicator.this.f14820f;
            }
            float f18 = f12 - f13;
            if (i12 > i11) {
                fMax = MaterialPagerIndicator.this.f14833s[i12];
                f14 = MaterialPagerIndicator.this.f14820f;
            } else {
                fMax = Math.max(MaterialPagerIndicator.this.f14833s[i11], MaterialPagerIndicator.this.f14831q);
                f14 = MaterialPagerIndicator.this.f14820f;
            }
            float f19 = fMax + f14;
            if (i12 > i11) {
                f15 = MaterialPagerIndicator.this.f14833s[i12];
                f16 = MaterialPagerIndicator.this.f14820f;
            } else {
                f15 = MaterialPagerIndicator.this.f14833s[i12];
                f16 = MaterialPagerIndicator.this.f14820f;
            }
            float f21 = f15 + f16;
            MaterialPagerIndicator.this.f14804K = new C4316g[i13];
            int[] iArr = new int[i13];
            int i16 = 0;
            if (f17 != f18) {
                setFloatValues(f17, f18);
                while (i16 < i13) {
                    if (MaterialPagerIndicator.this.f14833s != null && MaterialPagerIndicator.this.f14833s.length > 0 && MaterialPagerIndicator.this.f14833s.length > (i15 = i11 + i16)) {
                        MaterialPagerIndicator.this.f14804K[i16] = MaterialPagerIndicator.this.new C4316g(i15, MaterialPagerIndicator.this.new C4318i(MaterialPagerIndicator.this.f14833s[i15]));
                        iArr[i16] = i15;
                    }
                    i16++;
                }
                addUpdateListener(new a(MaterialPagerIndicator.this));
            } else {
                setFloatValues(f19, f21);
                while (i16 < i13) {
                    if (MaterialPagerIndicator.this.f14833s != null && MaterialPagerIndicator.this.f14833s.length > 0 && MaterialPagerIndicator.this.f14833s.length > (i14 = i11 - i16)) {
                        MaterialPagerIndicator.this.f14804K[i16] = MaterialPagerIndicator.this.new C4316g(i14, MaterialPagerIndicator.this.new C4314e(MaterialPagerIndicator.this.f14833s[i14]));
                        iArr[i16] = i14;
                    }
                    i16++;
                }
                addUpdateListener(new b(MaterialPagerIndicator.this));
            }
            addListener(new c(MaterialPagerIndicator.this, iArr, f17, f19));
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$g */
    public class C4316g extends AbstractC4317h {

        /* renamed from: d */
        public int f14856d;

        /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$g$a */
        public class a implements ValueAnimator.AnimatorUpdateListener {

            /* renamed from: a */
            public final /* synthetic */ MaterialPagerIndicator f14858a;

            public a(MaterialPagerIndicator materialPagerIndicator) {
                this.f14858a = materialPagerIndicator;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                C4316g c4316g = C4316g.this;
                MaterialPagerIndicator.this.m18194H(c4316g.f14856d, ((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        }

        /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$g$b */
        public class b extends AnimatorListenerAdapter {

            /* renamed from: a */
            public final /* synthetic */ MaterialPagerIndicator f14860a;

            public b(MaterialPagerIndicator materialPagerIndicator) {
                this.f14860a = materialPagerIndicator;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C4316g c4316g = C4316g.this;
                MaterialPagerIndicator.this.m18194H(c4316g.f14856d, 0.0f);
                ViewCompat.m7284p0(MaterialPagerIndicator.this);
            }
        }

        public C4316g(int i11, AbstractC4319j abstractC4319j) {
            super(abstractC4319j);
            setFloatValues(1.0E-5f, 1.0f);
            this.f14856d = i11;
            setDuration(MaterialPagerIndicator.this.f14822h);
            setInterpolator(MaterialPagerIndicator.this.f14805L);
            addUpdateListener(new a(MaterialPagerIndicator.this));
            addListener(new b(MaterialPagerIndicator.this));
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$h */
    public abstract class AbstractC4317h extends ValueAnimator {

        /* renamed from: a */
        public boolean f14862a = false;

        /* renamed from: b */
        public AbstractC4319j f14863b;

        public AbstractC4317h(AbstractC4319j abstractC4319j) {
            this.f14863b = abstractC4319j;
        }

        /* renamed from: a */
        public void m18200a(float f11) {
            if (this.f14862a || !this.f14863b.mo18198a(f11)) {
                return;
            }
            start();
            this.f14862a = true;
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$i */
    public class C4318i extends AbstractC4319j {
        public C4318i(float f11) {
            super(f11);
        }

        @Override // com.alibaba.felin.core.pager.MaterialPagerIndicator.AbstractC4319j
        /* renamed from: a */
        public boolean mo18198a(float f11) {
            return f11 > this.f14866a;
        }
    }

    /* renamed from: com.alibaba.felin.core.pager.MaterialPagerIndicator$j */
    public abstract class AbstractC4319j {

        /* renamed from: a */
        public float f14866a;

        public AbstractC4319j(float f11) {
            this.f14866a = f11;
        }

        /* renamed from: a */
        public abstract boolean mo18198a(float f11);
    }

    public MaterialPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getDesiredHeight() {
        return getPaddingTop() + this.f14815a + getPaddingBottom();
    }

    private int getDesiredWidth() {
        return getPaddingLeft() + getRequiredWidth() + getPaddingRight();
    }

    private int getRequiredWidth() {
        int i11 = this.f14828n;
        return (this.f14815a * i11) + ((i11 - 1) * this.f14816b);
    }

    private Path getRetreatingJoinPath() {
        this.f14797D.rewind();
        this.f14800G.set(this.f14835u, this.f14823i, this.f14836v, this.f14825k);
        Path path = this.f14797D;
        RectF rectF = this.f14800G;
        float f11 = this.f14820f;
        path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
        return this.f14797D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageCount(int i11) {
        if (i11 <= 0) {
            return;
        }
        this.f14828n = i11;
        m18192F();
        requestLayout();
    }

    private void setSelectedPage(int i11) {
        int i12;
        int i13 = this.f14829o;
        if (i11 == i13) {
            return;
        }
        this.f14839y = true;
        this.f14830p = i13;
        this.f14829o = i11;
        int iAbs = Math.abs(i11 - i13);
        if (iAbs > 1) {
            if (i11 > this.f14830p) {
                for (int i14 = 0; i14 < iAbs; i14++) {
                    m18195I(this.f14830p + i14, 1.0f);
                }
            } else {
                for (int i15 = -1; i15 > (-iAbs); i15--) {
                    m18195I(this.f14830p + i15, 1.0f);
                }
            }
        }
        float[] fArr = this.f14833s;
        if (fArr == null || fArr.length <= 0 || i11 >= fArr.length || (i12 = this.f14830p) >= fArr.length) {
            return;
        }
        ValueAnimator valueAnimatorM18188B = m18188B(fArr[i11], i12, i11, iAbs);
        this.f14801H = valueAnimatorM18188B;
        valueAnimatorM18188B.start();
    }

    /* renamed from: A */
    public final void m18187A() {
        Arrays.fill(this.f14834t, 0.0f);
        ViewCompat.m7284p0(this);
    }

    /* renamed from: B */
    public final ValueAnimator m18188B(float f11, int i11, int i12, int i13) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f14831q, f11);
        C4315f c4315f = new C4315f(i11, i12, i13, i12 > i11 ? new C4318i(f11 - ((f11 - this.f14831q) * 0.25f)) : new C4314e(f11 + ((this.f14831q - f11) * 0.25f)));
        this.f14803J = c4315f;
        c4315f.addListener(new C4311b());
        valueAnimatorOfFloat.addUpdateListener(new C4312c());
        valueAnimatorOfFloat.addListener(new C4313d());
        valueAnimatorOfFloat.setStartDelay(this.f14832r ? this.f14817c / 4 : 0L);
        valueAnimatorOfFloat.setDuration((this.f14817c * 3) / 4);
        valueAnimatorOfFloat.setInterpolator(this.f14805L);
        return valueAnimatorOfFloat;
    }

    /* renamed from: C */
    public final void m18189C(Canvas canvas) {
        canvas.drawCircle(this.f14831q, this.f14824j, this.f14820f, this.f14794A);
    }

    /* renamed from: D */
    public final void m18190D(Canvas canvas) {
        int i11;
        this.f14796C.rewind();
        int i12 = 0;
        while (true) {
            int i13 = this.f14828n;
            if (i12 >= i13) {
                break;
            }
            int i14 = i12 == i13 + (-1) ? i12 : i12 + 1;
            if (Build.VERSION.SDK_INT < 24) {
                Path path = this.f14796C;
                float[] fArr = this.f14833s;
                path.op(m18191E(i12, fArr[i12], fArr[i14], i12 != i13 + (-1) ? this.f14834t[i12] : -1.0f, this.f14837w[i12]), Path.Op.UNION);
                i11 = i12;
            } else {
                int i15 = i12;
                Path path2 = this.f14796C;
                float[] fArr2 = this.f14833s;
                i11 = i15;
                path2.addPath(m18191E(i11, fArr2[i15], fArr2[i14], i15 != i13 + (-1) ? this.f14834t[i15] : -1.0f, this.f14837w[i15]));
            }
            i12 = i11 + 1;
        }
        if (this.f14835u != -1.0f) {
            Path retreatingJoinPath = getRetreatingJoinPath();
            if (Build.VERSION.SDK_INT < 24) {
                this.f14796C.op(retreatingJoinPath, Path.Op.UNION);
            } else {
                this.f14796C.addPath(retreatingJoinPath);
            }
        }
        int i16 = this.f14828n;
        if (i16 >= 0 && i16 <= 20) {
            canvas.drawPath(this.f14796C, this.f14840z);
        }
        if (this.f14826l) {
            for (int i17 = 0; i17 < this.f14828n; i17++) {
                float[] fArr3 = this.f14833s;
                if (fArr3 != null && fArr3.length > 0 && fArr3.length > i17) {
                    canvas.drawCircle(fArr3[i17], this.f14824j, this.f14820f, this.f14795B);
                }
            }
        }
    }

    /* renamed from: E */
    public final Path m18191E(int i11, float f11, float f12, float f13, float f14) {
        float f15;
        float f16;
        float f17;
        this.f14797D.rewind();
        if ((f13 == 0.0f || f13 == -1.0f) && f14 == 0.0f && (i11 != this.f14829o || !this.f14832r)) {
            this.f14797D.addCircle(this.f14833s[i11], this.f14824j, this.f14820f, Path.Direction.CW);
        }
        if (f13 <= 0.0f || f13 > 0.5f || this.f14835u != -1.0f) {
            f15 = f11;
            f16 = f12;
        } else {
            this.f14798E.rewind();
            this.f14798E.moveTo(f11, this.f14825k);
            RectF rectF = this.f14800G;
            float f18 = this.f14820f;
            rectF.set(f11 - f18, this.f14823i, f18 + f11, this.f14825k);
            this.f14798E.arcTo(this.f14800G, 90.0f, 180.0f, true);
            float f19 = this.f14820f + f11 + (this.f14816b * f13);
            this.f14806M = f19;
            float f21 = this.f14824j;
            this.f14807N = f21;
            float f22 = this.f14821g;
            float f23 = f11 + f22;
            this.f14810Q = f23;
            float f24 = this.f14823i;
            this.f14811R = f24;
            this.f14812S = f19;
            float f25 = f21 - f22;
            this.f14813V = f25;
            this.f14798E.cubicTo(f23, f24, f19, f25, f19, f21);
            this.f14808O = f11;
            float f26 = this.f14825k;
            this.f14809P = f26;
            float f27 = this.f14806M;
            this.f14810Q = f27;
            float f28 = this.f14807N;
            float f29 = this.f14821g;
            float f31 = f28 + f29;
            this.f14811R = f31;
            float f32 = f11 + f29;
            this.f14812S = f32;
            this.f14813V = f26;
            this.f14798E.cubicTo(f27, f31, f32, f26, f11, f26);
            f15 = f11;
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 24) {
                this.f14797D.op(this.f14798E, Path.Op.UNION);
            } else {
                this.f14797D.addPath(this.f14798E);
            }
            this.f14799F.rewind();
            this.f14799F.moveTo(f12, this.f14825k);
            RectF rectF2 = this.f14800G;
            float f33 = this.f14820f;
            rectF2.set(f12 - f33, this.f14823i, f33 + f12, this.f14825k);
            this.f14799F.arcTo(this.f14800G, 90.0f, -180.0f, true);
            float f34 = (f12 - this.f14820f) - (this.f14816b * f13);
            this.f14806M = f34;
            float f35 = this.f14824j;
            this.f14807N = f35;
            float f36 = this.f14821g;
            float f37 = f12 - f36;
            this.f14810Q = f37;
            float f38 = this.f14823i;
            this.f14811R = f38;
            this.f14812S = f34;
            float f39 = f35 - f36;
            this.f14813V = f39;
            this.f14799F.cubicTo(f37, f38, f34, f39, f34, f35);
            this.f14808O = f12;
            float f41 = this.f14825k;
            this.f14809P = f41;
            float f42 = this.f14806M;
            this.f14810Q = f42;
            float f43 = this.f14807N;
            float f44 = this.f14821g;
            float f45 = f43 + f44;
            this.f14811R = f45;
            float f46 = f12 - f44;
            this.f14812S = f46;
            this.f14813V = f41;
            f16 = f12;
            this.f14799F.cubicTo(f42, f45, f46, f41, f16, f41);
            if (i12 < 24) {
                this.f14797D.op(this.f14799F, Path.Op.UNION);
            } else {
                this.f14797D.addPath(this.f14799F);
            }
        }
        if (f13 <= 0.5f || f13 >= 1.0f || this.f14835u != -1.0f) {
            f17 = f15;
        } else {
            float f47 = (f13 - 0.2f) * 1.25f;
            this.f14797D.moveTo(f15, this.f14825k);
            RectF rectF3 = this.f14800G;
            float f48 = this.f14820f;
            rectF3.set(f15 - f48, this.f14823i, f48 + f15, this.f14825k);
            this.f14797D.arcTo(this.f14800G, 90.0f, 180.0f, true);
            float f49 = this.f14820f;
            float f51 = f15 + f49 + (this.f14816b / 2);
            this.f14806M = f51;
            float f52 = this.f14824j - (f47 * f49);
            this.f14807N = f52;
            float f53 = f51 - (f47 * f49);
            this.f14810Q = f53;
            float f54 = this.f14823i;
            this.f14811R = f54;
            float f55 = 1.0f - f47;
            float f56 = f51 - (f49 * f55);
            this.f14812S = f56;
            this.f14813V = f52;
            this.f14797D.cubicTo(f53, f54, f56, f52, f51, f52);
            this.f14808O = f16;
            float f57 = this.f14823i;
            this.f14809P = f57;
            float f58 = this.f14806M;
            float f59 = this.f14820f;
            float f61 = (f55 * f59) + f58;
            this.f14810Q = f61;
            float f62 = this.f14807N;
            this.f14811R = f62;
            float f63 = (f59 * f47) + f58;
            this.f14812S = f63;
            this.f14813V = f57;
            this.f14797D.cubicTo(f61, f62, f63, f57, f16, f57);
            RectF rectF4 = this.f14800G;
            float f64 = this.f14820f;
            rectF4.set(f12 - f64, this.f14823i, f12 + f64, this.f14825k);
            this.f14797D.arcTo(this.f14800G, 270.0f, 180.0f, true);
            float f65 = this.f14824j;
            float f66 = this.f14820f;
            float f67 = f65 + (f47 * f66);
            this.f14807N = f67;
            float f68 = this.f14806M;
            float f69 = (f47 * f66) + f68;
            this.f14810Q = f69;
            float f71 = this.f14825k;
            this.f14811R = f71;
            float f72 = (f66 * f55) + f68;
            this.f14812S = f72;
            this.f14813V = f67;
            this.f14797D.cubicTo(f69, f71, f72, f67, f68, f67);
            this.f14808O = f15;
            float f73 = this.f14825k;
            this.f14809P = f73;
            float f74 = this.f14806M;
            float f75 = this.f14820f;
            float f76 = f74 - (f55 * f75);
            this.f14810Q = f76;
            float f77 = this.f14807N;
            this.f14811R = f77;
            float f78 = f74 - (f47 * f75);
            this.f14812S = f78;
            this.f14813V = f73;
            f17 = f15;
            this.f14797D.cubicTo(f76, f77, f78, f73, f17, f73);
        }
        if (f13 == 1.0f && this.f14835u == -1.0f) {
            RectF rectF5 = this.f14800G;
            float f79 = this.f14820f;
            rectF5.set(f17 - f79, this.f14823i, f12 + f79, this.f14825k);
            Path path = this.f14797D;
            RectF rectF6 = this.f14800G;
            float f81 = this.f14820f;
            path.addRoundRect(rectF6, f81, f81, Path.Direction.CW);
        }
        if (f14 > 1.0E-5f) {
            this.f14797D.addCircle(f17, this.f14824j, this.f14820f * f14, Path.Direction.CW);
        }
        return this.f14797D;
    }

    /* renamed from: F */
    public final void m18192F() {
        float[] fArr = new float[this.f14828n - 1];
        this.f14834t = fArr;
        Arrays.fill(fArr, 0.0f);
        float[] fArr2 = new float[this.f14828n];
        this.f14837w = fArr2;
        Arrays.fill(fArr2, 0.0f);
        this.f14835u = -1.0f;
        this.f14836v = -1.0f;
        this.f14832r = true;
    }

    /* renamed from: G */
    public final void m18193G() {
        int i11;
        ViewPager viewPager = this.f14827m;
        if (viewPager != null) {
            this.f14829o = viewPager.getCurrentItem();
        } else {
            this.f14829o = 0;
        }
        float[] fArr = this.f14833s;
        if (fArr == null || fArr.length <= 0 || (i11 = this.f14829o) >= fArr.length) {
            return;
        }
        this.f14831q = fArr[i11];
    }

    /* renamed from: H */
    public final void m18194H(int i11, float f11) {
        float[] fArr = this.f14837w;
        if (fArr == null || fArr.length <= 0 || i11 >= fArr.length) {
            return;
        }
        fArr[i11] = f11;
        ViewCompat.m7284p0(this);
    }

    /* renamed from: I */
    public final void m18195I(int i11, float f11) {
        float[] fArr = this.f14834t;
        if (fArr != null && i11 < fArr.length) {
            fArr[i11] = f11;
            ViewCompat.m7284p0(this);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
    /* renamed from: a */
    public void mo13475a(int i11, float f11, int i12) {
        int iMin;
        float f12;
        if (this.f14838x) {
            int i13 = this.f14839y ? this.f14830p : this.f14829o;
            if (i13 != i11) {
                f12 = 1.0f - f11;
                iMin = f12 == 1.0f ? Math.min(i13, i11) : i11;
            } else {
                iMin = i11;
                f12 = f11;
            }
            m18195I(iMin, f12);
        }
        ViewPager.InterfaceC2847i interfaceC2847i = this.f14814W;
        if (interfaceC2847i != null) {
            interfaceC2847i.mo13475a(i11, f11, i12);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
    /* renamed from: b */
    public void mo13476b(int i11) {
        ViewPager.InterfaceC2847i interfaceC2847i = this.f14814W;
        if (interfaceC2847i != null) {
            interfaceC2847i.mo13476b(i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.InterfaceC2847i
    /* renamed from: c */
    public void mo13477c(int i11) {
        if (this.f14838x) {
            setSelectedPage(i11);
        } else {
            m18193G();
        }
        ViewPager.InterfaceC2847i interfaceC2847i = this.f14814W;
        if (interfaceC2847i != null) {
            interfaceC2847i.mo13477c(i11);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        if (this.f14827m == null || this.f14828n <= 0 || (fArr = this.f14833s) == null || fArr.length <= 0 || (fArr2 = this.f14834t) == null || fArr2.length <= 0 || (fArr3 = this.f14837w) == null || fArr3.length <= 0) {
            return;
        }
        m18190D(canvas);
        m18189C(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int desiredHeight = getDesiredHeight();
        int mode = View.MeasureSpec.getMode(i12);
        if (mode == Integer.MIN_VALUE) {
            desiredHeight = Math.min(desiredHeight, View.MeasureSpec.getSize(i12));
        } else if (mode == 1073741824) {
            desiredHeight = View.MeasureSpec.getSize(i12);
        }
        int desiredWidth = getDesiredWidth();
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == Integer.MIN_VALUE) {
            desiredWidth = Math.min(desiredWidth, View.MeasureSpec.getSize(i11));
        } else if (mode2 == 1073741824) {
            desiredWidth = View.MeasureSpec.getSize(i11);
        }
        setMeasuredDimension(desiredWidth, desiredHeight);
        m18196y(desiredWidth, desiredHeight);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f14838x = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.f14838x = false;
    }

    public void setOnPageChangeListener(ViewPager.InterfaceC2847i interfaceC2847i) {
        this.f14814W = interfaceC2847i;
    }

    public void setViewPager(ViewPager viewPager) {
        if (viewPager == null || viewPager.getAdapter() == null) {
            return;
        }
        this.f14827m = viewPager;
        viewPager.m13446c(this);
        if (viewPager.getAdapter().mo17375f() > 0) {
            setPageCount(viewPager.getAdapter().mo17375f());
        }
        viewPager.getAdapter().m57585n(new C4310a());
        m18193G();
    }

    /* renamed from: y */
    public final void m18196y(int i11, int i12) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = i11 - getPaddingRight();
        getPaddingBottom();
        float requiredWidth = paddingLeft + (((paddingRight - paddingLeft) - getRequiredWidth()) / 2) + this.f14820f;
        this.f14833s = new float[this.f14828n];
        for (int i13 = 0; i13 < this.f14828n; i13++) {
            this.f14833s[i13] = ((this.f14815a + this.f14816b) * i13) + requiredWidth;
        }
        float f11 = paddingTop;
        this.f14823i = f11;
        this.f14824j = f11 + this.f14820f;
        this.f14825k = paddingTop + this.f14815a;
        m18193G();
    }

    /* renamed from: z */
    public final void m18197z() {
        AnimatorSet animatorSet = this.f14802I;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        this.f14802I.cancel();
    }

    public MaterialPagerIndicator(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        int i12 = (int) context.getResources().getDisplayMetrics().density;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC21819l.f64490C3, i11, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64511F3, i12 * 8);
        this.f14815a = dimensionPixelSize;
        float f11 = dimensionPixelSize / 2;
        this.f14820f = f11;
        this.f14821g = f11 / 2.0f;
        this.f14816b = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64518G3, i12 * 12);
        long integer = typedArrayObtainStyledAttributes.getInteger(AbstractC21819l.f64497D3, 400);
        this.f14817c = integer;
        this.f14822h = integer / 2;
        this.f14818d = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64532I3, -2130706433);
        this.f14819e = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64504E3, -1);
        this.f14826l = typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64525H3, false);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint(1);
        this.f14840z = paint;
        paint.setColor(this.f14818d);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint(1);
        this.f14794A = paint2;
        paint2.setColor(this.f14819e);
        paint2.setAntiAlias(true);
        this.f14805L = new C19370b();
        Paint paint3 = new Paint(1);
        this.f14795B = paint3;
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setColor(-8355712);
        paint3.setStrokeWidth(2.0f);
        paint3.setAntiAlias(true);
        this.f14796C = new Path();
        this.f14797D = new Path();
        this.f14798E = new Path();
        this.f14799F = new Path();
        this.f14800G = new RectF();
        addOnAttachStateChangeListener(this);
    }
}
