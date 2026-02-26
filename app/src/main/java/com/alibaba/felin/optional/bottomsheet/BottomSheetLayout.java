package com.alibaba.felin.optional.bottomsheet;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCExtension;
import p549ra.AbstractC20713c;
import p549ra.AbstractC20715e;
import sa.AbstractC21484a;
import sa.InterfaceC21485b;
import sa.InterfaceC21486c;

/* loaded from: classes4.dex */
public class BottomSheetLayout extends FrameLayout {

    /* renamed from: E */
    public static final Property f15387E = new C4405a(Float.class, "sheetTranslation");

    /* renamed from: A */
    public float f15388A;

    /* renamed from: B */
    public float f15389B;

    /* renamed from: C */
    public float f15390C;

    /* renamed from: D */
    public State f15391D;

    /* renamed from: a */
    public Runnable f15392a;

    /* renamed from: b */
    public Rect f15393b;

    /* renamed from: c */
    public State f15394c;

    /* renamed from: d */
    public boolean f15395d;

    /* renamed from: e */
    public Interpolator f15396e;

    /* renamed from: f */
    public boolean f15397f;

    /* renamed from: g */
    public boolean f15398g;

    /* renamed from: h */
    public float f15399h;

    /* renamed from: i */
    public VelocityTracker f15400i;

    /* renamed from: j */
    public float f15401j;

    /* renamed from: k */
    public float f15402k;

    /* renamed from: l */
    public InterfaceC21486c f15403l;

    /* renamed from: m */
    public InterfaceC21486c f15404m;

    /* renamed from: n */
    public boolean f15405n;

    /* renamed from: o */
    public boolean f15406o;

    /* renamed from: p */
    public Animator f15407p;

    /* renamed from: q */
    public View.OnLayoutChangeListener f15408q;

    /* renamed from: r */
    public View f15409r;

    /* renamed from: s */
    public boolean f15410s;

    /* renamed from: t */
    public boolean f15411t;

    /* renamed from: u */
    public float f15412u;

    /* renamed from: v */
    public int f15413v;

    /* renamed from: w */
    public boolean f15414w;

    /* renamed from: x */
    public int f15415x;

    /* renamed from: y */
    public int f15416y;

    /* renamed from: z */
    public int f15417z;

    public enum State {
        HIDDEN,
        PREPARING,
        PEEKED,
        EXPANDED
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$a */
    public static class C4405a extends Property {
        public C4405a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(BottomSheetLayout bottomSheetLayout) {
            return Float.valueOf(bottomSheetLayout.f15399h);
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(BottomSheetLayout bottomSheetLayout, Float f11) {
            bottomSheetLayout.setSheetTranslation(f11.floatValue());
        }
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$b */
    public class C4406b extends C4409e {
        public C4406b() {
            super(BottomSheetLayout.this, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f15422a) {
                return;
            }
            BottomSheetLayout.this.f15407p = null;
        }
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$c */
    public class C4407c extends C4409e {
        public C4407c() {
            super(BottomSheetLayout.this, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f15422a) {
                return;
            }
            BottomSheetLayout.this.f15407p = null;
        }
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$d */
    public class C4408d extends C4409e {

        /* renamed from: c */
        public final /* synthetic */ View f15420c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4408d(View view) {
            super(BottomSheetLayout.this, null);
            this.f15420c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f15422a) {
                return;
            }
            BottomSheetLayout.this.f15407p = null;
            BottomSheetLayout.this.setState(State.HIDDEN);
            BottomSheetLayout.this.setSheetLayerTypeIfEnabled(0);
            BottomSheetLayout.this.removeView(this.f15420c);
            BottomSheetLayout.m18455c(BottomSheetLayout.this);
            BottomSheetLayout.this.f15404m = null;
            BottomSheetLayout.m18456d(BottomSheetLayout.this, null);
            if (BottomSheetLayout.this.f15392a != null) {
                BottomSheetLayout.this.f15392a.run();
                BottomSheetLayout.this.f15392a = null;
            }
        }
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$e */
    public class C4409e extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f15422a;

        public C4409e() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f15422a = true;
        }

        public /* synthetic */ C4409e(BottomSheetLayout bottomSheetLayout, C4405a c4405a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$f */
    public class C4410f extends AbstractC21484a {
        public C4410f() {
        }

        @Override // sa.InterfaceC21486c
        /* renamed from: a */
        public void mo18478a(float f11, float f12, float f13, BottomSheetLayout bottomSheetLayout, View view) {
        }

        public /* synthetic */ C4410f(BottomSheetLayout bottomSheetLayout, C4405a c4405a) {
            this();
        }
    }

    /* renamed from: com.alibaba.felin.optional.bottomsheet.BottomSheetLayout$g */
    public interface InterfaceC4411g {
    }

    public BottomSheetLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC21485b m18455c(BottomSheetLayout bottomSheetLayout) {
        bottomSheetLayout.getClass();
        return null;
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC21485b m18456d(BottomSheetLayout bottomSheetLayout, InterfaceC21485b interfaceC21485b) {
        bottomSheetLayout.getClass();
        return interfaceC21485b;
    }

    private float getDefaultPeekTranslation() {
        if (m18469q()) {
            return getHeight() * (this.f15414w ? 0.8f : 0.6f);
        }
        return getSheetView().getHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSheetLayerTypeIfEnabled(int i11) {
        if (this.f15406o) {
            ViewCompat.m7228Q0(getSheetView(), i11, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSheetTranslation(float f11) {
        this.f15399h = f11;
        this.f15393b.set(0, 0, getWidth(), (int) (getHeight() - Math.ceil(f11)));
        ViewCompat.m7246Z0(getSheetView(), getHeight() - f11);
        m18475w(f11);
        if (this.f15405n) {
            float fM18468p = m18468p(f11);
            ViewCompat.m7204E0(this.f15409r, fM18468p);
            this.f15409r.setVisibility(fM18468p <= 0.0f ? 4 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.f15394c = state;
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (getChildCount() > 0) {
            throw new IllegalArgumentException("You may not declare more then one child of bottom sheet. The sheet view must be added dynamically with showWithSheetView()");
        }
        setContentView(view);
    }

    public View getContentView() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    public boolean getInterceptContentTouch() {
        return this.f15410s;
    }

    public float getMaxSheetTranslation() {
        return m18469q() ? getHeight() - getPaddingTop() : getSheetView().getHeight();
    }

    public boolean getPeekOnDismiss() {
        return this.f15395d;
    }

    public float getPeekSheetTranslation() {
        float f11 = this.f15412u;
        return f11 == 0.0f ? getDefaultPeekTranslation() : f11;
    }

    public View getSheetView() {
        if (getChildCount() > 2) {
            return getChildAt(2);
        }
        return null;
    }

    public State getState() {
        return this.f15394c;
    }

    /* renamed from: k */
    public final boolean m18463k(View view, float f11, float f12) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View childAt = viewGroup.getChildAt(i11);
                int left = childAt.getLeft();
                int top = childAt.getTop();
                int right = childAt.getRight();
                int bottom = childAt.getBottom();
                float f13 = left;
                if (f11 > f13 && f11 < right && f12 > top && f12 < bottom && m18463k(childAt, f11 - f13, f12 - top)) {
                    return true;
                }
            }
        }
        return ViewCompat.m7265g(view, -1);
    }

    /* renamed from: l */
    public final void m18464l() {
        Animator animator = this.f15407p;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: m */
    public void m18465m() {
        m18466n(null);
    }

    /* renamed from: n */
    public final void m18466n(Runnable runnable) {
        if (this.f15394c == State.HIDDEN) {
            this.f15392a = null;
            return;
        }
        this.f15392a = runnable;
        View sheetView = getSheetView();
        sheetView.removeOnLayoutChangeListener(this.f15408q);
        m18464l();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<BottomSheetLayout, Float>) f15387E, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f15396e);
        objectAnimatorOfFloat.addListener(new C4408d(sheetView));
        objectAnimatorOfFloat.start();
        this.f15407p = objectAnimatorOfFloat;
        this.f15416y = 0;
        this.f15417z = this.f15413v;
    }

    /* renamed from: o */
    public void m18467o() {
        m18464l();
        setSheetLayerTypeIfEnabled(0);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<BottomSheetLayout, Float>) f15387E, Math.min(getHeight(), getSheetView().getHeight()));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f15396e);
        objectAnimatorOfFloat.addListener(new C4406b());
        objectAnimatorOfFloat.start();
        this.f15407p = objectAnimatorOfFloat;
        setState(State.EXPANDED);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15400i = VelocityTracker.obtain();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f15400i.clear();
        m18464l();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z11 = motionEvent.getActionMasked() == 0;
        if (z11) {
            this.f15411t = false;
        }
        if (this.f15410s || (motionEvent.getY() > getHeight() - this.f15399h && m18473u(motionEvent.getX()))) {
            this.f15411t = z11 && m18472t();
        } else {
            this.f15411t = false;
        }
        return this.f15411t;
    }

    @Override // android.view.View
    public boolean onKeyPreIme(int i11, KeyEvent keyEvent) {
        if (i11 == 4 && m18472t()) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                if (keyDispatcherState != null) {
                    keyDispatcherState.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.handleUpEvent(keyEvent);
                }
                if (m18472t() && keyEvent.isTracking() && !keyEvent.isCanceled()) {
                    if (this.f15394c == State.EXPANDED && this.f15395d) {
                        m18474v();
                    } else {
                        m18465m();
                    }
                    return true;
                }
            }
        }
        return super.onKeyPreIme(i11, keyEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        this.f15393b.set(0, 0, getWidth(), (int) (getHeight() - Math.ceil(this.f15399h)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!m18472t() || m18471s()) {
            return false;
        }
        if (!this.f15411t) {
            return onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.f15397f = false;
            this.f15398g = false;
            this.f15388A = motionEvent.getY();
            this.f15389B = motionEvent.getX();
            this.f15390C = this.f15399h;
            this.f15391D = this.f15394c;
            this.f15400i.clear();
        }
        this.f15400i.addMovement(motionEvent);
        float maxSheetTranslation = getMaxSheetTranslation();
        float peekSheetTranslation = getPeekSheetTranslation();
        float y11 = this.f15388A - motionEvent.getY();
        float x11 = this.f15389B - motionEvent.getX();
        if (!this.f15397f && !this.f15398g) {
            this.f15397f = Math.abs(y11) > this.f15402k;
            this.f15398g = Math.abs(x11) > this.f15402k;
            if (this.f15397f) {
                if (this.f15394c == State.PEEKED) {
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.offsetLocation(0.0f, this.f15399h - getHeight());
                    motionEventObtain.setAction(3);
                    getSheetView().dispatchTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                }
                this.f15398g = false;
                this.f15388A = motionEvent.getY();
                this.f15389B = motionEvent.getX();
                y11 = 0.0f;
            }
        }
        float fMin = this.f15390C + y11;
        if (this.f15397f) {
            boolean z11 = y11 < 0.0f;
            boolean zM18463k = m18463k(getSheetView(), motionEvent.getX(), motionEvent.getY() + (this.f15399h - getHeight()));
            State state = this.f15394c;
            State state2 = State.EXPANDED;
            if (state == state2 && z11 && !zM18463k) {
                this.f15388A = motionEvent.getY();
                this.f15390C = this.f15399h;
                this.f15400i.clear();
                setState(State.PEEKED);
                setSheetLayerTypeIfEnabled(2);
                fMin = this.f15399h;
                MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                motionEventObtain2.setAction(3);
                getSheetView().dispatchTouchEvent(motionEventObtain2);
                motionEventObtain2.recycle();
            }
            if (this.f15394c == State.PEEKED && fMin > maxSheetTranslation) {
                setSheetTranslation(maxSheetTranslation);
                fMin = Math.min(maxSheetTranslation, fMin);
                MotionEvent motionEventObtain3 = MotionEvent.obtain(motionEvent);
                motionEventObtain3.setAction(0);
                getSheetView().dispatchTouchEvent(motionEventObtain3);
                motionEventObtain3.recycle();
                setState(state2);
                setSheetLayerTypeIfEnabled(0);
            }
            if (this.f15394c == state2) {
                motionEvent.offsetLocation(0.0f, this.f15399h - getHeight());
                getSheetView().dispatchTouchEvent(motionEvent);
            } else {
                if (fMin < peekSheetTranslation) {
                    fMin = peekSheetTranslation - ((peekSheetTranslation - fMin) / 4.0f);
                }
                setSheetTranslation(fMin);
                if (motionEvent.getAction() == 3) {
                    if (this.f15391D == state2) {
                        m18467o();
                    } else {
                        m18474v();
                    }
                }
                if (motionEvent.getAction() == 1) {
                    if (fMin < peekSheetTranslation) {
                        m18465m();
                    } else {
                        this.f15400i.computeCurrentVelocity(1000);
                        float yVelocity = this.f15400i.getYVelocity();
                        if (Math.abs(yVelocity) < this.f15401j) {
                            if (this.f15399h > getHeight() / 2) {
                                m18467o();
                            } else {
                                m18474v();
                            }
                        } else if (yVelocity < 0.0f) {
                            m18467o();
                        } else {
                            m18474v();
                        }
                    }
                }
            }
        } else {
            boolean z12 = motionEvent.getY() < ((float) getHeight()) - this.f15399h || !m18473u(motionEvent.getX());
            if (motionEvent.getAction() == 1 && z12 && this.f15410s) {
                m18465m();
                return true;
            }
            motionEvent.offsetLocation(this.f15414w ? ViewCompat.m7237V(this) - this.f15416y : 0.0f, this.f15399h - getHeight());
            getSheetView().dispatchTouchEvent(motionEvent);
        }
        return true;
    }

    /* renamed from: p */
    public final float m18468p(float f11) {
        InterfaceC21486c interfaceC21486c = this.f15404m;
        if (interfaceC21486c != null) {
            return interfaceC21486c.mo68967b(f11, getMaxSheetTranslation(), getPeekSheetTranslation(), this, getContentView());
        }
        InterfaceC21486c interfaceC21486c2 = this.f15403l;
        if (interfaceC21486c2 != null) {
            return interfaceC21486c2.mo68967b(f11, getMaxSheetTranslation(), getPeekSheetTranslation(), this, getContentView());
        }
        return 0.0f;
    }

    /* renamed from: q */
    public final boolean m18469q() {
        return getSheetView() == null || getSheetView().getHeight() == getHeight();
    }

    /* renamed from: r */
    public final void m18470r() {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f15401j = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15402k = viewConfiguration.getScaledTouchSlop();
        View view = new View(getContext());
        this.f15409r = view;
        view.setBackgroundColor(UCExtension.EXTEND_INPUT_TYPE_MASK);
        this.f15409r.setAlpha(0.0f);
        this.f15409r.setVisibility(4);
        this.f15412u = 0.0f;
        setFocusableInTouchMode(true);
        Point point = new Point();
        ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getSize(point);
        int i11 = point.x;
        this.f15413v = i11;
        this.f15417z = i11;
        if (this.f15415x == 0 && this.f15414w) {
            this.f15415x = (i11 * 2) / 3;
        }
    }

    /* renamed from: s */
    public final boolean m18471s() {
        return this.f15407p != null;
    }

    public void setContentView(View view) {
        super.addView(view, -1, generateDefaultLayoutParams());
        super.addView(this.f15409r, -1, generateDefaultLayoutParams());
    }

    public void setDefaultViewTransformer(InterfaceC21486c interfaceC21486c) {
        this.f15403l = interfaceC21486c;
    }

    public void setInterceptContentTouch(boolean z11) {
        this.f15410s = z11;
    }

    public void setOnSheetStateChangeListener(InterfaceC4411g interfaceC4411g) {
    }

    public void setPeekOnDismiss(boolean z11) {
        this.f15395d = z11;
    }

    public void setPeekSheetTranslation(float f11) {
        this.f15412u = f11;
    }

    public void setShouldDimContentView(boolean z11) {
        this.f15405n = z11;
    }

    public void setUseHardwareLayerWhileAnimating(boolean z11) {
        this.f15406o = z11;
    }

    /* renamed from: t */
    public boolean m18472t() {
        return this.f15394c != State.HIDDEN;
    }

    /* renamed from: u */
    public final boolean m18473u(float f11) {
        if (this.f15414w) {
            return f11 >= ((float) this.f15416y) && f11 <= ((float) this.f15417z);
        }
        return true;
    }

    /* renamed from: v */
    public void m18474v() {
        m18464l();
        setSheetLayerTypeIfEnabled(2);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, (Property<BottomSheetLayout, Float>) f15387E, getPeekSheetTranslation());
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.setInterpolator(this.f15396e);
        objectAnimatorOfFloat.addListener(new C4407c());
        objectAnimatorOfFloat.start();
        this.f15407p = objectAnimatorOfFloat;
        setState(State.PEEKED);
    }

    /* renamed from: w */
    public final void m18475w(float f11) {
        InterfaceC21486c interfaceC21486c = this.f15404m;
        if (interfaceC21486c != null) {
            interfaceC21486c.mo18478a(f11, getMaxSheetTranslation(), getPeekSheetTranslation(), this, getContentView());
            return;
        }
        InterfaceC21486c interfaceC21486c2 = this.f15403l;
        if (interfaceC21486c2 != null) {
            interfaceC21486c2.mo18478a(f11, getMaxSheetTranslation(), getPeekSheetTranslation(), this, getContentView());
        }
    }

    public BottomSheetLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f15393b = new Rect();
        this.f15394c = State.HIDDEN;
        this.f15395d = false;
        this.f15396e = new DecelerateInterpolator(1.6f);
        this.f15403l = new C4410f(this, null);
        this.f15405n = true;
        this.f15406o = true;
        this.f15410s = true;
        this.f15413v = 0;
        this.f15414w = getResources().getBoolean(AbstractC20713c.f61004a);
        this.f15415x = getResources().getDimensionPixelSize(AbstractC20715e.f61008a);
        this.f15416y = 0;
        this.f15417z = 0;
        m18470r();
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11) {
        addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        addView(view);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, int i12) {
        addView(view);
    }
}
