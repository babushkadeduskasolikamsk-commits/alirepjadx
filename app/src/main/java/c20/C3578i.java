package c20;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import p257h4.AbstractC15033b;

/* renamed from: c20.i */
/* loaded from: classes5.dex */
public final class C3578i extends AbstractC3575f {

    /* renamed from: p */
    public AbstractC3576g f12308p;

    /* renamed from: q */
    public AbstractC3577h f12309q;

    public C3578i(Context context, AbstractC3571b abstractC3571b, AbstractC3576g abstractC3576g, AbstractC3577h abstractC3577h) {
        super(context, abstractC3571b);
        setDrawingDelegate(abstractC3576g);
        setAnimatorDelegate(abstractC3577h);
    }

    /* renamed from: r */
    public static C3578i m15601r(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new C3578i(context, circularProgressIndicatorSpec, new C3572c(circularProgressIndicatorSpec), new C3573d(circularProgressIndicatorSpec));
    }

    /* renamed from: s */
    public static C3578i m15602s(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new C3578i(context, linearProgressIndicatorSpec, new C3579j(linearProgressIndicatorSpec), linearProgressIndicatorSpec.f33914g == 0 ? new C3580k(linearProgressIndicatorSpec) : new C3581l(context, linearProgressIndicatorSpec));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (getBounds().isEmpty() || !isVisible() || !canvas.getClipBounds(rect)) {
            return;
        }
        canvas.save();
        this.f12308p.m15598g(canvas, getBounds(), getGrowFraction());
        this.f12308p.mo15541c(canvas, this.f12299m);
        int i11 = 0;
        while (true) {
            AbstractC3577h abstractC3577h = this.f12309q;
            int[] iArr = abstractC3577h.f12307c;
            if (i11 >= iArr.length) {
                canvas.restore();
                return;
            }
            AbstractC3576g abstractC3576g = this.f12308p;
            Paint paint = this.f12299m;
            float[] fArr = abstractC3577h.f12306b;
            int i12 = i11 * 2;
            abstractC3576g.mo15540b(canvas, paint, fArr[i12], fArr[i12 + 1], iArr[i11]);
            i11++;
        }
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @NonNull
    public AbstractC3577h getAnimatorDelegate() {
        return this.f12309q;
    }

    @NonNull
    public AbstractC3576g getDrawingDelegate() {
        return this.f12308p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12308p.mo15542d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12308p.mo15543e();
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getOpacity() {
        return super.getOpacity();
    }

    @Override // c20.AbstractC3575f
    /* renamed from: h */
    public /* bridge */ /* synthetic */ boolean mo15574h() {
        return super.mo15574h();
    }

    @Override // c20.AbstractC3575f
    /* renamed from: i */
    public /* bridge */ /* synthetic */ boolean mo15575i() {
        return super.mo15575i();
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ boolean isRunning() {
        return super.isRunning();
    }

    @Override // c20.AbstractC3575f
    /* renamed from: j */
    public /* bridge */ /* synthetic */ boolean mo15576j() {
        return super.mo15576j();
    }

    @Override // c20.AbstractC3575f
    /* renamed from: l */
    public /* bridge */ /* synthetic */ void mo15577l(AbstractC15033b abstractC15033b) {
        super.mo15577l(abstractC15033b);
    }

    @Override // c20.AbstractC3575f
    /* renamed from: o */
    public /* bridge */ /* synthetic */ boolean mo15578o(boolean z11, boolean z12, boolean z13) {
        return super.mo15578o(z11, z12, z13);
    }

    @Override // c20.AbstractC3575f
    /* renamed from: p */
    public boolean mo15579p(boolean z11, boolean z12, boolean z13) {
        boolean zMo15579p = super.mo15579p(z11, z12, z13);
        if (!isRunning()) {
            this.f12309q.mo15552a();
        }
        float fM15533a = this.f12289c.m15533a(this.f12287a.getContentResolver());
        if (z11 && (z13 || (Build.VERSION.SDK_INT <= 22 && fM15533a > 0.0f))) {
            this.f12309q.mo15556g();
        }
        return zMo15579p;
    }

    @Override // c20.AbstractC3575f
    /* renamed from: q */
    public /* bridge */ /* synthetic */ boolean mo15580q(AbstractC15033b abstractC15033b) {
        return super.mo15580q(abstractC15033b);
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setAlpha(int i11) {
        super.setAlpha(i11);
    }

    public void setAnimatorDelegate(@NonNull AbstractC3577h abstractC3577h) {
        this.f12309q = abstractC3577h;
        abstractC3577h.m15600e(this);
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(@NonNull AbstractC3576g abstractC3576g) {
        this.f12308p = abstractC3576g;
        abstractC3576g.m15597f(this);
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ boolean setVisible(boolean z11, boolean z12) {
        return super.setVisible(z11, z12);
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void start() {
        super.start();
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Animatable
    public /* bridge */ /* synthetic */ void stop() {
        super.stop();
    }
}
