package com.alibaba.felin.theme.component.grid;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p738xa.AbstractC22951b;
import p738xa.AbstractC22952c;
import p738xa.AbstractC22953d;

/* loaded from: classes4.dex */
public class FelinThemeGridItemView extends FrameLayout {

    /* renamed from: a */
    public TextView f15925a;

    /* renamed from: b */
    public TextView f15926b;

    /* renamed from: c */
    public ImageView f15927c;

    /* renamed from: d */
    public CharSequence f15928d;

    /* renamed from: e */
    public CharSequence f15929e;

    /* renamed from: f */
    public Drawable f15930f;

    /* renamed from: g */
    public int f15931g;

    /* renamed from: h */
    public int f15932h;

    /* renamed from: i */
    public ColorStateList f15933i;

    /* renamed from: j */
    public ColorStateList f15934j;

    /* renamed from: k */
    public int f15935k;

    /* renamed from: l */
    public int f15936l;

    @Retention(RetentionPolicy.SOURCE)
    public @interface GridItemVariant {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface IconGravity {
    }

    public FelinThemeGridItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18803g(attributeSet, i11, 0);
    }

    @LayoutRes
    private int getOneLineIconLayout() {
        return this.f15936l == 1 ? AbstractC22952c.f67967b : AbstractC22952c.f67968c;
    }

    @LayoutRes
    private int getTwoLineIconLayout() {
        return this.f15936l == 1 ? AbstractC22952c.f67970e : AbstractC22952c.f67971f;
    }

    /* renamed from: a */
    public final void m18797a() {
        this.f15925a = (TextView) findViewById(AbstractC22951b.f67958b);
        this.f15926b = (TextView) findViewById(AbstractC22951b.f67959c);
        this.f15927c = (ImageView) findViewById(AbstractC22951b.f67957a);
    }

    /* renamed from: b */
    public final int m18798b(int i11) {
        return ContextCompat.m6900d(getContext(), i11);
    }

    /* renamed from: c */
    public final int m18799c(int i11) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i11 != 3 ? AbstractC22952c.f67966a : getTwoLineIconLayout() : AbstractC22952c.f67969d : getOneLineIconLayout() : AbstractC22952c.f67966a;
    }

    /* renamed from: d */
    public final void m18800d(TypedArray typedArray) {
        setIcon(typedArray.getDrawable(AbstractC22953d.f68079j0));
        this.f15936l = typedArray.getInt(AbstractC22953d.f68082k0, 0);
    }

    /* renamed from: e */
    public final void m18801e(TypedArray typedArray) {
        setPrimaryText(typedArray.getString(AbstractC22953d.f68088m0));
        setSecondaryText(typedArray.getString(AbstractC22953d.f68094o0));
    }

    /* renamed from: f */
    public final void m18802f(TypedArray typedArray) {
        int color = typedArray.getColor(AbstractC22953d.f68091n0, 0);
        if (color != 0) {
            setPrimaryTextColor(color);
        }
        int color2 = typedArray.getColor(AbstractC22953d.f68097p0, 0);
        if (color2 != 0) {
            setSecondaryTextColor(color2);
        }
    }

    /* renamed from: g */
    public final void m18803g(AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, AbstractC22953d.f68076i0, i11, i12);
        try {
            m18800d(typedArrayObtainStyledAttributes);
            m18804h(typedArrayObtainStyledAttributes);
            m18801e(typedArrayObtainStyledAttributes);
            m18802f(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @ColorInt
    public int getCurrentPrimaryTextColor() {
        return this.f15925a.getCurrentTextColor();
    }

    @ColorInt
    public int getCurrentSecondaryTextColor() {
        TextView textView = this.f15926b;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return 0;
    }

    public Drawable getIcon() {
        ImageView imageView = this.f15927c;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public int getIconGravity() {
        return this.f15936l;
    }

    public CharSequence getPrimaryText() {
        return this.f15925a.getText();
    }

    public ColorStateList getPrimaryTextColors() {
        return this.f15925a.getTextColors();
    }

    public CharSequence getSecondaryText() {
        TextView textView = this.f15926b;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public ColorStateList getSecondaryTextColors() {
        TextView textView = this.f15926b;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public int getVariant() {
        return this.f15935k;
    }

    /* renamed from: h */
    public final void m18804h(TypedArray typedArray) {
        setVariant(typedArray.getInt(AbstractC22953d.f68085l0, 0));
    }

    /* renamed from: i */
    public final void m18805i() {
        ColorStateList colorStateList = this.f15933i;
        if (colorStateList != null) {
            setPrimaryTextColor(colorStateList);
        }
        int i11 = this.f15931g;
        if (i11 != 0) {
            setPrimaryTextColor(i11);
        }
    }

    /* renamed from: j */
    public final void m18806j() {
        ColorStateList colorStateList = this.f15934j;
        if (colorStateList != null) {
            setSecondaryTextColor(colorStateList);
        }
        int i11 = this.f15932h;
        if (i11 != 0) {
            setSecondaryTextColor(i11);
        }
    }

    /* renamed from: k */
    public final void m18807k() {
        setPrimaryText(this.f15928d);
        m18805i();
        setSecondaryText(this.f15929e);
        m18806j();
    }

    public void setIcon(@DrawableRes int i11) {
        setIcon(ContextCompat.m6903g(getContext(), i11));
    }

    public void setIconGravity(int i11) {
        this.f15936l = i11;
        setVariant(this.f15935k);
    }

    public void setPrimaryText(@StringRes int i11) {
        setPrimaryText(getContext().getString(i11));
    }

    public void setPrimaryTextColor(ColorStateList colorStateList) {
        this.f15933i = colorStateList;
        this.f15925a.setTextColor(colorStateList);
    }

    public void setPrimaryTextColorRes(@ColorRes int i11) {
        setPrimaryTextColor(m18798b(i11));
    }

    public void setSecondaryText(@StringRes int i11) {
        setSecondaryText(getContext().getString(i11));
    }

    public void setSecondaryTextColor(ColorStateList colorStateList) {
        this.f15934j = colorStateList;
        TextView textView = this.f15926b;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setSecondaryTextColorRes(@ColorRes int i11) {
        setSecondaryTextColor(m18798b(i11));
    }

    public void setVariant(int i11) {
        this.f15935k = i11;
        int iM18799c = m18799c(i11);
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(iM18799c, this);
        m18797a();
        m18807k();
        setIcon(this.f15930f);
    }

    public void setIcon(Drawable drawable) {
        this.f15930f = drawable;
        ImageView imageView = this.f15927c;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setPrimaryText(CharSequence charSequence) {
        this.f15928d = charSequence;
        this.f15925a.setText(charSequence);
    }

    public void setSecondaryText(CharSequence charSequence) {
        this.f15929e = charSequence;
        TextView textView = this.f15926b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setPrimaryTextColor(@ColorInt int i11) {
        this.f15931g = i11;
        this.f15925a.setTextColor(i11);
    }

    public void setSecondaryTextColor(@ColorInt int i11) {
        this.f15932h = i11;
        TextView textView = this.f15926b;
        if (textView != null) {
            textView.setTextColor(i11);
        }
    }
}
