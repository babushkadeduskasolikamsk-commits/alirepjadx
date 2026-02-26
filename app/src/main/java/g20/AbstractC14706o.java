package g20;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;
import com.google.android.material.shape.C11020a;
import com.google.android.material.shape.C11021b;
import p10.AbstractC20008a;

/* renamed from: g20.o */
/* loaded from: classes5.dex */
public abstract class AbstractC14706o {

    /* renamed from: c */
    public C11020a f43576c;

    /* renamed from: a */
    public boolean f43574a = false;

    /* renamed from: b */
    public boolean f43575b = false;

    /* renamed from: d */
    public RectF f43577d = new RectF();

    /* renamed from: e */
    public final Path f43578e = new Path();

    /* renamed from: a */
    public static AbstractC14706o m51803a(View view) {
        int i11 = Build.VERSION.SDK_INT;
        return i11 >= 33 ? new C14709r(view) : i11 >= 22 ? new C14708q(view) : new C14707p();
    }

    /* renamed from: b */
    public abstract void mo51804b(View view);

    /* renamed from: c */
    public boolean m51805c() {
        return this.f43574a;
    }

    /* renamed from: d */
    public final boolean m51806d() {
        RectF rectF = this.f43577d;
        return rectF.left <= rectF.right && rectF.top <= rectF.bottom;
    }

    /* renamed from: e */
    public void m51807e(Canvas canvas, AbstractC20008a.a aVar) {
        if (!mo51812j() || this.f43578e.isEmpty()) {
            aVar.mo39304a(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f43578e);
        aVar.mo39304a(canvas);
        canvas.restore();
    }

    /* renamed from: f */
    public void m51808f(View view, RectF rectF) {
        this.f43577d = rectF;
        m51813k();
        mo51804b(view);
    }

    /* renamed from: g */
    public void m51809g(View view, C11020a c11020a) {
        this.f43576c = c11020a;
        m51813k();
        mo51804b(view);
    }

    /* renamed from: h */
    public void m51810h(View view, boolean z11) {
        if (z11 != this.f43574a) {
            this.f43574a = z11;
            mo51804b(view);
        }
    }

    /* renamed from: i */
    public void m51811i(View view, boolean z11) {
        this.f43575b = z11;
        mo51804b(view);
    }

    /* renamed from: j */
    public abstract boolean mo51812j();

    /* renamed from: k */
    public final void m51813k() {
        if (!m51806d() || this.f43576c == null) {
            return;
        }
        C11021b.m39554k().m39558d(this.f43576c, 1.0f, this.f43577d, this.f43578e);
    }
}
