package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21360u;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class AuthenticationExtensionsCredPropsOutputs extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensionsCredPropsOutputs> CREATOR = new C21360u();

    /* renamed from: a */
    public final boolean f28416a;

    public AuthenticationExtensionsCredPropsOutputs(boolean z11) {
        this.f28416a = z11;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AuthenticationExtensionsCredPropsOutputs) && this.f28416a == ((AuthenticationExtensionsCredPropsOutputs) obj).f28416a;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Boolean.valueOf(this.f28416a));
    }

    /* renamed from: i */
    public boolean m34225i() {
        return this.f28416a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, m34225i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
