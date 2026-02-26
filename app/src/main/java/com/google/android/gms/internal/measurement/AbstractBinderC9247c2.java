package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.c2 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC9247c2 extends AbstractBinderC9465p0 implements InterfaceC9264d2 {
    public AbstractBinderC9247c2() {
        super("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractBinderC9465p0
    /* renamed from: u */
    public final boolean mo34802u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 == 1) {
            String string = parcel.readString();
            String string2 = parcel.readString();
            Bundle bundle = (Bundle) AbstractC9482q0.m35415b(parcel, Bundle.CREATOR);
            long j11 = parcel.readLong();
            AbstractC9482q0.m35419f(parcel);
            mo34740p(string, string2, bundle, j11);
            parcel2.writeNoException();
        } else {
            if (i11 != 2) {
                return false;
            }
            int iMo34739f = mo34739f();
            parcel2.writeNoException();
            parcel2.writeInt(iMo34739f);
        }
        return true;
    }
}
