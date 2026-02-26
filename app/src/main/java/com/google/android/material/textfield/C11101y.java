package com.google.android.material.textfield;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C0663o0;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.CheckableImageButton;
import d20.AbstractC13952c;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import k10.AbstractC17641i;
import k10.AbstractC17645m;
import p007a3.C0105y;

/* renamed from: com.google.android.material.textfield.y */
/* loaded from: classes5.dex */
public class C11101y extends LinearLayout {

    /* renamed from: a */
    public final TextInputLayout f34660a;

    /* renamed from: b */
    public final TextView f34661b;

    /* renamed from: c */
    public CharSequence f34662c;

    /* renamed from: d */
    public final CheckableImageButton f34663d;

    /* renamed from: e */
    public ColorStateList f34664e;

    /* renamed from: f */
    public PorterDuff.Mode f34665f;

    /* renamed from: g */
    public int f34666g;

    /* renamed from: h */
    public ImageView.ScaleType f34667h;

    /* renamed from: i */
    public View.OnLongClickListener f34668i;

    /* renamed from: j */
    public boolean f34669j;

    public C11101y(TextInputLayout textInputLayout, C0663o0 c0663o0) {
        super(textInputLayout.getContext());
        this.f34660a = textInputLayout;
        setVisibility(8);
        setOrientation(0);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(AbstractC17641i.f51140n, (ViewGroup) this, false);
        this.f34663d = checkableImageButton;
        AbstractC11096t.m40221e(checkableImageButton);
        AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
        this.f34661b = appCompatTextView;
        m40287j(c0663o0);
        m40286i(c0663o0);
        addView(checkableImageButton);
        addView(appCompatTextView);
    }

    /* renamed from: A */
    public void m40275A(C0105y c0105y) {
        if (this.f34661b.getVisibility() != 0) {
            c0105y.m295S0(this.f34663d);
        } else {
            c0105y.m259A0(this.f34661b);
            c0105y.m295S0(this.f34661b);
        }
    }

    /* renamed from: B */
    public void m40276B() {
        EditText editText = this.f34660a.f34506d;
        if (editText == null) {
            return;
        }
        ViewCompat.m7234T0(this.f34661b, m40288k() ? 0 : ViewCompat.m7221N(editText), editText.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(AbstractC17637e.f50991i0), editText.getCompoundPaddingBottom());
    }

    /* renamed from: C */
    public final void m40277C() {
        int i11 = (this.f34662c == null || this.f34669j) ? 8 : 0;
        setVisibility((this.f34663d.getVisibility() == 0 || i11 == 0) ? 0 : 8);
        this.f34661b.setVisibility(i11);
        this.f34660a.m40050m0();
    }

    /* renamed from: a */
    public CharSequence m40278a() {
        return this.f34662c;
    }

    /* renamed from: b */
    public ColorStateList m40279b() {
        return this.f34661b.getTextColors();
    }

    /* renamed from: c */
    public int m40280c() {
        return ViewCompat.m7221N(this) + ViewCompat.m7221N(this.f34661b) + (m40288k() ? this.f34663d.getMeasuredWidth() + AbstractC1682i.m7611a((ViewGroup.MarginLayoutParams) this.f34663d.getLayoutParams()) : 0);
    }

    /* renamed from: d */
    public TextView m40281d() {
        return this.f34661b;
    }

    /* renamed from: e */
    public CharSequence m40282e() {
        return this.f34663d.getContentDescription();
    }

    /* renamed from: f */
    public Drawable m40283f() {
        return this.f34663d.getDrawable();
    }

    /* renamed from: g */
    public int m40284g() {
        return this.f34666g;
    }

    /* renamed from: h */
    public ImageView.ScaleType m40285h() {
        return this.f34667h;
    }

    /* renamed from: i */
    public final void m40286i(C0663o0 c0663o0) {
        this.f34661b.setVisibility(8);
        this.f34661b.setId(AbstractC17639g.f51102s0);
        this.f34661b.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        ViewCompat.m7200C0(this.f34661b, 1);
        m40292o(c0663o0.m2360n(AbstractC17645m.f51803nc, 0));
        if (c0663o0.m2365s(AbstractC17645m.f51817oc)) {
            m40293p(c0663o0.m2349c(AbstractC17645m.f51817oc));
        }
        m40291n(c0663o0.m2362p(AbstractC17645m.f51789mc));
    }

    /* renamed from: j */
    public final void m40287j(C0663o0 c0663o0) {
        if (AbstractC13952c.m49406j(getContext())) {
            AbstractC1682i.m7614d((ViewGroup.MarginLayoutParams) this.f34663d.getLayoutParams(), 0);
        }
        m40298u(null);
        m40299v(null);
        if (c0663o0.m2365s(AbstractC17645m.f51901uc)) {
            this.f34664e = AbstractC13952c.m49398b(getContext(), c0663o0, AbstractC17645m.f51901uc);
        }
        if (c0663o0.m2365s(AbstractC17645m.f51915vc)) {
            this.f34665f = AbstractC10946e0.m39129p(c0663o0.m2357k(AbstractC17645m.f51915vc, -1), null);
        }
        if (c0663o0.m2365s(AbstractC17645m.f51859rc)) {
            m40296s(c0663o0.m2353g(AbstractC17645m.f51859rc));
            if (c0663o0.m2365s(AbstractC17645m.f51845qc)) {
                m40295r(c0663o0.m2362p(AbstractC17645m.f51845qc));
            }
            m40294q(c0663o0.m2347a(AbstractC17645m.f51831pc, true));
        }
        m40297t(c0663o0.m2352f(AbstractC17645m.f51873sc, getResources().getDimensionPixelSize(AbstractC17637e.f50932F0)));
        if (c0663o0.m2365s(AbstractC17645m.f51887tc)) {
            m40300w(AbstractC11096t.m40218b(c0663o0.m2357k(AbstractC17645m.f51887tc, -1)));
        }
    }

    /* renamed from: k */
    public boolean m40288k() {
        return this.f34663d.getVisibility() == 0;
    }

    /* renamed from: l */
    public void m40289l(boolean z11) {
        this.f34669j = z11;
        m40277C();
    }

    /* renamed from: m */
    public void m40290m() {
        AbstractC11096t.m40220d(this.f34660a, this.f34663d, this.f34664e);
    }

    /* renamed from: n */
    public void m40291n(CharSequence charSequence) {
        this.f34662c = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f34661b.setText(charSequence);
        m40277C();
    }

    /* renamed from: o */
    public void m40292o(int i11) {
        TextViewCompat.m7799q(this.f34661b, i11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        m40276B();
    }

    /* renamed from: p */
    public void m40293p(ColorStateList colorStateList) {
        this.f34661b.setTextColor(colorStateList);
    }

    /* renamed from: q */
    public void m40294q(boolean z11) {
        this.f34663d.setCheckable(z11);
    }

    /* renamed from: r */
    public void m40295r(CharSequence charSequence) {
        if (m40282e() != charSequence) {
            this.f34663d.setContentDescription(charSequence);
        }
    }

    /* renamed from: s */
    public void m40296s(Drawable drawable) {
        this.f34663d.setImageDrawable(drawable);
        if (drawable != null) {
            AbstractC11096t.m40217a(this.f34660a, this.f34663d, this.f34664e, this.f34665f);
            m40303z(true);
            m40290m();
        } else {
            m40303z(false);
            m40298u(null);
            m40299v(null);
            m40295r(null);
        }
    }

    /* renamed from: t */
    public void m40297t(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i11 != this.f34666g) {
            this.f34666g = i11;
            AbstractC11096t.m40223g(this.f34663d, i11);
        }
    }

    /* renamed from: u */
    public void m40298u(View.OnClickListener onClickListener) {
        AbstractC11096t.m40224h(this.f34663d, onClickListener, this.f34668i);
    }

    /* renamed from: v */
    public void m40299v(View.OnLongClickListener onLongClickListener) {
        this.f34668i = onLongClickListener;
        AbstractC11096t.m40225i(this.f34663d, onLongClickListener);
    }

    /* renamed from: w */
    public void m40300w(ImageView.ScaleType scaleType) {
        this.f34667h = scaleType;
        AbstractC11096t.m40226j(this.f34663d, scaleType);
    }

    /* renamed from: x */
    public void m40301x(ColorStateList colorStateList) {
        if (this.f34664e != colorStateList) {
            this.f34664e = colorStateList;
            AbstractC11096t.m40217a(this.f34660a, this.f34663d, colorStateList, this.f34665f);
        }
    }

    /* renamed from: y */
    public void m40302y(PorterDuff.Mode mode) {
        if (this.f34665f != mode) {
            this.f34665f = mode;
            AbstractC11096t.m40217a(this.f34660a, this.f34663d, this.f34664e, mode);
        }
    }

    /* renamed from: z */
    public void m40303z(boolean z11) {
        if (m40288k() != z11) {
            this.f34663d.setVisibility(z11 ? 0 : 8);
            m40276B();
            m40277C();
        }
    }
}
