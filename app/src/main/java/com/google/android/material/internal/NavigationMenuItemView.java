package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.AbstractC0673t0;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.content.res.AbstractC1576a;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import k10.AbstractC17637e;
import k10.AbstractC17638f;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import p007a3.C0105y;
import p378l0.AbstractC18815a;
import p613t2.AbstractC21672a;

@RestrictTo
/* loaded from: classes5.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements InterfaceC0550i.a {

    /* renamed from: G */
    public static final int[] f33617G = {R.attr.state_checked};

    /* renamed from: A */
    public FrameLayout f33618A;

    /* renamed from: B */
    public C0547f f33619B;

    /* renamed from: C */
    public ColorStateList f33620C;

    /* renamed from: D */
    public boolean f33621D;

    /* renamed from: E */
    public Drawable f33622E;

    /* renamed from: F */
    public final C1665a f33623F;

    /* renamed from: v */
    public int f33624v;

    /* renamed from: w */
    public boolean f33625w;

    /* renamed from: x */
    public boolean f33626x;

    /* renamed from: y */
    public boolean f33627y;

    /* renamed from: z */
    public final CheckedTextView f33628z;

    /* renamed from: com.google.android.material.internal.NavigationMenuItemView$a */
    public class C10932a extends C1665a {
        public C10932a() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m327m0(NavigationMenuItemView.this.f33626x);
        }
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setActionView(@Nullable View view) {
        if (view != null) {
            if (this.f33618A == null) {
                this.f33618A = (FrameLayout) ((ViewStub) findViewById(AbstractC17639g.f51077g)).inflate();
            }
            this.f33618A.removeAllViews();
            this.f33618A.addView(view);
        }
    }

    /* renamed from: A */
    public final boolean m38955A() {
        return this.f33619B.getTitle() == null && this.f33619B.getIcon() == null && this.f33619B.getActionView() != null;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public C0547f getItemData() {
        return this.f33619B;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public void initialize(C0547f c0547f, int i11) {
        this.f33619B = c0547f;
        if (c0547f.getItemId() > 0) {
            setId(c0547f.getItemId());
        }
        setVisibility(c0547f.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            ViewCompat.m7206F0(this, m38957x());
        }
        setCheckable(c0547f.isCheckable());
        setChecked(c0547f.isChecked());
        setEnabled(c0547f.isEnabled());
        setTitle(c0547f.getTitle());
        setIcon(c0547f.getIcon());
        setActionView(c0547f.getActionView());
        setContentDescription(c0547f.getContentDescription());
        AbstractC0673t0.m2476a(this, c0547f.getTooltipText());
        m38956w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        C0547f c0547f = this.f33619B;
        if (c0547f != null && c0547f.isCheckable() && this.f33619B.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f33617G);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void setCheckable(boolean z11) {
        refreshDrawableState();
        if (this.f33626x != z11) {
            this.f33626x = z11;
            this.f33623F.mo7536l(this.f33628z, 2048);
        }
    }

    public void setChecked(boolean z11) {
        refreshDrawableState();
        this.f33628z.setChecked(z11);
        CheckedTextView checkedTextView = this.f33628z;
        checkedTextView.setTypeface(checkedTextView.getTypeface(), (z11 && this.f33627y) ? 1 : 0);
    }

    public void setHorizontalPadding(int i11) {
        setPadding(i11, getPaddingTop(), i11, getPaddingBottom());
    }

    public void setIcon(@Nullable Drawable drawable) {
        if (drawable != null) {
            if (this.f33621D) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = AbstractC21672a.m69447r(drawable).mutate();
                AbstractC21672a.m69444o(drawable, this.f33620C);
            }
            int i11 = this.f33624v;
            drawable.setBounds(0, 0, i11, i11);
        } else if (this.f33625w) {
            if (this.f33622E == null) {
                Drawable drawableM7004f = AbstractC1576a.m7004f(getResources(), AbstractC17638f.f51038m, getContext().getTheme());
                this.f33622E = drawableM7004f;
                if (drawableM7004f != null) {
                    int i12 = this.f33624v;
                    drawableM7004f.setBounds(0, 0, i12, i12);
                }
            }
            drawable = this.f33622E;
        }
        TextViewCompat.m7792j(this.f33628z, drawable, null, null, null);
    }

    public void setIconPadding(int i11) {
        this.f33628z.setCompoundDrawablePadding(i11);
    }

    public void setIconSize(@Dimension int i11) {
        this.f33624v = i11;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.f33620C = colorStateList;
        this.f33621D = colorStateList != null;
        C0547f c0547f = this.f33619B;
        if (c0547f != null) {
            setIcon(c0547f.getIcon());
        }
    }

    public void setMaxLines(int i11) {
        this.f33628z.setMaxLines(i11);
    }

    public void setNeedsEmptyIcon(boolean z11) {
        this.f33625w = z11;
    }

    public void setTextAppearance(int i11) {
        TextViewCompat.m7799q(this.f33628z, i11);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f33628z.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f33628z.setText(charSequence);
    }

    /* renamed from: w */
    public final void m38956w() {
        if (m38955A()) {
            this.f33628z.setVisibility(8);
            FrameLayout frameLayout = this.f33618A;
            if (frameLayout != null) {
                LinearLayoutCompat.C0594a c0594a = (LinearLayoutCompat.C0594a) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) c0594a).width = -1;
                this.f33618A.setLayoutParams(c0594a);
                return;
            }
            return;
        }
        this.f33628z.setVisibility(0);
        FrameLayout frameLayout2 = this.f33618A;
        if (frameLayout2 != null) {
            LinearLayoutCompat.C0594a c0594a2 = (LinearLayoutCompat.C0594a) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) c0594a2).width = -2;
            this.f33618A.setLayoutParams(c0594a2);
        }
    }

    /* renamed from: x */
    public final StateListDrawable m38957x() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(AbstractC18815a.f54479t, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f33617G, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    /* renamed from: y */
    public void m38958y(C0547f c0547f, boolean z11) {
        this.f33627y = z11;
        initialize(c0547f, 0);
    }

    /* renamed from: z */
    public void m38959z() {
        FrameLayout frameLayout = this.f33618A;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        this.f33628z.setCompoundDrawables(null, null, null, null);
    }

    public NavigationMenuItemView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f33627y = true;
        C10932a c10932a = new C10932a();
        this.f33623F = c10932a;
        setOrientation(0);
        LayoutInflater.from(context).inflate(AbstractC17641i.f51138l, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(AbstractC17637e.f50994k));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(AbstractC17639g.f51079h);
        this.f33628z = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        ViewCompat.m7196A0(checkedTextView, c10932a);
    }
}
