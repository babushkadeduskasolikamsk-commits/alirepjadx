package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.core.widget.AbstractC1728e;
import p378l0.AbstractC18824j;
import p404m0.AbstractC19008a;

/* renamed from: androidx.appcompat.widget.k */
/* loaded from: classes.dex */
public class C0654k {

    /* renamed from: a */
    public final ImageView f2396a;

    /* renamed from: b */
    public C0659m0 f2397b;

    /* renamed from: c */
    public C0659m0 f2398c;

    /* renamed from: d */
    public C0659m0 f2399d;

    /* renamed from: e */
    public int f2400e = 0;

    public C0654k(ImageView imageView) {
        this.f2396a = imageView;
    }

    /* renamed from: a */
    public final boolean m2306a(Drawable drawable) {
        if (this.f2399d == null) {
            this.f2399d = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2399d;
        c0659m0.m2337a();
        ColorStateList colorStateListM7889a = AbstractC1728e.m7889a(this.f2396a);
        if (colorStateListM7889a != null) {
            c0659m0.f2421d = true;
            c0659m0.f2418a = colorStateListM7889a;
        }
        PorterDuff.Mode modeM7890b = AbstractC1728e.m7890b(this.f2396a);
        if (modeM7890b != null) {
            c0659m0.f2420c = true;
            c0659m0.f2419b = modeM7890b;
        }
        if (!c0659m0.f2421d && !c0659m0.f2420c) {
            return false;
        }
        C0646g.m2251i(drawable, c0659m0, this.f2396a.getDrawableState());
        return true;
    }

    /* renamed from: b */
    public void m2307b() {
        if (this.f2396a.getDrawable() != null) {
            this.f2396a.getDrawable().setLevel(this.f2400e);
        }
    }

    /* renamed from: c */
    public void m2308c() {
        Drawable drawable = this.f2396a.getDrawable();
        if (drawable != null) {
            AbstractC0684z.m2499b(drawable);
        }
        if (drawable != null) {
            if (m2317l() && m2306a(drawable)) {
                return;
            }
            C0659m0 c0659m0 = this.f2398c;
            if (c0659m0 != null) {
                C0646g.m2251i(drawable, c0659m0, this.f2396a.getDrawableState());
                return;
            }
            C0659m0 c0659m02 = this.f2397b;
            if (c0659m02 != null) {
                C0646g.m2251i(drawable, c0659m02, this.f2396a.getDrawableState());
            }
        }
    }

    /* renamed from: d */
    public ColorStateList m2309d() {
        C0659m0 c0659m0 = this.f2398c;
        if (c0659m0 != null) {
            return c0659m0.f2418a;
        }
        return null;
    }

    /* renamed from: e */
    public PorterDuff.Mode m2310e() {
        C0659m0 c0659m0 = this.f2398c;
        if (c0659m0 != null) {
            return c0659m0.f2419b;
        }
        return null;
    }

    /* renamed from: f */
    public boolean m2311f() {
        return !(this.f2396a.getBackground() instanceof RippleDrawable);
    }

    /* renamed from: g */
    public void m2312g(AttributeSet attributeSet, int i11) {
        int iM2360n;
        C0663o0 c0663o0M2346v = C0663o0.m2346v(this.f2396a.getContext(), attributeSet, AbstractC18824j.f54729R, i11, 0);
        ImageView imageView = this.f2396a;
        ViewCompat.m7302y0(imageView, imageView.getContext(), AbstractC18824j.f54729R, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        try {
            Drawable drawable = this.f2396a.getDrawable();
            if (drawable == null && (iM2360n = c0663o0M2346v.m2360n(AbstractC18824j.f54734S, -1)) != -1 && (drawable = AbstractC19008a.m60966b(this.f2396a.getContext(), iM2360n)) != null) {
                this.f2396a.setImageDrawable(drawable);
            }
            if (drawable != null) {
                AbstractC0684z.m2499b(drawable);
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54739T)) {
                AbstractC1728e.m7891c(this.f2396a, c0663o0M2346v.m2349c(AbstractC18824j.f54739T));
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54744U)) {
                AbstractC1728e.m7892d(this.f2396a, AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54744U, -1), null));
            }
            c0663o0M2346v.m2367x();
        } catch (Throwable th2) {
            c0663o0M2346v.m2367x();
            throw th2;
        }
    }

    /* renamed from: h */
    public void m2313h(Drawable drawable) {
        this.f2400e = drawable.getLevel();
    }

    /* renamed from: i */
    public void m2314i(int i11) {
        if (i11 != 0) {
            Drawable drawableM60966b = AbstractC19008a.m60966b(this.f2396a.getContext(), i11);
            if (drawableM60966b != null) {
                AbstractC0684z.m2499b(drawableM60966b);
            }
            this.f2396a.setImageDrawable(drawableM60966b);
        } else {
            this.f2396a.setImageDrawable(null);
        }
        m2308c();
    }

    /* renamed from: j */
    public void m2315j(ColorStateList colorStateList) {
        if (this.f2398c == null) {
            this.f2398c = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2398c;
        c0659m0.f2418a = colorStateList;
        c0659m0.f2421d = true;
        m2308c();
    }

    /* renamed from: k */
    public void m2316k(PorterDuff.Mode mode) {
        if (this.f2398c == null) {
            this.f2398c = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2398c;
        c0659m0.f2419b = mode;
        c0659m0.f2420c = true;
        m2308c();
    }

    /* renamed from: l */
    public final boolean m2317l() {
        int i11 = Build.VERSION.SDK_INT;
        return i11 > 21 ? this.f2397b != null : i11 == 21;
    }
}
