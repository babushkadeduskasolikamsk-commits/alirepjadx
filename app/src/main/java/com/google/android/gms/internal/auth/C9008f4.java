package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import b00.InterfaceC3154g;

/* renamed from: com.google.android.gms.internal.auth.f4 */
/* loaded from: classes5.dex */
public final class C9008f4 extends AbstractC8973a implements IInterface {
    public C9008f4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    /* renamed from: D2 */
    public final void m34421D2(InterfaceC3154g interfaceC3154g, zzbw zzbwVar) {
        Parcel parcelM34360u = m34360u();
        AbstractC9044m.m34452d(parcelM34360u, interfaceC3154g);
        AbstractC9044m.m34451c(parcelM34360u, zzbwVar);
        m34359C2(2, parcelM34360u);
    }

    /* renamed from: E2 */
    public final void m34422E2(InterfaceC9002e4 interfaceC9002e4, Account account, String str, Bundle bundle) {
        Parcel parcelM34360u = m34360u();
        AbstractC9044m.m34452d(parcelM34360u, interfaceC9002e4);
        AbstractC9044m.m34451c(parcelM34360u, account);
        parcelM34360u.writeString(str);
        AbstractC9044m.m34451c(parcelM34360u, bundle);
        m34359C2(1, parcelM34360u);
    }
}
