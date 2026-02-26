package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.view.ViewCompat;
import p378l0.AbstractC18824j;

/* renamed from: androidx.appcompat.widget.d */
/* loaded from: classes.dex */
public class C0640d {

    /* renamed from: a */
    public final View f2321a;

    /* renamed from: d */
    public C0659m0 f2324d;

    /* renamed from: e */
    public C0659m0 f2325e;

    /* renamed from: f */
    public C0659m0 f2326f;

    /* renamed from: c */
    public int f2323c = -1;

    /* renamed from: b */
    public final C0646g f2322b = C0646g.m2248b();

    public C0640d(View view) {
        this.f2321a = view;
    }

    /* renamed from: a */
    public final boolean m2182a(Drawable drawable) {
        if (this.f2326f == null) {
            this.f2326f = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2326f;
        c0659m0.m2337a();
        ColorStateList colorStateListM7299x = ViewCompat.m7299x(this.f2321a);
        if (colorStateListM7299x != null) {
            c0659m0.f2421d = true;
            c0659m0.f2418a = colorStateListM7299x;
        }
        PorterDuff.Mode modeM7301y = ViewCompat.m7301y(this.f2321a);
        if (modeM7301y != null) {
            c0659m0.f2420c = true;
            c0659m0.f2419b = modeM7301y;
        }
        if (!c0659m0.f2421d && !c0659m0.f2420c) {
            return false;
        }
        C0646g.m2251i(drawable, c0659m0, this.f2321a.getDrawableState());
        return true;
    }

    /* renamed from: b */
    public void m2183b() {
        Drawable background = this.f2321a.getBackground();
        if (background != null) {
            if (m2192k() && m2182a(background)) {
                return;
            }
            C0659m0 c0659m0 = this.f2325e;
            if (c0659m0 != null) {
                C0646g.m2251i(background, c0659m0, this.f2321a.getDrawableState());
                return;
            }
            C0659m0 c0659m02 = this.f2324d;
            if (c0659m02 != null) {
                C0646g.m2251i(background, c0659m02, this.f2321a.getDrawableState());
            }
        }
    }

    /* renamed from: c */
    public ColorStateList m2184c() {
        C0659m0 c0659m0 = this.f2325e;
        if (c0659m0 != null) {
            return c0659m0.f2418a;
        }
        return null;
    }

    /* renamed from: d */
    public PorterDuff.Mode m2185d() {
        C0659m0 c0659m0 = this.f2325e;
        if (c0659m0 != null) {
            return c0659m0.f2419b;
        }
        return null;
    }

    /* renamed from: e */
    public void m2186e(AttributeSet attributeSet, int i11) {
        C0663o0 c0663o0M2346v = C0663o0.m2346v(this.f2321a.getContext(), attributeSet, AbstractC18824j.f54758W3, i11, 0);
        View view = this.f2321a;
        ViewCompat.m7302y0(view, view.getContext(), AbstractC18824j.f54758W3, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        try {
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54763X3)) {
                this.f2323c = c0663o0M2346v.m2360n(AbstractC18824j.f54763X3, -1);
                ColorStateList colorStateListM2254f = this.f2322b.m2254f(this.f2321a.getContext(), this.f2323c);
                if (colorStateListM2254f != null) {
                    m2189h(colorStateListM2254f);
                }
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54768Y3)) {
                ViewCompat.m7208G0(this.f2321a, c0663o0M2346v.m2349c(AbstractC18824j.f54768Y3));
            }
            if (c0663o0M2346v.m2365s(AbstractC18824j.f54773Z3)) {
                ViewCompat.m7210H0(this.f2321a, AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54773Z3, -1), null));
            }
            c0663o0M2346v.m2367x();
        } catch (Throwable th2) {
            c0663o0M2346v.m2367x();
            throw th2;
        }
    }

    /* renamed from: f */
    public void m2187f(Drawable drawable) {
        this.f2323c = -1;
        m2189h(null);
        m2183b();
    }

    /* renamed from: g */
    public void m2188g(int i11) {
        this.f2323c = i11;
        C0646g c0646g = this.f2322b;
        m2189h(c0646g != null ? c0646g.m2254f(this.f2321a.getContext(), i11) : null);
        m2183b();
    }

    /* renamed from: h */
    public void m2189h(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f2324d == null) {
                this.f2324d = new C0659m0();
            }
            C0659m0 c0659m0 = this.f2324d;
            c0659m0.f2418a = colorStateList;
            c0659m0.f2421d = true;
        } else {
            this.f2324d = null;
        }
        m2183b();
    }

    /* renamed from: i */
    public void m2190i(ColorStateList colorStateList) {
        if (this.f2325e == null) {
            this.f2325e = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2325e;
        c0659m0.f2418a = colorStateList;
        c0659m0.f2421d = true;
        m2183b();
    }

    /* renamed from: j */
    public void m2191j(PorterDuff.Mode mode) {
        if (this.f2325e == null) {
            this.f2325e = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2325e;
        c0659m0.f2419b = mode;
        c0659m0.f2420c = true;
        m2183b();
    }

    /* renamed from: k */
    public final boolean m2192k() {
        int i11 = Build.VERSION.SDK_INT;
        return i11 > 21 ? this.f2324d != null : i11 == 21;
    }
}
