package com.google.android.material.textfield;

import a20.AbstractC0078i;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import d20.AbstractC13952c;
import java.util.ArrayList;
import java.util.List;
import k10.AbstractC17635c;
import k10.AbstractC17637e;
import k10.AbstractC17639g;
import l10.AbstractC18834a;
import l10.AbstractC18835b;

/* renamed from: com.google.android.material.textfield.u */
/* loaded from: classes5.dex */
public final class C11097u {

    /* renamed from: A */
    public ColorStateList f34622A;

    /* renamed from: B */
    public Typeface f34623B;

    /* renamed from: a */
    public final int f34624a;

    /* renamed from: b */
    public final int f34625b;

    /* renamed from: c */
    public final int f34626c;

    /* renamed from: d */
    public final TimeInterpolator f34627d;

    /* renamed from: e */
    public final TimeInterpolator f34628e;

    /* renamed from: f */
    public final TimeInterpolator f34629f;

    /* renamed from: g */
    public final Context f34630g;

    /* renamed from: h */
    public final TextInputLayout f34631h;

    /* renamed from: i */
    public LinearLayout f34632i;

    /* renamed from: j */
    public int f34633j;

    /* renamed from: k */
    public FrameLayout f34634k;

    /* renamed from: l */
    public Animator f34635l;

    /* renamed from: m */
    public final float f34636m;

    /* renamed from: n */
    public int f34637n;

    /* renamed from: o */
    public int f34638o;

    /* renamed from: p */
    public CharSequence f34639p;

    /* renamed from: q */
    public boolean f34640q;

    /* renamed from: r */
    public TextView f34641r;

    /* renamed from: s */
    public CharSequence f34642s;

    /* renamed from: t */
    public int f34643t;

    /* renamed from: u */
    public int f34644u;

    /* renamed from: v */
    public ColorStateList f34645v;

    /* renamed from: w */
    public CharSequence f34646w;

    /* renamed from: x */
    public boolean f34647x;

    /* renamed from: y */
    public TextView f34648y;

    /* renamed from: z */
    public int f34649z;

    /* renamed from: com.google.android.material.textfield.u$a */
    public class a extends AnimatorListenerAdapter {

        /* renamed from: a */
        public final /* synthetic */ int f34650a;

        /* renamed from: b */
        public final /* synthetic */ TextView f34651b;

        /* renamed from: c */
        public final /* synthetic */ int f34652c;

        /* renamed from: d */
        public final /* synthetic */ TextView f34653d;

        public a(int i11, TextView textView, int i12, TextView textView2) {
            this.f34650a = i11;
            this.f34651b = textView;
            this.f34652c = i12;
            this.f34653d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            C11097u.this.f34637n = this.f34650a;
            C11097u.this.f34635l = null;
            TextView textView = this.f34651b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f34652c == 1 && C11097u.this.f34641r != null) {
                    C11097u.this.f34641r.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f34653d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f34653d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f34653d;
            if (textView != null) {
                textView.setVisibility(0);
                this.f34653d.setAlpha(0.0f);
            }
        }
    }

    /* renamed from: com.google.android.material.textfield.u$b */
    public class b extends View.AccessibilityDelegate {
        public b() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = C11097u.this.f34631h.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    public C11097u(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f34630g = context;
        this.f34631h = textInputLayout;
        this.f34636m = context.getResources().getDimensionPixelSize(AbstractC17637e.f51006q);
        this.f34624a = AbstractC0078i.m217f(context, AbstractC17635c.f50850S, 217);
        this.f34625b = AbstractC0078i.m217f(context, AbstractC17635c.f50846O, 167);
        this.f34626c = AbstractC0078i.m217f(context, AbstractC17635c.f50850S, 167);
        this.f34627d = AbstractC0078i.m218g(context, AbstractC17635c.f50852U, AbstractC18834a.f54916d);
        int i11 = AbstractC17635c.f50852U;
        TimeInterpolator timeInterpolator = AbstractC18834a.f54913a;
        this.f34628e = AbstractC0078i.m218g(context, i11, timeInterpolator);
        this.f34629f = AbstractC0078i.m218g(context, AbstractC17635c.f50854W, timeInterpolator);
    }

    /* renamed from: A */
    public boolean m40231A() {
        return this.f34640q;
    }

    /* renamed from: B */
    public boolean m40232B() {
        return this.f34647x;
    }

    /* renamed from: C */
    public void m40233C(TextView textView, int i11) {
        FrameLayout frameLayout;
        if (this.f34632i == null) {
            return;
        }
        if (!m40271z(i11) || (frameLayout = this.f34634k) == null) {
            this.f34632i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i12 = this.f34633j - 1;
        this.f34633j = i12;
        m40245O(this.f34632i, i12);
    }

    /* renamed from: D */
    public final void m40234D(int i11, int i12) {
        TextView textViewM40258m;
        TextView textViewM40258m2;
        if (i11 == i12) {
            return;
        }
        if (i12 != 0 && (textViewM40258m2 = m40258m(i12)) != null) {
            textViewM40258m2.setVisibility(0);
            textViewM40258m2.setAlpha(1.0f);
        }
        if (i11 != 0 && (textViewM40258m = m40258m(i11)) != null) {
            textViewM40258m.setVisibility(4);
            if (i11 == 1) {
                textViewM40258m.setText((CharSequence) null);
            }
        }
        this.f34637n = i12;
    }

    /* renamed from: E */
    public void m40235E(int i11) {
        this.f34643t = i11;
        TextView textView = this.f34641r;
        if (textView != null) {
            ViewCompat.m7200C0(textView, i11);
        }
    }

    /* renamed from: F */
    public void m40236F(CharSequence charSequence) {
        this.f34642s = charSequence;
        TextView textView = this.f34641r;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    /* renamed from: G */
    public void m40237G(boolean z11) {
        if (this.f34640q == z11) {
            return;
        }
        m40253h();
        if (z11) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f34630g);
            this.f34641r = appCompatTextView;
            appCompatTextView.setId(AbstractC17639g.f51096p0);
            this.f34641r.setTextAlignment(5);
            Typeface typeface = this.f34623B;
            if (typeface != null) {
                this.f34641r.setTypeface(typeface);
            }
            m40238H(this.f34644u);
            m40239I(this.f34645v);
            m40236F(this.f34642s);
            m40235E(this.f34643t);
            this.f34641r.setVisibility(4);
            m40250e(this.f34641r, 0);
        } else {
            m40268w();
            m40233C(this.f34641r, 0);
            this.f34641r = null;
            this.f34631h.m40052n0();
            this.f34631h.m40074y0();
        }
        this.f34640q = z11;
    }

    /* renamed from: H */
    public void m40238H(int i11) {
        this.f34644u = i11;
        TextView textView = this.f34641r;
        if (textView != null) {
            this.f34631h.m40034a0(textView, i11);
        }
    }

    /* renamed from: I */
    public void m40239I(ColorStateList colorStateList) {
        this.f34645v = colorStateList;
        TextView textView = this.f34641r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* renamed from: J */
    public void m40240J(int i11) {
        this.f34649z = i11;
        TextView textView = this.f34648y;
        if (textView != null) {
            TextViewCompat.m7799q(textView, i11);
        }
    }

    /* renamed from: K */
    public void m40241K(boolean z11) {
        if (this.f34647x == z11) {
            return;
        }
        m40253h();
        if (z11) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.f34630g);
            this.f34648y = appCompatTextView;
            appCompatTextView.setId(AbstractC17639g.f51098q0);
            this.f34648y.setTextAlignment(5);
            Typeface typeface = this.f34623B;
            if (typeface != null) {
                this.f34648y.setTypeface(typeface);
            }
            this.f34648y.setVisibility(4);
            ViewCompat.m7200C0(this.f34648y, 1);
            m40240J(this.f34649z);
            m40242L(this.f34622A);
            m40250e(this.f34648y, 1);
            this.f34648y.setAccessibilityDelegate(new b());
        } else {
            m40269x();
            m40233C(this.f34648y, 1);
            this.f34648y = null;
            this.f34631h.m40052n0();
            this.f34631h.m40074y0();
        }
        this.f34647x = z11;
    }

    /* renamed from: L */
    public void m40242L(ColorStateList colorStateList) {
        this.f34622A = colorStateList;
        TextView textView = this.f34648y;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    /* renamed from: M */
    public final void m40243M(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    /* renamed from: N */
    public void m40244N(Typeface typeface) {
        if (typeface != this.f34623B) {
            this.f34623B = typeface;
            m40243M(this.f34641r, typeface);
            m40243M(this.f34648y, typeface);
        }
    }

    /* renamed from: O */
    public final void m40245O(ViewGroup viewGroup, int i11) {
        if (i11 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    /* renamed from: P */
    public final boolean m40246P(TextView textView, CharSequence charSequence) {
        if (ViewCompat.m7257d0(this.f34631h) && this.f34631h.isEnabled()) {
            return (this.f34638o == this.f34637n && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    /* renamed from: Q */
    public void m40247Q(CharSequence charSequence) {
        m40253h();
        this.f34639p = charSequence;
        this.f34641r.setText(charSequence);
        int i11 = this.f34637n;
        if (i11 != 1) {
            this.f34638o = 1;
        }
        m40249S(i11, this.f34638o, m40246P(this.f34641r, charSequence));
    }

    /* renamed from: R */
    public void m40248R(CharSequence charSequence) {
        m40253h();
        this.f34646w = charSequence;
        this.f34648y.setText(charSequence);
        int i11 = this.f34637n;
        if (i11 != 2) {
            this.f34638o = 2;
        }
        m40249S(i11, this.f34638o, m40246P(this.f34648y, charSequence));
    }

    /* renamed from: S */
    public final void m40249S(int i11, int i12, boolean z11) {
        C11097u c11097u;
        if (i11 == i12) {
            return;
        }
        if (z11) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f34635l = animatorSet;
            ArrayList arrayList = new ArrayList();
            c11097u = this;
            c11097u.m40254i(arrayList, this.f34647x, this.f34648y, 2, i11, i12);
            c11097u.m40254i(arrayList, c11097u.f34640q, c11097u.f34641r, 1, i11, i12);
            AbstractC18835b.m60537a(animatorSet, arrayList);
            animatorSet.addListener(c11097u.new a(i12, m40258m(i11), i11, m40258m(i12)));
            animatorSet.start();
        } else {
            c11097u = this;
            m40234D(i11, i12);
        }
        c11097u.f34631h.m40052n0();
        c11097u.f34631h.m40062s0(z11);
        c11097u.f34631h.m40074y0();
    }

    /* renamed from: e */
    public void m40250e(TextView textView, int i11) {
        if (this.f34632i == null && this.f34634k == null) {
            LinearLayout linearLayout = new LinearLayout(this.f34630g);
            this.f34632i = linearLayout;
            linearLayout.setOrientation(0);
            this.f34631h.addView(this.f34632i, -1, -2);
            this.f34634k = new FrameLayout(this.f34630g);
            this.f34632i.addView(this.f34634k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f34631h.getEditText() != null) {
                m40251f();
            }
        }
        if (m40271z(i11)) {
            this.f34634k.setVisibility(0);
            this.f34634k.addView(textView);
        } else {
            this.f34632i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f34632i.setVisibility(0);
        this.f34633j++;
    }

    /* renamed from: f */
    public void m40251f() {
        if (m40252g()) {
            EditText editText = this.f34631h.getEditText();
            boolean zM49406j = AbstractC13952c.m49406j(this.f34630g);
            ViewCompat.m7234T0(this.f34632i, m40267v(zM49406j, AbstractC17637e.f50987g0, ViewCompat.m7221N(editText)), m40267v(zM49406j, AbstractC17637e.f50989h0, this.f34630g.getResources().getDimensionPixelSize(AbstractC17637e.f50985f0)), m40267v(zM49406j, AbstractC17637e.f50987g0, ViewCompat.m7219M(editText)), 0);
        }
    }

    /* renamed from: g */
    public final boolean m40252g() {
        return (this.f34632i == null || this.f34631h.getEditText() == null) ? false : true;
    }

    /* renamed from: h */
    public void m40253h() {
        Animator animator = this.f34635l;
        if (animator != null) {
            animator.cancel();
        }
    }

    /* renamed from: i */
    public final void m40254i(List list, boolean z11, TextView textView, int i11, int i12, int i13) {
        if (textView == null || !z11) {
            return;
        }
        if (i11 == i13 || i11 == i12) {
            ObjectAnimator objectAnimatorM40255j = m40255j(textView, i13 == i11);
            if (i11 == i13 && i12 != 0) {
                objectAnimatorM40255j.setStartDelay(this.f34626c);
            }
            list.add(objectAnimatorM40255j);
            if (i13 != i11 || i12 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorM40256k = m40256k(textView);
            objectAnimatorM40256k.setStartDelay(this.f34626c);
            list.add(objectAnimatorM40256k);
        }
    }

    /* renamed from: j */
    public final ObjectAnimator m40255j(TextView textView, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z11 ? this.f34625b : this.f34626c);
        objectAnimatorOfFloat.setInterpolator(z11 ? this.f34628e : this.f34629f);
        return objectAnimatorOfFloat;
    }

    /* renamed from: k */
    public final ObjectAnimator m40256k(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f34636m, 0.0f);
        objectAnimatorOfFloat.setDuration(this.f34624a);
        objectAnimatorOfFloat.setInterpolator(this.f34627d);
        return objectAnimatorOfFloat;
    }

    /* renamed from: l */
    public boolean m40257l() {
        return m40270y(this.f34638o);
    }

    /* renamed from: m */
    public final TextView m40258m(int i11) {
        if (i11 == 1) {
            return this.f34641r;
        }
        if (i11 != 2) {
            return null;
        }
        return this.f34648y;
    }

    /* renamed from: n */
    public int m40259n() {
        return this.f34643t;
    }

    /* renamed from: o */
    public CharSequence m40260o() {
        return this.f34642s;
    }

    /* renamed from: p */
    public CharSequence m40261p() {
        return this.f34639p;
    }

    /* renamed from: q */
    public int m40262q() {
        TextView textView = this.f34641r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: r */
    public ColorStateList m40263r() {
        TextView textView = this.f34641r;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    /* renamed from: s */
    public CharSequence m40264s() {
        return this.f34646w;
    }

    /* renamed from: t */
    public View m40265t() {
        return this.f34648y;
    }

    /* renamed from: u */
    public int m40266u() {
        TextView textView = this.f34648y;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    /* renamed from: v */
    public final int m40267v(boolean z11, int i11, int i12) {
        return z11 ? this.f34630g.getResources().getDimensionPixelSize(i11) : i12;
    }

    /* renamed from: w */
    public void m40268w() {
        this.f34639p = null;
        m40253h();
        if (this.f34637n == 1) {
            if (!this.f34647x || TextUtils.isEmpty(this.f34646w)) {
                this.f34638o = 0;
            } else {
                this.f34638o = 2;
            }
        }
        m40249S(this.f34637n, this.f34638o, m40246P(this.f34641r, ""));
    }

    /* renamed from: x */
    public void m40269x() {
        m40253h();
        int i11 = this.f34637n;
        if (i11 == 2) {
            this.f34638o = 0;
        }
        m40249S(i11, this.f34638o, m40246P(this.f34648y, ""));
    }

    /* renamed from: y */
    public final boolean m40270y(int i11) {
        return (i11 != 1 || this.f34641r == null || TextUtils.isEmpty(this.f34639p)) ? false : true;
    }

    /* renamed from: z */
    public boolean m40271z(int i11) {
        return i11 == 0 || i11 == 1;
    }
}
