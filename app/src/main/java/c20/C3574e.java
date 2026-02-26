package c20;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.progressindicator.CircularProgressIndicatorSpec;
import com.google.android.material.progressindicator.LinearProgressIndicatorSpec;
import p257h4.AbstractC15033b;
import p287i3.AbstractC15299c;
import p287i3.C15300d;
import p287i3.C15301e;
import t10.AbstractC21671a;

/* renamed from: c20.e */
/* loaded from: classes5.dex */
public final class C3574e extends AbstractC3575f {

    /* renamed from: u */
    public static final AbstractC15299c f12280u = new a("indicatorLevel");

    /* renamed from: p */
    public AbstractC3576g f12281p;

    /* renamed from: q */
    public final C15301e f12282q;

    /* renamed from: r */
    public final C15300d f12283r;

    /* renamed from: s */
    public float f12284s;

    /* renamed from: t */
    public boolean f12285t;

    /* renamed from: c20.e$a */
    public class a extends AbstractC15299c {
        public a(String str) {
            super(str);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(C3574e c3574e) {
            return c3574e.getIndicatorFraction() * 10000.0f;
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(C3574e c3574e, float f11) {
            c3574e.setIndicatorFraction(f11 / 10000.0f);
        }
    }

    public C3574e(Context context, AbstractC3571b abstractC3571b, AbstractC3576g abstractC3576g) {
        super(context, abstractC3571b);
        this.f12285t = false;
        setDrawingDelegate(abstractC3576g);
        C15301e c15301e = new C15301e();
        this.f12282q = c15301e;
        c15301e.m53266d(1.0f);
        c15301e.m53268f(50.0f);
        C15300d c15300d = new C15300d(this, f12280u);
        this.f12283r = c15300d;
        c15300d.m53261p(c15301e);
        setGrowFraction(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getIndicatorFraction() {
        return this.f12284s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIndicatorFraction(float f11) {
        this.f12284s = f11;
        invalidateSelf();
    }

    /* renamed from: t */
    public static C3574e m15572t(Context context, CircularProgressIndicatorSpec circularProgressIndicatorSpec) {
        return new C3574e(context, circularProgressIndicatorSpec, new C3572c(circularProgressIndicatorSpec));
    }

    /* renamed from: u */
    public static C3574e m15573u(Context context, LinearProgressIndicatorSpec linearProgressIndicatorSpec) {
        return new C3574e(context, linearProgressIndicatorSpec, new C3579j(linearProgressIndicatorSpec));
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect rect = new Rect();
        if (!getBounds().isEmpty() && isVisible() && canvas.getClipBounds(rect)) {
            canvas.save();
            this.f12281p.m15598g(canvas, getBounds(), getGrowFraction());
            this.f12281p.mo15541c(canvas, this.f12299m);
            this.f12281p.mo15540b(canvas, this.f12299m, 0.0f, getIndicatorFraction(), AbstractC21671a.m69416a(this.f12288b.f12257c[0], getAlpha()));
            canvas.restore();
        }
    }

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ int getAlpha() {
        return super.getAlpha();
    }

    @NonNull
    public AbstractC3576g getDrawingDelegate() {
        return this.f12281p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f12281p.mo15542d();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f12281p.mo15543e();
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

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f12283r.m53262q();
        setIndicatorFraction(getLevel() / 10000.0f);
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

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        if (this.f12285t) {
            this.f12283r.m53262q();
            setIndicatorFraction(i11 / 10000.0f);
            return true;
        }
        this.f12283r.m53225h(getIndicatorFraction() * 10000.0f);
        this.f12283r.m53257l(i11);
        return true;
    }

    @Override // c20.AbstractC3575f
    /* renamed from: p */
    public boolean mo15579p(boolean z11, boolean z12, boolean z13) {
        boolean zMo15579p = super.mo15579p(z11, z12, z13);
        float fM15533a = this.f12289c.m15533a(this.f12287a.getContentResolver());
        if (fM15533a == 0.0f) {
            this.f12285t = true;
            return zMo15579p;
        }
        this.f12285t = false;
        this.f12282q.m53268f(50.0f / fM15533a);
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

    @Override // c20.AbstractC3575f, android.graphics.drawable.Drawable
    public /* bridge */ /* synthetic */ void setColorFilter(@Nullable ColorFilter colorFilter) {
        super.setColorFilter(colorFilter);
    }

    public void setDrawingDelegate(@NonNull AbstractC3576g abstractC3576g) {
        this.f12281p = abstractC3576g;
        abstractC3576g.m15597f(this);
    }

    public void setLevelByFraction(float f11) {
        setLevel((int) (f11 * 10000.0f));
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
