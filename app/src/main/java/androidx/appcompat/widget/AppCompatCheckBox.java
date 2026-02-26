package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.InterfaceC1733j;
import androidx.core.widget.InterfaceC1734k;
import p378l0.AbstractC18815a;
import p404m0.AbstractC19008a;

/* loaded from: classes3.dex */
public class AppCompatCheckBox extends CheckBox implements InterfaceC1733j, InterfaceC1734k {

    /* renamed from: a */
    public final C0644f f1953a;

    /* renamed from: b */
    public final C0640d f1954b;

    /* renamed from: c */
    public final C0668r f1955c;

    /* renamed from: d */
    public C0650i f1956d;

    public AppCompatCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54474o);
    }

    @NonNull
    private C0650i getEmojiTextViewHelper() {
        if (this.f1956d == null) {
            this.f1956d = new C0650i(this);
        }
        return this.f1956d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0668r c0668r = this.f1955c;
        if (c0668r != null) {
            c0668r.m2377b();
        }
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Override // androidx.core.widget.InterfaceC1733j
    @Nullable
    @RestrictTo
    public ColorStateList getSupportButtonTintList() {
        C0644f c0644f = this.f1953a;
        if (c0644f != null) {
            return c0644f.m2208b();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportButtonTintMode() {
        C0644f c0644f = this.f1953a;
        if (c0644f != null) {
            return c0644f.m2209c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1955c.m2384j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1955c.m2385k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().m2280d(z11);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        C0644f c0644f = this.f1953a;
        if (c0644f != null) {
            c0644f.m2211e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f1955c;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f1955c;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    public void setEmojiCompatEnabled(boolean z11) {
        getEmojiTextViewHelper().m2281e(z11);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2277a(inputFilterArr));
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f1954b;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1733j
    @RestrictTo
    public void setSupportButtonTintList(@Nullable ColorStateList colorStateList) {
        C0644f c0644f = this.f1953a;
        if (c0644f != null) {
            c0644f.m2212f(colorStateList);
        }
    }

    @Override // androidx.core.widget.InterfaceC1733j
    @RestrictTo
    public void setSupportButtonTintMode(@Nullable PorterDuff.Mode mode) {
        C0644f c0644f = this.f1953a;
        if (c0644f != null) {
            c0644f.m2213g(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1955c.m2397w(colorStateList);
        this.f1955c.m2377b();
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1955c.m2398x(mode);
        this.f1955c.m2377b();
    }

    public AppCompatCheckBox(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(C0657l0.m2331b(context), attributeSet, i11);
        AbstractC0655k0.m2318a(this, getContext());
        C0644f c0644f = new C0644f(this);
        this.f1953a = c0644f;
        c0644f.m2210d(attributeSet, i11);
        C0640d c0640d = new C0640d(this);
        this.f1954b = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0668r c0668r = new C0668r(this);
        this.f1955c = c0668r;
        c0668r.m2387m(attributeSet, i11);
        getEmojiTextViewHelper().m2279c(attributeSet, i11);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(@DrawableRes int i11) {
        setButtonDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }
}
