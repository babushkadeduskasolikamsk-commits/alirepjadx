package ua;

import com.alibaba.felin.optional.gestrueimageview.GestureImageView;

/* renamed from: ua.i */
/* loaded from: classes4.dex */
public class C22071i implements InterfaceC22063a {

    /* renamed from: b */
    public float f65633b;

    /* renamed from: c */
    public float f65634c;

    /* renamed from: d */
    public float f65635d;

    /* renamed from: e */
    public float f65636e;

    /* renamed from: h */
    public InterfaceC22072j f65639h;

    /* renamed from: a */
    public boolean f65632a = true;

    /* renamed from: f */
    public long f65637f = 100;

    /* renamed from: g */
    public long f65638g = 0;

    @Override // ua.InterfaceC22063a
    /* renamed from: a */
    public boolean mo70345a(GestureImageView gestureImageView, long j11) {
        this.f65638g += j11;
        if (this.f65632a) {
            this.f65632a = false;
            this.f65633b = gestureImageView.getImageX();
            this.f65634c = gestureImageView.getImageY();
        }
        long j12 = this.f65638g;
        long j13 = this.f65637f;
        if (j12 >= j13) {
            InterfaceC22072j interfaceC22072j = this.f65639h;
            if (interfaceC22072j != null) {
                interfaceC22072j.mo70383a(this.f65635d, this.f65636e);
            }
            return false;
        }
        float f11 = j12 / j13;
        float f12 = this.f65635d;
        float f13 = this.f65633b;
        float f14 = ((f12 - f13) * f11) + f13;
        float f15 = this.f65636e;
        float f16 = this.f65634c;
        float f17 = ((f15 - f16) * f11) + f16;
        InterfaceC22072j interfaceC22072j2 = this.f65639h;
        if (interfaceC22072j2 == null) {
            return true;
        }
        interfaceC22072j2.mo70383a(f14, f17);
        return true;
    }

    /* renamed from: b */
    public void m70390b(InterfaceC22072j interfaceC22072j) {
        this.f65639h = interfaceC22072j;
    }
}
