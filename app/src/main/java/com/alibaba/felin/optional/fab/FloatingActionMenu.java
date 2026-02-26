package com.alibaba.felin.optional.fab;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import p549ra.AbstractC20711a;
import p549ra.AbstractC20715e;
import p549ra.AbstractC20716f;
import p549ra.AbstractC20717g;
import p549ra.AbstractC20721k;

/* loaded from: classes4.dex */
public class FloatingActionMenu extends ViewGroup {

    /* renamed from: A */
    public int f15648A;

    /* renamed from: B */
    public float f15649B;

    /* renamed from: C */
    public float f15650C;

    /* renamed from: D */
    public float f15651D;

    /* renamed from: E */
    public int f15652E;

    /* renamed from: F */
    public int f15653F;

    /* renamed from: G */
    public int f15654G;

    /* renamed from: H */
    public Drawable f15655H;

    /* renamed from: I */
    public int f15656I;

    /* renamed from: J */
    public Interpolator f15657J;

    /* renamed from: K */
    public Interpolator f15658K;

    /* renamed from: L */
    public boolean f15659L;

    /* renamed from: M */
    public boolean f15660M;

    /* renamed from: N */
    public int f15661N;

    /* renamed from: O */
    public int f15662O;

    /* renamed from: P */
    public int f15663P;

    /* renamed from: Q */
    public int f15664Q;

    /* renamed from: R */
    public boolean f15665R;

    /* renamed from: S */
    public ImageView f15666S;

    /* renamed from: V */
    public Animation f15667V;

    /* renamed from: W */
    public Animation f15668W;

    /* renamed from: a */
    public AnimatorSet f15669a;

    /* renamed from: b */
    public AnimatorSet f15670b;

    /* renamed from: c */
    public AnimatorSet f15671c;

    /* renamed from: c0 */
    public boolean f15672c0;

    /* renamed from: d */
    public int f15673d;

    /* renamed from: e */
    public FloatingActionButton f15674e;

    /* renamed from: f */
    public int f15675f;

    /* renamed from: g */
    public int f15676g;

    /* renamed from: h */
    public int f15677h;

    /* renamed from: i */
    public int f15678i;

    /* renamed from: j */
    public boolean f15679j;

    /* renamed from: k */
    public boolean f15680k;

    /* renamed from: k0 */
    public int f15681k0;

    /* renamed from: l */
    public Handler f15682l;

    /* renamed from: m */
    public int f15683m;

    /* renamed from: n */
    public int f15684n;

    /* renamed from: o */
    public int f15685o;

    /* renamed from: p */
    public int f15686p;

    /* renamed from: p0 */
    public ValueAnimator f15687p0;

    /* renamed from: q */
    public int f15688q;

    /* renamed from: q0 */
    public ValueAnimator f15689q0;

    /* renamed from: r */
    public int f15690r;

    /* renamed from: r0 */
    public int f15691r0;

    /* renamed from: s */
    public ColorStateList f15692s;

    /* renamed from: s0 */
    public int f15693s0;

    /* renamed from: t */
    public float f15694t;

    /* renamed from: t0 */
    public Context f15695t0;

    /* renamed from: u */
    public int f15696u;

    /* renamed from: u0 */
    public String f15697u0;

    /* renamed from: v */
    public boolean f15698v;

    /* renamed from: v0 */
    public boolean f15699v0;

    /* renamed from: w */
    public int f15700w;

    /* renamed from: w0 */
    public GestureDetector f15701w0;

    /* renamed from: x */
    public int f15702x;

    /* renamed from: y */
    public int f15703y;

    /* renamed from: z */
    public boolean f15704z;

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$a */
    public class C4436a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ int f15705a;

        /* renamed from: b */
        public final /* synthetic */ int f15706b;

        /* renamed from: c */
        public final /* synthetic */ int f15707c;

        public C4436a(int i11, int i12, int i13) {
            this.f15705a = i11;
            this.f15706b = i12;
            this.f15707c = i13;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f15705a, this.f15706b, this.f15707c));
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$b */
    public class C4437b implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public final /* synthetic */ int f15709a;

        /* renamed from: b */
        public final /* synthetic */ int f15710b;

        /* renamed from: c */
        public final /* synthetic */ int f15711c;

        public C4437b(int i11, int i12, int i13) {
            this.f15709a = i11;
            this.f15710b = i12;
            this.f15711c = i13;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            FloatingActionMenu.this.setBackgroundColor(Color.argb(((Integer) valueAnimator.getAnimatedValue()).intValue(), this.f15709a, this.f15710b, this.f15711c));
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$c */
    public class ViewOnClickListenerC4438c implements View.OnClickListener {
        public ViewOnClickListenerC4438c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.m18637v(floatingActionMenu.f15659L);
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$d */
    public class C4439d extends GestureDetector.SimpleOnGestureListener {
        public C4439d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            return FloatingActionMenu.this.f15672c0 && FloatingActionMenu.this.m18635t();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            FloatingActionMenu floatingActionMenu = FloatingActionMenu.this;
            floatingActionMenu.m18623h(floatingActionMenu.f15659L);
            return true;
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$e */
    public class RunnableC4440e implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ FloatingActionButton f15715a;

        /* renamed from: b */
        public final /* synthetic */ boolean f15716b;

        public RunnableC4440e(FloatingActionButton floatingActionButton, boolean z11) {
            this.f15715a = floatingActionButton;
            this.f15716b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatingActionMenu.this.m18635t()) {
                return;
            }
            if (this.f15715a != FloatingActionMenu.this.f15674e) {
                this.f15715a.m18593J(this.f15716b);
            }
            Label label = (Label) this.f15715a.getTag(AbstractC20717g.f61033h);
            if (label == null || !label.m18655r()) {
                return;
            }
            label.m18661x(this.f15716b);
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$f */
    public class RunnableC4441f implements Runnable {
        public RunnableC4441f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatingActionMenu.this.f15679j = true;
            FloatingActionMenu.m18620e(FloatingActionMenu.this);
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$g */
    public class RunnableC4442g implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ FloatingActionButton f15719a;

        /* renamed from: b */
        public final /* synthetic */ boolean f15720b;

        public RunnableC4442g(FloatingActionButton floatingActionButton, boolean z11) {
            this.f15719a = floatingActionButton;
            this.f15720b = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FloatingActionMenu.this.m18635t()) {
                if (this.f15719a != FloatingActionMenu.this.f15674e) {
                    this.f15719a.m18608v(this.f15720b);
                }
                Label label = (Label) this.f15719a.getTag(AbstractC20717g.f61033h);
                if (label == null || !label.m18655r()) {
                    return;
                }
                label.m18654q(this.f15720b);
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$h */
    public class RunnableC4443h implements Runnable {
        public RunnableC4443h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FloatingActionMenu.this.f15679j = false;
            FloatingActionMenu.m18620e(FloatingActionMenu.this);
        }
    }

    /* renamed from: com.alibaba.felin.optional.fab.FloatingActionMenu$i */
    public interface InterfaceC4444i {
    }

    public FloatingActionMenu(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15669a = new AnimatorSet();
        this.f15670b = new AnimatorSet();
        this.f15673d = AbstractC4448a.m18664a(getContext(), 0.0f);
        this.f15676g = AbstractC4448a.m18664a(getContext(), 0.0f);
        this.f15677h = AbstractC4448a.m18664a(getContext(), 0.0f);
        this.f15682l = new Handler();
        this.f15685o = AbstractC4448a.m18664a(getContext(), 4.0f);
        this.f15686p = AbstractC4448a.m18664a(getContext(), 8.0f);
        this.f15688q = AbstractC4448a.m18664a(getContext(), 4.0f);
        this.f15690r = AbstractC4448a.m18664a(getContext(), 8.0f);
        this.f15696u = AbstractC4448a.m18664a(getContext(), 3.0f);
        this.f15649B = 4.0f;
        this.f15650C = 1.0f;
        this.f15651D = 3.0f;
        this.f15659L = true;
        this.f15665R = true;
        this.f15701w0 = new GestureDetector(getContext(), new C4439d());
        m18630o(context, attributeSet);
    }

    /* renamed from: e */
    public static /* synthetic */ InterfaceC4444i m18620e(FloatingActionMenu floatingActionMenu) {
        floatingActionMenu.getClass();
        return null;
    }

    private void setLabelEllipsize(Label label) {
        int i11 = this.f15661N;
        if (i11 == 1) {
            label.setEllipsize(TextUtils.TruncateAt.START);
            return;
        }
        if (i11 == 2) {
            label.setEllipsize(TextUtils.TruncateAt.MIDDLE);
        } else if (i11 == 3) {
            label.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            if (i11 != 4) {
                return;
            }
            label.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams;
    }

    /* renamed from: f */
    public final void m18621f(FloatingActionButton floatingActionButton) {
        String labelText = floatingActionButton.getLabelText();
        if (TextUtils.isEmpty(labelText)) {
            return;
        }
        Label label = new Label(this.f15695t0);
        label.setClickable(true);
        label.setFab(floatingActionButton);
        label.setShowAnimation(AnimationUtils.loadAnimation(getContext(), this.f15683m));
        label.setHideAnimation(AnimationUtils.loadAnimation(getContext(), this.f15684n));
        if (this.f15664Q > 0) {
            label.setTextAppearance(getContext(), this.f15664Q);
            label.setShowShadow(false);
            label.setUsingStyle(true);
        } else {
            label.m18660w(this.f15700w, this.f15702x, this.f15703y);
            label.setShowShadow(this.f15698v);
            label.setCornerRadius(this.f15696u);
            if (this.f15661N > 0) {
                setLabelEllipsize(label);
            }
            label.setMaxLines(this.f15662O);
            label.m18662y();
            label.setTextSize(0, this.f15694t);
            label.setTextColor(this.f15692s);
            int shadowRadius = this.f15690r;
            int shadowRadius2 = this.f15685o;
            if (this.f15698v) {
                shadowRadius += floatingActionButton.getShadowRadius() + Math.abs(floatingActionButton.getShadowXOffset());
                shadowRadius2 += floatingActionButton.getShadowRadius() + Math.abs(floatingActionButton.getShadowYOffset());
            }
            label.setPadding(shadowRadius, shadowRadius2, this.f15690r, this.f15685o);
            if (this.f15662O < 0 || this.f15660M) {
                label.setSingleLine(this.f15660M);
            }
        }
        label.setText(labelText);
        label.setOnClickListener(floatingActionButton.getOnClickListener());
        addView(label);
        floatingActionButton.setTag(AbstractC20717g.f61033h, label);
    }

    /* renamed from: g */
    public final int m18622g(int i11) {
        double d11 = i11;
        return (int) ((0.03d * d11) + d11);
    }

    public int getAnimationDelayPerItem() {
        return this.f15656I;
    }

    public AnimatorSet getIconToggleAnimatorSet() {
        return this.f15671c;
    }

    public ImageView getImageToggle() {
        return this.f15666S;
    }

    public FloatingActionButton getMenuButton() {
        return this.f15674e;
    }

    public int getMenuButtonColorNormal() {
        return this.f15652E;
    }

    public int getMenuButtonColorPressed() {
        return this.f15653F;
    }

    public int getMenuButtonColorRipple() {
        return this.f15654G;
    }

    public String getMenuButtonLabelText() {
        return this.f15697u0;
    }

    public ImageView getMenuIconView() {
        return this.f15666S;
    }

    /* renamed from: h */
    public void m18623h(boolean z11) {
        if (m18635t()) {
            if (m18634s()) {
                this.f15689q0.start();
            }
            if (this.f15665R) {
                AnimatorSet animatorSet = this.f15671c;
                if (animatorSet != null) {
                    animatorSet.start();
                } else {
                    this.f15670b.start();
                    this.f15669a.cancel();
                }
            }
            this.f15680k = false;
            int i11 = 0;
            int i12 = 0;
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                    i11++;
                    this.f15682l.postDelayed(new RunnableC4442g((FloatingActionButton) childAt, z11), i12);
                    i12 += this.f15656I;
                }
            }
            this.f15682l.postDelayed(new RunnableC4443h(), (i11 + 1) * this.f15656I);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013 A[PHI: r3
  0x0013: PHI (r3v5 float) = (r3v1 float), (r3v7 float) binds: [B:14:0x001f, B:8:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18624i() {
        /*
            r8 = this;
            int r0 = r8.f15681k0
            r1 = 1124532224(0x43070000, float:135.0)
            r2 = -1022951424(0xffffffffc3070000, float:-135.0)
            if (r0 != 0) goto L16
            int r0 = r8.f15693s0
            if (r0 != 0) goto Lf
            r3 = -1022951424(0xffffffffc3070000, float:-135.0)
            goto L11
        Lf:
            r3 = 1124532224(0x43070000, float:135.0)
        L11:
            if (r0 != 0) goto L21
        L13:
            r1 = -1022951424(0xffffffffc3070000, float:-135.0)
            goto L21
        L16:
            int r0 = r8.f15693s0
            if (r0 != 0) goto L1d
            r3 = 1124532224(0x43070000, float:135.0)
            goto L1f
        L1d:
            r3 = -1022951424(0xffffffffc3070000, float:-135.0)
        L1f:
            if (r0 != 0) goto L13
        L21:
            android.widget.ImageView r0 = r8.f15666S
            r2 = 2
            float[] r4 = new float[r2]
            r5 = 0
            r4[r5] = r3
            r3 = 1
            r6 = 0
            r4[r3] = r6
            java.lang.String r7 = "rotation"
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r0, r7, r4)
            android.widget.ImageView r4 = r8.f15666S
            float[] r2 = new float[r2]
            r2[r5] = r6
            r2[r3] = r1
            android.animation.ObjectAnimator r1 = android.animation.ObjectAnimator.ofFloat(r4, r7, r2)
            android.animation.AnimatorSet r2 = r8.f15669a
            r2.play(r1)
            android.animation.AnimatorSet r1 = r8.f15670b
            r1.play(r0)
            android.animation.AnimatorSet r0 = r8.f15669a
            android.view.animation.Interpolator r1 = r8.f15657J
            r0.setInterpolator(r1)
            android.animation.AnimatorSet r0 = r8.f15670b
            android.view.animation.Interpolator r1 = r8.f15658K
            r0.setInterpolator(r1)
            android.animation.AnimatorSet r0 = r8.f15669a
            r1 = 300(0x12c, double:1.48E-321)
            r0.setDuration(r1)
            android.animation.AnimatorSet r0 = r8.f15670b
            r0.setDuration(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.felin.optional.fab.FloatingActionMenu.m18624i():void");
    }

    /* renamed from: j */
    public final void m18625j() {
        for (int i11 = 0; i11 < this.f15678i; i11++) {
            if (getChildAt(i11) != this.f15666S) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) getChildAt(i11);
                if (floatingActionButton.getTag(AbstractC20717g.f61033h) == null) {
                    m18621f(floatingActionButton);
                    FloatingActionButton floatingActionButton2 = this.f15674e;
                    if (floatingActionButton == floatingActionButton2) {
                        floatingActionButton2.setOnClickListener(new ViewOnClickListenerC4438c());
                    }
                }
            }
        }
    }

    /* renamed from: k */
    public final void m18626k() {
        FloatingActionButton floatingActionButton = new FloatingActionButton(getContext());
        this.f15674e = floatingActionButton;
        boolean z11 = this.f15704z;
        floatingActionButton.f15599b = z11;
        if (z11) {
            floatingActionButton.f15601d = AbstractC4448a.m18664a(getContext(), this.f15649B);
            this.f15674e.f15602e = AbstractC4448a.m18664a(getContext(), this.f15650C);
            this.f15674e.f15603f = AbstractC4448a.m18664a(getContext(), this.f15651D);
        }
        this.f15674e.m18589F(this.f15652E, this.f15653F, this.f15654G);
        FloatingActionButton floatingActionButton2 = this.f15674e;
        floatingActionButton2.f15600c = this.f15648A;
        floatingActionButton2.f15598a = this.f15663P;
        floatingActionButton2.m18594K();
        this.f15674e.setLabelText(this.f15697u0);
        ImageView imageView = new ImageView(getContext());
        this.f15666S = imageView;
        imageView.setImageDrawable(this.f15655H);
        addView(this.f15674e, super.generateDefaultLayoutParams());
        addView(this.f15666S);
        m18624i();
    }

    @Override // android.view.ViewGroup
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public ViewGroup.MarginLayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public ViewGroup.MarginLayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public ViewGroup.MarginLayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    /* renamed from: o */
    public final void m18630o(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC20721k.f61130N0, 0, 0);
        this.f15673d = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61142Q0, this.f15673d);
        this.f15676g = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61208f1, this.f15676g);
        int i11 = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61243m1, 0);
        this.f15693s0 = i11;
        this.f15683m = typedArrayObtainStyledAttributes.getResourceId(AbstractC20721k.f61247n1, i11 == 0 ? AbstractC20711a.f60974d : AbstractC20711a.f60973c);
        this.f15684n = typedArrayObtainStyledAttributes.getResourceId(AbstractC20721k.f61203e1, this.f15693s0 == 0 ? AbstractC20711a.f60976f : AbstractC20711a.f60975e);
        this.f15685o = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61238l1, this.f15685o);
        this.f15686p = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61233k1, this.f15686p);
        this.f15688q = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61223i1, this.f15688q);
        this.f15690r = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61228j1, this.f15690r);
        ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(AbstractC20721k.f61263r1);
        this.f15692s = colorStateList;
        if (colorStateList == null) {
            this.f15692s = ColorStateList.valueOf(-1);
        }
        this.f15694t = typedArrayObtainStyledAttributes.getDimension(AbstractC20721k.f61267s1, getResources().getDimension(AbstractC20715e.f61021n));
        this.f15696u = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61193c1, this.f15696u);
        this.f15698v = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61251o1, true);
        this.f15700w = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61178Z0, -13421773);
        this.f15702x = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61183a1, -12303292);
        this.f15703y = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61188b1, 1728053247);
        this.f15704z = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61291y1, true);
        this.f15648A = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61275u1, 1711276032);
        this.f15649B = typedArrayObtainStyledAttributes.getDimension(AbstractC20721k.f61279v1, this.f15649B);
        this.f15650C = typedArrayObtainStyledAttributes.getDimension(AbstractC20721k.f61283w1, this.f15650C);
        this.f15651D = typedArrayObtainStyledAttributes.getDimension(AbstractC20721k.f61287x1, this.f15651D);
        this.f15652E = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61146R0, -2473162);
        this.f15653F = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61150S0, -1617853);
        this.f15654G = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61154T0, -1711276033);
        this.f15656I = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61134O0, 50);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC20721k.f61174Y0);
        this.f15655H = drawable;
        if (drawable == null) {
            this.f15655H = getResources().getDrawable(AbstractC20716f.f61022a);
        }
        this.f15660M = typedArrayObtainStyledAttributes.getBoolean(AbstractC20721k.f61255p1, false);
        this.f15661N = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61198d1, 0);
        this.f15662O = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61213g1, -1);
        this.f15663P = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61170X0, 0);
        this.f15664Q = typedArrayObtainStyledAttributes.getResourceId(AbstractC20721k.f61259q1, 0);
        this.f15681k0 = typedArrayObtainStyledAttributes.getInt(AbstractC20721k.f61271t1, 0);
        this.f15691r0 = typedArrayObtainStyledAttributes.getColor(AbstractC20721k.f61138P0, 0);
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC20721k.f61162V0)) {
            this.f15699v0 = true;
            this.f15697u0 = typedArrayObtainStyledAttributes.getString(AbstractC20721k.f61162V0);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC20721k.f61218h1)) {
            m18633r(typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC20721k.f61218h1, 0));
        }
        this.f15657J = new OvershootInterpolator();
        this.f15658K = new AnticipateInterpolator();
        this.f15695t0 = new ContextThemeWrapper(getContext(), this.f15664Q);
        m18631p();
        m18626k();
        m18632q(typedArrayObtainStyledAttributes);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        bringChildToFront(this.f15674e);
        bringChildToFront(this.f15666S);
        this.f15678i = getChildCount();
        m18625j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int paddingRight = this.f15693s0 == 0 ? ((i13 - i11) - (this.f15675f / 2)) - getPaddingRight() : (this.f15675f / 2) + getPaddingLeft();
        boolean z12 = this.f15681k0 == 0;
        int measuredHeight = z12 ? ((i14 - i12) - this.f15674e.getMeasuredHeight()) - getPaddingBottom() : getPaddingTop();
        int measuredWidth = paddingRight - (this.f15674e.getMeasuredWidth() / 2);
        FloatingActionButton floatingActionButton = this.f15674e;
        floatingActionButton.layout(measuredWidth, measuredHeight, floatingActionButton.getMeasuredWidth() + measuredWidth, this.f15674e.getMeasuredHeight() + measuredHeight);
        int measuredWidth2 = paddingRight - (this.f15666S.getMeasuredWidth() / 2);
        int measuredHeight2 = ((this.f15674e.getMeasuredHeight() / 2) + measuredHeight) - (this.f15666S.getMeasuredHeight() / 2);
        ImageView imageView = this.f15666S;
        imageView.layout(measuredWidth2, measuredHeight2, imageView.getMeasuredWidth() + measuredWidth2, this.f15666S.getMeasuredHeight() + measuredHeight2);
        if (z12) {
            measuredHeight = measuredHeight + this.f15674e.getMeasuredHeight() + this.f15673d;
        }
        for (int i15 = this.f15678i - 1; i15 >= 0; i15--) {
            View childAt = getChildAt(i15);
            if (childAt != this.f15666S) {
                FloatingActionButton floatingActionButton2 = (FloatingActionButton) childAt;
                if (floatingActionButton2.getVisibility() != 8) {
                    int measuredWidth3 = paddingRight - (floatingActionButton2.getMeasuredWidth() / 2);
                    if (z12) {
                        measuredHeight = (measuredHeight - floatingActionButton2.getMeasuredHeight()) - this.f15673d;
                    }
                    if (floatingActionButton2 != this.f15674e) {
                        floatingActionButton2.layout(measuredWidth3, measuredHeight, floatingActionButton2.getMeasuredWidth() + measuredWidth3, floatingActionButton2.getMeasuredHeight() + measuredHeight);
                        if (!this.f15680k) {
                            floatingActionButton2.m18608v(false);
                        }
                    }
                    View view = (View) floatingActionButton2.getTag(AbstractC20717g.f61033h);
                    if (view != null) {
                        int measuredWidth4 = ((this.f15699v0 ? this.f15675f : floatingActionButton2.getMeasuredWidth()) / 2) + this.f15676g;
                        int i16 = this.f15693s0;
                        int i17 = i16 == 0 ? paddingRight - measuredWidth4 : measuredWidth4 + paddingRight;
                        int measuredWidth5 = i16 == 0 ? i17 - view.getMeasuredWidth() : view.getMeasuredWidth() + i17;
                        int i18 = this.f15693s0;
                        int i19 = i18 == 0 ? measuredWidth5 : i17;
                        if (i18 != 0) {
                            i17 = measuredWidth5;
                        }
                        int measuredHeight3 = (measuredHeight - this.f15677h) + ((floatingActionButton2.getMeasuredHeight() - view.getMeasuredHeight()) / 2);
                        view.layout(i19, measuredHeight3, i17, view.getMeasuredHeight() + measuredHeight3);
                        if (!this.f15680k) {
                            view.setVisibility(4);
                        }
                    }
                    measuredHeight = z12 ? measuredHeight - this.f15673d : measuredHeight + childAt.getMeasuredHeight() + this.f15673d;
                }
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int i13 = 0;
        this.f15675f = 0;
        measureChildWithMargins(this.f15666S, i11, 0, i12, 0);
        for (int i14 = 0; i14 < this.f15678i; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8 && childAt != this.f15666S) {
                measureChildWithMargins(childAt, i11, 0, i12, 0);
                this.f15675f = Math.max(this.f15675f, childAt.getMeasuredWidth());
            }
        }
        int iMax = 0;
        int measuredHeight = 0;
        while (true) {
            if (i13 >= this.f15678i) {
                break;
            }
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && childAt2 != this.f15666S) {
                int measuredWidth = childAt2.getMeasuredWidth();
                measuredHeight += childAt2.getMeasuredHeight();
                Label label = (Label) childAt2.getTag(AbstractC20717g.f61033h);
                if (label != null) {
                    int measuredWidth2 = (this.f15675f - childAt2.getMeasuredWidth()) / (this.f15699v0 ? 1 : 2);
                    measureChildWithMargins(label, i11, childAt2.getMeasuredWidth() + label.m18651n() + this.f15676g + measuredWidth2, i12, 0);
                    iMax = Math.max(iMax, measuredWidth + label.getMeasuredWidth() + measuredWidth2);
                }
            }
            i13++;
        }
        int iMax2 = Math.max(this.f15675f, iMax + this.f15676g) + getPaddingLeft() + getPaddingRight();
        int iM18622g = m18622g(measuredHeight + (this.f15673d * (this.f15678i - 1)) + getPaddingTop() + getPaddingBottom());
        if (getLayoutParams().width == -1) {
            iMax2 = View.getDefaultSize(getSuggestedMinimumWidth(), i11);
        }
        if (getLayoutParams().height == -1) {
            iM18622g = View.getDefaultSize(getSuggestedMinimumHeight(), i12);
        }
        setMeasuredDimension(iMax2, iM18622g);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return this.f15672c0 ? this.f15701w0.onTouchEvent(motionEvent) : super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public final void m18631p() {
        int iAlpha = Color.alpha(this.f15691r0);
        int iRed = Color.red(this.f15691r0);
        int iGreen = Color.green(this.f15691r0);
        int iBlue = Color.blue(this.f15691r0);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, iAlpha);
        this.f15687p0 = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(300L);
        this.f15687p0.addUpdateListener(new C4436a(iRed, iGreen, iBlue));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iAlpha, 0);
        this.f15689q0 = valueAnimatorOfInt2;
        valueAnimatorOfInt2.setDuration(300L);
        this.f15689q0.addUpdateListener(new C4437b(iRed, iGreen, iBlue));
    }

    /* renamed from: q */
    public final void m18632q(TypedArray typedArray) {
        setMenuButtonShowAnimation(AnimationUtils.loadAnimation(getContext(), typedArray.getResourceId(AbstractC20721k.f61166W0, AbstractC20711a.f60972b)));
        setMenuButtonHideAnimation(AnimationUtils.loadAnimation(getContext(), typedArray.getResourceId(AbstractC20721k.f61158U0, AbstractC20711a.f60971a)));
    }

    /* renamed from: r */
    public final void m18633r(int i11) {
        this.f15685o = i11;
        this.f15686p = i11;
        this.f15688q = i11;
        this.f15690r = i11;
    }

    /* renamed from: s */
    public final boolean m18634s() {
        return this.f15691r0 != 0;
    }

    public void setAnimated(boolean z11) {
        this.f15659L = z11;
        this.f15669a.setDuration(z11 ? 300L : 0L);
        this.f15670b.setDuration(z11 ? 300L : 0L);
    }

    public void setAnimationDelayPerItem(int i11) {
        this.f15656I = i11;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
        super.setBackgroundColor(i11);
        this.f15691r0 = i11;
        m18631p();
    }

    public void setClosedOnTouchOutside(boolean z11) {
        this.f15672c0 = z11;
    }

    public void setIconAnimated(boolean z11) {
        this.f15665R = z11;
    }

    public void setIconAnimationCloseInterpolator(Interpolator interpolator) {
        this.f15670b.setInterpolator(interpolator);
    }

    public void setIconAnimationInterpolator(Interpolator interpolator) {
        this.f15669a.setInterpolator(interpolator);
        this.f15670b.setInterpolator(interpolator);
    }

    public void setIconAnimationOpenInterpolator(Interpolator interpolator) {
        this.f15669a.setInterpolator(interpolator);
    }

    public void setIconToggleAnimatorSet(AnimatorSet animatorSet) {
        this.f15671c = animatorSet;
    }

    public void setMenuButtonColorNormal(int i11) {
        this.f15652E = i11;
        this.f15674e.setColorNormal(i11);
    }

    public void setMenuButtonColorNormalResId(int i11) {
        this.f15652E = getResources().getColor(i11);
        this.f15674e.setColorNormalResId(i11);
    }

    public void setMenuButtonColorPressed(int i11) {
        this.f15653F = i11;
        this.f15674e.setColorPressed(i11);
    }

    public void setMenuButtonColorPressedResId(int i11) {
        this.f15653F = getResources().getColor(i11);
        this.f15674e.setColorPressedResId(i11);
    }

    public void setMenuButtonColorRipple(int i11) {
        this.f15654G = i11;
        this.f15674e.setColorRipple(i11);
    }

    public void setMenuButtonColorRippleResId(int i11) {
        this.f15654G = getResources().getColor(i11);
        this.f15674e.setColorRippleResId(i11);
    }

    public void setMenuButtonHideAnimation(Animation animation) {
        this.f15668W = animation;
        this.f15674e.setHideAnimation(animation);
    }

    public void setMenuButtonLabelText(String str) {
        this.f15674e.setLabelText(str);
    }

    public void setMenuButtonShowAnimation(Animation animation) {
        this.f15667V = animation;
        this.f15674e.setShowAnimation(animation);
    }

    public void setOnMenuButtonClickListener(View.OnClickListener onClickListener) {
        this.f15674e.setOnClickListener(onClickListener);
    }

    public void setOnMenuToggleListener(InterfaceC4444i interfaceC4444i) {
    }

    /* renamed from: t */
    public boolean m18635t() {
        return this.f15679j;
    }

    /* renamed from: u */
    public void m18636u(boolean z11) {
        if (m18635t()) {
            return;
        }
        if (m18634s()) {
            this.f15687p0.start();
        }
        if (this.f15665R) {
            AnimatorSet animatorSet = this.f15671c;
            if (animatorSet != null) {
                animatorSet.start();
            } else {
                this.f15670b.cancel();
                this.f15669a.start();
            }
        }
        this.f15680k = true;
        int i11 = 0;
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if ((childAt instanceof FloatingActionButton) && childAt.getVisibility() != 8) {
                i11++;
                this.f15682l.postDelayed(new RunnableC4440e((FloatingActionButton) childAt, z11), i12);
                i12 += this.f15656I;
            }
        }
        this.f15682l.postDelayed(new RunnableC4441f(), (i11 + 1) * this.f15656I);
    }

    /* renamed from: v */
    public void m18637v(boolean z11) {
        if (m18635t()) {
            m18623h(z11);
        } else {
            m18636u(z11);
        }
    }
}
