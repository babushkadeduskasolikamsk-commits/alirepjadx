package ua;

import com.alibaba.felin.optional.gestrueimageview.GestureImageView;

/* renamed from: ua.c */
/* loaded from: classes4.dex */
public class C22065c implements InterfaceC22063a {

    /* renamed from: a */
    public float f65579a;

    /* renamed from: b */
    public float f65580b;

    /* renamed from: c */
    public float f65581c = 0.85f;

    /* renamed from: d */
    public float f65582d = 10.0f;

    /* renamed from: e */
    public InterfaceC22066d f65583e;

    @Override // ua.InterfaceC22063a
    /* renamed from: a */
    public boolean mo70345a(GestureImageView gestureImageView, long j11) {
        float f11 = j11 / 1000.0f;
        float f12 = this.f65579a;
        float f13 = f12 * f11;
        float f14 = this.f65580b;
        float f15 = f11 * f14;
        float f16 = this.f65581c;
        float f17 = f12 * f16;
        this.f65579a = f17;
        this.f65580b = f14 * f16;
        boolean z11 = Math.abs(f17) > this.f65582d && Math.abs(this.f65580b) > this.f65582d;
        InterfaceC22066d interfaceC22066d = this.f65583e;
        if (interfaceC22066d != null) {
            interfaceC22066d.mo70353a(f13, f15);
            if (!z11) {
                this.f65583e.onComplete();
            }
        }
        return z11;
    }

    /* renamed from: b */
    public void m70350b(InterfaceC22066d interfaceC22066d) {
        this.f65583e = interfaceC22066d;
    }

    /* renamed from: c */
    public void m70351c(float f11) {
        this.f65579a = f11;
    }

    /* renamed from: d */
    public void m70352d(float f11) {
        this.f65580b = f11;
    }
}
