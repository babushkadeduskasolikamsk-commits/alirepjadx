package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AbstractC1725b;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;

/* renamed from: androidx.appcompat.widget.e */
/* loaded from: classes3.dex */
public class C0642e {

    /* renamed from: a */
    public final CheckedTextView f2327a;

    /* renamed from: b */
    public ColorStateList f2328b = null;

    /* renamed from: c */
    public PorterDuff.Mode f2329c = null;

    /* renamed from: d */
    public boolean f2330d = false;

    /* renamed from: e */
    public boolean f2331e = false;

    /* renamed from: f */
    public boolean f2332f;

    public C0642e(CheckedTextView checkedTextView) {
        this.f2327a = checkedTextView;
    }

    /* renamed from: a */
    public void m2193a() {
        Drawable drawableM7865a = AbstractC1725b.m7865a(this.f2327a);
        if (drawableM7865a != null) {
            if (this.f2330d || this.f2331e) {
                Drawable drawableMutate = AbstractC21672a.m69447r(drawableM7865a).mutate();
                if (this.f2330d) {
                    AbstractC21672a.m69444o(drawableMutate, this.f2328b);
                }
                if (this.f2331e) {
                    AbstractC21672a.m69445p(drawableMutate, this.f2329c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2327a.getDrawableState());
                }
                this.f2327a.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* renamed from: b */
    public ColorStateList m2194b() {
        return this.f2328b;
    }

    /* renamed from: c */
    public PorterDuff.Mode m2195c() {
        return this.f2329c;
    }

    /* renamed from: d */
    public void m2196d(AttributeSet attributeSet, int i11) {
        int iM2360n;
        int iM2360n2;
        C0663o0 c0663o0M2346v = C0663o0.m2346v(this.f2327a.getContext(), attributeSet, AbstractC18824j.f54730R0, i11, 0);
        CheckedTextView checkedTextView = this.f2327a;
        ViewCompat.m7302y0(checkedTextView, checkedTextView.getContext(), AbstractC18824j.f54730R0, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        try {
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54740T0) && (iM2360n2 = c0663o0M2346v.m2360n(AbstractC18824j.f54740T0, 0)) != 0) {
                try {
                    CheckedTextView checkedTextView2 = this.f2327a;
                    checkedTextView2.setCheckMarkDrawable(AbstractC19008a.m60966b(checkedTextView2.getContext(), iM2360n2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (c0663o0M2346v.m2365s(AbstractC18824j.f54735S0) && (iM2360n = c0663o0M2346v.m2360n(AbstractC18824j.f54735S0, 0)) != 0) {
                CheckedTextView checkedTextView3 = this.f2327a;
                checkedTextView3.setCheckMarkDrawable(AbstractC19008a.m60966b(checkedTextView3.getContext(), iM2360n));
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54745U0)) {
                AbstractC1725b.m7866b(this.f2327a, c0663o0M2346v.m2349c(AbstractC18824j.f54745U0));
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54750V0)) {
                AbstractC1725b.m7867c(this.f2327a, AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54750V0, -1), null));
            }
            c0663o0M2346v.m2367x();
        } catch (Throwable th2) {
            c0663o0M2346v.m2367x();
            throw th2;
        }
    }

    /* renamed from: e */
    public void m2197e() {
        if (this.f2332f) {
            this.f2332f = false;
        } else {
            this.f2332f = true;
            m2193a();
        }
    }

    /* renamed from: f */
    public void m2198f(ColorStateList colorStateList) {
        this.f2328b = colorStateList;
        this.f2330d = true;
        m2193a();
    }

    /* renamed from: g */
    public void m2199g(PorterDuff.Mode mode) {
        this.f2329c = mode;
        this.f2331e = true;
        m2193a();
    }
}
