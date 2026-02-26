package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.widget.InterfaceC1734k;
import androidx.core.widget.TextViewCompat;
import p378l0.AbstractC18815a;

/* loaded from: classes3.dex */
public class AppCompatButton extends Button implements InterfaceC1734k {

    /* renamed from: a */
    public final C0640d f1950a;

    /* renamed from: b */
    public final C0668r f1951b;

    /* renamed from: c */
    public C0650i f1952c;

    public AppCompatButton(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54473n);
    }

    @NonNull
    private C0650i getEmojiTextViewHelper() {
        if (this.f1952c == null) {
            this.f1952c = new C0650i(this);
        }
        return this.f1952c;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2377b();
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMaxTextSize() {
        if (AbstractC0685z0.f2527c) {
            return super.getAutoSizeMaxTextSize();
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            return c0668r.m2379e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMinTextSize() {
        if (AbstractC0685z0.f2527c) {
            return super.getAutoSizeMinTextSize();
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            return c0668r.m2380f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeStepGranularity() {
        if (AbstractC0685z0.f2527c) {
            return super.getAutoSizeStepGranularity();
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            return c0668r.m2381g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC0685z0.f2527c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        C0668r c0668r = this.f1951b;
        return c0668r != null ? c0668r.m2382h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo
    public int getAutoSizeTextType() {
        if (AbstractC0685z0.f2527c) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            return c0668r.m2383i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    @Nullable
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return TextViewCompat.m7801s(super.getCustomSelectionActionModeCallback());
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1951b.m2384j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1951b.m2385k();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2389o(z11, i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        C0668r c0668r = this.f1951b;
        if (c0668r == null || AbstractC0685z0.f2527c || !c0668r.m2386l()) {
            return;
        }
        this.f1951b.m2378c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().m2280d(z11);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i11, int i12, int i13, int i14) {
        if (AbstractC0685z0.f2527c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
            return;
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2394t(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i11) {
        if (AbstractC0685z0.f2527c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
            return;
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2395u(iArr, i11);
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeWithDefaults(int i11) {
        if (AbstractC0685z0.f2527c) {
            super.setAutoSizeTextTypeWithDefaults(i11);
            return;
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2396v(i11);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m7802t(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z11) {
        getEmojiTextViewHelper().m2281e(z11);
    }

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2277a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z11) {
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2393s(z11);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f1950a;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1951b.m2397w(colorStateList);
        this.f1951b.m2377b();
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1951b.m2398x(mode);
        this.f1951b.m2377b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2391q(context, i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i11, float f11) {
        if (AbstractC0685z0.f2527c) {
            super.setTextSize(i11, f11);
            return;
        }
        C0668r c0668r = this.f1951b;
        if (c0668r != null) {
            c0668r.m2373A(i11, f11);
        }
    }

    public AppCompatButton(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(C0657l0.m2331b(context), attributeSet, i11);
        AbstractC0655k0.m2318a(this, getContext());
        C0640d c0640d = new C0640d(this);
        this.f1950a = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0668r c0668r = new C0668r(this);
        this.f1951b = c0668r;
        c0668r.m2387m(attributeSet, i11);
        c0668r.m2377b();
        getEmojiTextViewHelper().m2279c(attributeSet, i11);
    }
}
