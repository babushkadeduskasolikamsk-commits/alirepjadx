package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.measurement.lc */
/* loaded from: classes.dex */
public final class C9409lc extends AbstractC9426mc {
    public C9409lc(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: a */
    public final void mo35116a(Object obj, long j11, byte b11) {
        if (AbstractC9443nc.f29207h) {
            AbstractC9443nc.m35240d(obj, j11, b11);
        } else {
            AbstractC9443nc.m35241e(obj, j11, b11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: b */
    public final boolean mo35117b(Object obj, long j11) {
        return AbstractC9443nc.f29207h ? AbstractC9443nc.m35262z(obj, j11) : AbstractC9443nc.m35232A(obj, j11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: c */
    public final void mo35118c(Object obj, long j11, boolean z11) {
        if (AbstractC9443nc.f29207h) {
            AbstractC9443nc.m35240d(obj, j11, z11 ? (byte) 1 : (byte) 0);
        } else {
            AbstractC9443nc.m35241e(obj, j11, z11 ? (byte) 1 : (byte) 0);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: d */
    public final float mo35119d(Object obj, long j11) {
        return Float.intBitsToFloat(this.f29183a.getInt(obj, j11));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: e */
    public final void mo35120e(Object obj, long j11, float f11) {
        this.f29183a.putInt(obj, j11, Float.floatToIntBits(f11));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: f */
    public final double mo35121f(Object obj, long j11) {
        return Double.longBitsToDouble(this.f29183a.getLong(obj, j11));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: g */
    public final void mo35122g(Object obj, long j11, double d11) {
        this.f29183a.putLong(obj, j11, Double.doubleToLongBits(d11));
    }
}
