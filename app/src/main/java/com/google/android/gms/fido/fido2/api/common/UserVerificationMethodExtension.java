package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21354o;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class UserVerificationMethodExtension extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UserVerificationMethodExtension> CREATOR = new C21354o();

    /* renamed from: a */
    public final boolean f28493a;

    public UserVerificationMethodExtension(boolean z11) {
        this.f28493a = z11;
    }

    public boolean equals(Object obj) {
        return (obj instanceof UserVerificationMethodExtension) && this.f28493a == ((UserVerificationMethodExtension) obj).f28493a;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Boolean.valueOf(this.f28493a));
    }

    /* renamed from: i */
    public boolean m34294i() {
        return this.f28493a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, m34294i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
