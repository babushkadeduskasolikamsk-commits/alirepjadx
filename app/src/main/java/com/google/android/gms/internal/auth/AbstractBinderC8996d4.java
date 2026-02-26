package com.google.android.gms.internal.auth;

import android.os.Bundle;
import android.os.Parcel;
import com.google.android.gms.common.api.Status;

/* renamed from: com.google.android.gms.internal.auth.d4 */
/* loaded from: classes5.dex */
public abstract class AbstractBinderC8996d4 extends AbstractBinderC9003f implements InterfaceC9002e4 {
    public AbstractBinderC8996d4() {
        super("com.google.android.gms.auth.account.data.IGetTokenWithDetailsCallback");
    }

    @Override // com.google.android.gms.internal.auth.AbstractBinderC9003f
    /* renamed from: u */
    public final boolean mo34412u(int i11, Parcel parcel, Parcel parcel2, int i12) {
        if (i11 != 2) {
            return false;
        }
        Status status = (Status) AbstractC9044m.m34449a(parcel, Status.CREATOR);
        Bundle bundle = (Bundle) AbstractC9044m.m34449a(parcel, Bundle.CREATOR);
        AbstractC9044m.m34450b(parcel);
        mo34414H0(status, bundle);
        return true;
    }
}
