package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13905k0;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new C13905k0();

    /* renamed from: a */
    public final int f28273a;

    /* renamed from: b */
    public final Account f28274b;

    /* renamed from: c */
    public final int f28275c;

    /* renamed from: d */
    public final GoogleSignInAccount f28276d;

    public zat(int i11, Account account, int i12, GoogleSignInAccount googleSignInAccount) {
        this.f28273a = i11;
        this.f28274b = account;
        this.f28275c = i12;
        this.f28276d = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28273a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49851t(parcel, 2, this.f28274b, i11, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28275c);
        AbstractC14106a.m49851t(parcel, 4, this.f28276d, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zat(Account account, int i11, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i11, googleSignInAccount);
    }
}
