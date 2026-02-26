package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w0 */
/* loaded from: classes5.dex */
public final class C9582w0 extends AbstractC9246c1 {

    /* renamed from: a */
    public String f29364a;

    /* renamed from: b */
    public byte f29365b;

    /* renamed from: c */
    public int f29366c;

    /* renamed from: d */
    public int f29367d;

    @Override // com.google.android.gms.internal.measurement.AbstractC9246c1
    /* renamed from: a */
    public final AbstractC9246c1 mo34798a(boolean z11) {
        this.f29365b = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9246c1
    /* renamed from: b */
    public final AbstractC9280e1 mo34799b() {
        if (this.f29365b == 1 && this.f29364a != null && this.f29366c != 0 && this.f29367d != 0) {
            return new C9598x0(this.f29364a, false, this.f29366c, null, null, this.f29367d, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f29364a == null) {
            sb2.append(" fileOwner");
        }
        if (this.f29365b == 0) {
            sb2.append(" hasDifferentDmaOwner");
        }
        if (this.f29366c == 0) {
            sb2.append(" fileChecks");
        }
        if (this.f29367d == 0) {
            sb2.append(" filePurpose");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9246c1
    /* renamed from: c */
    public final AbstractC9246c1 mo34800c(int i11) {
        this.f29366c = i11;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9246c1
    /* renamed from: d */
    public final AbstractC9246c1 mo34801d(int i11) {
        this.f29367d = 1;
        return this;
    }

    /* renamed from: e */
    public final AbstractC9246c1 m35922e(String str) {
        this.f29364a = "";
        return this;
    }
}
