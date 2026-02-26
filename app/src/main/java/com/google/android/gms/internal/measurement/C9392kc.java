package com.google.android.gms.internal.measurement;

import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.measurement.kc */
/* loaded from: classes.dex */
public final class C9392kc extends AbstractC9426mc {
    public C9392kc(Unsafe unsafe) {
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

    /*  JADX ERROR: JadxRuntimeException in pass: InlineMethods
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to process method for inline: com.google.android.gms.internal.measurement.nc.B(java.lang.Object, long, boolean):void
        	at jadx.core.dex.visitors.InlineMethods.processInvokeInsn(InlineMethods.java:80)
        	at jadx.core.dex.visitors.InlineMethods.visit(InlineMethods.java:50)
        Caused by: java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList.removeIf(Unknown Source)
        */
    @Override // com.google.android.gms.internal.measurement.AbstractC9426mc
    /* renamed from: c */
    public final void mo35118c(java.lang.Object r2, long r3, boolean r5) {
        /*
            r1 = this;
            boolean r0 = com.google.android.gms.internal.measurement.AbstractC9443nc.f29207h
            if (r0 == 0) goto L8
            com.google.android.gms.internal.measurement.AbstractC9443nc.m35233B(r2, r3, r5)
            return
        L8:
            com.google.android.gms.internal.measurement.AbstractC9443nc.m35234C(r2, r3, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C9392kc.mo35118c(java.lang.Object, long, boolean):void");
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
