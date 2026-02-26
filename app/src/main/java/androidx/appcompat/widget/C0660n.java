package androidx.appcompat.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import p378l0.AbstractC18824j;
import p613t2.AbstractC21672a;

/* renamed from: androidx.appcompat.widget.n */
/* loaded from: classes3.dex */
public class C0660n extends C0656l {

    /* renamed from: d */
    public final SeekBar f2422d;

    /* renamed from: e */
    public Drawable f2423e;

    /* renamed from: f */
    public ColorStateList f2424f;

    /* renamed from: g */
    public PorterDuff.Mode f2425g;

    /* renamed from: h */
    public boolean f2426h;

    /* renamed from: i */
    public boolean f2427i;

    public C0660n(SeekBar seekBar) {
        super(seekBar);
        this.f2424f = null;
        this.f2425g = null;
        this.f2426h = false;
        this.f2427i = false;
        this.f2422d = seekBar;
    }

    @Override // androidx.appcompat.widget.C0656l
    /* renamed from: c */
    public void mo2326c(AttributeSet attributeSet, int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.mo2326c(attributeSet, i11);
        C0663o0 c0663o0M2346v = C0663o0.m2346v(this.f2422d.getContext(), attributeSet, AbstractC18824j.f54749V, i11, 0);
        SeekBar seekBar = this.f2422d;
        ViewCompat.m7302y0(seekBar, seekBar.getContext(), AbstractC18824j.f54749V, attributeSet, c0663o0M2346v.m2364r(), i11, 0);
        Drawable drawableM2354h = c0663o0M2346v.m2354h(AbstractC18824j.f54754W);
        if (drawableM2354h != null) {
            this.f2422d.setThumb(drawableM2354h);
        }
        m2342j(c0663o0M2346v.m2353g(AbstractC18824j.f54759X));
        if (c0663o0M2346v.m2365s(AbstractC18824j.f54769Z)) {
            this.f2425g = AbstractC0684z.m2502e(c0663o0M2346v.m2357k(AbstractC18824j.f54769Z, -1), this.f2425g);
            this.f2427i = true;
        }
        if (c0663o0M2346v.m2365s(AbstractC18824j.f54764Y)) {
            this.f2424f = c0663o0M2346v.m2349c(AbstractC18824j.f54764Y);
            this.f2426h = true;
        }
        c0663o0M2346v.m2367x();
        m2338f();
    }

    /* renamed from: f */
    public final void m2338f() {
        Drawable drawable = this.f2423e;
        if (drawable != null) {
            if (this.f2426h || this.f2427i) {
                Drawable drawableM69447r = AbstractC21672a.m69447r(drawable.mutate());
                this.f2423e = drawableM69447r;
                if (this.f2426h) {
                    AbstractC21672a.m69444o(drawableM69447r, this.f2424f);
                }
                if (this.f2427i) {
                    AbstractC21672a.m69445p(this.f2423e, this.f2425g);
                }
                if (this.f2423e.isStateful()) {
                    this.f2423e.setState(this.f2422d.getDrawableState());
                }
            }
        }
    }

    /* renamed from: g */
    public void m2339g(Canvas canvas) {
        if (this.f2423e != null) {
            int max = this.f2422d.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f2423e.getIntrinsicWidth();
                int intrinsicHeight = this.f2423e.getIntrinsicHeight();
                int i11 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i12 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f2423e.setBounds(-i11, -i12, i11, i12);
                float width = ((this.f2422d.getWidth() - this.f2422d.getPaddingLeft()) - this.f2422d.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f2422d.getPaddingLeft(), this.f2422d.getHeight() / 2);
                for (int i13 = 0; i13 <= max; i13++) {
                    this.f2423e.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }

    /* renamed from: h */
    public void m2340h() {
        Drawable drawable = this.f2423e;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f2422d.getDrawableState())) {
            this.f2422d.invalidateDrawable(drawable);
        }
    }

    /* renamed from: i */
    public void m2341i() {
        Drawable drawable = this.f2423e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: j */
    public void m2342j(Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Drawable drawable2 = this.f2423e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f2423e = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f2422d);
            AbstractC21672a.m69442m(drawable, this.f2422d.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f2422d.getDrawableState());
            }
            m2338f();
        }
        this.f2422d.invalidate();
    }
}
