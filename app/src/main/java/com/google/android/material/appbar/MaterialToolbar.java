package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.Menu;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.AbstractC10938a0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.p125uc.webview.export.extension.UCCore;
import g20.AbstractC14700i;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p613t2.AbstractC21672a;
import v10.AbstractC22329c;

/* loaded from: classes5.dex */
public class MaterialToolbar extends Toolbar {

    /* renamed from: r0 */
    public static final int f32709r0 = AbstractC17644l.f51222R;

    /* renamed from: s0 */
    public static final ImageView.ScaleType[] f32710s0 = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};

    /* renamed from: W */
    public Integer f32711W;

    /* renamed from: c0 */
    public boolean f32712c0;

    /* renamed from: k0 */
    public boolean f32713k0;

    /* renamed from: p0 */
    public ImageView.ScaleType f32714p0;

    /* renamed from: q0 */
    public Boolean f32715q0;

    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50897t0);
    }

    /* renamed from: S */
    public final Pair m37855S(TextView textView, TextView textView2) {
        int measuredWidth = getMeasuredWidth();
        int i11 = measuredWidth / 2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = measuredWidth - getPaddingRight();
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8 && childAt != textView && childAt != textView2) {
                if (childAt.getRight() < i11 && childAt.getRight() > paddingLeft) {
                    paddingLeft = childAt.getRight();
                }
                if (childAt.getLeft() > i11 && childAt.getLeft() < paddingRight) {
                    paddingRight = childAt.getLeft();
                }
            }
        }
        return new Pair(Integer.valueOf(paddingLeft), Integer.valueOf(paddingRight));
    }

    /* renamed from: T */
    public final void m37856T(Context context) {
        Drawable background = getBackground();
        ColorStateList colorStateListValueOf = background == null ? ColorStateList.valueOf(0) : AbstractC22329c.m71222g(background);
        if (colorStateListValueOf != null) {
            MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
            materialShapeDrawable.setFillColor(colorStateListValueOf);
            materialShapeDrawable.m39485v(context);
            materialShapeDrawable.setElevation(ViewCompat.m7197B(this));
            ViewCompat.m7206F0(this, materialShapeDrawable);
        }
    }

    /* renamed from: U */
    public final void m37857U(View view, Pair pair) {
        int measuredWidth = getMeasuredWidth();
        int measuredWidth2 = view.getMeasuredWidth();
        int i11 = (measuredWidth / 2) - (measuredWidth2 / 2);
        int i12 = measuredWidth2 + i11;
        int iMax = Math.max(Math.max(((Integer) pair.first).intValue() - i11, 0), Math.max(i12 - ((Integer) pair.second).intValue(), 0));
        if (iMax > 0) {
            i11 += iMax;
            i12 -= iMax;
            view.measure(View.MeasureSpec.makeMeasureSpec(i12 - i11, UCCore.VERIFY_POLICY_QUICK), view.getMeasuredHeightAndState());
        }
        view.layout(i11, view.getTop(), i12, view.getBottom());
    }

    /* renamed from: V */
    public final void m37858V() {
        if (this.f32712c0 || this.f32713k0) {
            TextView textViewM39006g = AbstractC10938a0.m39006g(this);
            TextView textViewM39004e = AbstractC10938a0.m39004e(this);
            if (textViewM39006g == null && textViewM39004e == null) {
                return;
            }
            Pair pairM37855S = m37855S(textViewM39006g, textViewM39004e);
            if (this.f32712c0 && textViewM39006g != null) {
                m37857U(textViewM39006g, pairM37855S);
            }
            if (!this.f32713k0 || textViewM39004e == null) {
                return;
            }
            m37857U(textViewM39004e, pairM37855S);
        }
    }

    /* renamed from: W */
    public final Drawable m37859W(Drawable drawable) {
        if (drawable == null || this.f32711W == null) {
            return drawable;
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(drawable.mutate());
        AbstractC21672a.m69443n(drawableM69447r, this.f32711W.intValue());
        return drawableM69447r;
    }

    /* renamed from: X */
    public final void m37860X() {
        ImageView imageViewM39002c = AbstractC10938a0.m39002c(this);
        if (imageViewM39002c != null) {
            Boolean bool = this.f32715q0;
            if (bool != null) {
                imageViewM39002c.setAdjustViewBounds(bool.booleanValue());
            }
            ImageView.ScaleType scaleType = this.f32714p0;
            if (scaleType != null) {
                imageViewM39002c.setScaleType(scaleType);
            }
        }
    }

    @Nullable
    public ImageView.ScaleType getLogoScaleType() {
        return this.f32714p0;
    }

    @Nullable
    @ColorInt
    public Integer getNavigationIconTint() {
        return this.f32711W;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AbstractC14700i.m51800e(this);
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        m37858V();
        m37860X();
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float f11) {
        super.setElevation(f11);
        AbstractC14700i.m51799d(this, f11);
    }

    public void setLogoAdjustViewBounds(boolean z11) {
        Boolean bool = this.f32715q0;
        if (bool == null || bool.booleanValue() != z11) {
            this.f32715q0 = Boolean.valueOf(z11);
            requestLayout();
        }
    }

    public void setLogoScaleType(@NonNull ImageView.ScaleType scaleType) {
        if (this.f32714p0 != scaleType) {
            this.f32714p0 = scaleType;
            requestLayout();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable drawable) {
        super.setNavigationIcon(m37859W(drawable));
    }

    public void setNavigationIconTint(@ColorInt int i11) {
        this.f32711W = Integer.valueOf(i11);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public void setSubtitleCentered(boolean z11) {
        if (this.f32713k0 != z11) {
            this.f32713k0 = z11;
            requestLayout();
        }
    }

    public void setTitleCentered(boolean z11) {
        if (this.f32712c0 != z11) {
            this.f32712c0 = z11;
            requestLayout();
        }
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
        if (z11) {
            ((C0545d) menu).m1740h0();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialToolbar(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f32709r0;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        Context context2 = getContext();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(context2, attributeSet, AbstractC17645m.f51951y6, i11, i12, new int[0]);
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51271B6)) {
            setNavigationIconTint(typedArrayM39242i.getColor(AbstractC17645m.f51271B6, -1));
        }
        this.f32712c0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51299D6, false);
        this.f32713k0 = typedArrayM39242i.getBoolean(AbstractC17645m.f51285C6, false);
        int i13 = typedArrayM39242i.getInt(AbstractC17645m.f51257A6, -1);
        if (i13 >= 0) {
            ImageView.ScaleType[] scaleTypeArr = f32710s0;
            if (i13 < scaleTypeArr.length) {
                this.f32714p0 = scaleTypeArr[i13];
            }
        }
        if (typedArrayM39242i.hasValue(AbstractC17645m.f51965z6)) {
            this.f32715q0 = Boolean.valueOf(typedArrayM39242i.getBoolean(AbstractC17645m.f51965z6, false));
        }
        typedArrayM39242i.recycle();
        m37856T(context2);
    }
}
