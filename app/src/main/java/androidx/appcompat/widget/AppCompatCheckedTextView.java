package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.InterfaceC1734k;
import androidx.core.widget.TextViewCompat;
import p378l0.AbstractC18815a;
import p404m0.AbstractC19008a;

/* loaded from: classes3.dex */
public class AppCompatCheckedTextView extends CheckedTextView implements InterfaceC1734k {

    /* renamed from: a */
    public final C0642e f1957a;

    /* renamed from: b */
    public final C0640d f1958b;

    /* renamed from: c */
    public final C0668r f1959c;

    /* renamed from: d */
    public C0650i f1960d;

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54475p);
    }

    @NonNull
    private C0650i getEmojiTextViewHelper() {
        if (this.f1960d == null) {
            this.f1960d = new C0650i(this);
        }
        return this.f1960d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0668r c0668r = this.f1959c;
        if (c0668r != null) {
            c0668r.m2377b();
        }
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0642e c0642e = this.f1957a;
        if (c0642e != null) {
            c0642e.m2193a();
        }
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m7801s(super.getCustomSelectionActionModeCallback());
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCheckMarkTintList() {
        C0642e c0642e = this.f1957a;
        if (c0642e != null) {
            return c0642e.m2194b();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        C0642e c0642e = this.f1957a;
        if (c0642e != null) {
            return c0642e.m2195c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1959c.m2384j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1959c.m2385k();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return AbstractC0652j.m2283a(super.onCreateInputConnection(editorInfo), editorInfo, this);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().m2280d(z11);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@Nullable Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        C0642e c0642e = this.f1957a;
        if (c0642e != null) {
            c0642e.m2197e();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f1959c;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f1959c;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m7802t(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z11) {
        getEmojiTextViewHelper().m2281e(z11);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f1958b;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @RestrictTo
    public void setSupportCheckMarkTintList(@Nullable ColorStateList colorStateList) {
        C0642e c0642e = this.f1957a;
        if (c0642e != null) {
            c0642e.m2198f(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportCheckMarkTintMode(@Nullable PorterDuff.Mode mode) {
        C0642e c0642e = this.f1957a;
        if (c0642e != null) {
            c0642e.m2199g(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1959c.m2397w(colorStateList);
        this.f1959c.m2377b();
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1959c.m2398x(mode);
        this.f1959c.m2377b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C0668r c0668r = this.f1959c;
        if (c0668r != null) {
            c0668r.m2391q(context, i11);
        }
    }

    public AppCompatCheckedTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(C0657l0.m2331b(context), attributeSet, i11);
        AbstractC0655k0.m2318a(this, getContext());
        C0668r c0668r = new C0668r(this);
        this.f1959c = c0668r;
        c0668r.m2387m(attributeSet, i11);
        c0668r.m2377b();
        C0640d c0640d = new C0640d(this);
        this.f1958b = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0642e c0642e = new C0642e(this);
        this.f1957a = c0642e;
        c0642e.m2196d(attributeSet, i11);
        getEmojiTextViewHelper().m2279c(attributeSet, i11);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(@DrawableRes int i11) {
        setCheckMarkDrawable(AbstractC19008a.m60966b(getContext(), i11));
    }
}
