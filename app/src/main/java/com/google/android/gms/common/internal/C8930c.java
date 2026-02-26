package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.common.AbstractC9114a;
import com.google.android.gms.internal.common.AbstractC9124k;

/* renamed from: com.google.android.gms.common.internal.c */
/* loaded from: classes.dex */
public final class C8930c extends AbstractC9114a implements InterfaceC8929b {
    public C8930c(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // com.google.android.gms.common.internal.InterfaceC8929b
    public final Account zzb() {
        Parcel parcelM34618u = m34618u(2, m34617B2());
        Account account = (Account) AbstractC9124k.m34627b(parcelM34618u, Account.CREATOR);
        parcelM34618u.recycle();
        return account;
    }
}
