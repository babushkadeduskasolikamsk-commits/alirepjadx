package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractBinderC9465p0;
import com.google.android.gms.internal.measurement.AbstractC9482q0;

/* renamed from: com.google.android.gms.measurement.internal.g5 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC10463g5 extends AbstractBinderC9465p0 implements InterfaceC10479h5 {
    public AbstractBinderC10463g5() {
        super("com.google.android.gms.measurement.internal.IUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC9465p0
    /* renamed from: u */
    public final boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 2) {
            return false;
        }
        zzop zzopVar = (zzop) AbstractC9482q0.m35415b(parcel, zzop.CREATOR);
        AbstractC9482q0.m35419f(parcel);
        mo36932m2(zzopVar);
        return true;
    }
}
