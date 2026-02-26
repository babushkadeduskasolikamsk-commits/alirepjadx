package com.google.android.gms.auth.api.signin;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import p726wz.C22853i;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class SignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInAccount> CREATOR = new C22853i();

    /* renamed from: a */
    public final String f28084a;

    /* renamed from: b */
    public final GoogleSignInAccount f28085b;

    /* renamed from: c */
    public final String f28086c;

    public SignInAccount(String str, GoogleSignInAccount googleSignInAccount, String str2) {
        this.f28085b = googleSignInAccount;
        this.f28084a = AbstractC13910m.m49330g(str, "8.3 and 8.4 SDKs require non-null email");
        this.f28086c = AbstractC13910m.m49330g(str2, "8.3 and 8.4 SDKs require non-null userId");
    }

    /* renamed from: i */
    public final GoogleSignInAccount m33966i() {
        return this.f28085b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 4, this.f28084a, false);
        AbstractC14106a.m49851t(parcel, 7, this.f28085b, i11, false);
        AbstractC14106a.m49853v(parcel, 8, this.f28086c, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
