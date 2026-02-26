package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21358s;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class AuthenticationExtensionsClientOutputs extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensionsClientOutputs> CREATOR = new C21358s();

    /* renamed from: a */
    public final UvmEntries f28412a;

    /* renamed from: b */
    public final zzf f28413b;

    /* renamed from: c */
    public final AuthenticationExtensionsCredPropsOutputs f28414c;

    /* renamed from: d */
    public final zzh f28415d;

    public AuthenticationExtensionsClientOutputs(UvmEntries uvmEntries, zzf zzfVar, AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs, zzh zzhVar) {
        this.f28412a = uvmEntries;
        this.f28413b = zzfVar;
        this.f28414c = authenticationExtensionsCredPropsOutputs;
        this.f28415d = zzhVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return AbstractC13904k.m49313a(this.f28412a, authenticationExtensionsClientOutputs.f28412a) && AbstractC13904k.m49313a(this.f28413b, authenticationExtensionsClientOutputs.f28413b) && AbstractC13904k.m49313a(this.f28414c, authenticationExtensionsClientOutputs.f28414c) && AbstractC13904k.m49313a(this.f28415d, authenticationExtensionsClientOutputs.f28415d);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28412a, this.f28413b, this.f28414c, this.f28415d);
    }

    /* renamed from: i */
    public AuthenticationExtensionsCredPropsOutputs m34223i() {
        return this.f28414c;
    }

    /* renamed from: k */
    public UvmEntries m34224k() {
        return this.f28412a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m34224k(), i11, false);
        AbstractC14106a.m49851t(parcel, 2, this.f28413b, i11, false);
        AbstractC14106a.m49851t(parcel, 3, m34223i(), i11, false);
        AbstractC14106a.m49851t(parcel, 4, this.f28415d, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
