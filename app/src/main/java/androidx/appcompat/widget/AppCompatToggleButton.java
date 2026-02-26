package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.InterfaceC1734k;

/* loaded from: classes3.dex */
public class AppCompatToggleButton extends ToggleButton implements InterfaceC1734k {

    /* renamed from: a */
    public final C0640d f2025a;

    /* renamed from: b */
    public final C0668r f2026b;

    /* renamed from: c */
    public C0650i f2027c;

    public AppCompatToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    @NonNull
    private C0650i getEmojiTextViewHelper() {
        if (this.f2027c == null) {
            this.f2027c = new C0650i(this);
        }
        return this.f2027c;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0668r c0668r = this.f2026b;
        if (c0668r != null) {
            c0668r.m2377b();
        }
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2026b.m2384j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2026b.m2385k();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().m2280d(z11);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f2026b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f2026b;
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
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f2025a;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f2026b.m2397w(colorStateList);
        this.f2026b.m2377b();
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f2026b.m2398x(mode);
        this.f2026b.m2377b();
    }

    public AppCompatToggleButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        AbstractC0655k0.m2318a(this, getContext());
        C0640d c0640d = new C0640d(this);
        this.f2025a = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0668r c0668r = new C0668r(this);
        this.f2026b = c0668r;
        c0668r.m2387m(attributeSet, i11);
        getEmojiTextViewHelper().m2279c(attributeSet, i11);
    }
}
