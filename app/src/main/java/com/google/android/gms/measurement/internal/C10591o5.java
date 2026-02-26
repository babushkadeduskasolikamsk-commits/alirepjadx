package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import d00.AbstractC13880c;

/* renamed from: com.google.android.gms.measurement.internal.o5 */
/* loaded from: classes5.dex */
public final class C10591o5 extends AbstractC13880c {
    public C10591o5(Context context, Looper looper, AbstractC13880c.a aVar, AbstractC13880c.b bVar) {
        super(context, looper, 93, aVar, bVar, null);
    }

    @Override // d00.AbstractC13880c
    /* renamed from: I */
    public final String mo34340I() {
        return "com.google.android.gms.measurement.internal.IMeasurementService";
    }

    @Override // d00.AbstractC13880c
    /* renamed from: J */
    public final String mo34341J() {
        return "com.google.android.gms.measurement.START";
    }

    @Override // d00.AbstractC13880c, com.google.android.gms.common.api.C8907a.f
    /* renamed from: p */
    public final int mo34034p() {
        return 12451000;
    }

    @Override // d00.AbstractC13880c
    /* renamed from: w */
    public final /* synthetic */ IInterface mo34344w(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
        return iInterfaceQueryLocalInterface instanceof InterfaceC10383b5 ? (InterfaceC10383b5) iInterfaceQueryLocalInterface : new C10750y4(iBinder);
    }
}
