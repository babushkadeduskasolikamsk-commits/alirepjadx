package g20;

import com.google.android.material.shape.C11022c;

/* renamed from: g20.f */
/* loaded from: classes5.dex */
public class C14697f extends AbstractC14696e {

    /* renamed from: a */
    public float f43568a = -1.0f;

    @Override // g20.AbstractC14696e
    /* renamed from: a */
    public void mo51793a(C11022c c11022c, float f11, float f12, float f13) {
        c11022c.m39583o(0.0f, f13 * f12, 180.0f, 180.0f - f11);
        double d11 = f13;
        double d12 = f12;
        c11022c.m39581m((float) (Math.sin(Math.toRadians(f11)) * d11 * d12), (float) (Math.sin(Math.toRadians(90.0f - f11)) * d11 * d12));
    }
}
