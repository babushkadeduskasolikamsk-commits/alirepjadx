package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import d20.AbstractC13952c;
import g20.AbstractC14700i;
import g20.InterfaceC14705n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;

/* loaded from: classes5.dex */
public class MaterialButton extends AppCompatButton implements Checkable, InterfaceC14705n {

    /* renamed from: r */
    public static final int[] f32986r = {R.attr.state_checkable};

    /* renamed from: s */
    public static final int[] f32987s = {R.attr.state_checked};

    /* renamed from: t */
    public static final int f32988t = AbstractC17644l.f51249z;

    /* renamed from: d */
    public final C10834a f32989d;

    /* renamed from: e */
    public final LinkedHashSet f32990e;

    /* renamed from: f */
    public InterfaceC10828a f32991f;

    /* renamed from: g */
    public PorterDuff.Mode f32992g;

    /* renamed from: h */
    public ColorStateList f32993h;

    /* renamed from: i */
    public Drawable f32994i;

    /* renamed from: j */
    public String f32995j;

    /* renamed from: k */
    public int f32996k;

    /* renamed from: l */
    public int f32997l;

    /* renamed from: m */
    public int f32998m;

    /* renamed from: n */
    public int f32999n;

    /* renamed from: o */
    public boolean f33000o;

    /* renamed from: p */
    public boolean f33001p;

    /* renamed from: q */
    public int f33002q;

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconGravity {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10827a();

        /* renamed from: c */
        public boolean f33003c;

        /* renamed from: com.google.android.material.button.MaterialButton$SavedState$a */
        public class C10827a implements Parcelable.ClassLoaderCreator {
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

        /* renamed from: b */
        public final void m38262b(Parcel parcel) {
            this.f33003c = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeInt(this.f33003c ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            m38262b(parcel);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButton$a */
    public interface InterfaceC10828a {
        /* renamed from: a */
        void mo38266a(MaterialButton materialButton, boolean z11);
    }

    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50835D);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        return textAlignment != 1 ? (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER : getGravityTextAlignment();
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        return gravity != 1 ? (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i11 = 0; i11 < lineCount; i11++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i11));
        }
        return (int) Math.ceil(fMax);
    }

    /* renamed from: a */
    public boolean m38253a() {
        C10834a c10834a = this.f32989d;
        return c10834a != null && c10834a.m38322p();
    }

    /* renamed from: b */
    public final boolean m38254b() {
        int i11 = this.f33002q;
        return i11 == 3 || i11 == 4;
    }

    /* renamed from: c */
    public final boolean m38255c() {
        int i11 = this.f33002q;
        return i11 == 1 || i11 == 2;
    }

    /* renamed from: d */
    public final boolean m38256d() {
        int i11 = this.f33002q;
        return i11 == 16 || i11 == 32;
    }

    /* renamed from: e */
    public final boolean m38257e() {
        return ViewCompat.m7209H(this) == 1;
    }

    /* renamed from: f */
    public final boolean m38258f() {
        C10834a c10834a = this.f32989d;
        return (c10834a == null || c10834a.m38321o()) ? false : true;
    }

    /* renamed from: g */
    public final void m38259g() {
        if (m38255c()) {
            TextViewCompat.m7792j(this, this.f32994i, null, null, null);
        } else if (m38254b()) {
            TextViewCompat.m7792j(this, null, null, this.f32994i, null);
        } else if (m38256d()) {
            TextViewCompat.m7792j(this, null, this.f32994i, null, null);
        }
    }

    @NonNull
    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.f32995j)) {
            return (m38253a() ? CompoundButton.class : Button.class).getName();
        }
        return this.f32995j;
    }

    @Override // android.view.View
    @Nullable
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    @Nullable
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    @Px
    public int getCornerRadius() {
        if (m38258f()) {
            return this.f32989d.m38308b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f32994i;
    }

    public int getIconGravity() {
        return this.f33002q;
    }

    @Px
    public int getIconPadding() {
        return this.f32999n;
    }

    @Px
    public int getIconSize() {
        return this.f32996k;
    }

    public ColorStateList getIconTint() {
        return this.f32993h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f32992g;
    }

    @Dimension
    public int getInsetBottom() {
        return this.f32989d.m38309c();
    }

    @Dimension
    public int getInsetTop() {
        return this.f32989d.m38310d();
    }

    @Nullable
    public ColorStateList getRippleColor() {
        if (m38258f()) {
            return this.f32989d.m38314h();
        }
        return null;
    }

    @Override // g20.InterfaceC14705n
    @NonNull
    public C11020a getShapeAppearanceModel() {
        if (m38258f()) {
            return this.f32989d.m38315i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (m38258f()) {
            return this.f32989d.m38316j();
        }
        return null;
    }

    @Px
    public int getStrokeWidth() {
        if (m38258f()) {
            return this.f32989d.m38317k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        return m38258f() ? this.f32989d.m38318l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return m38258f() ? this.f32989d.m38319m() : super.getSupportBackgroundTintMode();
    }

    /* renamed from: h */
    public final void m38260h(boolean z11) {
        Drawable drawable = this.f32994i;
        if (drawable != null) {
            Drawable drawableMutate = AbstractC21672a.m69447r(drawable).mutate();
            this.f32994i = drawableMutate;
            AbstractC21672a.m69444o(drawableMutate, this.f32993h);
            PorterDuff.Mode mode = this.f32992g;
            if (mode != null) {
                AbstractC21672a.m69445p(this.f32994i, mode);
            }
            int intrinsicWidth = this.f32996k;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f32994i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f32996k;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f32994i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f32994i;
            int i11 = this.f32997l;
            int i12 = this.f32998m;
            drawable2.setBounds(i11, i12, intrinsicWidth + i11, intrinsicHeight + i12);
            this.f32994i.setVisible(true, z11);
        }
        if (z11) {
            m38259g();
            return;
        }
        Drawable[] drawableArrM7783a = TextViewCompat.m7783a(this);
        Drawable drawable3 = drawableArrM7783a[0];
        Drawable drawable4 = drawableArrM7783a[1];
        Drawable drawable5 = drawableArrM7783a[2];
        if ((!m38255c() || drawable3 == this.f32994i) && ((!m38254b() || drawable5 == this.f32994i) && (!m38256d() || drawable4 == this.f32994i))) {
            return;
        }
        m38259g();
    }

    /* renamed from: i */
    public final void m38261i(int i11, int i12) {
        if (this.f32994i == null || getLayout() == null) {
            return;
        }
        if (!m38255c() && !m38254b()) {
            if (m38256d()) {
                this.f32997l = 0;
                if (this.f33002q == 16) {
                    this.f32998m = 0;
                    m38260h(false);
                    return;
                }
                int intrinsicHeight = this.f32996k;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f32994i.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i12 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f32999n) - getPaddingBottom()) / 2);
                if (this.f32998m != iMax) {
                    this.f32998m = iMax;
                    m38260h(false);
                    return;
                }
                return;
            }
            return;
        }
        this.f32998m = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i13 = this.f33002q;
        if (i13 == 1 || i13 == 3 || ((i13 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i13 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.f32997l = 0;
            m38260h(false);
            return;
        }
        int intrinsicWidth = this.f32996k;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f32994i.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i11 - getTextLayoutWidth()) - ViewCompat.m7219M(this)) - intrinsicWidth) - this.f32999n) - ViewCompat.m7221N(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (m38257e() != (this.f33002q == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.f32997l != textLayoutWidth) {
            this.f32997l = textLayoutWidth;
            m38260h(false);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f33000o;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (m38258f()) {
            AbstractC14700i.m51801f(this, this.f32989d.m38312f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 2);
        if (m38253a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32986r);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f32987s);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(m38253a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        C10834a c10834a;
        super.onLayout(z11, i11, i12, i13, i14);
        if (Build.VERSION.SDK_INT == 21 && (c10834a = this.f32989d) != null) {
            c10834a.m38304J(i14 - i12, i13 - i11);
        }
        m38261i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        setChecked(savedState.f33003c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f33003c = this.f33000o;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        m38261i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.f32989d.m38323q()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.f32994i != null) {
            if (this.f32994i.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public void setA11yClassName(@Nullable String str) {
        this.f32995j = str;
    }

    @Override // android.view.View
    public void setBackground(@NonNull Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int i11) {
        if (m38258f()) {
            this.f32989d.m38325s(i11);
        } else {
            super.setBackgroundColor(i11);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(@NonNull Drawable drawable) {
        if (!m38258f()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
        } else {
            this.f32989d.m38326t();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        setBackgroundDrawable(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(@Nullable ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z11) {
        if (m38258f()) {
            this.f32989d.m38327u(z11);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z11) {
        if (m38253a() && isEnabled() && this.f33000o != z11) {
            this.f33000o = z11;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).m38280m(this, this.f33000o);
            }
            if (this.f33001p) {
                return;
            }
            this.f33001p = true;
            Iterator it = this.f32990e.iterator();
            if (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                throw null;
            }
            this.f33001p = false;
        }
    }

    public void setCornerRadius(@Px int i11) {
        if (m38258f()) {
            this.f32989d.m38328v(i11);
        }
    }

    public void setCornerRadiusResource(@DimenRes int i11) {
        if (m38258f()) {
            setCornerRadius(getResources().getDimensionPixelSize(i11));
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        if (m38258f()) {
            this.f32989d.m38312f().setElevation(f11);
        }
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (this.f32994i != drawable) {
            this.f32994i = drawable;
            m38260h(true);
            m38261i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i11) {
        if (this.f33002q != i11) {
            this.f33002q = i11;
            m38261i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(@Px int i11) {
        if (this.f32999n != i11) {
            this.f32999n = i11;
            setCompoundDrawablePadding(i11);
        }
    }

    public void setIconResource(@DrawableRes int i11) {
        setIcon(i11 != 0 ? AbstractC19008a.m60966b(getContext(), i11) : null);
    }

    public void setIconSize(@Px int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f32996k != i11) {
            this.f32996k = i11;
            m38260h(true);
        }
    }

    public void setIconTint(@Nullable ColorStateList colorStateList) {
        if (this.f32993h != colorStateList) {
            this.f32993h = colorStateList;
            m38260h(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f32992g != mode) {
            this.f32992g = mode;
            m38260h(false);
        }
    }

    public void setIconTintResource(@ColorRes int i11) {
        setIconTint(AbstractC19008a.m60965a(getContext(), i11));
    }

    public void setInsetBottom(@Dimension int i11) {
        this.f32989d.m38329w(i11);
    }

    public void setInsetTop(@Dimension int i11) {
        this.f32989d.m38330x(i11);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(@Nullable InterfaceC10828a interfaceC10828a) {
        this.f32991f = interfaceC10828a;
    }

    @Override // android.view.View
    public void setPressed(boolean z11) {
        InterfaceC10828a interfaceC10828a = this.f32991f;
        if (interfaceC10828a != null) {
            interfaceC10828a.mo38266a(this, z11);
        }
        super.setPressed(z11);
    }

    public void setRippleColor(@Nullable ColorStateList colorStateList) {
        if (m38258f()) {
            this.f32989d.m38331y(colorStateList);
        }
    }

    public void setRippleColorResource(@ColorRes int i11) {
        if (m38258f()) {
            setRippleColor(AbstractC19008a.m60965a(getContext(), i11));
        }
    }

    @Override // g20.InterfaceC14705n
    public void setShapeAppearanceModel(@NonNull C11020a c11020a) {
        if (!m38258f()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f32989d.m38332z(c11020a);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z11) {
        if (m38258f()) {
            this.f32989d.m38295A(z11);
        }
    }

    public void setStrokeColor(@Nullable ColorStateList colorStateList) {
        if (m38258f()) {
            this.f32989d.m38296B(colorStateList);
        }
    }

    public void setStrokeColorResource(@ColorRes int i11) {
        if (m38258f()) {
            setStrokeColor(AbstractC19008a.m60965a(getContext(), i11));
        }
    }

    public void setStrokeWidth(@Px int i11) {
        if (m38258f()) {
            this.f32989d.m38297C(i11);
        }
    }

    public void setStrokeWidthResource(@DimenRes int i11) {
        if (m38258f()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i11));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        if (m38258f()) {
            this.f32989d.m38298D(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        if (m38258f()) {
            this.f32989d.m38299E(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    @RequiresApi
    public void setTextAlignment(int i11) {
        super.setTextAlignment(i11);
        m38261i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z11) {
        this.f32989d.m38300F(z11);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f33000o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f32988t;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f32990e = new LinkedHashSet();
        this.f33000o = false;
        this.f33001p = false;
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51297D4, i11, i12, new int[0]);
        this.f32999n = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51479Q4, 0);
        this.f32992g = AbstractC10946e0.m39129p(typedArrayM39242i.getInt(AbstractC17645m.f51521T4, -1), PorterDuff.Mode.SRC_IN);
        this.f32993h = AbstractC13952c.m49397a(getContext(), typedArrayM39242i, AbstractC17645m.f51507S4);
        this.f32994i = AbstractC13952c.m49401e(getContext(), typedArrayM39242i, AbstractC17645m.f51451O4);
        this.f33002q = typedArrayM39242i.getInteger(AbstractC17645m.f51465P4, 1);
        this.f32996k = typedArrayM39242i.getDimensionPixelSize(AbstractC17645m.f51493R4, 0);
        C10834a c10834a = new C10834a(this, C11020a.m39497e(context2, attributeSet, i11, i12).m39541m());
        this.f32989d = c10834a;
        c10834a.m38324r(typedArrayM39242i);
        typedArrayM39242i.recycle();
        setCompoundDrawablePadding(this.f32999n);
        m38260h(this.f32994i != null);
    }
}
