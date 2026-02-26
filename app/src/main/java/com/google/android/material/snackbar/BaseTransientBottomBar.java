package com.google.android.material.snackbar;

import a20.AbstractC0078i;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C1665a;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10948f0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.snackbar.C11053a;
import com.p125uc.webview.export.extension.UCCore;
import d20.AbstractC13952c;
import i20.InterfaceC15295a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17641i;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.AbstractC18834a;
import p007a3.C0105y;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;

/* loaded from: classes5.dex */
public abstract class BaseTransientBottomBar {

    /* renamed from: a */
    public final int f34262a;

    /* renamed from: b */
    public final int f34263b;

    /* renamed from: c */
    public final int f34264c;

    /* renamed from: d */
    public final TimeInterpolator f34265d;

    /* renamed from: e */
    public final TimeInterpolator f34266e;

    /* renamed from: f */
    public final TimeInterpolator f34267f;

    /* renamed from: g */
    public final ViewGroup f34268g;

    /* renamed from: h */
    public final Context f34269h;

    /* renamed from: i */
    public final C11052r f34270i;

    /* renamed from: j */
    public final InterfaceC15295a f34271j;

    /* renamed from: k */
    public int f34272k;

    /* renamed from: l */
    public boolean f34273l;

    /* renamed from: o */
    public int f34276o;

    /* renamed from: p */
    public int f34277p;

    /* renamed from: q */
    public int f34278q;

    /* renamed from: r */
    public int f34279r;

    /* renamed from: s */
    public int f34280s;

    /* renamed from: t */
    public int f34281t;

    /* renamed from: u */
    public boolean f34282u;

    /* renamed from: v */
    public List f34283v;

    /* renamed from: w */
    public Behavior f34284w;

    /* renamed from: x */
    public final AccessibilityManager f34285x;

    /* renamed from: z */
    public static final TimeInterpolator f34261z = AbstractC18834a.f54914b;

    /* renamed from: A */
    public static final TimeInterpolator f34255A = AbstractC18834a.f54913a;

    /* renamed from: B */
    public static final TimeInterpolator f34256B = AbstractC18834a.f54916d;

    /* renamed from: D */
    public static final boolean f34258D = false;

    /* renamed from: E */
    public static final int[] f34259E = {AbstractC17635c.f50865d0};

    /* renamed from: F */
    public static final String f34260F = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: C */
    public static final Handler f34257C = new Handler(Looper.getMainLooper(), new C11042h());

    /* renamed from: m */
    public boolean f34274m = false;

    /* renamed from: n */
    public final Runnable f34275n = new RunnableC11043i();

    /* renamed from: y */
    public C11053a.b f34286y = new C11046l();

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface AnimationMode {
    }

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: l */
        public final C11051q f34287l = new C11051q(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* renamed from: J */
        public boolean mo38037J(View view) {
            return this.f34287l.m39831a(view);
        }

        /* renamed from: U */
        public final void m39828U(BaseTransientBottomBar baseTransientBottomBar) {
            this.f34287l.m39833c(baseTransientBottomBar);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: o */
        public boolean mo6543o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f34287l.m39832b(coordinatorLayout, view, motionEvent);
            return super.mo6543o(coordinatorLayout, view, motionEvent);
        }
    }

    @IntRange
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Duration {
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$a */
    public class C11035a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f34288a;

        public C11035a(int i11) {
            this.f34288a = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m39806P(this.f34288a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$b */
    public class C11036b implements ValueAnimator.AnimatorUpdateListener {
        public C11036b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            BaseTransientBottomBar.this.f34270i.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$c */
    public class C11037c implements ValueAnimator.AnimatorUpdateListener {
        public C11037c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            BaseTransientBottomBar.this.f34270i.setScaleX(fFloatValue);
            BaseTransientBottomBar.this.f34270i.setScaleY(fFloatValue);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$d */
    public class C11038d extends AnimatorListenerAdapter {
        public C11038d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m39807Q();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f34271j.mo39850a(BaseTransientBottomBar.this.f34264c - BaseTransientBottomBar.this.f34262a, BaseTransientBottomBar.this.f34262a);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$e */
    public class C11039e implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public int f34293a;

        /* renamed from: b */
        public final /* synthetic */ int f34294b;

        public C11039e(int i11) {
            this.f34294b = i11;
            this.f34293a = i11;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f34258D) {
                ViewCompat.m7272j0(BaseTransientBottomBar.this.f34270i, iIntValue - this.f34293a);
            } else {
                BaseTransientBottomBar.this.f34270i.setTranslationY(iIntValue);
            }
            this.f34293a = iIntValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$f */
    public class C11040f extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f34296a;

        public C11040f(int i11) {
            this.f34296a = i11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m39806P(this.f34296a);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BaseTransientBottomBar.this.f34271j.mo39851b(0, BaseTransientBottomBar.this.f34263b);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$g */
    public class C11041g implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a */
        public int f34298a = 0;

        public C11041g() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            if (BaseTransientBottomBar.f34258D) {
                ViewCompat.m7272j0(BaseTransientBottomBar.this.f34270i, iIntValue - this.f34298a);
            } else {
                BaseTransientBottomBar.this.f34270i.setTranslationY(iIntValue);
            }
            this.f34298a = iIntValue;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$h */
    public class C11042h implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i11 = message.what;
            if (i11 == 0) {
                ((BaseTransientBottomBar) message.obj).m39814X();
                return true;
            }
            if (i11 != 1) {
                return false;
            }
            ((BaseTransientBottomBar) message.obj).m39800J(message.arg1);
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$i */
    public class RunnableC11043i implements Runnable {
        public RunnableC11043i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f34270i == null || baseTransientBottomBar.f34269h == null) {
                return;
            }
            int iHeight = (AbstractC10948f0.m39134a(BaseTransientBottomBar.this.f34269h).height() - BaseTransientBottomBar.this.m39798H()) + ((int) BaseTransientBottomBar.this.f34270i.getTranslationY());
            if (iHeight >= BaseTransientBottomBar.this.f34280s) {
                BaseTransientBottomBar baseTransientBottomBar2 = BaseTransientBottomBar.this;
                baseTransientBottomBar2.f34281t = baseTransientBottomBar2.f34280s;
                return;
            }
            ViewGroup.LayoutParams layoutParams = BaseTransientBottomBar.this.f34270i.getLayoutParams();
            if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                String unused = BaseTransientBottomBar.f34260F;
                return;
            }
            BaseTransientBottomBar baseTransientBottomBar3 = BaseTransientBottomBar.this;
            baseTransientBottomBar3.f34281t = baseTransientBottomBar3.f34280s;
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += BaseTransientBottomBar.this.f34280s - iHeight;
            BaseTransientBottomBar.this.f34270i.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$j */
    public class C11044j implements InterfaceC1706u {
        public C11044j() {
        }

        @Override // androidx.core.view.InterfaceC1706u
        /* renamed from: x0 */
        public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
            BaseTransientBottomBar.this.f34276o = windowInsetsCompat.m7463i();
            BaseTransientBottomBar.this.f34277p = windowInsetsCompat.m7464j();
            BaseTransientBottomBar.this.f34278q = windowInsetsCompat.m7465k();
            BaseTransientBottomBar.this.m39820d0();
            return windowInsetsCompat;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$k */
    public class C11045k extends C1665a {
        public C11045k() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m306a(UCCore.VERIFY_POLICY_WITH_MD5);
            c0105y.m340t0(true);
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: j */
        public boolean mo7534j(View view, int i11, Bundle bundle) {
            if (i11 != 1048576) {
                return super.mo7534j(view, i11, bundle);
            }
            BaseTransientBottomBar.this.mo39824x();
            return true;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$l */
    public class C11046l implements C11053a.b {
        public C11046l() {
        }

        @Override // com.google.android.material.snackbar.C11053a.b
        /* renamed from: d */
        public void mo39829d() {
            Handler handler = BaseTransientBottomBar.f34257C;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.C11053a.b
        /* renamed from: e */
        public void mo39830e(int i11) {
            Handler handler = BaseTransientBottomBar.f34257C;
            handler.sendMessage(handler.obtainMessage(1, i11, 0, BaseTransientBottomBar.this));
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$m */
    public class RunnableC11047m implements Runnable {
        public RunnableC11047m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseTransientBottomBar.this.m39806P(3);
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$n */
    public class C11048n implements SwipeDismissBehavior.InterfaceC10796c {
        public C11048n() {
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC10796c
        /* renamed from: a */
        public void mo38045a(View view) {
            if (view.getParent() != null) {
                view.setVisibility(8);
            }
            BaseTransientBottomBar.this.m39825y(0);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior.InterfaceC10796c
        /* renamed from: b */
        public void mo38046b(int i11) {
            if (i11 == 0) {
                C11053a.m39854c().m39864k(BaseTransientBottomBar.this.f34286y);
            } else if (i11 == 1 || i11 == 2) {
                C11053a.m39854c().m39863j(BaseTransientBottomBar.this.f34286y);
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$o */
    public class RunnableC11049o implements Runnable {
        public RunnableC11049o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C11052r c11052r = BaseTransientBottomBar.this.f34270i;
            if (c11052r == null) {
                return;
            }
            if (c11052r.getParent() != null) {
                BaseTransientBottomBar.this.f34270i.setVisibility(0);
            }
            if (BaseTransientBottomBar.this.f34270i.getAnimationMode() == 1) {
                BaseTransientBottomBar.this.m39816Z();
            } else {
                BaseTransientBottomBar.this.m39818b0();
            }
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$p */
    public class C11050p extends AnimatorListenerAdapter {
        public C11050p() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BaseTransientBottomBar.this.m39807Q();
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$q */
    public static class C11051q {

        /* renamed from: a */
        public C11053a.b f34308a;

        public C11051q(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.m38041Q(0.1f);
            swipeDismissBehavior.m38039O(0.6f);
            swipeDismissBehavior.m38042R(0);
        }

        /* renamed from: a */
        public boolean m39831a(View view) {
            return view instanceof C11052r;
        }

        /* renamed from: b */
        public void m39832b(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m6486B(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    C11053a.m39854c().m39863j(this.f34308a);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                C11053a.m39854c().m39864k(this.f34308a);
            }
        }

        /* renamed from: c */
        public void m39833c(BaseTransientBottomBar baseTransientBottomBar) {
            this.f34308a = baseTransientBottomBar.f34286y;
        }
    }

    /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r */
    public static class C11052r extends FrameLayout {

        /* renamed from: l */
        public static final View.OnTouchListener f34309l = new a();

        /* renamed from: a */
        public BaseTransientBottomBar f34310a;

        /* renamed from: b */
        public C11020a f34311b;

        /* renamed from: c */
        public int f34312c;

        /* renamed from: d */
        public final float f34313d;

        /* renamed from: e */
        public final float f34314e;

        /* renamed from: f */
        public final int f34315f;

        /* renamed from: g */
        public final int f34316g;

        /* renamed from: h */
        public ColorStateList f34317h;

        /* renamed from: i */
        public PorterDuff.Mode f34318i;

        /* renamed from: j */
        public Rect f34319j;

        /* renamed from: k */
        public boolean f34320k;

        /* renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$r$a */
        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public C11052r(Context context, AttributeSet attributeSet) {
            super(AbstractC17651a.m57529c(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC17645m.f51512S9);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51605Z9)) {
                ViewCompat.m7214J0(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51605Z9, 0));
            }
            this.f34312c = typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51553V9, 0);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51633ba) || typedArrayObtainStyledAttributes.hasValue(AbstractC17645m.f51647ca)) {
                this.f34311b = C11020a.m39497e(context2, attributeSet, 0, 0).m39541m();
            }
            this.f34313d = typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51566W9, 1.0f);
            setBackgroundTintList(AbstractC13952c.m49397a(context2, typedArrayObtainStyledAttributes, AbstractC17645m.f51579X9));
            setBackgroundTintMode(AbstractC10946e0.m39129p(typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51592Y9, -1), PorterDuff.Mode.SRC_IN));
            this.f34314e = typedArrayObtainStyledAttributes.getFloat(AbstractC17645m.f51540U9, 1.0f);
            this.f34315f = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51526T9, -1);
            this.f34316g = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC17645m.f51619aa, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f34309l);
            setFocusable(true);
            if (getBackground() == null) {
                ViewCompat.m7206F0(this, m39837d());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
            this.f34310a = baseTransientBottomBar;
        }

        /* renamed from: c */
        public void m39836c(ViewGroup viewGroup) {
            this.f34320k = true;
            viewGroup.addView(this);
            this.f34320k = false;
        }

        /* renamed from: d */
        public final Drawable m39837d() {
            int iM69427l = AbstractC21671a.m69427l(this, AbstractC17635c.f50894s, AbstractC17635c.f50886o, getBackgroundOverlayColorAlpha());
            C11020a c11020a = this.f34311b;
            Drawable drawableM39790w = c11020a != null ? BaseTransientBottomBar.m39790w(iM69427l, c11020a) : BaseTransientBottomBar.m39789v(iM69427l, getResources());
            if (this.f34317h == null) {
                return AbstractC21672a.m69447r(drawableM39790w);
            }
            Drawable drawableM69447r = AbstractC21672a.m69447r(drawableM39790w);
            AbstractC21672a.m69444o(drawableM69447r, this.f34317h);
            return drawableM69447r;
        }

        /* renamed from: e */
        public final void m39838e(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f34319j = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        public float getActionTextColorAlpha() {
            return this.f34314e;
        }

        public int getAnimationMode() {
            return this.f34312c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f34313d;
        }

        public int getMaxInlineActionWidth() {
            return this.f34316g;
        }

        public int getMaxWidth() {
            return this.f34315f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.f34310a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m39803M();
            }
            ViewCompat.m7296v0(this);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            BaseTransientBottomBar baseTransientBottomBar = this.f34310a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m39804N();
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
            super.onLayout(z11, i11, i12, i13, i14);
            BaseTransientBottomBar baseTransientBottomBar = this.f34310a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m39805O();
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i11, int i12) {
            super.onMeasure(i11, i12);
            if (this.f34315f > 0) {
                int measuredWidth = getMeasuredWidth();
                int i13 = this.f34315f;
                if (measuredWidth > i13) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i13, UCCore.VERIFY_POLICY_QUICK), i12);
                }
            }
        }

        public void setAnimationMode(int i11) {
            this.f34312c = i11;
        }

        @Override // android.view.View
        public void setBackground(@Nullable Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(@Nullable Drawable drawable) {
            if (drawable != null && this.f34317h != null) {
                drawable = AbstractC21672a.m69447r(drawable.mutate());
                AbstractC21672a.m69444o(drawable, this.f34317h);
                AbstractC21672a.m69445p(drawable, this.f34318i);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
            this.f34317h = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM69447r = AbstractC21672a.m69447r(getBackground().mutate());
                AbstractC21672a.m69444o(drawableM69447r, colorStateList);
                AbstractC21672a.m69445p(drawableM69447r, this.f34318i);
                if (drawableM69447r != getBackground()) {
                    super.setBackgroundDrawable(drawableM69447r);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
            this.f34318i = mode;
            if (getBackground() != null) {
                Drawable drawableM69447r = AbstractC21672a.m69447r(getBackground().mutate());
                AbstractC21672a.m69445p(drawableM69447r, mode);
                if (drawableM69447r != getBackground()) {
                    super.setBackgroundDrawable(drawableM69447r);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f34320k || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m39838e((ViewGroup.MarginLayoutParams) layoutParams);
            BaseTransientBottomBar baseTransientBottomBar = this.f34310a;
            if (baseTransientBottomBar != null) {
                baseTransientBottomBar.m39820d0();
            }
        }

        @Override // android.view.View
        public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f34309l);
            super.setOnClickListener(onClickListener);
        }
    }

    public BaseTransientBottomBar(Context context, ViewGroup viewGroup, View view, InterfaceC15295a interfaceC15295a) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null parent");
        }
        if (view == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null content");
        }
        if (interfaceC15295a == null) {
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        this.f34268g = viewGroup;
        this.f34271j = interfaceC15295a;
        this.f34269h = context;
        AbstractC10968z.m39234a(context);
        C11052r c11052r = (C11052r) LayoutInflater.from(context).inflate(m39795E(), viewGroup, false);
        this.f34270i = c11052r;
        c11052r.setBaseTransientBottomBar(this);
        if (view instanceof SnackbarContentLayout) {
            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout) view;
            snackbarContentLayout.m39852c(c11052r.getActionTextColorAlpha());
            snackbarContentLayout.setMaxInlineActionWidth(c11052r.getMaxInlineActionWidth());
        }
        c11052r.addView(view);
        ViewCompat.m7200C0(c11052r, 1);
        ViewCompat.m7220M0(c11052r, 1);
        ViewCompat.m7216K0(c11052r, true);
        ViewCompat.m7230R0(c11052r, new C11044j());
        ViewCompat.m7196A0(c11052r, new C11045k());
        this.f34285x = (AccessibilityManager) context.getSystemService("accessibility");
        this.f34264c = AbstractC0078i.m217f(context, AbstractC17635c.f50843L, 250);
        this.f34262a = AbstractC0078i.m217f(context, AbstractC17635c.f50843L, 150);
        this.f34263b = AbstractC0078i.m217f(context, AbstractC17635c.f50844M, 75);
        this.f34265d = AbstractC0078i.m218g(context, AbstractC17635c.f50853V, f34255A);
        this.f34267f = AbstractC0078i.m218g(context, AbstractC17635c.f50853V, f34256B);
        this.f34266e = AbstractC0078i.m218g(context, AbstractC17635c.f50853V, f34261z);
    }

    /* renamed from: v */
    public static GradientDrawable m39789v(int i11, Resources resources) throws Resources.NotFoundException {
        float dimension = resources.getDimension(AbstractC17637e.f50962U0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i11);
        return gradientDrawable;
    }

    /* renamed from: w */
    public static MaterialShapeDrawable m39790w(int i11, C11020a c11020a) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(c11020a);
        materialShapeDrawable.setFillColor(ColorStateList.valueOf(i11));
        return materialShapeDrawable;
    }

    /* renamed from: A */
    public View m39791A() {
        return null;
    }

    /* renamed from: B */
    public int mo39792B() {
        return this.f34272k;
    }

    /* renamed from: C */
    public SwipeDismissBehavior m39793C() {
        return new Behavior();
    }

    /* renamed from: D */
    public final ValueAnimator m39794D(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f34267f);
        valueAnimatorOfFloat.addUpdateListener(new C11037c());
        return valueAnimatorOfFloat;
    }

    /* renamed from: E */
    public int m39795E() {
        return m39799I() ? AbstractC17641i.f51118B : AbstractC17641i.f51129c;
    }

    /* renamed from: F */
    public final int m39796F() {
        int height = this.f34270i.getHeight();
        ViewGroup.LayoutParams layoutParams = this.f34270i.getLayoutParams();
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? height + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : height;
    }

    /* renamed from: G */
    public View m39797G() {
        return this.f34270i;
    }

    /* renamed from: H */
    public final int m39798H() {
        int[] iArr = new int[2];
        this.f34270i.getLocationInWindow(iArr);
        return iArr[1] + this.f34270i.getHeight();
    }

    /* renamed from: I */
    public boolean m39799I() {
        TypedArray typedArrayObtainStyledAttributes = this.f34269h.obtainStyledAttributes(f34259E);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != -1;
    }

    /* renamed from: J */
    public final void m39800J(int i11) {
        if (m39811U() && this.f34270i.getVisibility() == 0) {
            m39822t(i11);
        } else {
            m39806P(i11);
        }
    }

    /* renamed from: K */
    public boolean m39801K() {
        return C11053a.m39854c().m39858e(this.f34286y);
    }

    /* renamed from: L */
    public final boolean m39802L() {
        ViewGroup.LayoutParams layoutParams = this.f34270i.getLayoutParams();
        return (layoutParams instanceof CoordinatorLayout.C1502e) && (((CoordinatorLayout.C1502e) layoutParams).m6560f() instanceof SwipeDismissBehavior);
    }

    /* renamed from: M */
    public void m39803M() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 29 || (rootWindowInsets = this.f34270i.getRootWindowInsets()) == null) {
            return;
        }
        this.f34280s = rootWindowInsets.getMandatorySystemGestureInsets().bottom;
        m39820d0();
    }

    /* renamed from: N */
    public void m39804N() {
        if (m39801K()) {
            f34257C.post(new RunnableC11047m());
        }
    }

    /* renamed from: O */
    public void m39805O() {
        if (this.f34282u) {
            m39815Y();
            this.f34282u = false;
        }
    }

    /* renamed from: P */
    public void m39806P(int i11) {
        int size;
        C11053a.m39854c().m39861h(this.f34286y);
        if (this.f34283v != null && r2.size() - 1 >= 0) {
            AbstractC0272a.m854a(this.f34283v.get(size));
            throw null;
        }
        ViewParent parent = this.f34270i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f34270i);
        }
    }

    /* renamed from: Q */
    public void m39807Q() {
        int size;
        C11053a.m39854c().m39862i(this.f34286y);
        if (this.f34283v == null || r0.size() - 1 < 0) {
            return;
        }
        AbstractC0272a.m854a(this.f34283v.get(size));
        throw null;
    }

    /* renamed from: R */
    public final void m39808R() {
        this.f34279r = m39823u();
        m39820d0();
    }

    /* renamed from: S */
    public BaseTransientBottomBar m39809S(int i11) {
        this.f34272k = i11;
        return this;
    }

    /* renamed from: T */
    public final void m39810T(CoordinatorLayout.C1502e c1502e) {
        SwipeDismissBehavior swipeDismissBehaviorM39793C = this.f34284w;
        if (swipeDismissBehaviorM39793C == null) {
            swipeDismissBehaviorM39793C = m39793C();
        }
        if (swipeDismissBehaviorM39793C instanceof Behavior) {
            ((Behavior) swipeDismissBehaviorM39793C).m39828U(this);
        }
        swipeDismissBehaviorM39793C.m38040P(new C11048n());
        c1502e.m6569o(swipeDismissBehaviorM39793C);
        if (m39791A() == null) {
            c1502e.f5924g = 80;
        }
    }

    /* renamed from: U */
    public boolean m39811U() {
        AccessibilityManager accessibilityManager = this.f34285x;
        if (accessibilityManager == null) {
            return true;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
        return enabledAccessibilityServiceList != null && enabledAccessibilityServiceList.isEmpty();
    }

    /* renamed from: V */
    public final boolean m39812V() {
        return this.f34280s > 0 && !this.f34273l && m39802L();
    }

    /* renamed from: W */
    public void mo39813W() {
        C11053a.m39854c().m39866m(mo39792B(), this.f34286y);
    }

    /* renamed from: X */
    public final void m39814X() {
        if (this.f34270i.getParent() == null) {
            ViewGroup.LayoutParams layoutParams = this.f34270i.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C1502e) {
                m39810T((CoordinatorLayout.C1502e) layoutParams);
            }
            this.f34270i.m39836c(this.f34268g);
            m39808R();
            this.f34270i.setVisibility(4);
        }
        if (ViewCompat.m7257d0(this.f34270i)) {
            m39815Y();
        } else {
            this.f34282u = true;
        }
    }

    /* renamed from: Y */
    public final void m39815Y() {
        if (m39811U()) {
            m39821s();
            return;
        }
        if (this.f34270i.getParent() != null) {
            this.f34270i.setVisibility(0);
        }
        m39807Q();
    }

    /* renamed from: Z */
    public final void m39816Z() {
        ValueAnimator valueAnimatorM39826z = m39826z(0.0f, 1.0f);
        ValueAnimator valueAnimatorM39794D = m39794D(0.8f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorM39826z, valueAnimatorM39794D);
        animatorSet.setDuration(this.f34262a);
        animatorSet.addListener(new C11050p());
        animatorSet.start();
    }

    /* renamed from: a0 */
    public final void m39817a0(int i11) {
        ValueAnimator valueAnimatorM39826z = m39826z(1.0f, 0.0f);
        valueAnimatorM39826z.setDuration(this.f34263b);
        valueAnimatorM39826z.addListener(new C11035a(i11));
        valueAnimatorM39826z.start();
    }

    /* renamed from: b0 */
    public final void m39818b0() {
        int iM39796F = m39796F();
        if (f34258D) {
            ViewCompat.m7272j0(this.f34270i, iM39796F);
        } else {
            this.f34270i.setTranslationY(iM39796F);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(iM39796F, 0);
        valueAnimator.setInterpolator(this.f34266e);
        valueAnimator.setDuration(this.f34264c);
        valueAnimator.addListener(new C11038d());
        valueAnimator.addUpdateListener(new C11039e(iM39796F));
        valueAnimator.start();
    }

    /* renamed from: c0 */
    public final void m39819c0(int i11) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setIntValues(0, m39796F());
        valueAnimator.setInterpolator(this.f34266e);
        valueAnimator.setDuration(this.f34264c);
        valueAnimator.addListener(new C11040f(i11));
        valueAnimator.addUpdateListener(new C11041g());
        valueAnimator.start();
    }

    /* renamed from: d0 */
    public final void m39820d0() {
        ViewGroup.LayoutParams layoutParams = this.f34270i.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams) || this.f34270i.f34319j == null || this.f34270i.getParent() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i11 = this.f34270i.f34319j.bottom + (m39791A() != null ? this.f34279r : this.f34276o);
        int i12 = this.f34270i.f34319j.left + this.f34277p;
        int i13 = this.f34270i.f34319j.right + this.f34278q;
        int i14 = this.f34270i.f34319j.top;
        boolean z11 = (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) ? false : true;
        if (z11) {
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.leftMargin = i12;
            marginLayoutParams.rightMargin = i13;
            marginLayoutParams.topMargin = i14;
            this.f34270i.requestLayout();
        }
        if ((z11 || this.f34281t != this.f34280s) && Build.VERSION.SDK_INT >= 29 && m39812V()) {
            this.f34270i.removeCallbacks(this.f34275n);
            this.f34270i.post(this.f34275n);
        }
    }

    /* renamed from: s */
    public void m39821s() {
        this.f34270i.post(new RunnableC11049o());
    }

    /* renamed from: t */
    public final void m39822t(int i11) {
        if (this.f34270i.getAnimationMode() == 1) {
            m39817a0(i11);
        } else {
            m39819c0(i11);
        }
    }

    /* renamed from: u */
    public final int m39823u() {
        if (m39791A() == null) {
            return 0;
        }
        int[] iArr = new int[2];
        m39791A().getLocationOnScreen(iArr);
        int i11 = iArr[1];
        int[] iArr2 = new int[2];
        this.f34268g.getLocationOnScreen(iArr2);
        return (iArr2[1] + this.f34268g.getHeight()) - i11;
    }

    /* renamed from: x */
    public void mo39824x() {
        m39825y(3);
    }

    /* renamed from: y */
    public void m39825y(int i11) {
        C11053a.m39854c().m39856b(this.f34286y, i11);
    }

    /* renamed from: z */
    public final ValueAnimator m39826z(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.f34265d);
        valueAnimatorOfFloat.addUpdateListener(new C11036b());
        return valueAnimatorOfFloat;
    }
}
