package com.google.android.gms.internal.appset;

import android.os.Parcel;
import com.google.android.gms.appset.zzc;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.internal.appset.e */
/* loaded from: classes.dex */
public abstract class AbstractBinderC8960e extends AbstractBinderC8957b implements InterfaceC8961f {
    public AbstractBinderC8960e() {
        super("com.google.android.gms.appset.internal.IAppSetIdCallback");
    }

    @Override // com.google.android.gms.internal.appset.AbstractBinderC8957b
    /* renamed from: u */
    public final boolean mo34336u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 1) {
            return false;
        }
        mo34346i0((Status) AbstractC8958c.m34337a(parcel, Status.CREATOR), (zzc) AbstractC8958c.m34337a(parcel, zzc.CREATOR));
        return true;
    }
}
