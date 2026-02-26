package com.google.android.material.bottomappbar;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import d20.AbstractC13952c;
import g20.AbstractC14700i;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import k10.AbstractC17634b;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.AbstractC18834a;
import l10.InterfaceC18843j;
import p613t2.AbstractC21672a;

/* loaded from: classes5.dex */
public class BottomAppBar extends Toolbar implements CoordinatorLayout.InterfaceC1499b {

    /* renamed from: M0 */
    public static final int f32807M0 = AbstractC17644l.f51248y;

    /* renamed from: N0 */
    public static final int f32808N0 = AbstractC17635c.f50843L;

    /* renamed from: O0 */
    public static final int f32809O0 = AbstractC17635c.f50853V;

    /* renamed from: A0 */
    public final boolean f32810A0;

    /* renamed from: B0 */
    public int f32811B0;

    /* renamed from: C0 */
    public ArrayList f32812C0;

    /* renamed from: D0 */
    public int f32813D0;

    /* renamed from: E0 */
    public boolean f32814E0;

    /* renamed from: F0 */
    public boolean f32815F0;

    /* renamed from: G0 */
    public Behavior f32816G0;

    /* renamed from: H0 */
    public int f32817H0;

    /* renamed from: I0 */
    public int f32818I0;

    /* renamed from: J0 */
    public int f32819J0;

    /* renamed from: K0 */
    public AnimatorListenerAdapter f32820K0;

    /* renamed from: L0 */
    public InterfaceC18843j f32821L0;

    /* renamed from: W */
    public Integer f32822W;

    /* renamed from: c0 */
    public final MaterialShapeDrawable f32823c0;

    /* renamed from: k0 */
    public Animator f32824k0;

    /* renamed from: p0 */
    public Animator f32825p0;

    /* renamed from: q0 */
    public int f32826q0;

    /* renamed from: r0 */
    public int f32827r0;

    /* renamed from: s0 */
    public int f32828s0;

    /* renamed from: t0 */
    public final int f32829t0;

    /* renamed from: u0 */
    public int f32830u0;

    /* renamed from: v0 */
    public int f32831v0;

    /* renamed from: w0 */
    public final boolean f32832w0;

    /* renamed from: x0 */
    public boolean f32833x0;

    /* renamed from: y0 */
    public final boolean f32834y0;

    /* renamed from: z0 */
    public final boolean f32835z0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAlignmentMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface FabAnchorMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface FabAnimationMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface MenuAlignmentMode {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10799a();

        /* renamed from: c */
        public int f32841c;

        /* renamed from: d */
        public boolean f32842d;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$SavedState$a */
        public class C10799a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i11) {
                return new SavedState[i11];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f32841c);
            parcel.writeInt(this.f32842d ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f32841c = parcel.readInt();
            this.f32842d = parcel.readInt() != 0;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$a */
    public class C10800a extends AnimatorListenerAdapter {
        public C10800a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (BottomAppBar.this.f32814E0) {
                return;
            }
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m38098R0(bottomAppBar.f32826q0, BottomAppBar.this.f32815F0);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$b */
    public class C10801b implements InterfaceC18843j {
        public C10801b() {
        }

        @Override // l10.InterfaceC18843j
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo38115a(FloatingActionButton floatingActionButton) {
            BottomAppBar.this.f32823c0.setInterpolation((floatingActionButton.getVisibility() == 0 && BottomAppBar.this.f32828s0 == 1) ? floatingActionButton.getScaleY() : 0.0f);
        }

        @Override // l10.InterfaceC18843j
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo38116b(FloatingActionButton floatingActionButton) {
            if (BottomAppBar.this.f32828s0 != 1) {
                return;
            }
            float translationX = floatingActionButton.getTranslationX();
            if (BottomAppBar.this.getTopEdgeTreatment().m38128l() != translationX) {
                BottomAppBar.this.getTopEdgeTreatment().m38134r(translationX);
                BottomAppBar.this.f32823c0.invalidateSelf();
            }
            float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
            if (BottomAppBar.this.getTopEdgeTreatment().m38123d() != fMax) {
                BottomAppBar.this.getTopEdgeTreatment().m38129m(fMax);
                BottomAppBar.this.f32823c0.invalidateSelf();
            }
            BottomAppBar.this.f32823c0.setInterpolation(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$c */
    public class C10802c implements AbstractC10946e0.d {
        public C10802c() {
        }

        @Override // com.google.android.material.internal.AbstractC10946e0.d
        /* renamed from: a */
        public WindowInsetsCompat mo38119a(View view, WindowInsetsCompat windowInsetsCompat, AbstractC10946e0.e eVar) {
            boolean z11;
            if (BottomAppBar.this.f32834y0) {
                BottomAppBar.this.f32817H0 = windowInsetsCompat.m7463i();
            }
            boolean z12 = false;
            if (BottomAppBar.this.f32835z0) {
                z11 = BottomAppBar.this.f32819J0 != windowInsetsCompat.m7464j();
                BottomAppBar.this.f32819J0 = windowInsetsCompat.m7464j();
            } else {
                z11 = false;
            }
            if (BottomAppBar.this.f32810A0) {
                boolean z13 = BottomAppBar.this.f32818I0 != windowInsetsCompat.m7465k();
                BottomAppBar.this.f32818I0 = windowInsetsCompat.m7465k();
                z12 = z13;
            }
            if (!z11 && !z12) {
                return windowInsetsCompat;
            }
            BottomAppBar.this.m38087F0();
            BottomAppBar.this.m38102W0();
            BottomAppBar.this.m38101V0();
            return windowInsetsCompat;
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$d */
    public class C10803d extends AnimatorListenerAdapter {
        public C10803d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m38091J0();
            BottomAppBar.this.f32824k0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m38092L0();
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e */
    public class C10804e extends FloatingActionButton.AbstractC10924b {

        /* renamed from: a */
        public final /* synthetic */ int f32847a;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$e$a */
        public class a extends FloatingActionButton.AbstractC10924b {
            public a() {
            }

            @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC10924b
            /* renamed from: b */
            public void mo38121b(FloatingActionButton floatingActionButton) {
                BottomAppBar.this.m38091J0();
            }
        }

        public C10804e(int i11) {
            this.f32847a = i11;
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.AbstractC10924b
        /* renamed from: a */
        public void mo38120a(FloatingActionButton floatingActionButton) {
            floatingActionButton.setTranslationX(BottomAppBar.this.m38096P0(this.f32847a));
            floatingActionButton.m38850r(new a());
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$f */
    public class C10805f extends AnimatorListenerAdapter {
        public C10805f() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            BottomAppBar.this.m38091J0();
            BottomAppBar.this.f32814E0 = false;
            BottomAppBar.this.f32825p0 = null;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.m38092L0();
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$g */
    public class C10806g extends AnimatorListenerAdapter {

        /* renamed from: a */
        public boolean f32851a;

        /* renamed from: b */
        public final /* synthetic */ ActionMenuView f32852b;

        /* renamed from: c */
        public final /* synthetic */ int f32853c;

        /* renamed from: d */
        public final /* synthetic */ boolean f32854d;

        public C10806g(ActionMenuView actionMenuView, int i11, boolean z11) {
            this.f32852b = actionMenuView;
            this.f32853c = i11;
            this.f32854d = z11;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f32851a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f32851a) {
                return;
            }
            boolean z11 = BottomAppBar.this.f32813D0 != 0;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            bottomAppBar.m38100U0(bottomAppBar.f32813D0);
            BottomAppBar.this.m38106a1(this.f32852b, this.f32853c, this.f32854d, z11);
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$h */
    public class RunnableC10807h implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ ActionMenuView f32856a;

        /* renamed from: b */
        public final /* synthetic */ int f32857b;

        /* renamed from: c */
        public final /* synthetic */ boolean f32858c;

        public RunnableC10807h(ActionMenuView actionMenuView, int i11, boolean z11) {
            this.f32856a = actionMenuView;
            this.f32857b = i11;
            this.f32858c = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f32856a.setTranslationX(BottomAppBar.this.m38095O0(r0, this.f32857b, this.f32858c));
        }
    }

    /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$i */
    public class C10808i extends AnimatorListenerAdapter {
        public C10808i() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            BottomAppBar.this.f32820K0.onAnimationStart(animator);
            FloatingActionButton floatingActionButtonM38093M0 = BottomAppBar.this.m38093M0();
            if (floatingActionButtonM38093M0 != null) {
                floatingActionButtonM38093M0.setTranslationX(BottomAppBar.this.getFabTranslationX());
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BottomAppBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f32807M0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.f32823c0 = materialShapeDrawable;
        this.f32811B0 = 0;
        this.f32813D0 = 0;
        this.f32814E0 = false;
        this.f32815F0 = true;
        this.f32820K0 = new C10800a();
        this.f32821L0 = new C10801b();
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51833q0, i11, i12, new int[0]);
        ColorStateList colorStateListM49397a = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51861s0);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51293D0)) {
            setNavigationIconTint(typedArrayM39242i.getColor(AbstractC17645m.f51293D0, -1));
        }
        int dimensionPixelSize = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51875t0, 0);
        float dimensionPixelOffset = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51945y0, 0);
        float dimensionPixelOffset2 = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51959z0, 0);
        float dimensionPixelOffset3 = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51251A0, 0);
        this.f32826q0 = typedArrayM39242i.getInt(AbstractC17645m.f51889u0, 0);
        this.f32827r0 = typedArrayM39242i.getInt(AbstractC17645m.f51931x0, 0);
        this.f32828s0 = typedArrayM39242i.getInt(AbstractC17645m.f51917w0, 1);
        this.f32832w0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51349H0, true);
        this.f32831v0 = typedArrayM39242i.getInt(AbstractC17645m.f51279C0, 0);
        this.f32833x0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51265B0, false);
        this.f32834y0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51307E0, false);
        this.f32835z0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51321F0, false);
        this.f32810A0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51335G0, false);
        this.f32830u0 = typedArrayM39242i.getDimensionPixelOffset(AbstractC17645m.f51903v0, -1);
        boolean z11 = typedArrayM39242i.getBoolean(AbstractC17645m.f51847r0, true);
        typedArrayM39242i.recycle();
        this.f32829t0 = getResources().getDimensionPixelOffset(AbstractC17637e.f51003o0);
        materialShapeDrawable.setShapeAppearanceModel(C11020a.m39493a().m39532B(new C10810b(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3)).m39541m());
        if (z11) {
            materialShapeDrawable.setShadowCompatibilityMode(2);
        } else {
            materialShapeDrawable.setShadowCompatibilityMode(1);
            if (Build.VERSION.SDK_INT >= 28) {
                setOutlineAmbientShadowColor(0);
                setOutlineSpotShadowColor(0);
            }
        }
        materialShapeDrawable.setPaintStyle(Paint.Style.FILL);
        materialShapeDrawable.m39485v(context2);
        setElevation(dimensionPixelSize);
        AbstractC21672a.m69444o(materialShapeDrawable, colorStateListM49397a);
        ViewCompat.m7206F0(this, materialShapeDrawable);
        AbstractC10946e0.m39118e(this, attributeSet, i11, i12, new C10802c());
    }

    /* renamed from: T0 */
    private Drawable m38053T0(Drawable drawable) {
        if (drawable == null || this.f32822W == null) {
            return drawable;
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(drawable.mutate());
        AbstractC21672a.m69443n(drawableM69447r, this.f32822W.intValue());
        return drawableM69447r;
    }

    /* renamed from: b1 */
    public static void m38062b1(BottomAppBar bottomAppBar, View view) {
        CoordinatorLayout.C1502e c1502e = (CoordinatorLayout.C1502e) view.getLayoutParams();
        c1502e.f5921d = 17;
        int i11 = bottomAppBar.f32828s0;
        if (i11 == 1) {
            c1502e.f5921d = 17 | 48;
        }
        if (i11 == 0) {
            c1502e.f5921d |= 80;
        }
    }

    @Nullable
    private ActionMenuView getActionMenuView() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return this.f32817H0;
    }

    private int getFabAlignmentAnimationDuration() {
        return AbstractC0078i.m217f(getContext(), f32808N0, 300);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFabTranslationX() {
        return m38096P0(this.f32826q0);
    }

    private float getFabTranslationY() {
        if (this.f32828s0 == 1) {
            return -getTopEdgeTreatment().m38123d();
        }
        return m38094N0() != null ? (-((getMeasuredHeight() + getBottomInset()) - r0.getMeasuredHeight())) / 2 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return this.f32819J0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return this.f32818I0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NonNull
    public C10810b getTopEdgeTreatment() {
        return (C10810b) this.f32823c0.getShapeAppearanceModel().m39508p();
    }

    /* renamed from: E0 */
    public final void m38086E0(FloatingActionButton floatingActionButton) {
        floatingActionButton.m38837e(this.f32820K0);
        floatingActionButton.m38838f(new C10808i());
        floatingActionButton.m38839g(this.f32821L0);
    }

    /* renamed from: F0 */
    public final void m38087F0() {
        Animator animator = this.f32825p0;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f32824k0;
        if (animator2 != null) {
            animator2.cancel();
        }
    }

    /* renamed from: G0 */
    public void m38088G0(int i11, List list) {
        FloatingActionButton floatingActionButtonM38093M0 = m38093M0();
        if (floatingActionButtonM38093M0 == null || floatingActionButtonM38093M0.m38846n()) {
            return;
        }
        m38092L0();
        floatingActionButtonM38093M0.m38844l(new C10804e(i11));
    }

    /* renamed from: H0 */
    public final void m38089H0(int i11, List list) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(m38093M0(), "translationX", m38096P0(i11));
        objectAnimatorOfFloat.setDuration(getFabAlignmentAnimationDuration());
        list.add(objectAnimatorOfFloat);
    }

    /* renamed from: I0 */
    public final void m38090I0(int i11, boolean z11, List list) {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null) {
            return;
        }
        float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration((long) (0.8f * fabAlignmentAnimationDuration));
        if (Math.abs(actionMenuView.getTranslationX() - m38095O0(actionMenuView, i11, z11)) <= 1.0f) {
            if (actionMenuView.getAlpha() < 1.0f) {
                list.add(objectAnimatorOfFloat);
            }
        } else {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
            objectAnimatorOfFloat2.setDuration((long) (fabAlignmentAnimationDuration * 0.2f));
            objectAnimatorOfFloat2.addListener(new C10806g(actionMenuView, i11, z11));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            list.add(animatorSet);
        }
    }

    /* renamed from: J0 */
    public final void m38091J0() {
        ArrayList arrayList;
        int i11 = this.f32811B0 - 1;
        this.f32811B0 = i11;
        if (i11 != 0 || (arrayList = this.f32812C0) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: L0 */
    public final void m38092L0() {
        ArrayList arrayList;
        int i11 = this.f32811B0;
        this.f32811B0 = i11 + 1;
        if (i11 != 0 || (arrayList = this.f32812C0) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: M0 */
    public final FloatingActionButton m38093M0() {
        View viewM38094N0 = m38094N0();
        if (viewM38094N0 instanceof FloatingActionButton) {
            return (FloatingActionButton) viewM38094N0;
        }
        return null;
    }

    /* renamed from: N0 */
    public final View m38094N0() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        for (View view : ((CoordinatorLayout) getParent()).m6514s(this)) {
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    /* renamed from: O0 */
    public int m38095O0(ActionMenuView actionMenuView, int i11, boolean z11) throws Resources.NotFoundException {
        int dimensionPixelOffset = 0;
        if (this.f32831v0 != 1 && (i11 != 1 || !z11)) {
            return 0;
        }
        boolean zM39128o = AbstractC10946e0.m39128o(this);
        int measuredWidth = zM39128o ? getMeasuredWidth() : 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if ((childAt.getLayoutParams() instanceof Toolbar.C0631g) && (((Toolbar.C0631g) childAt.getLayoutParams()).f1260a & 8388615) == 8388611) {
                measuredWidth = zM39128o ? Math.min(measuredWidth, childAt.getLeft()) : Math.max(measuredWidth, childAt.getRight());
            }
        }
        int right = zM39128o ? actionMenuView.getRight() : actionMenuView.getLeft();
        int i13 = zM39128o ? this.f32818I0 : -this.f32819J0;
        if (getNavigationIcon() == null) {
            dimensionPixelOffset = getResources().getDimensionPixelOffset(AbstractC17637e.f50923B);
            if (!zM39128o) {
                dimensionPixelOffset = -dimensionPixelOffset;
            }
        }
        return measuredWidth - ((right + i13) + dimensionPixelOffset);
    }

    /* renamed from: P0 */
    public final float m38096P0(int i11) {
        boolean zM39128o = AbstractC10946e0.m39128o(this);
        if (i11 != 1) {
            return 0.0f;
        }
        return ((getMeasuredWidth() / 2) - ((zM39128o ? this.f32819J0 : this.f32818I0) + ((this.f32830u0 == -1 || m38094N0() == null) ? this.f32829t0 : (r6.getMeasuredWidth() / 2) + this.f32830u0))) * (zM39128o ? -1 : 1);
    }

    /* renamed from: Q0 */
    public final boolean m38097Q0() {
        FloatingActionButton floatingActionButtonM38093M0 = m38093M0();
        return floatingActionButtonM38093M0 != null && floatingActionButtonM38093M0.m38847o();
    }

    /* renamed from: R0 */
    public final void m38098R0(int i11, boolean z11) {
        if (!ViewCompat.m7257d0(this)) {
            this.f32814E0 = false;
            m38100U0(this.f32813D0);
            return;
        }
        Animator animator = this.f32825p0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (!m38097Q0()) {
            i11 = 0;
            z11 = false;
        }
        m38090I0(i11, z11, arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        this.f32825p0 = animatorSet;
        animatorSet.addListener(new C10805f());
        this.f32825p0.start();
    }

    /* renamed from: S0 */
    public final void m38099S0(int i11) {
        if (this.f32826q0 == i11 || !ViewCompat.m7257d0(this)) {
            return;
        }
        Animator animator = this.f32824k0;
        if (animator != null) {
            animator.cancel();
        }
        ArrayList arrayList = new ArrayList();
        if (this.f32827r0 == 1) {
            m38089H0(i11, arrayList);
        } else {
            m38088G0(i11, arrayList);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(AbstractC0078i.m218g(getContext(), f32809O0, AbstractC18834a.f54913a));
        this.f32824k0 = animatorSet;
        animatorSet.addListener(new C10803d());
        this.f32824k0.start();
    }

    /* renamed from: U0 */
    public void m38100U0(int i11) {
        if (i11 != 0) {
            this.f32813D0 = 0;
            getMenu().clear();
            mo2130x(i11);
        }
    }

    /* renamed from: V0 */
    public final void m38101V0() {
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView == null || this.f32825p0 != null) {
            return;
        }
        actionMenuView.setAlpha(1.0f);
        if (m38097Q0()) {
            m38105Z0(actionMenuView, this.f32826q0, this.f32815F0);
        } else {
            m38105Z0(actionMenuView, 0, false);
        }
    }

    /* renamed from: W0 */
    public final void m38102W0() {
        getTopEdgeTreatment().m38134r(getFabTranslationX());
        this.f32823c0.setInterpolation((this.f32815F0 && m38097Q0() && this.f32828s0 == 1) ? 1.0f : 0.0f);
        View viewM38094N0 = m38094N0();
        if (viewM38094N0 != null) {
            viewM38094N0.setTranslationY(getFabTranslationY());
            viewM38094N0.setTranslationX(getFabTranslationX());
        }
    }

    /* renamed from: X0 */
    public void m38103X0(int i11, int i12) {
        this.f32813D0 = i12;
        this.f32814E0 = true;
        m38098R0(i11, this.f32815F0);
        m38099S0(i11);
        this.f32826q0 = i11;
    }

    /* renamed from: Y0 */
    public boolean m38104Y0(int i11) {
        float f11 = i11;
        if (f11 == getTopEdgeTreatment().m38127j()) {
            return false;
        }
        getTopEdgeTreatment().m38133q(f11);
        this.f32823c0.invalidateSelf();
        return true;
    }

    /* renamed from: Z0 */
    public final void m38105Z0(ActionMenuView actionMenuView, int i11, boolean z11) {
        m38106a1(actionMenuView, i11, z11, false);
    }

    /* renamed from: a1 */
    public final void m38106a1(ActionMenuView actionMenuView, int i11, boolean z11, boolean z12) {
        RunnableC10807h runnableC10807h = new RunnableC10807h(actionMenuView, i11, z11);
        if (z12) {
            actionMenuView.post(runnableC10807h);
        } else {
            runnableC10807h.run();
        }
    }

    @Nullable
    public ColorStateList getBackgroundTint() {
        return this.f32823c0.getTintList();
    }

    @Dimension
    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().m38123d();
    }

    public int getFabAlignmentMode() {
        return this.f32826q0;
    }

    @Px
    public int getFabAlignmentModeEndMargin() {
        return this.f32830u0;
    }

    public int getFabAnchorMode() {
        return this.f32828s0;
    }

    public int getFabAnimationMode() {
        return this.f32827r0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().m38125f();
    }

    @Dimension
    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().m38126h();
    }

    public boolean getHideOnScroll() {
        return this.f32833x0;
    }

    public int getMenuAlignmentMode() {
        return this.f32831v0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51801f(this, this.f32823c0);
        if (getParent() instanceof ViewGroup) {
            ((ViewGroup) getParent()).setClipChildren(false);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (z11) {
            m38087F0();
            m38102W0();
            final View viewM38094N0 = m38094N0();
            if (viewM38094N0 != null && ViewCompat.m7257d0(viewM38094N0)) {
                viewM38094N0.post(new Runnable() { // from class: com.google.android.material.bottomappbar.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        viewM38094N0.requestLayout();
                    }
                });
            }
        }
        m38101V0();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        this.f32826q0 = savedState.f32841c;
        this.f32815F0 = savedState.f32842d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f32841c = this.f32826q0;
        savedState.f32842d = this.f32815F0;
        return savedState;
    }

    public void setBackgroundTint(@Nullable ColorStateList colorStateList) {
        AbstractC21672a.m69444o(this.f32823c0, colorStateList);
    }

    public void setCradleVerticalOffset(@Dimension float f11) {
        if (f11 != getCradleVerticalOffset()) {
            getTopEdgeTreatment().m38129m(f11);
            this.f32823c0.invalidateSelf();
            m38102W0();
        }
    }

    @Override // android.view.View
    public void setElevation(float f11) {
        this.f32823c0.setElevation(f11);
        getBehavior().m38027M(this, this.f32823c0.getShadowRadius() - this.f32823c0.getShadowOffsetY());
    }

    public void setFabAlignmentMode(int i11) {
        m38103X0(i11, 0);
    }

    public void setFabAlignmentModeEndMargin(@Px int i11) {
        if (this.f32830u0 != i11) {
            this.f32830u0 = i11;
            m38102W0();
        }
    }

    public void setFabAnchorMode(int i11) {
        this.f32828s0 = i11;
        m38102W0();
        View viewM38094N0 = m38094N0();
        if (viewM38094N0 != null) {
            m38062b1(this, viewM38094N0);
            viewM38094N0.requestLayout();
            this.f32823c0.invalidateSelf();
        }
    }

    public void setFabAnimationMode(int i11) {
        this.f32827r0 = i11;
    }

    public void setFabCornerSize(@Dimension float f11) {
        if (f11 != getTopEdgeTreatment().m38124e()) {
            getTopEdgeTreatment().m38130n(f11);
            this.f32823c0.invalidateSelf();
        }
    }

    public void setFabCradleMargin(@Dimension float f11) {
        if (f11 != getFabCradleMargin()) {
            getTopEdgeTreatment().m38131o(f11);
            this.f32823c0.invalidateSelf();
        }
    }

    public void setFabCradleRoundedCornerRadius(@Dimension float f11) {
        if (f11 != getFabCradleRoundedCornerRadius()) {
            getTopEdgeTreatment().m38132p(f11);
            this.f32823c0.invalidateSelf();
        }
    }

    public void setHideOnScroll(boolean z11) {
        this.f32833x0 = z11;
    }

    public void setMenuAlignmentMode(int i11) {
        if (this.f32831v0 != i11) {
            this.f32831v0 = i11;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                m38105Z0(actionMenuView, this.f32826q0, m38097Q0());
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m38053T0(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i11) {
        this.f32822W = Integer.valueOf(i11);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC1499b
    @NonNull
    public Behavior getBehavior() {
        if (this.f32816G0 == null) {
            this.f32816G0 = new Behavior();
        }
        return this.f32816G0;
    }

    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: m */
        public final Rect f32836m;

        /* renamed from: n */
        public WeakReference f32837n;

        /* renamed from: o */
        public int f32838o;

        /* renamed from: p */
        public final View.OnLayoutChangeListener f32839p;

        /* renamed from: com.google.android.material.bottomappbar.BottomAppBar$Behavior$a */
        public class ViewOnLayoutChangeListenerC10798a implements View.OnLayoutChangeListener {
            public ViewOnLayoutChangeListenerC10798a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                BottomAppBar bottomAppBar = (BottomAppBar) Behavior.this.f32837n.get();
                if (bottomAppBar == null || !((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    view.removeOnLayoutChangeListener(this);
                    return;
                }
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    floatingActionButton.m38841i(Behavior.this.f32836m);
                    int iHeight = Behavior.this.f32836m.height();
                    bottomAppBar.m38104Y0(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().m39510r().mo51789a(new RectF(Behavior.this.f32836m)));
                    height = iHeight;
                }
                CoordinatorLayout.C1502e c1502e = (CoordinatorLayout.C1502e) view.getLayoutParams();
                if (Behavior.this.f32838o == 0) {
                    if (bottomAppBar.f32828s0 == 1) {
                        ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(AbstractC17637e.f51005p0) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) c1502e).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) c1502e).rightMargin = bottomAppBar.getRightInset();
                    if (AbstractC10946e0.m39128o(view)) {
                        ((ViewGroup.MarginLayoutParams) c1502e).leftMargin += bottomAppBar.f32829t0;
                    } else {
                        ((ViewGroup.MarginLayoutParams) c1502e).rightMargin += bottomAppBar.f32829t0;
                    }
                }
                bottomAppBar.m38102W0();
            }
        }

        public Behavior() {
            this.f32839p = new ViewOnLayoutChangeListenerC10798a();
            this.f32836m = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public boolean mo6544p(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, int i11) {
            this.f32837n = new WeakReference(bottomAppBar);
            View viewM38094N0 = bottomAppBar.m38094N0();
            if (viewM38094N0 != null && !ViewCompat.m7257d0(viewM38094N0)) {
                BottomAppBar.m38062b1(bottomAppBar, viewM38094N0);
                this.f32838o = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C1502e) viewM38094N0.getLayoutParams())).bottomMargin;
                if (viewM38094N0 instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) viewM38094N0;
                    if (bottomAppBar.f32828s0 == 0 && bottomAppBar.f32832w0) {
                        ViewCompat.m7214J0(floatingActionButton, 0.0f);
                        floatingActionButton.setCompatElevation(0.0f);
                    }
                    if (floatingActionButton.getShowMotionSpec() == null) {
                        floatingActionButton.setShowMotionSpecResource(AbstractC17634b.f50829f);
                    }
                    if (floatingActionButton.getHideMotionSpec() == null) {
                        floatingActionButton.setHideMotionSpecResource(AbstractC17634b.f50828e);
                    }
                    bottomAppBar.m38086E0(floatingActionButton);
                }
                viewM38094N0.addOnLayoutChangeListener(this.f32839p);
                bottomAppBar.m38102W0();
            }
            coordinatorLayout.m6493I(bottomAppBar, i11);
            return super.mo6544p(coordinatorLayout, bottomAppBar, i11);
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: W, reason: merged with bridge method [inline-methods] */
        public boolean mo6529E(CoordinatorLayout coordinatorLayout, BottomAppBar bottomAppBar, View view, View view2, int i11, int i12) {
            return bottomAppBar.getHideOnScroll() && super.mo6529E(coordinatorLayout, bottomAppBar, view, view2, i11, i12);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f32839p = new ViewOnLayoutChangeListenerC10798a();
            this.f32836m = new Rect();
        }
    }
}
