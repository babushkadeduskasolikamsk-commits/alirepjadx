package c20;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;

/* renamed from: c20.g */
/* loaded from: classes5.dex */
public abstract class AbstractC3576g {

    /* renamed from: a */
    public AbstractC3571b f12303a;

    /* renamed from: b */
    public AbstractC3575f f12304b;

    public AbstractC3576g(AbstractC3571b abstractC3571b) {
        this.f12303a = abstractC3571b;
    }

    /* renamed from: a */
    public abstract void mo15539a(Canvas canvas, Rect rect, float f11);

    /* renamed from: b */
    public abstract void mo15540b(Canvas canvas, Paint paint, float f11, float f12, int i11);

    /* renamed from: c */
    public abstract void mo15541c(Canvas canvas, Paint paint);

    /* renamed from: d */
    public abstract int mo15542d();

    /* renamed from: e */
    public abstract int mo15543e();

    /* renamed from: f */
    public void m15597f(AbstractC3575f abstractC3575f) {
        this.f12304b = abstractC3575f;
    }

    /* renamed from: g */
    public void m15598g(Canvas canvas, Rect rect, float f11) {
        this.f12303a.mo15538e();
        mo15539a(canvas, rect, f11);
    }
}
