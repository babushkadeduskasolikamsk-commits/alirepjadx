package p613t2;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* renamed from: t2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC21675d extends Drawable implements Drawable.Callback, InterfaceC21674c, InterfaceC21673b {

    /* renamed from: g */
    public static final PorterDuff.Mode f64048g = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f64049a;

    /* renamed from: b */
    public PorterDuff.Mode f64050b;

    /* renamed from: c */
    public boolean f64051c;

    /* renamed from: d */
    public C21677f f64052d;

    /* renamed from: e */
    public boolean f64053e;

    /* renamed from: f */
    public Drawable f64054f;

    public AbstractC21675d(C21677f c21677f, Resources resources) {
        this.f64052d = c21677f;
        m69468e(resources);
    }

    @Override // p613t2.InterfaceC21674c
    /* renamed from: a */
    public final Drawable mo69464a() {
        return this.f64054f;
    }

    @Override // p613t2.InterfaceC21674c
    /* renamed from: b */
    public final void mo69465b(Drawable drawable) {
        Drawable drawable2 = this.f64054f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f64054f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            C21677f c21677f = this.f64052d;
            if (c21677f != null) {
                c21677f.f64057b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    /* renamed from: c */
    public abstract boolean mo69466c();

    /* renamed from: d */
    public final C21677f m69467d() {
        return new C21677f(this.f64052d);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f64054f.draw(canvas);
    }

    /* renamed from: e */
    public final void m69468e(Resources resources) {
        Drawable.ConstantState constantState;
        C21677f c21677f = this.f64052d;
        if (c21677f == null || (constantState = c21677f.f64057b) == null) {
            return;
        }
        mo69465b(constantState.newDrawable(resources));
    }

    /* renamed from: f */
    public final boolean m69469f(int[] iArr) {
        if (!mo69466c()) {
            return false;
        }
        C21677f c21677f = this.f64052d;
        ColorStateList colorStateList = c21677f.f64058c;
        PorterDuff.Mode mode = c21677f.f64059d;
        if (colorStateList == null || mode == null) {
            this.f64051c = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f64051c || colorForState != this.f64049a || mode != this.f64050b) {
                setColorFilter(colorForState, mode);
                this.f64049a = colorForState;
                this.f64050b = mode;
                this.f64051c = true;
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        C21677f c21677f = this.f64052d;
        return changingConfigurations | (c21677f != null ? c21677f.getChangingConfigurations() : 0) | this.f64054f.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        C21677f c21677f = this.f64052d;
        if (c21677f == null || !c21677f.m69471a()) {
            return null;
        }
        this.f64052d.f64056a = getChangingConfigurations();
        return this.f64052d;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f64054f.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f64054f.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f64054f.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return AbstractC21672a.m69435f(this.f64054f);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f64054f.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f64054f.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f64054f.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f64054f.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f64054f.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f64054f.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return AbstractC21672a.m69437h(this.f64054f);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        C21677f c21677f;
        ColorStateList colorStateList = (!mo69466c() || (c21677f = this.f64052d) == null) ? null : c21677f.f64058c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f64054f.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f64054f.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f64053e && super.mutate() == this) {
            this.f64052d = m69467d();
            Drawable drawable = this.f64054f;
            if (drawable != null) {
                drawable.mutate();
            }
            C21677f c21677f = this.f64052d;
            if (c21677f != null) {
                Drawable drawable2 = this.f64054f;
                c21677f.f64057b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f64053e = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f64054f;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i11) {
        return AbstractC21672a.m69442m(this.f64054f, i11);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        return this.f64054f.setLevel(i11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        scheduleSelf(runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f64054f.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        AbstractC21672a.m69439j(this.f64054f, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i11) {
        this.f64054f.setChangingConfigurations(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f64054f.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z11) {
        this.f64054f.setDither(z11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z11) {
        this.f64054f.setFilterBitmap(z11);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return m69469f(iArr) || this.f64054f.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f64052d.f64058c = colorStateList;
        m69469f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f64052d.f64059d = mode;
        m69469f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        return super.setVisible(z11, z12) || this.f64054f.setVisible(z11, z12);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    public AbstractC21675d(Drawable drawable) {
        this.f64052d = m69467d();
        mo69465b(drawable);
    }
}
