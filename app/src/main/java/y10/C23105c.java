package y10;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.C11021b;
import p598s2.AbstractC21373b;
import v10.AbstractC22329c;

/* renamed from: y10.c */
/* loaded from: classes5.dex */
public class C23105c extends Drawable {

    /* renamed from: b */
    public final Paint f68506b;

    /* renamed from: h */
    public float f68512h;

    /* renamed from: i */
    public int f68513i;

    /* renamed from: j */
    public int f68514j;

    /* renamed from: k */
    public int f68515k;

    /* renamed from: l */
    public int f68516l;

    /* renamed from: m */
    public int f68517m;

    /* renamed from: o */
    public C11020a f68519o;

    /* renamed from: p */
    public ColorStateList f68520p;

    /* renamed from: a */
    public final C11021b f68505a = C11021b.m39554k();

    /* renamed from: c */
    public final Path f68507c = new Path();

    /* renamed from: d */
    public final Rect f68508d = new Rect();

    /* renamed from: e */
    public final RectF f68509e = new RectF();

    /* renamed from: f */
    public final RectF f68510f = new RectF();

    /* renamed from: g */
    public final b f68511g = new b();

    /* renamed from: n */
    public boolean f68518n = true;

    /* renamed from: y10.c$b */
    public class b extends Drawable.ConstantState {
        public b() {
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return C23105c.this;
        }
    }

    public C23105c(C11020a c11020a) {
        this.f68519o = c11020a;
        Paint paint = new Paint(1);
        this.f68506b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    /* renamed from: a */
    public final Shader m73091a() {
        copyBounds(this.f68508d);
        float fHeight = this.f68512h / r1.height();
        return new LinearGradient(0.0f, r1.top, 0.0f, r1.bottom, new int[]{AbstractC21373b.m68582g(this.f68513i, this.f68517m), AbstractC21373b.m68582g(this.f68514j, this.f68517m), AbstractC21373b.m68582g(AbstractC21373b.m68586k(this.f68514j, 0), this.f68517m), AbstractC21373b.m68582g(AbstractC21373b.m68586k(this.f68516l, 0), this.f68517m), AbstractC21373b.m68582g(this.f68516l, this.f68517m), AbstractC21373b.m68582g(this.f68515k, this.f68517m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP);
    }

    /* renamed from: b */
    public RectF m73092b() {
        this.f68510f.set(getBounds());
        return this.f68510f;
    }

    /* renamed from: c */
    public void m73093c(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.f68517m = colorStateList.getColorForState(getState(), this.f68517m);
        }
        this.f68520p = colorStateList;
        this.f68518n = true;
        invalidateSelf();
    }

    /* renamed from: d */
    public void m73094d(float f11) {
        if (this.f68512h != f11) {
            this.f68512h = f11;
            this.f68506b.setStrokeWidth(f11 * 1.3333f);
            this.f68518n = true;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f68518n) {
            this.f68506b.setShader(m73091a());
            this.f68518n = false;
        }
        float strokeWidth = this.f68506b.getStrokeWidth() / 2.0f;
        copyBounds(this.f68508d);
        this.f68509e.set(this.f68508d);
        float fMin = Math.min(this.f68519o.m39510r().mo51789a(m73092b()), this.f68509e.width() / 2.0f);
        if (this.f68519o.m39513u(m73092b())) {
            this.f68509e.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(this.f68509e, fMin, fMin, this.f68506b);
        }
    }

    /* renamed from: e */
    public void m73095e(int i11, int i12, int i13, int i14) {
        this.f68513i = i11;
        this.f68514j = i12;
        this.f68515k = i13;
        this.f68516l = i14;
    }

    /* renamed from: f */
    public void m73096f(C11020a c11020a) {
        this.f68519o = c11020a;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f68511g;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f68512h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        if (this.f68519o.m39513u(m73092b())) {
            outline.setRoundRect(getBounds(), this.f68519o.m39510r().mo51789a(m73092b()));
        } else {
            copyBounds(this.f68508d);
            this.f68509e.set(this.f68508d);
            this.f68505a.m39558d(this.f68519o, 1.0f, this.f68509e, this.f68507c);
            AbstractC22329c.m71227l(outline, this.f68507c);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        if (!this.f68519o.m39513u(m73092b())) {
            return true;
        }
        int iRound = Math.round(this.f68512h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f68520p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f68518n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f68520p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.f68517m)) != this.f68517m) {
            this.f68518n = true;
            this.f68517m = colorForState;
        }
        if (this.f68518n) {
            invalidateSelf();
        }
        return this.f68518n;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        this.f68506b.setAlpha(i11);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f68506b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
