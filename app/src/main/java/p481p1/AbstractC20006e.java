package p481p1;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.utils.AbstractC1117p;
import java.util.UUID;
import p420n1.C19311k0;

/* renamed from: p1.e */
/* loaded from: classes3.dex */
public abstract class AbstractC20006e {
    /* renamed from: h */
    public static AbstractC20006e m64291h(int i11, int i12, Rect rect, Size size, int i13, boolean z11) {
        return m64292i(i11, i12, rect, size, i13, z11, false);
    }

    /* renamed from: i */
    public static AbstractC20006e m64292i(int i11, int i12, Rect rect, Size size, int i13, boolean z11, boolean z12) {
        return new C20003b(UUID.randomUUID(), i11, i12, rect, size, i13, z11, z12);
    }

    /* renamed from: j */
    public static AbstractC20006e m64293j(C19311k0 c19311k0) {
        return m64291h(c19311k0.m61986t(), c19311k0.m61982p(), c19311k0.m61980n(), AbstractC1117p.m4410f(c19311k0.m61980n(), c19311k0.m61983q()), c19311k0.m61983q(), c19311k0.m61989w());
    }

    /* renamed from: a */
    public abstract Rect mo64279a();

    /* renamed from: b */
    public abstract int mo64280b();

    /* renamed from: c */
    public abstract int mo64281c();

    /* renamed from: d */
    public abstract Size mo64282d();

    /* renamed from: e */
    public abstract int mo64283e();

    /* renamed from: f */
    public abstract UUID mo64284f();

    /* renamed from: g */
    public abstract boolean mo64285g();

    /* renamed from: k */
    public abstract boolean mo64286k();
}
