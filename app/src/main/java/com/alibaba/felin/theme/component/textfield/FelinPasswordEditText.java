package com.alibaba.felin.theme.component.textfield;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.alibaba.wireless.security.SecExceptionCode;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p613t2.AbstractC21672a;
import p738xa.AbstractC22950a;
import p738xa.AbstractC22953d;

/* loaded from: classes4.dex */
public class FelinPasswordEditText extends AppCompatEditText {

    /* renamed from: g */
    public Drawable f15948g;

    /* renamed from: h */
    public Drawable f15949h;

    /* renamed from: i */
    public int f15950i;

    /* renamed from: j */
    public boolean f15951j;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ToggleType {
    }

    public FelinPasswordEditText(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m18823k(attributeSet, i11);
    }

    private void setHiddenIconFromType(int i11) {
        if (i11 == 0) {
            Drawable drawableM18817e = m18817e(AbstractC22950a.f67955a);
            this.f15949h = drawableM18817e;
            drawableM18817e.setAlpha(96);
        } else if (i11 == 1) {
            Drawable drawableM18817e2 = m18817e(AbstractC22950a.f67956b);
            this.f15949h = drawableM18817e2;
            drawableM18817e2.setAlpha(SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR);
        }
    }

    /* renamed from: e */
    public final Drawable m18817e(int i11) {
        return ContextCompat.m6903g(getContext(), i11).mutate();
    }

    /* renamed from: f */
    public final boolean m18818f() {
        return m18819g();
    }

    /* renamed from: g */
    public final boolean m18819g() {
        return getResources().getConfiguration().getLayoutDirection() != 1;
    }

    public Drawable[] getDrawables() {
        return getCompoundDrawablesRelative();
    }

    @ColorInt
    public int getTintColor() {
        return this.f15950i;
    }

    /* renamed from: h */
    public final boolean m18820h(MotionEvent motionEvent) {
        int x11 = (int) motionEvent.getX();
        Rect bounds = getDrawables()[2].getBounds();
        return (m18818f() && x11 >= getWidth() - bounds.width()) || (!m18818f() && x11 <= bounds.width());
    }

    /* renamed from: i */
    public final void m18821i(TypedArray typedArray) {
        this.f15948g = typedArray.getDrawable(AbstractC22953d.f67985A0);
        this.f15949h = typedArray.getDrawable(AbstractC22953d.f68124y0);
    }

    /* renamed from: j */
    public final void m18822j(TypedArray typedArray) {
        this.f15951j = typedArray.getBoolean(AbstractC22953d.f68127z0, false);
    }

    /* renamed from: k */
    public final void m18823k(AttributeSet attributeSet, int i11) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, AbstractC22953d.f68121x0, i11, 0);
        try {
            m18821i(typedArrayObtainStyledAttributes);
            m18825m(typedArrayObtainStyledAttributes);
            m18824l(typedArrayObtainStyledAttributes);
            m18822j(typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
            m18828p();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    /* renamed from: l */
    public final void m18824l(TypedArray typedArray) {
        this.f15950i = typedArray.getColor(AbstractC22953d.f67988B0, 0);
    }

    /* renamed from: m */
    public final void m18825m(TypedArray typedArray) {
        int i11 = typedArray.getInt(AbstractC22953d.f67991C0, 0);
        if (this.f15948g == null) {
            m18829q();
        }
        if (this.f15949h == null) {
            setHiddenIconFromType(i11);
        }
    }

    /* renamed from: n */
    public final void m18826n() {
        Drawable[] drawables = getDrawables();
        if (this.f15951j) {
            drawables[2] = this.f15948g;
        } else {
            drawables[2] = this.f15949h;
        }
        TextViewCompat.m7793k(this, drawables[0], drawables[1], m18830r(drawables[2]), drawables[3]);
    }

    /* renamed from: o */
    public final void m18827o() {
        if (this.f15951j) {
            setInputType(145);
        } else {
            setInputType(SecExceptionCode.SEC_ERROR_INIT_INDEX_ERROR);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 1 || !m18820h(motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        m18831s();
        return true;
    }

    /* renamed from: p */
    public final void m18828p() {
        m18827o();
        m18826n();
    }

    /* renamed from: q */
    public final void m18829q() {
        Drawable drawableM18817e = m18817e(AbstractC22950a.f67955a);
        this.f15948g = drawableM18817e;
        drawableM18817e.setAlpha(SecExceptionCode.SEC_ERROR_INIT_MEET_REVERSE_ERROR);
    }

    /* renamed from: r */
    public final Drawable m18830r(Drawable drawable) {
        if (this.f15950i == 0) {
            return drawable;
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(drawable);
        AbstractC21672a.m69443n(drawableM69447r, this.f15950i);
        return drawableM69447r;
    }

    /* renamed from: s */
    public void m18831s() {
        setPasswordVisible(!this.f15951j);
    }

    public void setHiddenDrawable(Drawable drawable) {
        this.f15949h = drawable;
        m18828p();
    }

    @Override // android.widget.TextView
    public void setInputType(int i11) {
        Typeface typeface = getTypeface();
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setInputType(i11);
        setTypeface(typeface);
        setSelection(selectionStart, selectionEnd);
    }

    public void setPasswordVisible(boolean z11) {
        this.f15951j = z11;
        m18828p();
    }

    public void setShownDrawable(Drawable drawable) {
        this.f15948g = drawable;
        m18828p();
    }

    public void setTintColor(@ColorInt int i11) {
        this.f15950i = i11;
        m18828p();
    }

    public void setTintColorRes(@ColorRes int i11) {
        this.f15950i = ContextCompat.m6900d(getContext(), i11);
        m18828p();
    }

    public void setToggleType(int i11) {
        m18829q();
        setHiddenIconFromType(i11);
        m18828p();
    }

    public void setHiddenDrawable(@DrawableRes int i11) {
        this.f15949h = ContextCompat.m6903g(getContext(), i11);
        m18828p();
    }

    public void setShownDrawable(@DrawableRes int i11) {
        this.f15948g = ContextCompat.m6903g(getContext(), i11);
        m18828p();
    }
}
