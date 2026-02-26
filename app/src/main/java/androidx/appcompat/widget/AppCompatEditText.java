package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.InterfaceC1709w;
import androidx.core.view.ViewCompat;
import androidx.core.widget.C1732i;
import androidx.core.widget.InterfaceC1734k;
import androidx.core.widget.TextViewCompat;
import p049c3.AbstractC3584c;
import p049c3.AbstractC3586e;
import p378l0.AbstractC18815a;

/* loaded from: classes.dex */
public class AppCompatEditText extends EditText implements InterfaceC1709w, InterfaceC1734k {

    /* renamed from: a */
    public final C0640d f1961a;

    /* renamed from: b */
    public final C0668r f1962b;

    /* renamed from: c */
    public final C0666q f1963c;

    /* renamed from: d */
    public final C1732i f1964d;

    /* renamed from: e */
    public final C0648h f1965e;

    /* renamed from: f */
    public C0580a f1966f;

    /* renamed from: androidx.appcompat.widget.AppCompatEditText$a */
    /* loaded from: classes3.dex */
    public class C0580a {
        public C0580a() {
        }

        /* renamed from: a */
        public TextClassifier m1907a() {
            return AppCompatEditText.super.getTextClassifier();
        }

        /* renamed from: b */
        public void m1908b(TextClassifier textClassifier) {
            AppCompatEditText.super.setTextClassifier(textClassifier);
        }
    }

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    @NonNull
    @RequiresApi
    @UiThread
    private C0580a getSuperCaller() {
        if (this.f1966f == null) {
            this.f1966f = new C0580a();
        }
        return this.f1966f;
    }

    @Override // androidx.core.view.InterfaceC1709w
    /* renamed from: a */
    public ContentInfoCompat mo1905a(ContentInfoCompat contentInfoCompat) {
        return this.f1964d.mo7728a(this, contentInfoCompat);
    }

    /* renamed from: d */
    public void m1906d(C0648h c0648h) {
        KeyListener keyListener = getKeyListener();
        if (c0648h.m2266b(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerM2265a = c0648h.m2265a(keyListener);
            if (keyListenerM2265a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerM2265a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            c0640d.m2183b();
        }
        C0668r c0668r = this.f1962b;
        if (c0668r != null) {
            c0668r.m2377b();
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
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            return c0640d.m2184c();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            return c0640d.m2185d();
        }
        return null;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f1962b.m2384j();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f1962b.m2385k();
    }

    @Override // android.widget.TextView
    @NonNull
    @RequiresApi
    public TextClassifier getTextClassifier() {
        C0666q c0666q;
        return (Build.VERSION.SDK_INT >= 28 || (c0666q = this.f1963c) == null) ? getSuperCaller().m1907a() : c0666q.m2369a();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrM7217L;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f1962b.m2392r(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionM2283a = AbstractC0652j.m2283a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionM2283a != null && Build.VERSION.SDK_INT <= 30 && (strArrM7217L = ViewCompat.m7217L(this)) != null) {
            AbstractC3584c.m15634d(editorInfo, strArrM7217L);
            inputConnectionM2283a = AbstractC3586e.m15643c(this, inputConnectionM2283a, editorInfo);
        }
        return this.f1965e.m2268d(inputConnectionM2283a, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30 || i11 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (AbstractC0658m.m2332a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i11) {
        if (AbstractC0658m.m2333b(this, i11)) {
            return true;
        }
        return super.onTextContextMenuItem(i11);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            c0640d.m2187f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int i11) {
        super.setBackgroundResource(i11);
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            c0640d.m2188g(i11);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f1962b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        C0668r c0668r = this.f1962b;
        if (c0668r != null) {
            c0668r.m2390p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(@Nullable ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(TextViewCompat.m7802t(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z11) {
        this.f1965e.m2269e(z11);
    }

    @Override // android.widget.TextView
    public void setKeyListener(@Nullable KeyListener keyListener) {
        super.setKeyListener(this.f1965e.m2265a(keyListener));
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            c0640d.m2190i(colorStateList);
        }
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        C0640d c0640d = this.f1961a;
        if (c0640d != null) {
            c0640d.m2191j(mode);
        }
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintList(@Nullable ColorStateList colorStateList) {
        this.f1962b.m2397w(colorStateList);
        this.f1962b.m2377b();
    }

    @Override // androidx.core.widget.InterfaceC1734k
    @RestrictTo
    public void setSupportCompoundDrawablesTintMode(@Nullable PorterDuff.Mode mode) {
        this.f1962b.m2398x(mode);
        this.f1962b.m2377b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        C0668r c0668r = this.f1962b;
        if (c0668r != null) {
            c0668r.m2391q(context, i11);
        }
    }

    @Override // android.widget.TextView
    @RequiresApi
    public void setTextClassifier(@Nullable TextClassifier textClassifier) {
        C0666q c0666q;
        if (Build.VERSION.SDK_INT >= 28 || (c0666q = this.f1963c) == null) {
            getSuperCaller().m1908b(textClassifier);
        } else {
            c0666q.m2370b(textClassifier);
        }
    }

    public AppCompatEditText(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC18815a.f54446A);
    }

    @Override // android.widget.EditText, android.widget.TextView
    @Nullable
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    public AppCompatEditText(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(C0657l0.m2331b(context), attributeSet, i11);
        AbstractC0655k0.m2318a(this, getContext());
        C0640d c0640d = new C0640d(this);
        this.f1961a = c0640d;
        c0640d.m2186e(attributeSet, i11);
        C0668r c0668r = new C0668r(this);
        this.f1962b = c0668r;
        c0668r.m2387m(attributeSet, i11);
        c0668r.m2377b();
        this.f1963c = new C0666q(this);
        this.f1964d = new C1732i();
        C0648h c0648h = new C0648h(this);
        this.f1965e = c0648h;
        c0648h.m2267c(attributeSet, i11);
        m1906d(c0648h);
    }
}
