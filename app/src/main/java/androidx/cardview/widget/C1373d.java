package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* renamed from: androidx.cardview.widget.d */
/* loaded from: classes3.dex */
public class C1373d extends Drawable {

    /* renamed from: a */
    public float f4754a;

    /* renamed from: c */
    public final RectF f4756c;

    /* renamed from: d */
    public final Rect f4757d;

    /* renamed from: e */
    public float f4758e;

    /* renamed from: h */
    public ColorStateList f4761h;

    /* renamed from: i */
    public PorterDuffColorFilter f4762i;

    /* renamed from: j */
    public ColorStateList f4763j;

    /* renamed from: f */
    public boolean f4759f = false;

    /* renamed from: g */
    public boolean f4760g = true;

    /* renamed from: k */
    public PorterDuff.Mode f4764k = PorterDuff.Mode.SRC_IN;

    /* renamed from: b */
    public final Paint f4755b = new Paint(5);

    public C1373d(ColorStateList colorStateList, float f11) {
        this.f4754a = f11;
        m5458e(colorStateList);
        this.f4756c = new RectF();
        this.f4757d = new Rect();
    }

    /* renamed from: a */
    public final PorterDuffColorFilter m5454a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    /* renamed from: b */
    public ColorStateList m5455b() {
        return this.f4761h;
    }

    /* renamed from: c */
    public float m5456c() {
        return this.f4758e;
    }

    /* renamed from: d */
    public float m5457d() {
        return this.f4754a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z11;
        Paint paint = this.f4755b;
        if (this.f4762i == null || paint.getColorFilter() != null) {
            z11 = false;
        } else {
            paint.setColorFilter(this.f4762i);
            z11 = true;
        }
        RectF rectF = this.f4756c;
        float f11 = this.f4754a;
        canvas.drawRoundRect(rectF, f11, f11, paint);
        if (z11) {
            paint.setColorFilter(null);
        }
    }

    /* renamed from: e */
    public final void m5458e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f4761h = colorStateList;
        this.f4755b.setColor(colorStateList.getColorForState(getState(), this.f4761h.getDefaultColor()));
    }

    /* renamed from: f */
    public void m5459f(ColorStateList colorStateList) {
        m5458e(colorStateList);
        invalidateSelf();
    }

    /* renamed from: g */
    public void m5460g(float f11, boolean z11, boolean z12) {
        if (f11 == this.f4758e && this.f4759f == z11 && this.f4760g == z12) {
            return;
        }
        this.f4758e = f11;
        this.f4759f = z11;
        this.f4760g = z12;
        m5462i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f4757d, this.f4754a);
    }

    /* renamed from: h */
    public void m5461h(float f11) {
        if (f11 == this.f4754a) {
            return;
        }
        this.f4754a = f11;
        m5462i(null);
        invalidateSelf();
    }

    /* renamed from: i */
    public final void m5462i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f4756c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f4757d.set(rect);
        if (this.f4759f) {
            this.f4757d.inset((int) Math.ceil(AbstractC1374e.m5463a(this.f4758e, this.f4754a, this.f4760g)), (int) Math.ceil(AbstractC1374e.m5464b(this.f4758e, this.f4754a, this.f4760g)));
            this.f4756c.set(this.f4757d);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f4763j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f4761h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        m5462i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f4761h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z11 = colorForState != this.f4755b.getColor();
        if (z11) {
            this.f4755b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f4763j;
        if (colorStateList2 == null || (mode = this.f4764k) == null) {
            return z11;
        }
        this.f4762i = m5454a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f4755b.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4755b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f4763j = colorStateList;
        this.f4762i = m5454a(colorStateList, this.f4764k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f4764k = mode;
        this.f4762i = m5454a(this.f4763j, mode);
        invalidateSelf();
    }
}
