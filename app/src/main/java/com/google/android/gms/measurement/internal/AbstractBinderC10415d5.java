package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractBinderC9465p0;
import com.google.android.gms.internal.measurement.AbstractC9482q0;
import java.util.ArrayList;

/* renamed from: com.google.android.gms.measurement.internal.d5 */
/* loaded from: classes.dex */
public abstract class AbstractBinderC10415d5 extends AbstractBinderC9465p0 implements InterfaceC10431e5 {
    public AbstractBinderC10415d5() {
        super("com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC9465p0
    /* renamed from: u */
    public final boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 2) {
            return false;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(zzog.CREATOR);
        AbstractC9482q0.m35419f(parcel);
        mo36844F0(arrayListCreateTypedArrayList);
        return true;
    }
}
