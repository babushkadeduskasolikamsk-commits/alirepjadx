package com.google.android.gms.internal.location;

import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.location.r0 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9195r0 extends AbstractBinderC9174h implements InterfaceC9197s0 {
    public AbstractBinderC9195r0() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.internal.location.AbstractBinderC9174h
    /* renamed from: u */
    public final boolean mo15517u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1) {
            zzg zzgVar = (zzg) AbstractC9190p.m34680a(parcel, zzg.CREATOR);
            AbstractC9190p.m34681b(parcel);
            mo34685o2(zzgVar);
        } else {
            if (i11 != 2) {
                return false;
            }
            mo34684e();
        }
        return true;
    }
}
