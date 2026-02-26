package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.AbstractC0272a;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.widget.InterfaceC1734k;
import androidx.core.widget.TextViewCompat;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import p404m0.AbstractC19008a;
import p598s2.AbstractC21377f;
import p802z2.AbstractC23302d;

/* loaded from: classes.dex */
public class AppCompatTextView extends TextView implements InterfaceC1734k {

    /* renamed from: a */
    public final C0640d f2015a;

    /* renamed from: b */
    public final C0668r f2016b;

    /* renamed from: c */
    public final C0666q f2017c;

    /* renamed from: d */
    public C0650i f2018d;

    /* renamed from: e */
    public boolean f2019e;

    /* renamed from: f */
    public InterfaceC0589a f2020f;

    /* renamed from: g */
    public Future f2021g;

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$a */
    public interface InterfaceC0589a {
        /* renamed from: a */
        void mo1947a(int[] iArr, int i11);

        /* renamed from: b */
        void mo1948b(int i11);

        /* renamed from: c */
        int mo1949c();

        /* renamed from: d */
        int mo1950d();

        /* renamed from: e */
        void mo1951e(int i11, float f11);

        /* renamed from: f */
        int[] mo1952f();

        /* renamed from: g */
        TextClassifier mo1953g();

        /* renamed from: h */
        int mo1954h();

        /* renamed from: i */
        void mo1955i(TextClassifier textClassifier);

        /* renamed from: j */
        void mo1956j(int i11, int i12, int i13, int i14);

        /* renamed from: k */
        void mo1957k(int i11);

        /* renamed from: l */
        int mo1958l();

        /* renamed from: m */
        void mo1959m(int i11);
    }

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$b */
    public class C0590b implements InterfaceC0589a {
        public C0590b() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: a */
        public void mo1947a(int[] iArr, int i11) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: b */
        public void mo1948b(int i11) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: c */
        public int mo1949c() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: d */
        public int mo1950d() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: e */
        public void mo1951e(int i11, float f11) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: f */
        public int[] mo1952f() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: g */
        public TextClassifier mo1953g() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: h */
        public int mo1954h() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: i */
        public void mo1955i(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: j */
        public void mo1956j(int i11, int i12, int i13, int i14) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: k */
        public void mo1957k(int i11) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: l */
        public int mo1958l() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: m */
        public void mo1959m(int i11) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i11);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$c */
    public class C0591c extends C0590b {
        public C0591c() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C0590b, androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: b */
        public void mo1948b(int i11) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i11);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C0590b, androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: k */
        public void mo1957k(int i11) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i11);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatTextView$d */
    public class C0592d extends C0591c {
        public C0592d() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.C0590b, androidx.appcompat.widget.AppCompatTextView.InterfaceC0589a
        /* renamed from: e */
        public void mo1951e(int i11, float f11) {
            AppCompatTextView.super.setLineHeight(i11, f11);
        }
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    @NonNull
    private C0650i getEmojiTextViewHelper() {
        if (this.f2018d == null) {
            this.f2018d = new C0650i(this);
        }
        return this.f2018d;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2377b();
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMaxTextSize() {
        if (AbstractC0685z0.f2527c) {
            return getSuperCaller().mo1954h();
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            return c0668r.m2379e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeMinTextSize() {
        if (AbstractC0685z0.f2527c) {
            return getSuperCaller().mo1950d();
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            return c0668r.m2380f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int getAutoSizeStepGranularity() {
        if (AbstractC0685z0.f2527c) {
            return getSuperCaller().mo1958l();
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            return c0668r.m2381g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    @RestrictTo
    public int[] getAutoSizeTextAvailableSizes() {
        if (AbstractC0685z0.f2527c) {
            return getSuperCaller().mo1952f();
        }
        C0668r c0668r = this.f2016b;
        return c0668r != null ? c0668r.m2382h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    @RestrictTo
    public int getAutoSizeTextType() {
        if (AbstractC0685z0.f2527c) {
            return getSuperCaller().mo1949c() == 1 ? 1 : 0;
        }
        C0668r c0668r = this.f2016b;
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

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return TextViewCompat.m7784b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return TextViewCompat.m7785c(this);
    }

    @RequiresApi
    @UiThread
    public InterfaceC0589a getSuperCaller() {
        if (this.f2020f == null) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f2020f = new C0592d();
            } else if (i11 >= 28) {
                this.f2020f = new C0591c();
            } else if (i11 >= 26) {
                this.f2020f = new C0590b();
            }
        }
        return this.f2020f;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f2016b.m2384j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f2016b.m2385k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        m1946p();
        return super.getText();
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi
    public TextClassifier getTextClassifier() {
        C0666q c0666q;
        return (Build.VERSION.SDK_INT >= 28 || (c0666q = this.f2017c) == null) ? getSuperCaller().mo1953g() : c0666q.m2369a();
    }

    @NonNull
    public AbstractC23302d.a getTextMetricsParamsCompat() {
        return TextViewCompat.m7789g(this);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f2016b.m2392r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AbstractC0652j.m2283a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30 || i11 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2389o(z11, i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        m1946p();
        super.onMeasure(i11, i12);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        C0668r c0668r = this.f2016b;
        if (c0668r == null || AbstractC0685z0.f2527c || !c0668r.m2386l()) {
            return;
        }
        this.f2016b.m2378c();
    }

    /* renamed from: p */
    public final void m1946p() {
        Future future = this.f2021g;
        if (future != null) {
            try {
                this.f2021g = null;
                AbstractC0272a.m854a(future.get());
                TextViewCompat.m7798p(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z11) {
        super.setAllCaps(z11);
        getEmojiTextViewHelper().m2280d(z11);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i11, int i12, int i13, int i14) {
        if (AbstractC0685z0.f2527c) {
            getSuperCaller().mo1956j(i11, i12, i13, i14);
            return;
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2394t(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i11) {
        if (AbstractC0685z0.f2527c) {
            getSuperCaller().mo1947a(iArr, i11);
            return;
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2395u(iArr, i11);
        }
    }

    @Override // android.widget.TextView
    @RestrictTo
    public void setAutoSizeTextTypeWithDefaults(int i11) {
        if (AbstractC0685z0.f2527c) {
            getSuperCaller().mo1959m(i11);
            return;
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2396v(i11);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f2016b;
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

    @Override // android.widget.TextView
    public void setFilters(@NonNull InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().m2277a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(@IntRange @Px int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo1957k(i11);
        } else {
            TextViewCompat.m7794l(this, i11);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(@IntRange @Px int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().mo1948b(i11);
        } else {
            TextViewCompat.m7795m(this, i11);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(@IntRange @Px int i11) {
        TextViewCompat.m7796n(this, i11);
    }

    public void setPrecomputedText(@NonNull AbstractC23302d abstractC23302d) {
        TextViewCompat.m7798p(this, abstractC23302d);
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f2015a;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f2016b.m2397w(colorStateList);
        this.f2016b.m2377b();
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f2016b.m2398x(mode);
        this.f2016b.m2377b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2391q(context, i11);
        }
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        C0666q c0666q;
        if (Build.VERSION.SDK_INT >= 28 || (c0666q = this.f2017c) == null) {
            getSuperCaller().mo1955i(textClassifier);
        } else {
            c0666q.m2370b(textClassifier);
        }
    }

    public void setTextFuture(@Nullable Future<AbstractC23302d> future) {
        this.f2021g = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(@NonNull AbstractC23302d.a aVar) {
        TextViewCompat.m7800r(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i11, float f11) {
        if (AbstractC0685z0.f2527c) {
            super.setTextSize(i11, f11);
            return;
        }
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2373A(i11, f11);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i11) {
        if (this.f2019e) {
            return;
        }
        Typeface typefaceM68614a = (typeface == null || i11 <= 0) ? null : AbstractC21377f.m68614a(getContext(), typeface, i11);
        this.f2019e = true;
        if (typefaceM68614a != null) {
            typeface = typefaceM68614a;
        }
        try {
            super.setTypeface(typeface, i11);
        } finally {
            this.f2019e = false;
        }
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i11, float f11) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().mo1951e(i11, f11);
        } else {
            TextViewCompat.m7797o(this, i11, f11);
        }
    }

    public AppCompatTextView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(C0657l0.m2331b(context), attributeSet, i11);
        this.f2019e = false;
        this.f2020f = null;
        AbstractC0655k0.m2318a(this, getContext());
        C0640d c0640d = new C0640d(this);
        this.f2015a = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0668r c0668r = new C0668r(this);
        this.f2016b = c0668r;
        c0668r.m2387m(attributeSet, i11);
        c0668r.m2377b();
        this.f2017c = new C0666q(this);
        getEmojiTextViewHelper().m2279c(attributeSet, i11);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i11 != 0 ? AbstractC19008a.m60966b(context, i11) : null, i12 != 0 ? AbstractC19008a.m60966b(context, i12) : null, i13 != 0 ? AbstractC19008a.m60966b(context, i13) : null, i14 != 0 ? AbstractC19008a.m60966b(context, i14) : null);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i11 != 0 ? AbstractC19008a.m60966b(context, i11) : null, i12 != 0 ? AbstractC19008a.m60966b(context, i12) : null, i13 != 0 ? AbstractC19008a.m60966b(context, i13) : null, i14 != 0 ? AbstractC19008a.m60966b(context, i14) : null);
        C0668r c0668r = this.f2016b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }
}
