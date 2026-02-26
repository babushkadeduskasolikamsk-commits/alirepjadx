package ba;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: ba.c */
/* loaded from: classes4.dex */
public class C3339c {

    /* renamed from: a */
    public Context f11851a;

    /* renamed from: b */
    public View f11852b;

    /* renamed from: c */
    public Drawable f11853c;

    /* renamed from: d */
    public int f11854d;

    /* renamed from: e */
    public int f11855e;

    /* renamed from: f */
    public int f11856f;

    /* renamed from: g */
    public boolean f11857g;

    /* renamed from: h */
    public boolean f11858h;

    public C3339c(View view) {
        this.f11857g = false;
        this.f11858h = false;
        this.f11851a = view.getContext();
        this.f11852b = view;
    }

    /* renamed from: a */
    public void m15093a() {
        this.f11857g = true;
    }

    /* renamed from: b */
    public void m15094b(Canvas canvas) {
        int paddingTop;
        Drawable drawable = this.f11853c;
        if (drawable != null) {
            View view = this.f11852b;
            if (this.f11857g) {
                int paddingLeft = 0;
                this.f11857g = false;
                int width = view.getWidth();
                int height = view.getHeight();
                if (this.f11858h) {
                    paddingLeft = view.getPaddingLeft();
                    width -= view.getPaddingRight();
                    paddingTop = view.getPaddingTop();
                    height -= view.getPaddingBottom();
                } else {
                    paddingTop = 0;
                }
                int i11 = this.f11854d;
                int i12 = paddingLeft + i11;
                int i13 = paddingTop + i11;
                if (width > i11) {
                    width -= i11;
                }
                if (height > i11) {
                    height -= i11;
                }
                drawable.setBounds(i12, i13, width, height);
            }
            drawable.draw(canvas);
        }
    }

    /* renamed from: c */
    public void m15095c() {
        Drawable drawable = this.f11853c;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f11853c.setState(this.f11852b.getDrawableState());
    }

    /* renamed from: d */
    public Drawable m15096d() {
        return this.f11853c;
    }

    /* renamed from: e */
    public void m15097e(Drawable drawable) {
        if (this.f11853c != drawable) {
            View view = this.f11852b;
            int i11 = this.f11855e;
            int i12 = this.f11856f;
            m15100h(drawable);
            if (i11 != this.f11855e || i12 != this.f11856f) {
                view.requestLayout();
            }
            view.invalidate();
        }
    }

    /* renamed from: f */
    public void m15098f(int i11) {
        if (i11 > 0) {
            this.f11854d = i11;
        }
    }

    /* renamed from: g */
    public void m15099g(float f11, float f12) {
        Drawable drawable = this.f11853c;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        this.f11853c.setHotspot(f11, f12);
    }

    /* renamed from: h */
    public final void m15100h(Drawable drawable) {
        View view = this.f11852b;
        Drawable drawable2 = this.f11853c;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            view.unscheduleDrawable(this.f11853c);
        }
        this.f11853c = drawable;
        if (drawable == null) {
            this.f11856f = -1;
            this.f11855e = -1;
            return;
        }
        drawable.setCallback(view);
        if (drawable.isStateful()) {
            drawable.setState(view.getDrawableState());
        }
        this.f11855e = drawable.getIntrinsicWidth();
        this.f11856f = drawable.getIntrinsicHeight();
    }

    public C3339c(View view, Drawable drawable) {
        this(view);
        m15097e(drawable);
    }
}
