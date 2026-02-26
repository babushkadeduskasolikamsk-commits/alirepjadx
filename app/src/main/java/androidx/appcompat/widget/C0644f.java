package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AbstractC1726c;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;
import p613t2.AbstractC21672a;

/* renamed from: androidx.appcompat.widget.f */
/* loaded from: classes3.dex */
public class C0644f {

    /* renamed from: a */
    public final CompoundButton f2339a;

    /* renamed from: b */
    public ColorStateList f2340b = null;

    /* renamed from: c */
    public PorterDuff.Mode f2341c = null;

    /* renamed from: d */
    public boolean f2342d = false;

    /* renamed from: e */
    public boolean f2343e = false;

    /* renamed from: f */
    public boolean f2344f;

    public C0644f(CompoundButton compoundButton) {
        this.f2339a = compoundButton;
    }

    /* renamed from: a */
    public void m2207a() throws NoSuchFieldException, SecurityException {
        Drawable drawableM7871a = AbstractC1726c.m7871a(this.f2339a);
        if (drawableM7871a != null) {
            if (this.f2342d || this.f2343e) {
                Drawable drawableMutate = AbstractC21672a.m69447r(drawableM7871a).mutate();
                if (this.f2342d) {
                    AbstractC21672a.m69444o(drawableMutate, this.f2340b);
                }
                if (this.f2343e) {
                    AbstractC21672a.m69445p(drawableMutate, this.f2341c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f2339a.getDrawableState());
                }
                this.f2339a.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* renamed from: b */
    public ColorStateList m2208b() {
        return this.f2340b;
    }

    /* renamed from: c */
    public PorterDuff.Mode m2209c() {
        return this.f2341c;
    }

    /* renamed from: d */
    public void m2210d(AttributeSet attributeSet, int i11) {
        int iM2360n;
        int iM2360n2;
        C0663o0 c0663o0M2346v = C0663o0.m2346v(this.f2339a.getContext(), attributeSet, AbstractC18824j.f54755W0, i11, 0);
        CompoundButton compoundButton = this.f2339a;
        ViewCompat.m7302y0(compoundButton, compoundButton.getContext(), AbstractC18824j.f54755W0, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        try {
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54765Y0) && (iM2360n2 = c0663o0M2346v.m2360n(AbstractC18824j.f54765Y0, 0)) != 0) {
                try {
                    CompoundButton compoundButton2 = this.f2339a;
                    compoundButton2.setButtonDrawable(AbstractC19008a.m60966b(compoundButton2.getContext(), iM2360n2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (c0663o0M2346v.m2365s(AbstractC18824j.f54760X0) && (iM2360n = c0663o0M2346v.m2360n(AbstractC18824j.f54760X0, 0)) != 0) {
                CompoundButton compoundButton3 = this.f2339a;
                compoundButton3.setButtonDrawable(AbstractC19008a.m60966b(compoundButton3.getContext(), iM2360n));
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54770Z0)) {
                AbstractC1726c.m7874d(this.f2339a, c0663o0M2346v.m2349c(AbstractC18824j.f54770Z0));
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54776a1)) {
                AbstractC1726c.m7875e(this.f2339a, AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54776a1, -1), null));
            }
            c0663o0M2346v.m2367x();
        } catch (Throwable th2) {
            c0663o0M2346v.m2367x();
            throw th2;
        }
    }

    /* renamed from: e */
    public void m2211e() {
        if (this.f2344f) {
            this.f2344f = false;
        } else {
            this.f2344f = true;
            m2207a();
        }
    }

    /* renamed from: f */
    public void m2212f(ColorStateList colorStateList) {
        this.f2340b = colorStateList;
        this.f2342d = true;
        m2207a();
    }

    /* renamed from: g */
    public void m2213g(PorterDuff.Mode mode) {
        this.f2341c = mode;
        this.f2343e = true;
        m2207a();
    }
}
