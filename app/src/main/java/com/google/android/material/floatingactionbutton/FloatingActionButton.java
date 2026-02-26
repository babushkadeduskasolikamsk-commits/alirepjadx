package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.AnimatorRes;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.C0646g;
import androidx.appcompat.widget.C0654k;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.util.AbstractC1614i;
import androidx.core.view.ViewCompat;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.AbstractC10927a;
import com.google.android.material.internal.AbstractC10943d;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.shape.C11020a;
import com.google.android.material.stateful.ExtendableSavedState;
import d20.AbstractC13952c;
import f20.InterfaceC14406b;
import g20.InterfaceC14705n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import l10.C18840g;
import l10.InterfaceC18843j;
import p613t2.AbstractC21672a;
import x10.C22876b;
import x10.InterfaceC22875a;
import y10.C23106d;

/* loaded from: classes5.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements InterfaceC22875a, InterfaceC14705n, CoordinatorLayout.InterfaceC1499b {

    /* renamed from: r */
    public static final int f33484r = AbstractC17644l.f51236m;

    /* renamed from: b */
    public ColorStateList f33485b;

    /* renamed from: c */
    public PorterDuff.Mode f33486c;

    /* renamed from: d */
    public ColorStateList f33487d;

    /* renamed from: e */
    public PorterDuff.Mode f33488e;

    /* renamed from: f */
    public ColorStateList f33489f;

    /* renamed from: g */
    public int f33490g;

    /* renamed from: h */
    public int f33491h;

    /* renamed from: i */
    public int f33492i;

    /* renamed from: j */
    public int f33493j;

    /* renamed from: k */
    public int f33494k;

    /* renamed from: l */
    public boolean f33495l;

    /* renamed from: m */
    public final Rect f33496m;

    /* renamed from: n */
    public final Rect f33497n;

    /* renamed from: o */
    public final C0654k f33498o;

    /* renamed from: p */
    public final C22876b f33499p;

    /* renamed from: q */
    public AbstractC10927a f33500q;

    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: I */
        public /* bridge */ /* synthetic */ boolean mo6534f(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.mo6534f(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: L */
        public /* bridge */ /* synthetic */ boolean mo6540l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.mo6540l(coordinatorLayout, floatingActionButton, view);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* renamed from: M */
        public /* bridge */ /* synthetic */ boolean mo6544p(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i11) {
            return super.mo6544p(coordinatorLayout, floatingActionButton, i11);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: k */
        public /* bridge */ /* synthetic */ void mo6539k(CoordinatorLayout.C1502e c1502e) {
            super.mo6539k(c1502e);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Size {
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$a */
    public class C10923a implements AbstractC10927a.k {

        /* renamed from: a */
        public final /* synthetic */ AbstractC10924b f33504a;

        public C10923a(AbstractC10924b abstractC10924b) {
            this.f33504a = abstractC10924b;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.k
        /* renamed from: a */
        public void mo38861a() {
            this.f33504a.mo38121b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.k
        /* renamed from: b */
        public void mo38862b() {
            this.f33504a.mo38120a(FloatingActionButton.this);
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$b */
    public static abstract class AbstractC10924b {
        /* renamed from: a */
        public void mo38120a(FloatingActionButton floatingActionButton) {
        }

        /* renamed from: b */
        public void mo38121b(FloatingActionButton floatingActionButton) {
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$c */
    public class C10925c implements InterfaceC14406b {
        public C10925c() {
        }

        @Override // f20.InterfaceC14406b
        /* renamed from: a */
        public void mo38863a(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }

        @Override // f20.InterfaceC14406b
        /* renamed from: b */
        public void mo38864b(int i11, int i12, int i13, int i14) {
            FloatingActionButton.this.f33496m.set(i11, i12, i13, i14);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i11 + floatingActionButton.f33493j, i12 + FloatingActionButton.this.f33493j, i13 + FloatingActionButton.this.f33493j, i14 + FloatingActionButton.this.f33493j);
        }

        @Override // f20.InterfaceC14406b
        /* renamed from: c */
        public boolean mo38865c() {
            return FloatingActionButton.this.f33495l;
        }
    }

    /* renamed from: com.google.android.material.floatingactionbutton.FloatingActionButton$d */
    public class C10926d implements AbstractC10927a.j {

        /* renamed from: a */
        public final InterfaceC18843j f33507a;

        public C10926d(InterfaceC18843j interfaceC18843j) {
            this.f33507a = interfaceC18843j;
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.j
        /* renamed from: a */
        public void mo38866a() {
            this.f33507a.mo38116b(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.AbstractC10927a.j
        /* renamed from: b */
        public void mo38867b() {
            this.f33507a.mo38115a(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof C10926d) && ((C10926d) obj).f33507a.equals(this.f33507a);
        }

        public int hashCode() {
            return this.f33507a.hashCode();
        }
    }

    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50904z);
    }

    private AbstractC10927a getImpl() {
        if (this.f33500q == null) {
            this.f33500q = m38840h();
        }
        return this.f33500q;
    }

    @Override // x10.InterfaceC22875a
    /* renamed from: a */
    public boolean mo38836a() {
        return this.f33499p.m72514c();
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().mo38876E(getDrawableState());
    }

    /* renamed from: e */
    public void m38837e(Animator.AnimatorListener animatorListener) {
        getImpl().m38902e(animatorListener);
    }

    /* renamed from: f */
    public void m38838f(Animator.AnimatorListener animatorListener) {
        getImpl().m38904f(animatorListener);
    }

    /* renamed from: g */
    public void m38839g(InterfaceC18843j interfaceC18843j) {
        getImpl().m38906g(new C10926d(interfaceC18843j));
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return this.f33485b;
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f33486c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC1499b
    @NonNull
    public CoordinatorLayout.AbstractC1500c getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().mo38914m();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().m38917p();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().m38920s();
    }

    @Nullable
    public Drawable getContentBackground() {
        return getImpl().m38913l();
    }

    @Px
    public int getCustomSize() {
        return this.f33492i;
    }

    public int getExpandedComponentIdHint() {
        return this.f33499p.m72513b();
    }

    @Nullable
    public C18840g getHideMotionSpec() {
        return getImpl().m38916o();
    }

    @ColorInt
    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f33489f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    @Nullable
    public ColorStateList getRippleColorStateList() {
        return this.f33489f;
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return (C11020a) AbstractC1614i.m7168g(getImpl().m38921t());
    }

    @Nullable
    public C18840g getShowMotionSpec() {
        return getImpl().m38922u();
    }

    public int getSize() {
        return this.f33491h;
    }

    public int getSizeDimension() {
        return m38842j(this.f33491h);
    }

    @Nullable
    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    @Nullable
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    @Nullable
    public ColorStateList getSupportImageTintList() {
        return this.f33487d;
    }

    @Nullable
    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f33488e;
    }

    public boolean getUseCompatPadding() {
        return this.f33495l;
    }

    /* renamed from: h */
    public final AbstractC10927a m38840h() {
        return new C23106d(this, new C10925c());
    }

    /* renamed from: i */
    public void m38841i(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        m38848p(rect);
    }

    /* renamed from: j */
    public final int m38842j(int i11) {
        int i12 = this.f33492i;
        if (i12 != 0) {
            return i12;
        }
        Resources resources = getResources();
        return i11 != -1 ? i11 != 1 ? resources.getDimensionPixelSize(AbstractC17637e.f50992j) : resources.getDimensionPixelSize(AbstractC17637e.f50990i) : Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? m38842j(1) : m38842j(0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().mo38872A();
    }

    /* renamed from: k */
    public final void m38843k(Rect rect) {
        m38841i(rect);
        int i11 = -this.f33500q.m38923v();
        rect.inset(i11, i11);
    }

    /* renamed from: l */
    public void m38844l(AbstractC10924b abstractC10924b) {
        m38845m(abstractC10924b, true);
    }

    /* renamed from: m */
    public void m38845m(AbstractC10924b abstractC10924b, boolean z11) {
        getImpl().m38924w(m38852t(abstractC10924b), z11);
    }

    /* renamed from: n */
    public boolean m38846n() {
        return getImpl().m38926y();
    }

    /* renamed from: o */
    public boolean m38847o() {
        return getImpl().m38927z();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().m38873B();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().m38875D();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i11, int i12) {
        int sizeDimension = getSizeDimension();
        this.f33493j = (sizeDimension - this.f33494k) / 2;
        getImpl().m38905f0();
        int iMin = Math.min(View.resolveSize(sizeDimension, i11), View.resolveSize(sizeDimension, i12));
        Rect rect = this.f33496m;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.m7910a());
        this.f33499p.m72515d((Bundle) AbstractC1614i.m7168g((Bundle) extendableSavedState.f34338c.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.f34338c.put("expandableWidgetHelper", this.f33499p.m72516e());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            m38843k(this.f33497n);
            if (!this.f33497n.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: p */
    public final void m38848p(Rect rect) {
        int i11 = rect.left;
        Rect rect2 = this.f33496m;
        rect.left = i11 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    /* renamed from: q */
    public final void m38849q() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f33487d;
        if (colorStateList == null) {
            AbstractC21672a.m69432c(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f33488e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(C0646g.m2249e(colorForState, mode));
    }

    /* renamed from: r */
    public void m38850r(AbstractC10924b abstractC10924b) {
        m38851s(abstractC10924b, true);
    }

    /* renamed from: s */
    public void m38851s(AbstractC10924b abstractC10924b, boolean z11) {
        getImpl().m38900c0(m38852t(abstractC10924b), z11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i11) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (this.f33485b != colorStateList) {
            this.f33485b = colorStateList;
            getImpl().m38883L(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f33486c != mode) {
            this.f33486c = mode;
            getImpl().m38884M(mode);
        }
    }

    public void setCompatElevation(float f11) {
        getImpl().m38885N(f11);
    }

    public void setCompatElevationResource(@DimenRes int i11) {
        setCompatElevation(getResources().getDimension(i11));
    }

    public void setCompatHoveredFocusedTranslationZ(float f11) {
        getImpl().m38888Q(f11);
    }

    public void setCompatHoveredFocusedTranslationZResource(@DimenRes int i11) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i11));
    }

    public void setCompatPressedTranslationZ(float f11) {
        getImpl().m38892U(f11);
    }

    public void setCompatPressedTranslationZResource(@DimenRes int i11) {
        setCompatPressedTranslationZ(getResources().getDimension(i11));
    }

    public void setCustomSize(@Px int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i11 != this.f33492i) {
            this.f33492i = i11;
            requestLayout();
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        getImpl().m38907g0(f11);
    }

    public void setEnsureMinTouchTargetSize(boolean z11) {
        if (z11 != getImpl().m38915n()) {
            getImpl().m38886O(z11);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(@IdRes int i11) {
        this.f33499p.m72517f(i11);
    }

    public void setHideMotionSpec(@Nullable C18840g c18840g) {
        getImpl().m38887P(c18840g);
    }

    public void setHideMotionSpecResource(@AnimatorRes int i11) {
        setHideMotionSpec(C18840g.m60546d(getContext(), i11));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().m38903e0();
            if (this.f33487d != null) {
                m38849q();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int i11) {
        this.f33498o.m2314i(i11);
        m38849q();
    }

    public void setMaxImageSize(int i11) {
        this.f33494k = i11;
        getImpl().m38890S(i11);
    }

    public void setRippleColor(@ColorInt int i11) {
        setRippleColor(ColorStateList.valueOf(i11));
    }

    @Override // android.view.View
    public void setScaleX(float f11) {
        super.setScaleX(f11);
        getImpl().m38880I();
    }

    @Override // android.view.View
    public void setScaleY(float f11) {
        super.setScaleY(f11);
        getImpl().m38880I();
    }

    @RestrictTo
    @VisibleForTesting
    public void setShadowPaddingEnabled(boolean z11) {
        getImpl().m38894W(z11);
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        getImpl().m38895X(c11020a);
    }

    public void setShowMotionSpec(@Nullable C18840g c18840g) {
        getImpl().m38896Y(c18840g);
    }

    public void setShowMotionSpecResource(@AnimatorRes int i11) {
        setShowMotionSpec(C18840g.m60546d(getContext(), i11));
    }

    public void setSize(int i11) {
        this.f33492i = 0;
        if (i11 != this.f33491h) {
            this.f33491h = i11;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(@Nullable ColorStateList colorStateList) {
        if (this.f33487d != colorStateList) {
            this.f33487d = colorStateList;
            m38849q();
        }
    }

    public void setSupportImageTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.f33488e != mode) {
            this.f33488e = mode;
            m38849q();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f11) {
        super.setTranslationX(f11);
        getImpl().m38881J();
    }

    @Override // android.view.View
    public void setTranslationY(float f11) {
        super.setTranslationY(f11);
        getImpl().m38881J();
    }

    @Override // android.view.View
    public void setTranslationZ(float f11) {
        super.setTranslationZ(f11);
        getImpl().m38881J();
    }

    public void setUseCompatPadding(boolean z11) {
        if (this.f33495l != z11) {
            this.f33495l = z11;
            getImpl().mo38874C();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i11) {
        super.setVisibility(i11);
    }

    /* renamed from: t */
    public final AbstractC10927a.k m38852t(AbstractC10924b abstractC10924b) {
        if (abstractC10924b == null) {
            return null;
        }
        return new C10923a(abstractC10924b);
    }

    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.AbstractC1500c {

        /* renamed from: a */
        public Rect f33501a;

        /* renamed from: b */
        public AbstractC10924b f33502b;

        /* renamed from: c */
        public boolean f33503c;

        public BaseBehavior() {
            this.f33503c = true;
        }

        /* renamed from: J */
        private static boolean m38853J(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.C1502e) {
                return ((CoordinatorLayout.C1502e) layoutParams).m6560f() instanceof BottomSheetBehavior;
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public boolean mo6534f(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.f33496m;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        /* renamed from: K */
        public final void m38855K(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            Rect rect = floatingActionButton.f33496m;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.C1502e c1502e = (CoordinatorLayout.C1502e) floatingActionButton.getLayoutParams();
            int i11 = 0;
            int i12 = floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) c1502e).rightMargin ? rect.right : floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) c1502e).leftMargin ? -rect.left : 0;
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) c1502e).bottomMargin) {
                i11 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) c1502e).topMargin) {
                i11 = -rect.top;
            }
            if (i11 != 0) {
                ViewCompat.m7272j0(floatingActionButton, i11);
            }
            if (i12 != 0) {
                ViewCompat.m7270i0(floatingActionButton, i12);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public boolean mo6540l(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                m38859O(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!m38853J(view)) {
                return false;
            }
            m38860P(view, floatingActionButton);
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: M, reason: merged with bridge method [inline-methods] */
        public boolean mo6544p(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i11) {
            List listM6513r = coordinatorLayout.m6513r(floatingActionButton);
            int size = listM6513r.size();
            for (int i12 = 0; i12 < size; i12++) {
                View view = (View) listM6513r.get(i12);
                if (!(view instanceof AppBarLayout)) {
                    if (m38853J(view) && m38860P(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (m38859O(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.m6493I(floatingActionButton, i11);
            m38855K(coordinatorLayout, floatingActionButton);
            return true;
        }

        /* renamed from: N */
        public final boolean m38858N(View view, FloatingActionButton floatingActionButton) {
            return this.f33503c && ((CoordinatorLayout.C1502e) floatingActionButton.getLayoutParams()).m6559e() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        /* renamed from: O */
        public final boolean m38859O(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!m38858N(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f33501a == null) {
                this.f33501a = new Rect();
            }
            Rect rect = this.f33501a;
            AbstractC10943d.m39105a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.m38845m(this.f33502b, false);
                return true;
            }
            floatingActionButton.m38851s(this.f33502b, false);
            return true;
        }

        /* renamed from: P */
        public final boolean m38860P(View view, FloatingActionButton floatingActionButton) {
            if (!m38858N(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.C1502e) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.m38845m(this.f33502b, false);
                return true;
            }
            floatingActionButton.m38851s(this.f33502b, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: k */
        public void mo6539k(CoordinatorLayout.C1502e c1502e) {
            if (c1502e.f5925h == 0) {
                c1502e.f5925h = 80;
            }
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51436N3);
            this.f33503c = typedArrayObtainStyledAttributes.getBoolean(AbstractC17645m.f51450O3, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) throws Resources.NotFoundException {
        int i12 = f33484r;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33496m = new Rect();
        this.f33497n = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51934x3, i11, i12, new int[0]);
        this.f33485b = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51962z3);
        this.f33486c = AbstractC10946e0.m39129p(typedArrayM39242i.getInt(AbstractC17645m.f51254A3, -1), null);
        this.f33489f = AbstractC13952c.m49397a(context2, typedArrayM39242i, AbstractC17645m.f51394K3);
        this.f33491h = typedArrayM39242i.getInt(AbstractC17645m.f51324F3, -1);
        this.f33492i = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51310E3, 0);
        this.f33490g = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51268B3, 0);
        float dimension = typedArrayM39242i.getDimension(AbstractC17645m.f51282C3, 0.0f);
        float dimension2 = typedArrayM39242i.getDimension(AbstractC17645m.f51352H3, 0.0f);
        float dimension3 = typedArrayM39242i.getDimension(AbstractC17645m.f51380J3, 0.0f);
        this.f33495l = typedArrayM39242i.getBoolean(AbstractC17645m.f51422M3, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC17637e.f50930E0);
        setMaxImageSize(typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51366I3, 0));
        C18840g c18840gM60545c = C18840g.m60545c(context2, typedArrayM39242i, AbstractC17645m.f51408L3);
        C18840g c18840gM60545c2 = C18840g.m60545c(context2, typedArrayM39242i, AbstractC17645m.f51338G3);
        C11020a c11020aM39541m = C11020a.m39499g(context2, attributeSet, i11, i12, C11020a.f34072m).m39541m();
        boolean z11 = typedArrayM39242i.getBoolean(AbstractC17645m.f51296D3, false);
        setEnabled(typedArrayM39242i.getBoolean(AbstractC17645m.f51948y3, true));
        typedArrayM39242i.recycle();
        C0654k c0654k = new C0654k(this);
        this.f33498o = c0654k;
        c0654k.m2312g(attributeSet, i11);
        this.f33499p = new C22876b(this);
        getImpl().m38895X(c11020aM39541m);
        getImpl().mo38925x(this.f33485b, this.f33486c, this.f33489f, this.f33490g);
        getImpl().m38891T(dimensionPixelSize);
        getImpl().m38885N(dimension);
        getImpl().m38888Q(dimension2);
        getImpl().m38892U(dimension3);
        getImpl().m38896Y(c18840gM60545c);
        getImpl().m38887P(c18840gM60545c2);
        getImpl().m38886O(z11);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (this.f33489f != colorStateList) {
            this.f33489f = colorStateList;
            getImpl().mo38893V(this.f33489f);
        }
    }
}
