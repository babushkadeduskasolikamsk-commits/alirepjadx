package androidx.camera.core.impl;

import android.util.Size;
import java.util.Map;

/* renamed from: androidx.camera.core.impl.r2 */
/* loaded from: classes3.dex */
public abstract class AbstractC1078r2 {
    /* renamed from: a */
    public static AbstractC1078r2 m4254a(Size size, Map map, Size size2, Map map2, Size size3, Map map3, Map map4) {
        return new C1055m(size, map, size2, map2, size3, map3, map4);
    }

    /* renamed from: b */
    public abstract Size mo4198b();

    /* renamed from: c */
    public Size m4255c(int i11) {
        return (Size) mo4199d().get(Integer.valueOf(i11));
    }

    /* renamed from: d */
    public abstract Map mo4199d();

    /* renamed from: e */
    public abstract Size mo4200e();

    /* renamed from: f */
    public abstract Size mo4201f();

    /* renamed from: g */
    public Size m4256g(int i11) {
        return (Size) mo4202h().get(Integer.valueOf(i11));
    }

    /* renamed from: h */
    public abstract Map mo4202h();

    /* renamed from: i */
    public Size m4257i(int i11) {
        return (Size) mo4203j().get(Integer.valueOf(i11));
    }

    /* renamed from: j */
    public abstract Map mo4203j();

    /* renamed from: k */
    public Size m4258k(int i11) {
        return (Size) mo4204l().get(Integer.valueOf(i11));
    }

    /* renamed from: l */
    public abstract Map mo4204l();
}
