package c20;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import t10.AbstractC21671a;

/* renamed from: c20.c */
/* loaded from: classes5.dex */
public final class C3572c extends AbstractC3576g {

    /* renamed from: c */
    public int f12261c;

    /* renamed from: d */
    public float f12262d;

    /* renamed from: e */
    public float f12263e;

    /* renamed from: f */
    public float f12264f;

    public C3572c(CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        super(circularProgressIndicatorSpec);
        this.f12261c = 1;
    }

    @Override // c20.AbstractC3576g
    /* renamed from: a */
    public void mo15539a(Canvas canvas, Rect rect, float f11) {
        float fWidth = rect.width() / mo15543e();
        float fHeight = rect.height() / mo15542d();
        AbstractC3571b abstractC3571b = this.f12303a;
        float f12 = (((CircularProgressIndicatorSpec) abstractC3571b).f33910g / 2.0f) + ((CircularProgressIndicatorSpec) abstractC3571b).f33911h;
        canvas.translate((f12 * fWidth) + rect.left, (f12 * fHeight) + rect.top);
        canvas.scale(fWidth, fHeight);
        canvas.rotate(-90.0f);
        float f13 = -f12;
        canvas.clipRect(f13, f13, f12, f12);
        this.f12261c = ((CircularProgressIndicatorSpec) this.f12303a).f33912i == 0 ? 1 : -1;
        this.f12262d = ((CircularProgressIndicatorSpec) r8).f12255a * f11;
        this.f12263e = ((CircularProgressIndicatorSpec) r8).f12256b * f11;
        this.f12264f = (((CircularProgressIndicatorSpec) r8).f33910g - ((CircularProgressIndicatorSpec) r8).f12255a) / 2.0f;
        if ((this.f12304b.mo15576j() && ((CircularProgressIndicatorSpec) this.f12303a).f12259e == 2) || (this.f12304b.mo15575i() && ((CircularProgressIndicatorSpec) this.f12303a).f12260f == 1)) {
            this.f12264f += ((1.0f - f11) * ((CircularProgressIndicatorSpec) this.f12303a).f12255a) / 2.0f;
        } else if ((this.f12304b.mo15576j() && ((CircularProgressIndicatorSpec) this.f12303a).f12259e == 1) || (this.f12304b.mo15575i() && ((CircularProgressIndicatorSpec) this.f12303a).f12260f == 2)) {
            this.f12264f -= ((1.0f - f11) * ((CircularProgressIndicatorSpec) this.f12303a).f12255a) / 2.0f;
        }
    }

    @Override // c20.AbstractC3576g
    /* renamed from: b */
    public void mo15540b(Canvas canvas, Paint paint, float f11, float f12, int i11) {
        if (f11 == f12) {
            return;
        }
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(i11);
        paint.setStrokeWidth(this.f12262d);
        int i12 = this.f12261c;
        float f13 = f11 * 360.0f * i12;
        float f14 = (f12 >= f11 ? f12 - f11 : (1.0f + f12) - f11) * 360.0f * i12;
        float f15 = this.f12264f;
        canvas.drawArc(new RectF(-f15, -f15, f15, f15), f13, f14, false, paint);
        if (this.f12263e <= 0.0f || Math.abs(f14) >= 360.0f) {
            return;
        }
        paint.setStyle(Paint.Style.FILL);
        m15544h(canvas, paint, this.f12262d, this.f12263e, f13);
        m15544h(canvas, paint, this.f12262d, this.f12263e, f13 + f14);
    }

    @Override // c20.AbstractC3576g
    /* renamed from: c */
    public void mo15541c(Canvas canvas, Paint paint) {
        int iM69416a = AbstractC21671a.m69416a(((CircularProgressIndicatorSpec) this.f12303a).f12258d, this.f12304b.getAlpha());
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        paint.setColor(iM69416a);
        paint.setStrokeWidth(this.f12262d);
        float f11 = this.f12264f;
        canvas.drawArc(new RectF(-f11, -f11, f11, f11), 0.0f, 360.0f, false, paint);
    }

    @Override // c20.AbstractC3576g
    /* renamed from: d */
    public int mo15542d() {
        return m15545i();
    }

    @Override // c20.AbstractC3576g
    /* renamed from: e */
    public int mo15543e() {
        return m15545i();
    }

    /* renamed from: h */
    public final void m15544h(Canvas canvas, Paint paint, float f11, float f12, float f13) {
        canvas.save();
        canvas.rotate(f13);
        float f14 = this.f12264f;
        float f15 = f11 / 2.0f;
        canvas.drawRoundRect(new RectF(f14 - f15, f12, f14 + f15, -f12), f12, f12, paint);
        canvas.restore();
    }

    /* renamed from: i */
    public final int m15545i() {
        AbstractC3571b abstractC3571b = this.f12303a;
        return ((CircularProgressIndicatorSpec) abstractC3571b).f33910g + (((CircularProgressIndicatorSpec) abstractC3571b).f33911h * 2);
    }
}
