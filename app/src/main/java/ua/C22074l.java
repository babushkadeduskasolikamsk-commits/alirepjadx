package ua;

import android.graphics.PointF;
import com.alibaba.felin.optional.gestrueimageview.GestureImageView;

/* renamed from: ua.l */
/* loaded from: classes4.dex */
public class C22074l implements InterfaceC22063a {

    /* renamed from: b */
    public float f65645b;

    /* renamed from: c */
    public float f65646c;

    /* renamed from: d */
    public float f65647d;

    /* renamed from: e */
    public float f65648e;

    /* renamed from: f */
    public float f65649f;

    /* renamed from: g */
    public float f65650g;

    /* renamed from: h */
    public float f65651h;

    /* renamed from: i */
    public float f65652i;

    /* renamed from: j */
    public float f65653j;

    /* renamed from: m */
    public InterfaceC22075m f65656m;

    /* renamed from: a */
    public boolean f65644a = true;

    /* renamed from: k */
    public long f65654k = 200;

    /* renamed from: l */
    public long f65655l = 0;

    @Override // ua.InterfaceC22063a
    /* renamed from: a */
    public boolean mo70345a(GestureImageView gestureImageView, long j11) {
        if (this.f65644a) {
            this.f65644a = false;
            this.f65648e = gestureImageView.getImageX();
            this.f65649f = gestureImageView.getImageY();
            float scale = gestureImageView.getScale();
            this.f65650g = scale;
            float f11 = (this.f65647d * scale) - scale;
            this.f65653j = f11;
            if (f11 > 0.0f) {
                C22073k c22073k = new C22073k();
                c22073k.m70396f(new PointF(this.f65645b, this.f65646c));
                c22073k.m70395e(new PointF(this.f65648e, this.f65649f));
                c22073k.m70391a();
                c22073k.f65641b = c22073k.m70393c() * this.f65647d;
                c22073k.m70392b();
                PointF pointF = c22073k.f65643d;
                this.f65651h = pointF.x - this.f65648e;
                this.f65652i = pointF.y - this.f65649f;
            } else {
                this.f65651h = gestureImageView.getCenterX() - this.f65648e;
                this.f65652i = gestureImageView.getCenterY() - this.f65649f;
            }
        }
        long j12 = this.f65655l + j11;
        this.f65655l = j12;
        float f12 = j12 / this.f65654k;
        if (f12 >= 1.0f) {
            float f13 = this.f65653j + this.f65650g;
            float f14 = this.f65651h + this.f65648e;
            float f15 = this.f65652i + this.f65649f;
            InterfaceC22075m interfaceC22075m = this.f65656m;
            if (interfaceC22075m != null) {
                interfaceC22075m.mo70382a(f13, f14, f15);
                this.f65656m.onComplete();
            }
            return false;
        }
        if (f12 <= 0.0f) {
            return true;
        }
        float f16 = (this.f65653j * f12) + this.f65650g;
        float f17 = (this.f65651h * f12) + this.f65648e;
        float f18 = (f12 * this.f65652i) + this.f65649f;
        InterfaceC22075m interfaceC22075m2 = this.f65656m;
        if (interfaceC22075m2 == null) {
            return true;
        }
        interfaceC22075m2.mo70382a(f16, f17, f18);
        return true;
    }

    /* renamed from: b */
    public float m70397b() {
        return this.f65647d;
    }

    /* renamed from: c */
    public void m70398c() {
        this.f65644a = true;
        this.f65655l = 0L;
    }

    /* renamed from: d */
    public void m70399d(float f11) {
        this.f65645b = f11;
    }

    /* renamed from: e */
    public void m70400e(float f11) {
        this.f65646c = f11;
    }

    /* renamed from: f */
    public void m70401f(float f11) {
        this.f65647d = f11;
    }

    /* renamed from: g */
    public void m70402g(InterfaceC22075m interfaceC22075m) {
        this.f65656m = interfaceC22075m;
    }
}
