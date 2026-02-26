package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import tz.C21964k;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SignInPassword extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SignInPassword> CREATOR = new C21964k();

    /* renamed from: a */
    public final String f28020a;

    /* renamed from: b */
    public final String f28021b;

    public SignInPassword(String str, String str2) {
        this.f28020a = AbstractC13910m.m49330g(((String) AbstractC13910m.m49336m(str, "Account identifier cannot be null")).trim(), "Account identifier cannot be empty");
        this.f28021b = AbstractC13910m.m49329f(str2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignInPassword)) {
            return false;
        }
        SignInPassword signInPassword = (SignInPassword) obj;
        return AbstractC13904k.m49313a(this.f28020a, signInPassword.f28020a) && AbstractC13904k.m49313a(this.f28021b, signInPassword.f28021b);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28020a, this.f28021b);
    }

    /* renamed from: i */
    public String m33925i() {
        return this.f28020a;
    }

    /* renamed from: k */
    public String m33926k() {
        return this.f28021b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m33925i(), false);
        AbstractC14106a.m49853v(parcel, 2, m33926k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
