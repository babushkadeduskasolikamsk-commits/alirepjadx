package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p501pz.C20305c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new C20305c();

    /* renamed from: a */
    public final int f27874a;

    /* renamed from: b */
    public int f27875b;

    /* renamed from: c */
    public String f27876c;

    /* renamed from: d */
    public Account f27877d;

    public AccountChangeEventsRequest() {
        this.f27874a = 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27874a);
        AbstractC14106a.m49844m(parcel, 2, this.f27875b);
        AbstractC14106a.m49853v(parcel, 3, this.f27876c, false);
        AbstractC14106a.m49851t(parcel, 4, this.f27877d, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public AccountChangeEventsRequest(int i11, int i12, String str, Account account) {
        this.f27874a = i11;
        this.f27875b = i12;
        this.f27876c = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.f27877d = account;
        } else {
            this.f27877d = new Account(str, "com.google");
        }
    }
}
