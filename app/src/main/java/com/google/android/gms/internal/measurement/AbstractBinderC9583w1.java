package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.w1 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9583w1 extends AbstractBinderC9465p0 implements InterfaceC9599x1 {
    public AbstractBinderC9583w1() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC9465p0
    /* renamed from: u */
    public final boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 1) {
            return false;
        }
        Bundle bundle = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
        AbstractC9482q0.m35419f(parcel);
        mo35477a(bundle);
        parcel2.writeNoException();
        return true;
    }
}
