package com.alibaba.felin.theme.component.list;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p738xa.AbstractC22951b;
import p738xa.AbstractC22952c;
import p738xa.AbstractC22953d;

/* loaded from: classes4.dex */
public class FelinThemeListItemView extends FrameLayout {

    /* renamed from: a */
    public TextView f15937a;

    /* renamed from: b */
    public TextView f15938b;

    /* renamed from: c */
    public TextView f15939c;

    /* renamed from: d */
    public ImageView f15940d;

    /* renamed from: e */
    public ImageView f15941e;

    /* renamed from: f */
    public CharSequence f15942f;

    /* renamed from: g */
    public CharSequence f15943g;

    /* renamed from: h */
    public CharSequence f15944h;

    /* renamed from: i */
    public Drawable f15945i;

    /* renamed from: j */
    public Drawable f15946j;

    /* renamed from: k */
    public int f15947k;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ListItemVariant {
    }

    public FelinThemeListItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18813f(attributeSet, i11, 0);
    }

    /* renamed from: a */
    public final void m18808a() {
        this.f15937a = (TextView) findViewById(AbstractC22951b.f67962f);
        this.f15938b = (TextView) findViewById(AbstractC22951b.f67963g);
        this.f15939c = (TextView) findViewById(AbstractC22951b.f67964h);
        this.f15940d = (ImageView) findViewById(AbstractC22951b.f67961e);
        this.f15941e = (ImageView) findViewById(AbstractC22951b.f67960d);
    }

    /* renamed from: b */
    public final int m18809b(int i11) {
        switch (i11) {
            case 0:
                return AbstractC22952c.f67972g;
            case 1:
                return AbstractC22952c.f67975j;
            case 2:
                return AbstractC22952c.f67973h;
            case 3:
                return AbstractC22952c.f67974i;
            case 4:
                return AbstractC22952c.f67980o;
            case 5:
                return AbstractC22952c.f67983r;
            case 6:
                return AbstractC22952c.f67981p;
            case 7:
                return AbstractC22952c.f67982q;
            case 8:
                return AbstractC22952c.f67976k;
            case 9:
                return AbstractC22952c.f67979n;
            case 10:
                return AbstractC22952c.f67977l;
            case 11:
                return AbstractC22952c.f67978m;
            default:
                return AbstractC22952c.f67972g;
        }
    }

    /* renamed from: c */
    public final void m18810c(TypedArray typedArray) {
        setAvatar(typedArray.getDrawable(AbstractC22953d.f68103r0));
    }

    /* renamed from: d */
    public final void m18811d(TypedArray typedArray) {
        setIcon(typedArray.getDrawable(AbstractC22953d.f68106s0));
    }

    /* renamed from: e */
    public final void m18812e(TypedArray typedArray) {
        setPrimaryText(typedArray.getString(AbstractC22953d.f68112u0));
        setSecondaryText(typedArray.getString(AbstractC22953d.f68115v0));
        setTertiaryText(typedArray.getString(AbstractC22953d.f68118w0));
    }

    /* renamed from: f */
    public final void m18813f(AttributeSet attributeSet, int i11, int i12) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, AbstractC22953d.f68100q0, i11, i12);
        try {
            m18814g(typedArrayObtainStyledAttributes);
            m18812e(typedArrayObtainStyledAttributes);
            m18811d(typedArrayObtainStyledAttributes);
            m18810c(typedArrayObtainStyledAttributes);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: g */
    public final void m18814g(TypedArray typedArray) {
        setVariant(typedArray.getInt(AbstractC22953d.f68109t0, 0));
    }

    @Nullable
    public Drawable getAvatar() {
        ImageView imageView = this.f15941e;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    @Nullable
    public Drawable getIcon() {
        ImageView imageView = this.f15940d;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getPrimaryText() {
        return this.f15937a.getText();
    }

    @Nullable
    public CharSequence getSecondaryText() {
        TextView textView = this.f15938b;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    @Nullable
    public CharSequence getTertiaryText() {
        TextView textView = this.f15939c;
        if (textView != null) {
            return textView.getText();
        }
        return null;
    }

    public int getVariant() {
        return this.f15947k;
    }

    /* renamed from: h */
    public final void m18815h() {
        setIcon(this.f15945i);
        setAvatar(this.f15946j);
    }

    /* renamed from: i */
    public final void m18816i() {
        setPrimaryText(this.f15942f);
        setSecondaryText(this.f15943g);
        setTertiaryText(this.f15944h);
    }

    public void setAvatar(@DrawableRes int i11) {
        setAvatar(ContextCompat.m6903g(getContext(), i11));
    }

    public void setIcon(@DrawableRes int i11) {
        setIcon(ContextCompat.m6903g(getContext(), i11));
    }

    public void setPrimaryText(@StringRes int i11) {
        setPrimaryText(getContext().getString(i11));
    }

    public void setSecondaryText(@StringRes int i11) {
        setSecondaryText(getContext().getString(i11));
    }

    public void setTertiaryText(@StringRes int i11) {
        setTertiaryText(getContext().getString(i11));
    }

    public void setVariant(int i11) {
        this.f15947k = i11;
        int iM18809b = m18809b(i11);
        removeAllViews();
        LayoutInflater.from(getContext()).inflate(iM18809b, this);
        m18808a();
        m18816i();
        m18815h();
    }

    public void setAvatar(Drawable drawable) {
        this.f15946j = drawable;
        ImageView imageView = this.f15941e;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setIcon(Drawable drawable) {
        this.f15945i = drawable;
        ImageView imageView = this.f15940d;
        if (imageView != null) {
            imageView.setImageDrawable(drawable);
        }
    }

    public void setPrimaryText(CharSequence charSequence) {
        this.f15942f = charSequence;
        this.f15937a.setText(charSequence);
    }

    public void setSecondaryText(CharSequence charSequence) {
        this.f15943g = charSequence;
        TextView textView = this.f15938b;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public void setTertiaryText(CharSequence charSequence) {
        this.f15944h = charSequence;
        TextView textView = this.f15939c;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
