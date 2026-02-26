package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.measurement.b2 */
/* loaded from: classes5.dex */
public final class C9230b2 extends AbstractC9448o0 implements InterfaceC9264d2 {
    public C9230b2(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9264d2
    /* renamed from: f */
    public final int mo34739f() {
        Parcel parcelM35273u = m35273u(2, m35270B2());
        int i11 = parcelM35273u.readInt();
        parcelM35273u.recycle();
        return i11;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9264d2
    /* renamed from: p */
    public final void mo34740p(String str, String str2, Bundle bundle, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        parcelM35270B2.writeLong(j11);
        m35271C2(1, parcelM35270B2);
    }
}
