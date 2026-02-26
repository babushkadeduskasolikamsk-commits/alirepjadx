package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.u9 */
/* loaded from: classes5.dex */
public final class C9559u9 extends AbstractC9575v9 {

    /* renamed from: b */
    public int f29340b;

    /* renamed from: c */
    public int f29341c;

    /* renamed from: d */
    public int f29342d;

    public /* synthetic */ C9559u9(byte[] bArr, int i11, int i12, boolean z11, byte[] bArr2) {
        super(null);
        this.f29342d = Integer.MAX_VALUE;
        this.f29340b = 0;
    }

    /* renamed from: c */
    public final int m35637c(int i11) {
        int i12 = this.f29342d;
        this.f29342d = 0;
        int i13 = this.f29340b + this.f29341c;
        this.f29340b = i13;
        if (i13 <= 0) {
            this.f29341c = 0;
            return i12;
        }
        this.f29341c = i13;
        this.f29340b = 0;
        return i12;
    }
}
