package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.vb */
/* loaded from: classes5.dex */
public final class C9577vb implements InterfaceC9358ib {

    /* renamed from: a */
    public final InterfaceC9408lb f29357a;

    /* renamed from: b */
    public final String f29358b;

    /* renamed from: c */
    public final Object[] f29359c;

    /* renamed from: d */
    public final int f29360d;

    public C9577vb(InterfaceC9408lb interfaceC9408lb, String str, Object[] objArr) {
        this.f29357a = interfaceC9408lb;
        this.f29358b = str;
        this.f29359c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f29360d = cCharAt;
            return;
        }
        int i11 = cCharAt & 8191;
        int i12 = 1;
        int i13 = 13;
        while (true) {
            int i14 = i12 + 1;
            char cCharAt2 = str.charAt(i12);
            if (cCharAt2 < 55296) {
                this.f29360d = i11 | (cCharAt2 << i13);
                return;
            } else {
                i11 |= (cCharAt2 & 8191) << i13;
                i13 += 13;
                i12 = i14;
            }
        }
    }

    /* renamed from: a */
    public final String m35845a() {
        return this.f29358b;
    }

    /* renamed from: b */
    public final Object[] m35846b() {
        return this.f29359c;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9358ib
    /* renamed from: c */
    public final int mo35038c() {
        int i11 = this.f29360d;
        if ((i11 & 1) != 0) {
            return 1;
        }
        return (i11 & 4) == 4 ? 3 : 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9358ib
    public final boolean zza() {
        return (this.f29360d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9358ib
    public final InterfaceC9408lb zzb() {
        return this.f29357a;
    }
}
