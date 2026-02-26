package com.google.android.gms.measurement.internal;

import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractC9448o0;
import java.util.List;

/* renamed from: com.google.android.gms.measurement.internal.c5 */
/* loaded from: classes.dex */
public final class C10399c5 extends AbstractC9448o0 implements InterfaceC10431e5 {
    public C10399c5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.ITriggerUrisCallback");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10431e5
    /* renamed from: F0 */
    public final void mo36844F0(List list) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeTypedList(list);
        m35272D2(2, parcelM35270B2);
    }
}
