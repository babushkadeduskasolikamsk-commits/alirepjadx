package com.google.android.material.search;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.aliexpress.module.share.service.ShareConstants;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.internal.AbstractC10938a0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.MaterialShapeDrawable;
import g20.AbstractC14700i;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17638f;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p007a3.AbstractC0081b;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;
import t10.AbstractC21671a;

/* loaded from: classes5.dex */
public class SearchBar extends Toolbar {

    /* renamed from: B0 */
    public static final int f33921B0 = AbstractC17644l.f51244u;

    /* renamed from: A0 */
    public final AbstractC0081b.b f33922A0;

    /* renamed from: W */
    public final TextView f33923W;

    /* renamed from: c0 */
    public final boolean f33924c0;

    /* renamed from: k0 */
    public final boolean f33925k0;

    /* renamed from: p0 */
    public final C10996b f33926p0;

    /* renamed from: q0 */
    public final Drawable f33927q0;

    /* renamed from: r0 */
    public final boolean f33928r0;

    /* renamed from: s0 */
    public final boolean f33929s0;

    /* renamed from: t0 */
    public View f33930t0;

    /* renamed from: u0 */
    public Integer f33931u0;

    /* renamed from: v0 */
    public Drawable f33932v0;

    /* renamed from: w0 */
    public int f33933w0;

    /* renamed from: x0 */
    public boolean f33934x0;

    /* renamed from: y0 */
    public MaterialShapeDrawable f33935y0;

    /* renamed from: z0 */
    public final AccessibilityManager f33936z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C10991a();

        /* renamed from: c */
        public String f33937c;

        /* renamed from: com.google.android.material.search.SearchBar$SavedState$a */
        public class C10991a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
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

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            super.writeToParcel(parcel, i11);
            parcel.writeString(this.f33937c);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f33937c = parcel.readString();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: com.google.android.material.search.SearchBar$a */
    public class ViewOnAttachStateChangeListenerC10992a implements View.OnAttachStateChangeListener {
        public ViewOnAttachStateChangeListenerC10992a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AbstractC0081b.m225a(SearchBar.this.f33936z0, SearchBar.this.f33922A0);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            AbstractC0081b.m226b(SearchBar.this.f33936z0, SearchBar.this.f33922A0);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchBar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33921B0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33933w0 = -1;
        this.f33922A0 = new AbstractC0081b.b() { // from class: com.google.android.material.search.a
            @Override // p007a3.AbstractC0081b.b
            public final void onTouchExplorationStateChanged(boolean z11) {
                this.f33973a.setFocusableInTouchMode(z11);
            }
        };
        Context context2 = getContext();
        m39352i0(attributeSet);
        this.f33927q0 = AbstractC19008a.m60966b(context2, getDefaultNavigationIconResource());
        this.f33926p0 = new C10996b();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51841q8, i11, i12, new int[0]);
        C11020a c11020aM39541m = C11020a.m39497e(context2, attributeSet, i11, i12).m39541m();
        int color = typedArrayM39242i.getColor(AbstractC17645m.f51897u8, 0);
        float dimension = typedArrayM39242i.getDimension(AbstractC17645m.f51939x8, 0.0f);
        this.f33925k0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51911v8, true);
        this.f33934x0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51925w8, true);
        boolean z11 = typedArrayM39242i.getBoolean(AbstractC17645m.f51967z8, false);
        this.f33929s0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51953y8, false);
        this.f33928r0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51301D8, true);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51259A8)) {
            this.f33931u0 = Integer.valueOf(typedArrayM39242i.getColor(AbstractC17645m.f51259A8, -1));
        }
        int resourceId = typedArrayM39242i.getResourceId(AbstractC17645m.f51855r8, -1);
        String string = typedArrayM39242i.getString(AbstractC17645m.f51869s8);
        String string2 = typedArrayM39242i.getString(AbstractC17645m.f51883t8);
        float dimension2 = typedArrayM39242i.getDimension(AbstractC17645m.f51287C8, -1.0f);
        int color2 = typedArrayM39242i.getColor(AbstractC17645m.f51273B8, 0);
        typedArrayM39242i.recycle();
        if (!z11) {
            m39343X();
        }
        setClickable(true);
        setFocusable(true);
        LayoutInflater.from(context2).inflate(AbstractC17641i.f51125I, this);
        this.f33924c0 = true;
        this.f33923W = (TextView) findViewById(AbstractC17639g.f51059U);
        ViewCompat.m7214J0(this, dimension);
        m39344Y(resourceId, string, string2);
        m39342W(c11020aM39541m, color, dimension, dimension2, color2);
        this.f33936z0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        m39350f0();
    }

    /* renamed from: b0 */
    private Drawable m39340b0(Drawable drawable) {
        int iM69419d;
        if (!this.f33928r0 || drawable == null) {
            return drawable;
        }
        Integer num = this.f33931u0;
        if (num != null) {
            iM69419d = num.intValue();
        } else {
            iM69419d = AbstractC21671a.m69419d(this, drawable == this.f33927q0 ? AbstractC17635c.f50888p : AbstractC17635c.f50886o);
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(drawable.mutate());
        AbstractC21672a.m69443n(drawableM69447r, iM69419d);
        return drawableM69447r;
    }

    private void setNavigationIconDecorative(boolean z11) {
        ImageButton imageButtonM39003d = AbstractC10938a0.m39003d(this);
        if (imageButtonM39003d == null) {
            return;
        }
        imageButtonM39003d.setClickable(!z11);
        imageButtonM39003d.setFocusable(!z11);
        Drawable background = imageButtonM39003d.getBackground();
        if (background != null) {
            this.f33932v0 = background;
        }
        imageButtonM39003d.setBackgroundDrawable(z11 ? null : this.f33932v0);
    }

    /* renamed from: V */
    public final int m39341V(int i11, int i12) {
        return i11 == 0 ? i12 : i11;
    }

    /* renamed from: W */
    public final void m39342W(C11020a c11020a, int i11, float f11, float f12, int i12) {
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(c11020a);
        this.f33935y0 = materialShapeDrawable;
        materialShapeDrawable.m39485v(getContext());
        this.f33935y0.setElevation(f11);
        if (f12 >= 0.0f) {
            this.f33935y0.m39465E(f12, i12);
        }
        int iM69419d = AbstractC21671a.m69419d(this, AbstractC17635c.f50880l);
        this.f33935y0.setFillColor(ColorStateList.valueOf(i11));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(iM69419d);
        MaterialShapeDrawable materialShapeDrawable2 = this.f33935y0;
        ViewCompat.m7206F0(this, new RippleDrawable(colorStateListValueOf, materialShapeDrawable2, materialShapeDrawable2));
    }

    /* renamed from: X */
    public final void m39343X() {
        setNavigationIcon(getNavigationIcon() == null ? this.f33927q0 : getNavigationIcon());
        setNavigationIconDecorative(true);
    }

    /* renamed from: Y */
    public final void m39344Y(int i11, String str, String str2) {
        if (i11 != -1) {
            TextViewCompat.m7799q(this.f33923W, i11);
        }
        setText(str);
        setHint(str2);
        if (getNavigationIcon() == null) {
            AbstractC1682i.m7615e((ViewGroup.MarginLayoutParams) this.f33923W.getLayoutParams(), getResources().getDimensionPixelSize(AbstractC17637e.f50945M));
        }
    }

    /* renamed from: Z */
    public final void m39345Z() {
        View view = this.f33930t0;
        if (view == null) {
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredWidth2 = (getMeasuredWidth() / 2) - (measuredWidth / 2);
        int i11 = measuredWidth2 + measuredWidth;
        int measuredHeight = this.f33930t0.getMeasuredHeight();
        int measuredHeight2 = (getMeasuredHeight() / 2) - (measuredHeight / 2);
        m39346a0(this.f33930t0, measuredWidth2, measuredHeight2, i11, measuredHeight2 + measuredHeight);
    }

    /* renamed from: a0 */
    public final void m39346a0(View view, int i11, int i12, int i13, int i14) {
        if (ViewCompat.m7209H(this) == 1) {
            view.layout(getMeasuredWidth() - i13, i12, getMeasuredWidth() - i11, i14);
        } else {
            view.layout(i11, i12, i13, i14);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f33924c0 && this.f33930t0 == null && !(view instanceof ActionMenuView)) {
            this.f33930t0 = view;
            view.setAlpha(0.0f);
        }
        super.addView(view, i11, layoutParams);
    }

    /* renamed from: c0 */
    public final void m39347c0(int i11, int i12) {
        View view = this.f33930t0;
        if (view != null) {
            view.measure(i11, i12);
        }
    }

    /* renamed from: d0 */
    public final void m39348d0() throws Resources.NotFoundException {
        if (this.f33925k0 && (getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            Resources resources = getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(AbstractC17637e.f50941K);
            int dimensionPixelSize2 = resources.getDimensionPixelSize(getDefaultMarginVerticalResource());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.leftMargin = m39341V(marginLayoutParams.leftMargin, dimensionPixelSize);
            marginLayoutParams.topMargin = m39341V(marginLayoutParams.topMargin, dimensionPixelSize2);
            marginLayoutParams.rightMargin = m39341V(marginLayoutParams.rightMargin, dimensionPixelSize);
            marginLayoutParams.bottomMargin = m39341V(marginLayoutParams.bottomMargin, dimensionPixelSize2);
        }
    }

    /* renamed from: e0 */
    public final void m39349e0() {
        if (getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            AppBarLayout.LayoutParams layoutParams = (AppBarLayout.LayoutParams) getLayoutParams();
            if (this.f33934x0) {
                if (layoutParams.m37816c() == 0) {
                    layoutParams.m37820g(53);
                }
            } else if (layoutParams.m37816c() == 53) {
                layoutParams.m37820g(0);
            }
        }
    }

    /* renamed from: f0 */
    public final void m39350f0() {
        AccessibilityManager accessibilityManager = this.f33936z0;
        if (accessibilityManager != null) {
            if (accessibilityManager.isEnabled() && this.f33936z0.isTouchExplorationEnabled()) {
                setFocusableInTouchMode(true);
            }
            addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC10992a());
        }
    }

    @Nullable
    public View getCenterView() {
        return this.f33930t0;
    }

    public float getCompatElevation() {
        MaterialShapeDrawable materialShapeDrawable = this.f33935y0;
        return materialShapeDrawable != null ? materialShapeDrawable.getElevation() : ViewCompat.m7197B(this);
    }

    public float getCornerSize() {
        return this.f33935y0.getTopLeftCornerResolvedSize();
    }

    @DimenRes
    @RestrictTo
    public int getDefaultMarginVerticalResource() {
        return AbstractC17637e.f50943L;
    }

    @DrawableRes
    @RestrictTo
    public int getDefaultNavigationIconResource() {
        return AbstractC17638f.f51028c;
    }

    @Nullable
    public CharSequence getHint() {
        return this.f33923W.getHint();
    }

    public int getMenuResId() {
        return this.f33933w0;
    }

    @ColorInt
    public int getStrokeColor() {
        return this.f33935y0.getStrokeColor().getDefaultColor();
    }

    @Dimension
    public float getStrokeWidth() {
        return this.f33935y0.getStrokeWidth();
    }

    @NonNull
    public CharSequence getText() {
        return this.f33923W.getText();
    }

    @NonNull
    public TextView getTextView() {
        return this.f33923W;
    }

    /* renamed from: h0 */
    public void m39351h0() {
        this.f33926p0.m39402b(this);
    }

    /* renamed from: i0 */
    public final void m39352i0(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", ShareConstants.SHARE_TITLE) != null) {
            throw new UnsupportedOperationException("SearchBar does not support title. Use hint or text instead.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "subtitle") != null) {
            throw new UnsupportedOperationException("SearchBar does not support subtitle. Use hint or text instead.");
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        AbstractC14700i.m51801f(this, this.f33935y0);
        m39348d0();
        m39349e0();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(EditText.class.getCanonicalName());
        int i11 = Build.VERSION.SDK_INT;
        accessibilityNodeInfo.setEditable(isEnabled());
        CharSequence text = getText();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        if (i11 >= 26) {
            accessibilityNodeInfo.setHintText(getHint());
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (zIsEmpty) {
            text = getHint();
        }
        accessibilityNodeInfo.setText(text);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        m39345Z();
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        m39347c0(i11, i12);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m7910a());
        setText(savedState.f33937c);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        CharSequence text = getText();
        savedState.f33937c = text == null ? null : text.toString();
        return savedState;
    }

    public void setCenterView(@Nullable View view) {
        View view2 = this.f33930t0;
        if (view2 != null) {
            removeView(view2);
            this.f33930t0 = null;
        }
        if (view != null) {
            addView(view);
        }
    }

    public void setDefaultScrollFlagsEnabled(boolean z11) {
        this.f33934x0 = z11;
        m39349e0();
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        MaterialShapeDrawable materialShapeDrawable = this.f33935y0;
        if (materialShapeDrawable != null) {
            materialShapeDrawable.setElevation(f11);
        }
    }

    public void setHint(@Nullable CharSequence charSequence) {
        this.f33923W.setHint(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m39340b0(drawable));
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        if (this.f33929s0) {
            return;
        }
        super.setNavigationOnClickListener(onClickListener);
        setNavigationIconDecorative(onClickListener == null);
    }

    public void setOnLoadAnimationFadeInEnabled(boolean z11) {
        this.f33926p0.m39401a(z11);
    }

    public void setStrokeColor(@ColorInt int i11) {
        if (getStrokeColor() != i11) {
            this.f33935y0.setStrokeColor(ColorStateList.valueOf(i11));
        }
    }

    public void setStrokeWidth(@Dimension float f11) {
        if (getStrokeWidth() != f11) {
            this.f33935y0.setStrokeWidth(f11);
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    public void setText(@Nullable CharSequence charSequence) {
        this.f33923W.setText(charSequence);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    /* renamed from: x */
    public void mo2130x(int i11) {
        Menu menu = getMenu();
        boolean z11 = menu instanceof C0545d;
        if (z11) {
            ((C0545d) menu).m1742i0();
        }
        super.mo2130x(i11);
        this.f33933w0 = i11;
        if (z11) {
            ((C0545d) menu).m1740h0();
        }
    }

    public static class ScrollingViewBehavior extends AppBarLayout.ScrollingViewBehavior {

        /* renamed from: h */
        public boolean f33938h;

        public ScrollingViewBehavior() {
            this.f33938h = false;
        }

        @Override // m10.AbstractC19019d
        /* renamed from: T */
        public boolean mo39356T() {
            return true;
        }

        /* renamed from: Y */
        public final void m39357Y(AppBarLayout appBarLayout) throws Resources.NotFoundException {
            appBarLayout.setBackgroundColor(0);
            if (Build.VERSION.SDK_INT == 21) {
                appBarLayout.setOutlineProvider(null);
            } else {
                appBarLayout.setTargetElevation(0.0f);
            }
        }

        @Override // com.google.android.material.appbar.AppBarLayout.ScrollingViewBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC1500c
        /* renamed from: l */
        public boolean mo6540l(CoordinatorLayout coordinatorLayout, View view, View view2) throws Resources.NotFoundException {
            boolean zMo6540l = super.mo6540l(coordinatorLayout, view, view2);
            if (!this.f33938h && (view2 instanceof AppBarLayout)) {
                this.f33938h = true;
                m39357Y((AppBarLayout) view2);
            }
            return zMo6540l;
        }

        public ScrollingViewBehavior(@NonNull Context context, @Nullable AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f33938h = false;
        }
    }

    public void setHint(@StringRes int i11) {
        this.f33923W.setHint(i11);
    }

    public void setText(@StringRes int i11) {
        this.f33923W.setText(i11);
    }
}
