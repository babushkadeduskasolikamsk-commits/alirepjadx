package c20;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import t10.AbstractC21671a;

/* renamed from: c20.j */
/* loaded from: classes5.dex */
public final class C3579j extends AbstractC3576g {

    /* renamed from: c */
    public float f12310c;

    /* renamed from: d */
    public float f12311d;

    /* renamed from: e */
    public float f12312e;

    /* renamed from: f */
    public Path f12313f;

    public C3579j(LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        super(linearProgressIndicatorSpec);
        this.f12310c = 300.0f;
    }

    @Override // c20.AbstractC3576g
    /* renamed from: a */
    public void mo15539a(Canvas canvas, Rect rect, float f11) {
        this.f12310c = rect.width();
        float f12 = ((LinearProgressIndicatorSpec) this.f12303a).f12255a;
        canvas.translate(rect.left + (rect.width() / 2.0f), rect.top + (rect.height() / 2.0f) + Math.max(0.0f, (rect.height() - ((LinearProgressIndicatorSpec) this.f12303a).f12255a) / 2.0f));
        if (((LinearProgressIndicatorSpec) this.f12303a).f33916i) {
            canvas.scale(-1.0f, 1.0f);
        }
        if ((this.f12304b.mo15576j() && ((LinearProgressIndicatorSpec) this.f12303a).f12259e == 1) || (this.f12304b.mo15575i() && ((LinearProgressIndicatorSpec) this.f12303a).f12260f == 2)) {
            canvas.scale(1.0f, -1.0f);
        }
        if (this.f12304b.mo15576j() || this.f12304b.mo15575i()) {
            canvas.translate(0.0f, (((LinearProgressIndicatorSpec) this.f12303a).f12255a * (f11 - 1.0f)) / 2.0f);
        }
        float f13 = this.f12310c;
        canvas.clipRect((-f13) / 2.0f, (-f12) / 2.0f, f13 / 2.0f, f12 / 2.0f);
        AbstractC3571b abstractC3571b = this.f12303a;
        this.f12311d = ((LinearProgressIndicatorSpec) abstractC3571b).f12255a * f11;
        this.f12312e = ((LinearProgressIndicatorSpec) abstractC3571b).f12256b * f11;
    }

    @Override // c20.AbstractC3576g
    /* renamed from: b */
    public void mo15540b(Canvas canvas, Paint paint, float f11, float f12, int i11) {
        if (f11 == f12) {
            return;
        }
        float f13 = this.f12310c;
        float f14 = (-f13) / 2.0f;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(i11);
        canvas.save();
        canvas.clipPath(this.f12313f);
        float f15 = this.f12311d;
        RectF rectF = new RectF(((f11 * f13) + f14) - (this.f12312e * 2.0f), (-f15) / 2.0f, f14 + (f12 * f13), f15 / 2.0f);
        float f16 = this.f12312e;
        canvas.drawRoundRect(rectF, f16, f16, paint);
        canvas.restore();
    }

    @Override // c20.AbstractC3576g
    /* renamed from: c */
    public void mo15541c(Canvas canvas, Paint paint) {
        int iM69416a = AbstractC21671a.m69416a(((LinearProgressIndicatorSpec) this.f12303a).f12258d, this.f12304b.getAlpha());
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(iM69416a);
        Path path = new Path();
        this.f12313f = path;
        float f11 = this.f12310c;
        float f12 = this.f12311d;
        RectF rectF = new RectF((-f11) / 2.0f, (-f12) / 2.0f, f11 / 2.0f, f12 / 2.0f);
        float f13 = this.f12312e;
        path.addRoundRect(rectF, f13, f13, Path.Direction.CCW);
        canvas.drawPath(this.f12313f, paint);
    }

    @Override // c20.AbstractC3576g
    /* renamed from: d */
    public int mo15542d() {
        return ((LinearProgressIndicatorSpec) this.f12303a).f12255a;
    }

    @Override // c20.AbstractC3576g
    /* renamed from: e */
    public int mo15543e() {
        return -1;
    }
}
