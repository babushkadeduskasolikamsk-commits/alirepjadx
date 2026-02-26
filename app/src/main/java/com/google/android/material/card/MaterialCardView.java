package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import g20.AbstractC14700i;
import g20.InterfaceC14705n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p404m0.AbstractC19008a;
import q10.C20345b;

/* loaded from: classes5.dex */
public class MaterialCardView extends CardView implements Checkable, InterfaceC14705n {

    /* renamed from: e */
    public static final int[] f33045e = {R.attr.state_checkable};

    /* renamed from: f */
    public static final int[] f33046f = {R.attr.state_checked};

    /* renamed from: g */
    public static final int[] f33047g = {AbstractC17635c.f50873h0};

    /* renamed from: h */
    public static final int f33048h = AbstractC17644l.f51205A;

    /* renamed from: a */
    public final C20345b f33049a;

    /* renamed from: b */
    public boolean f33050b;

    /* renamed from: c */
    public boolean f33051c;

    /* renamed from: d */
    public boolean f33052d;

    @Retention(RetentionPolicy.SOURCE)
    public @interface CheckedIconGravity {
    }

    /* renamed from: com.google.android.material.card.MaterialCardView$a */
    public interface InterfaceC10835a {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i11) {
        int i12 = f33048h;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33051c = false;
        this.f33052d = false;
        this.f33050b = true;
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(getContext(), attributeSet, AbstractC17645m.f51950y5, i11, i12, new int[0]);
        C20345b c20345b = new C20345b(this, attributeSet, i11, i12);
        this.f33049a = c20345b;
        c20345b.m65086L(super.getCardBackgroundColor());
        c20345b.m65103b0(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        c20345b.m65083I(typedArrayM39242i);
        typedArrayM39242i.recycle();
    }

    @NonNull
    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.f33049a.m65122l().getBounds());
        return rectF;
    }

    /* renamed from: b */
    public final void m38334b() {
        if (Build.VERSION.SDK_INT > 26) {
            this.f33049a.m65120k();
        }
    }

    /* renamed from: c */
    public boolean m38335c() {
        C20345b c20345b = this.f33049a;
        return c20345b != null && c20345b.m65080F();
    }

    /* renamed from: d */
    public boolean m38336d() {
        return this.f33052d;
    }

    /* renamed from: e */
    public void m38337e(int i11, int i12, int i13, int i14) {
        super.setContentPadding(i11, i12, i13, i14);
    }

    @Override // androidx.cardview.widget.CardView
    @NonNull
    public ColorStateList getCardBackgroundColor() {
        return this.f33049a.m65124m();
    }

    @NonNull
    public ColorStateList getCardForegroundColor() {
        return this.f33049a.m65125n();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    @Nullable
    public Drawable getCheckedIcon() {
        return this.f33049a.m65126o();
    }

    public int getCheckedIconGravity() {
        return this.f33049a.m65127p();
    }

    @Dimension
    public int getCheckedIconMargin() {
        return this.f33049a.m65128q();
    }

    @Dimension
    public int getCheckedIconSize() {
        return this.f33049a.m65129r();
    }

    @Nullable
    public ColorStateList getCheckedIconTint() {
        return this.f33049a.m65130s();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.f33049a.m65077C().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.f33049a.m65077C().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.f33049a.m65077C().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.f33049a.m65077C().top;
    }

    @FloatRange
    public float getProgress() {
        return this.f33049a.m65134w();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.f33049a.m65132u();
    }

    public ColorStateList getRippleColor() {
        return this.f33049a.m65135x();
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        return this.f33049a.m65136y();
    }

    @ColorInt
    @Deprecated
    public int getStrokeColor() {
        return this.f33049a.m65137z();
    }

    @Nullable
    public ColorStateList getStrokeColorStateList() {
        return this.f33049a.m65075A();
    }

    @Dimension
    public int getStrokeWidth() {
        return this.f33049a.m65076B();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f33051c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f33049a.m65111f0();
        AbstractC14700i.m51801f(this, this.f33049a.m65122l());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 3);
        if (m38335c()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33045e);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33046f);
        }
        if (m38336d()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33047g);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(m38335c());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        this.f33049a.m65084J(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.f33050b) {
            if (!this.f33049a.m65079E()) {
                this.f33049a.m65085K(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@ColorInt int i11) {
        this.f33049a.m65086L(ColorStateList.valueOf(i11));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f11) {
        super.setCardElevation(f11);
        this.f33049a.m65115h0();
    }

    public void setCardForegroundColor(@Nullable ColorStateList colorStateList) {
        this.f33049a.m65087M(colorStateList);
    }

    public void setCheckable(boolean z11) {
        this.f33049a.m65088N(z11);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        if (this.f33051c != z11) {
            toggle();
        }
    }

    public void setCheckedIcon(@Nullable Drawable drawable) {
        this.f33049a.m65091Q(drawable);
    }

    public void setCheckedIconGravity(int i11) {
        if (this.f33049a.m65127p() != i11) {
            this.f33049a.m65092R(i11);
        }
    }

    public void setCheckedIconMargin(@Dimension int i11) {
        this.f33049a.m65093S(i11);
    }

    public void setCheckedIconMarginResource(@DimenRes int i11) {
        if (i11 != -1) {
            this.f33049a.m65093S(getResources().getDimensionPixelSize(i11));
        }
    }

    public void setCheckedIconResource(@DrawableRes int i11) {
        this.f33049a.m65091Q(AbstractC19008a.m60966b(getContext(), i11));
    }

    public void setCheckedIconSize(@Dimension int i11) {
        this.f33049a.m65094T(i11);
    }

    public void setCheckedIconSizeResource(@DimenRes int i11) {
        if (i11 != 0) {
            this.f33049a.m65094T(getResources().getDimensionPixelSize(i11));
        }
    }

    public void setCheckedIconTint(@Nullable ColorStateList colorStateList) {
        this.f33049a.m65095U(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z11) {
        super.setClickable(z11);
        C20345b c20345b = this.f33049a;
        if (c20345b != null) {
            c20345b.m65111f0();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i11, int i12, int i13, int i14) {
        this.f33049a.m65103b0(i11, i12, i13, i14);
    }

    public void setDragged(boolean z11) {
        if (this.f33052d != z11) {
            this.f33052d = z11;
            refreshDrawableState();
            m38334b();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f11) {
        super.setMaxCardElevation(f11);
        this.f33049a.m65119j0();
    }

    public void setOnCheckedChangeListener(@Nullable InterfaceC10835a interfaceC10835a) {
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z11) {
        super.setPreventCornerOverlap(z11);
        this.f33049a.m65119j0();
        this.f33049a.m65113g0();
    }

    public void setProgress(@FloatRange float f11) {
        this.f33049a.m65097W(f11);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f11) {
        super.setRadius(f11);
        this.f33049a.m65096V(f11);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        this.f33049a.m65098X(colorStateList);
    }

    public void setRippleColorResource(@ColorRes int i11) {
        this.f33049a.m65098X(AbstractC19008a.m60965a(getContext(), i11));
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        setClipToOutline(c11020a.m39513u(getBoundsAsRectF()));
        this.f33049a.m65099Y(c11020a);
    }

    public void setStrokeColor(@ColorInt int i11) {
        setStrokeColor(ColorStateList.valueOf(i11));
    }

    public void setStrokeWidth(@Dimension int i11) {
        this.f33049a.m65101a0(i11);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z11) {
        super.setUseCompatPadding(z11);
        this.f33049a.m65119j0();
        this.f33049a.m65113g0();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (m38335c() && isEnabled()) {
            this.f33051c = !this.f33051c;
            refreshDrawableState();
            m38334b();
            this.f33049a.m65090P(this.f33051c, true);
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(@Nullable ColorStateList colorStateList) {
        this.f33049a.m65086L(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f33049a.m65100Z(colorStateList);
        invalidate();
    }
}
