package p613t2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import java.lang.reflect.Method;

/* renamed from: t2.e */
/* loaded from: classes3.dex */
public class C21676e extends AbstractC21675d {

    /* renamed from: h */
    public static Method f64055h;

    public C21676e(Drawable drawable) {
        super(drawable);
        m69470g();
    }

    @Override // p613t2.AbstractC21675d
    /* renamed from: c */
    public boolean mo69466c() {
        if (Build.VERSION.SDK_INT != 21) {
            return false;
        }
        Drawable drawable = this.f64054f;
        return (drawable instanceof GradientDrawable) || (drawable instanceof DrawableContainer) || (drawable instanceof InsetDrawable) || (drawable instanceof RippleDrawable);
    }

    /* renamed from: g */
    public final void m69470g() {
        if (f64055h == null) {
            try {
                f64055h = Drawable.class.getDeclaredMethod("isProjected", null);
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Rect getDirtyBounds() {
        return this.f64054f.getDirtyBounds();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        this.f64054f.getOutline(outline);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isProjected() {
        Method method;
        Drawable drawable = this.f64054f;
        if (drawable == null || (method = f64055h) == null) {
            return false;
        }
        try {
            return ((Boolean) method.invoke(drawable, null)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f11, float f12) {
        this.f64054f.setHotspot(f11, f12);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i11, int i12, int i13, int i14) {
        this.f64054f.setHotspotBounds(i11, i12, i13, i14);
    }

    @Override // p613t2.AbstractC21675d, android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        if (!super.setState(iArr)) {
            return false;
        }
        invalidateSelf();
        return true;
    }

    @Override // p613t2.AbstractC21675d, android.graphics.drawable.Drawable
    public void setTint(int i11) {
        if (mo69466c()) {
            super.setTint(i11);
        } else {
            this.f64054f.setTint(i11);
        }
    }

    @Override // p613t2.AbstractC21675d, android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        if (mo69466c()) {
            super.setTintList(colorStateList);
        } else {
            this.f64054f.setTintList(colorStateList);
        }
    }

    @Override // p613t2.AbstractC21675d, android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        if (mo69466c()) {
            super.setTintMode(mode);
        } else {
            this.f64054f.setTintMode(mode);
        }
    }

    public C21676e(C21677f c21677f, Resources resources) {
        super(c21677f, resources);
        m69470g();
    }
}
