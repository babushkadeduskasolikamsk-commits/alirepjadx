package p255h2;

import androidx.constraintlayout.motion.widget.AbstractC1442g;
import androidx.constraintlayout.motion.widget.AbstractC1453r;

/* renamed from: h2.h */
/* loaded from: classes3.dex */
public class C15017h {

    /* renamed from: a */
    public float f44421a;

    /* renamed from: b */
    public float f44422b;

    /* renamed from: c */
    public float f44423c;

    /* renamed from: d */
    public float f44424d;

    /* renamed from: e */
    public float f44425e;

    /* renamed from: f */
    public float f44426f;

    /* renamed from: a */
    public void m52484a(float f11, float f12, int i11, int i12, float[] fArr) {
        float f13 = fArr[0];
        float f14 = fArr[1];
        float f15 = (f12 - 0.5f) * 2.0f;
        float f16 = f13 + this.f44423c;
        float f17 = f14 + this.f44424d;
        float f18 = f16 + (this.f44421a * (f11 - 0.5f) * 2.0f);
        float f19 = f17 + (this.f44422b * f15);
        float radians = (float) Math.toRadians(this.f44426f);
        float radians2 = (float) Math.toRadians(this.f44425e);
        double d11 = radians;
        double d12 = i12 * f15;
        float fSin = f18 + (((float) ((((-i11) * r7) * Math.sin(d11)) - (Math.cos(d11) * d12))) * radians2);
        float fCos = f19 + (radians2 * ((float) (((i11 * r7) * Math.cos(d11)) - (d12 * Math.sin(d11)))));
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    /* renamed from: b */
    public void m52485b() {
        this.f44425e = 0.0f;
        this.f44424d = 0.0f;
        this.f44423c = 0.0f;
        this.f44422b = 0.0f;
        this.f44421a = 0.0f;
    }

    /* renamed from: c */
    public void m52486c(AbstractC1442g abstractC1442g, float f11) {
        if (abstractC1442g != null) {
            this.f44425e = abstractC1442g.m5752b(f11);
        }
    }

    /* renamed from: d */
    public void m52487d(AbstractC1453r abstractC1453r, float f11) {
        if (abstractC1453r != null) {
            this.f44425e = abstractC1453r.m5886b(f11);
            this.f44426f = abstractC1453r.m5885a(f11);
        }
    }

    /* renamed from: e */
    public void m52488e(AbstractC1442g abstractC1442g, AbstractC1442g abstractC1442g2, float f11) {
        if (abstractC1442g == null && abstractC1442g2 == null) {
            return;
        }
        if (abstractC1442g == null) {
            this.f44421a = abstractC1442g.m5752b(f11);
        }
        if (abstractC1442g2 == null) {
            this.f44422b = abstractC1442g2.m5752b(f11);
        }
    }

    /* renamed from: f */
    public void m52489f(AbstractC1453r abstractC1453r, AbstractC1453r abstractC1453r2, float f11) {
        if (abstractC1453r != null) {
            this.f44421a = abstractC1453r.m5886b(f11);
        }
        if (abstractC1453r2 != null) {
            this.f44422b = abstractC1453r2.m5886b(f11);
        }
    }

    /* renamed from: g */
    public void m52490g(AbstractC1442g abstractC1442g, AbstractC1442g abstractC1442g2, float f11) {
        if (abstractC1442g != null) {
            this.f44423c = abstractC1442g.m5752b(f11);
        }
        if (abstractC1442g2 != null) {
            this.f44424d = abstractC1442g2.m5752b(f11);
        }
    }

    /* renamed from: h */
    public void m52491h(AbstractC1453r abstractC1453r, AbstractC1453r abstractC1453r2, float f11) {
        if (abstractC1453r != null) {
            this.f44423c = abstractC1453r.m5886b(f11);
        }
        if (abstractC1453r2 != null) {
            this.f44424d = abstractC1453r2.m5886b(f11);
        }
    }
}
