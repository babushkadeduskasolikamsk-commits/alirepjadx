package com.google.android.gms.internal.auth;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.auth.n3 */
/* loaded from: classes5.dex */
public final class C9053n3 extends AbstractC9063p3 {
    public C9053n3(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9063p3
    /* renamed from: a */
    public final double mo34460a(Object obj, long j11) {
        return Double.longBitsToDouble(m34483j(obj, j11));
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9063p3
    /* renamed from: b */
    public final float mo34461b(Object obj, long j11) {
        return Float.intBitsToFloat(m34482i(obj, j11));
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9063p3
    /* renamed from: c */
    public final void mo34462c(Object obj, long j11, boolean z11) {
        if (AbstractC9068q3.f28712g) {
            AbstractC9068q3.m34502i(obj, j11, z11);
        } else {
            AbstractC9068q3.m34503j(obj, j11, z11);
        }
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9063p3
    /* renamed from: d */
    public final void mo34463d(Object obj, long j11, double d11) {
        m34487n(obj, j11, Double.doubleToLongBits(d11));
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9063p3
    /* renamed from: e */
    public final void mo34464e(Object obj, long j11, float f11) {
        m34486m(obj, j11, Float.floatToIntBits(f11));
    }

    @Override // com.google.android.gms.internal.auth.AbstractC9063p3
    /* renamed from: f */
    public final boolean mo34465f(Object obj, long j11) {
        return AbstractC9068q3.f28712g ? AbstractC9068q3.m34510q(obj, j11) : AbstractC9068q3.m34511r(obj, j11);
    }
}
