package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* renamed from: com.google.android.gms.internal.auth.m0 */
/* loaded from: classes5.dex */
public final class C9045m0 extends AbstractC8973a implements InterfaceC9106y1 {
    public C9045m0(IBinder iBinder) {
        super(iBinder, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9106y1
    /* renamed from: a1 */
    public final Bundle mo34453a1(Account account, String str, Bundle bundle) {
        Parcel parcelM34360u = m34360u();
        AbstractC9044m.m34451c(parcelM34360u, account);
        parcelM34360u.writeString(str);
        AbstractC9044m.m34451c(parcelM34360u, bundle);
        Parcel parcelM34358B2 = m34358B2(5, parcelM34360u);
        Bundle bundle2 = (Bundle) AbstractC9044m.m34449a(parcelM34358B2, Bundle.CREATOR);
        parcelM34358B2.recycle();
        return bundle2;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9106y1
    /* renamed from: t0 */
    public final Bundle mo34454t0(String str, Bundle bundle) {
        Parcel parcelM34360u = m34360u();
        parcelM34360u.writeString(str);
        AbstractC9044m.m34451c(parcelM34360u, bundle);
        Parcel parcelM34358B2 = m34358B2(2, parcelM34360u);
        Bundle bundle2 = (Bundle) AbstractC9044m.m34449a(parcelM34358B2, Bundle.CREATOR);
        parcelM34358B2.recycle();
        return bundle2;
    }
}
