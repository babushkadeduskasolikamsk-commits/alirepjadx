package com.alibaba.felin.core.wishbutton;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import p620t9.AbstractC21814g;
import p620t9.AbstractC21816i;
import p620t9.AbstractC21819l;
import pa.AbstractC20114c;
import pa.C20112a;
import pa.InterfaceC20113b;

/* loaded from: classes4.dex */
public class WishButton extends FrameLayout implements View.OnClickListener {

    /* renamed from: p */
    public static final DecelerateInterpolator f15339p = new DecelerateInterpolator();

    /* renamed from: q */
    public static final AccelerateDecelerateInterpolator f15340q = new AccelerateDecelerateInterpolator();

    /* renamed from: r */
    public static final OvershootInterpolator f15341r = new OvershootInterpolator(4.0f);

    /* renamed from: a */
    public ImageView f15342a;

    /* renamed from: b */
    public DotsView f15343b;

    /* renamed from: c */
    public CircleView f15344c;

    /* renamed from: d */
    public C20112a f15345d;

    /* renamed from: e */
    public int f15346e;

    /* renamed from: f */
    public int f15347f;

    /* renamed from: g */
    public int f15348g;

    /* renamed from: h */
    public int f15349h;

    /* renamed from: i */
    public int f15350i;

    /* renamed from: j */
    public float f15351j;

    /* renamed from: k */
    public boolean f15352k;

    /* renamed from: l */
    public boolean f15353l;

    /* renamed from: m */
    public AnimatorSet f15354m;

    /* renamed from: n */
    public Drawable f15355n;

    /* renamed from: o */
    public Drawable f15356o;

    /* renamed from: com.alibaba.felin.core.wishbutton.WishButton$a */
    public class C4398a extends AnimatorListenerAdapter {
        public C4398a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            WishButton.this.f15344c.setInnerCircleRadiusProgress(0.0f);
            WishButton.this.f15344c.setOuterCircleRadiusProgress(0.0f);
            WishButton.this.f15343b.setCurrentProgress(0.0f);
            WishButton.this.f15342a.setScaleX(1.0f);
            WishButton.this.f15342a.setScaleY(1.0f);
        }
    }

    public WishButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (isInEditMode()) {
            return;
        }
        m18431d(context, attributeSet, i11);
    }

    /* renamed from: d */
    public final void m18431d(Context context, AttributeSet attributeSet, int i11) {
        LayoutInflater.from(getContext()).inflate(AbstractC21816i.f64456o, (ViewGroup) this, true);
        this.f15342a = (ImageView) findViewById(AbstractC21814g.f64436w);
        this.f15343b = (DotsView) findViewById(AbstractC21814g.f64418e);
        this.f15344c = (CircleView) findViewById(AbstractC21814g.f64415b);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64789v5, i11, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64492C5, -1);
        this.f15350i = dimensionPixelSize;
        if (dimensionPixelSize == -1) {
            this.f15350i = 40;
        }
        String string = typedArrayObtainStyledAttributes.getString(AbstractC21819l.f64499D5);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64506E5);
        this.f15355n = drawable;
        if (drawable != null) {
            setLikeDrawable(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC21819l.f64520G5);
        this.f15356o = drawable2;
        if (drawable2 != null) {
            setUnlikeDrawable(drawable2);
        }
        if (string != null && !string.isEmpty()) {
            this.f15345d = m18433f(string);
        }
        int color = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64810y5, 0);
        this.f15348g = color;
        if (color != 0) {
            this.f15344c.setStartColor(color);
        }
        int color2 = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64803x5, 0);
        this.f15349h = color2;
        if (color2 != 0) {
            this.f15344c.setEndColor(color2);
        }
        this.f15346e = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64817z5, 0);
        int color3 = typedArrayObtainStyledAttributes.getColor(AbstractC21819l.f64478A5, 0);
        this.f15347f = color3;
        int i12 = this.f15346e;
        if (i12 != 0 && color3 != 0) {
            this.f15343b.m18420d(i12, color3);
        }
        if (this.f15355n == null && this.f15356o == null) {
            C20112a c20112a = this.f15345d;
            if (c20112a != null) {
                setLikeDrawableRes(c20112a.m64510c());
                setUnlikeDrawableRes(this.f15345d.m64509b());
            } else {
                C20112a c20112aM18432e = m18432e(0);
                this.f15345d = c20112aM18432e;
                setLikeDrawableRes(c20112aM18432e.m64510c());
                setUnlikeDrawableRes(this.f15345d.m64509b());
            }
        }
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64485B5, true));
        Boolean boolValueOf = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(AbstractC21819l.f64513F5, false));
        setAnimationScaleFactor(typedArrayObtainStyledAttributes.getFloat(AbstractC21819l.f64796w5, 3.0f));
        setLiked(boolValueOf);
        setOnClickListener(this);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: e */
    public final C20112a m18432e(int i11) {
        for (C20112a c20112a : AbstractC20114c.m64513c()) {
            if (c20112a.m64508a() == i11) {
                return c20112a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: f */
    public final C20112a m18433f(String str) {
        for (C20112a c20112a : AbstractC20114c.m64513c()) {
            int iM64508a = c20112a.m64508a();
            if ((iM64508a != 0 ? iM64508a != 1 ? "" : "thumb" : "heart").toLowerCase().equals(str.toLowerCase())) {
                return c20112a;
            }
        }
        throw new IllegalArgumentException("Correct icon type not specified.");
    }

    /* renamed from: g */
    public final void m18434g() {
        int i11 = this.f15350i;
        if (i11 != 0) {
            DotsView dotsView = this.f15343b;
            float f11 = this.f15351j;
            dotsView.m18421e((int) (i11 * f11), (int) (i11 * f11));
            CircleView circleView = this.f15344c;
            int i12 = this.f15350i;
            circleView.m18411b((int) (i12 * 1.5d), (int) (i12 * 1.5d));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.f15353l) {
            boolean z11 = this.f15352k;
            this.f15352k = !z11;
            this.f15342a.setImageDrawable(!z11 ? this.f15355n : this.f15356o);
            AnimatorSet animatorSet = this.f15354m;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            if (this.f15352k) {
                this.f15342a.animate().cancel();
                this.f15342a.setScaleX(0.0f);
                this.f15342a.setScaleY(0.0f);
                this.f15344c.setInnerCircleRadiusProgress(0.0f);
                this.f15344c.setOuterCircleRadiusProgress(0.0f);
                this.f15343b.setCurrentProgress(0.0f);
                this.f15354m = new AnimatorSet();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f15344c, (Property<CircleView, Float>) CircleView.f15307n, 0.1f, 1.0f);
                objectAnimatorOfFloat.setDuration(250L);
                DecelerateInterpolator decelerateInterpolator = f15339p;
                objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f15344c, (Property<CircleView, Float>) CircleView.f15306m, 0.1f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setStartDelay(200L);
                objectAnimatorOfFloat2.setInterpolator(decelerateInterpolator);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f15342a, (Property<ImageView, Float>) ImageView.SCALE_Y, 0.2f, 1.0f);
                objectAnimatorOfFloat3.setDuration(350L);
                objectAnimatorOfFloat3.setStartDelay(250L);
                OvershootInterpolator overshootInterpolator = f15341r;
                objectAnimatorOfFloat3.setInterpolator(overshootInterpolator);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f15342a, (Property<ImageView, Float>) ImageView.SCALE_X, 0.2f, 1.0f);
                objectAnimatorOfFloat4.setDuration(350L);
                objectAnimatorOfFloat4.setStartDelay(250L);
                objectAnimatorOfFloat4.setInterpolator(overshootInterpolator);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f15343b, (Property<DotsView, Float>) DotsView.f15320s, 0.0f, 1.0f);
                objectAnimatorOfFloat5.setDuration(900L);
                objectAnimatorOfFloat5.setStartDelay(50L);
                objectAnimatorOfFloat5.setInterpolator(f15340q);
                this.f15354m.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
                this.f15354m.addListener(new C4398a());
                this.f15354m.start();
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f15353l) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            boolean z11 = false;
            if (action == 1) {
                this.f15342a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f15339p);
                if (isPressed()) {
                    performClick();
                    setPressed(false);
                }
            } else if (action == 2) {
                float x11 = motionEvent.getX();
                float y11 = motionEvent.getY();
                if (x11 > 0.0f && x11 < getWidth() && y11 > 0.0f && y11 < getHeight()) {
                    z11 = true;
                }
                if (isPressed() != z11) {
                    setPressed(z11);
                }
            }
        } else {
            this.f15342a.animate().scaleX(0.7f).scaleY(0.7f).setDuration(150L).setInterpolator(f15339p);
            setPressed(true);
        }
        return true;
    }

    public void setAnimationScaleFactor(float f11) {
        this.f15351j = f11;
        m18434g();
    }

    public void setCircleEndColorRes(@ColorRes int i11) {
        this.f15349h = i11;
        this.f15344c.setEndColor(ContextCompat.m6900d(getContext(), i11));
    }

    public void setCircleStartColorRes(@ColorRes int i11) {
        this.f15348g = i11;
        this.f15344c.setStartColor(ContextCompat.m6900d(getContext(), i11));
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        this.f15353l = z11;
    }

    public void setIcon(int i11) {
        C20112a c20112aM18432e = m18432e(i11);
        this.f15345d = c20112aM18432e;
        setLikeDrawableRes(c20112aM18432e.m64510c());
        setUnlikeDrawableRes(this.f15345d.m64509b());
    }

    public void setIconSizeDp(int i11) {
        setIconSizePx((int) AbstractC20114c.m64512b(getContext(), i11));
    }

    public void setIconSizePx(int i11) {
        this.f15350i = i11;
        m18434g();
        this.f15356o = AbstractC20114c.m64515e(getContext(), this.f15356o, i11, i11);
        this.f15355n = AbstractC20114c.m64515e(getContext(), this.f15355n, i11, i11);
    }

    public void setLikeDrawable(Drawable drawable) {
        this.f15355n = drawable;
        if (this.f15350i != 0) {
            Context context = getContext();
            int i11 = this.f15350i;
            this.f15355n = AbstractC20114c.m64515e(context, drawable, i11, i11);
        }
    }

    public void setLikeDrawableRes(@DrawableRes int i11) {
        this.f15355n = ContextCompat.m6903g(getContext(), i11);
        if (this.f15350i != 0) {
            Context context = getContext();
            Drawable drawable = this.f15355n;
            int i12 = this.f15350i;
            this.f15355n = AbstractC20114c.m64515e(context, drawable, i12, i12);
        }
    }

    public void setLiked(Boolean bool) {
        if (bool.booleanValue()) {
            this.f15352k = true;
            this.f15342a.setImageDrawable(this.f15355n);
        } else {
            this.f15352k = false;
            this.f15342a.setImageDrawable(this.f15356o);
        }
    }

    public void setUnlikeDrawable(Drawable drawable) {
        this.f15356o = drawable;
        if (this.f15350i != 0) {
            Context context = getContext();
            int i11 = this.f15350i;
            this.f15356o = AbstractC20114c.m64515e(context, drawable, i11, i11);
        }
        this.f15342a.setImageDrawable(drawable);
    }

    public void setUnlikeDrawableRes(@DrawableRes int i11) {
        this.f15356o = ContextCompat.m6903g(getContext(), i11);
        if (this.f15350i != 0) {
            Context context = getContext();
            Drawable drawable = this.f15356o;
            int i12 = this.f15350i;
            this.f15356o = AbstractC20114c.m64515e(context, drawable, i12, i12);
        }
        this.f15342a.setImageDrawable(this.f15356o);
    }

    public void setOnLikeListener(InterfaceC20113b interfaceC20113b) {
    }
}
