package androidx.appcompat.graphics.drawable;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import p378l0.AbstractC18815a;
import p378l0.AbstractC18823i;
import p378l0.AbstractC18824j;
import p613t2.AbstractC21672a;

/* loaded from: classes3.dex */
public class DrawerArrowDrawable extends Drawable {

    /* renamed from: m */
    public static final float f1594m = (float) Math.toRadians(45.0d);

    /* renamed from: a */
    public final Paint f1595a;

    /* renamed from: b */
    public float f1596b;

    /* renamed from: c */
    public float f1597c;

    /* renamed from: d */
    public float f1598d;

    /* renamed from: e */
    public float f1599e;

    /* renamed from: f */
    public boolean f1600f;

    /* renamed from: g */
    public final Path f1601g;

    /* renamed from: h */
    public final int f1602h;

    /* renamed from: i */
    public boolean f1603i;

    /* renamed from: j */
    public float f1604j;

    /* renamed from: k */
    public float f1605k;

    /* renamed from: l */
    public int f1606l;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ArrowDirection {
    }

    public DrawerArrowDrawable(Context context) {
        Paint paint = new Paint();
        this.f1595a = paint;
        this.f1601g = new Path();
        this.f1603i = false;
        this.f1606l = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, AbstractC18824j.f54782b1, AbstractC18815a.f54484y, AbstractC18823i.f54639b);
        setColor(typedArrayObtainStyledAttributes.getColor(AbstractC18824j.f54805f1, 0));
        setBarThickness(typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54825j1, 0.0f));
        setSpinEnabled(typedArrayObtainStyledAttributes.getBoolean(AbstractC18824j.f54820i1, true));
        setGapSize(Math.round(typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54815h1, 0.0f)));
        this.f1602h = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC18824j.f54810g1, 0);
        this.f1597c = Math.round(typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54800e1, 0.0f));
        this.f1596b = Math.round(typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54788c1, 0.0f));
        this.f1598d = typedArrayObtainStyledAttributes.getDimension(AbstractC18824j.f54794d1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    public static float m1631a(float f11, float f12, float f13) {
        return f11 + ((f12 - f11) * f13);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i11 = this.f1606l;
        boolean z11 = false;
        if (i11 != 0 && (i11 == 1 || (i11 == 3 ? AbstractC21672a.m69435f(this) == 0 : AbstractC21672a.m69435f(this) == 1))) {
            z11 = true;
        }
        float f11 = this.f1596b;
        float fM1631a = m1631a(this.f1597c, (float) Math.sqrt(f11 * f11 * 2.0f), this.f1604j);
        float fM1631a2 = m1631a(this.f1597c, this.f1598d, this.f1604j);
        float fRound = Math.round(m1631a(0.0f, this.f1605k, this.f1604j));
        float fM1631a3 = m1631a(0.0f, f1594m, this.f1604j);
        float fM1631a4 = m1631a(z11 ? 0.0f : -180.0f, z11 ? 180.0f : 0.0f, this.f1604j);
        double d11 = fM1631a;
        double d12 = fM1631a3;
        boolean z12 = z11;
        float fRound2 = Math.round(Math.cos(d12) * d11);
        float fRound3 = Math.round(d11 * Math.sin(d12));
        this.f1601g.rewind();
        float fM1631a5 = m1631a(this.f1599e + this.f1595a.getStrokeWidth(), -this.f1605k, this.f1604j);
        float f12 = (-fM1631a2) / 2.0f;
        this.f1601g.moveTo(f12 + fRound, 0.0f);
        this.f1601g.rLineTo(fM1631a2 - (fRound * 2.0f), 0.0f);
        this.f1601g.moveTo(f12, fM1631a5);
        this.f1601g.rLineTo(fRound2, fRound3);
        this.f1601g.moveTo(f12, -fM1631a5);
        this.f1601g.rLineTo(fRound2, -fRound3);
        this.f1601g.close();
        canvas.save();
        float strokeWidth = this.f1595a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (r5 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + this.f1599e);
        if (this.f1600f) {
            canvas.rotate(fM1631a4 * (this.f1603i ^ z12 ? -1 : 1));
        } else if (z12) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f1601g, this.f1595a);
        canvas.restore();
    }

    public float getArrowHeadLength() {
        return this.f1596b;
    }

    public float getArrowShaftLength() {
        return this.f1598d;
    }

    public float getBarLength() {
        return this.f1597c;
    }

    public float getBarThickness() {
        return this.f1595a.getStrokeWidth();
    }

    @ColorInt
    public int getColor() {
        return this.f1595a.getColor();
    }

    public int getDirection() {
        return this.f1606l;
    }

    public float getGapSize() {
        return this.f1599e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f1602h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f1602h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public final Paint getPaint() {
        return this.f1595a;
    }

    @FloatRange
    public float getProgress() {
        return this.f1604j;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (i11 != this.f1595a.getAlpha()) {
            this.f1595a.setAlpha(i11);
            invalidateSelf();
        }
    }

    public void setArrowHeadLength(float f11) {
        if (this.f1596b != f11) {
            this.f1596b = f11;
            invalidateSelf();
        }
    }

    public void setArrowShaftLength(float f11) {
        if (this.f1598d != f11) {
            this.f1598d = f11;
            invalidateSelf();
        }
    }

    public void setBarLength(float f11) {
        if (this.f1597c != f11) {
            this.f1597c = f11;
            invalidateSelf();
        }
    }

    public void setBarThickness(float f11) {
        if (this.f1595a.getStrokeWidth() != f11) {
            this.f1595a.setStrokeWidth(f11);
            this.f1605k = (float) ((f11 / 2.0f) * Math.cos(f1594m));
            invalidateSelf();
        }
    }

    public void setColor(@ColorInt int i11) {
        if (i11 != this.f1595a.getColor()) {
            this.f1595a.setColor(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f1595a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setDirection(int i11) {
        if (i11 != this.f1606l) {
            this.f1606l = i11;
            invalidateSelf();
        }
    }

    public void setGapSize(float f11) {
        if (f11 != this.f1599e) {
            this.f1599e = f11;
            invalidateSelf();
        }
    }

    public void setProgress(@FloatRange float f11) {
        if (this.f1604j != f11) {
            this.f1604j = f11;
            invalidateSelf();
        }
    }

    public void setSpinEnabled(boolean z11) {
        if (this.f1600f != z11) {
            this.f1600f = z11;
            invalidateSelf();
        }
    }

    public void setVerticalMirror(boolean z11) {
        if (this.f1603i != z11) {
            this.f1603i = z11;
            invalidateSelf();
        }
    }
}
