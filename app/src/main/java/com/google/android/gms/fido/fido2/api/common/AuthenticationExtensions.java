package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21359t;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class AuthenticationExtensions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensions> CREATOR = new C21359t();

    /* renamed from: a */
    public final FidoAppIdExtension f28402a;

    /* renamed from: b */
    public final zzs f28403b;

    /* renamed from: c */
    public final UserVerificationMethodExtension f28404c;

    /* renamed from: d */
    public final zzz f28405d;

    /* renamed from: e */
    public final zzab f28406e;

    /* renamed from: f */
    public final zzad f28407f;

    /* renamed from: g */
    public final zzu f28408g;

    /* renamed from: h */
    public final zzag f28409h;

    /* renamed from: i */
    public final GoogleThirdPartyPaymentExtension f28410i;

    /* renamed from: j */
    public final zzai f28411j;

    public AuthenticationExtensions(FidoAppIdExtension fidoAppIdExtension, zzs zzsVar, UserVerificationMethodExtension userVerificationMethodExtension, zzz zzzVar, zzab zzabVar, zzad zzadVar, zzu zzuVar, zzag zzagVar, GoogleThirdPartyPaymentExtension googleThirdPartyPaymentExtension, zzai zzaiVar) {
        this.f28402a = fidoAppIdExtension;
        this.f28404c = userVerificationMethodExtension;
        this.f28403b = zzsVar;
        this.f28405d = zzzVar;
        this.f28406e = zzabVar;
        this.f28407f = zzadVar;
        this.f28408g = zzuVar;
        this.f28409h = zzagVar;
        this.f28410i = googleThirdPartyPaymentExtension;
        this.f28411j = zzaiVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensions)) {
            return false;
        }
        AuthenticationExtensions authenticationExtensions = (AuthenticationExtensions) obj;
        return AbstractC13904k.m49313a(this.f28402a, authenticationExtensions.f28402a) && AbstractC13904k.m49313a(this.f28403b, authenticationExtensions.f28403b) && AbstractC13904k.m49313a(this.f28404c, authenticationExtensions.f28404c) && AbstractC13904k.m49313a(this.f28405d, authenticationExtensions.f28405d) && AbstractC13904k.m49313a(this.f28406e, authenticationExtensions.f28406e) && AbstractC13904k.m49313a(this.f28407f, authenticationExtensions.f28407f) && AbstractC13904k.m49313a(this.f28408g, authenticationExtensions.f28408g) && AbstractC13904k.m49313a(this.f28409h, authenticationExtensions.f28409h) && AbstractC13904k.m49313a(this.f28410i, authenticationExtensions.f28410i) && AbstractC13904k.m49313a(this.f28411j, authenticationExtensions.f28411j);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28402a, this.f28403b, this.f28404c, this.f28405d, this.f28406e, this.f28407f, this.f28408g, this.f28409h, this.f28410i, this.f28411j);
    }

    /* renamed from: i */
    public FidoAppIdExtension m34221i() {
        return this.f28402a;
    }

    /* renamed from: k */
    public UserVerificationMethodExtension m34222k() {
        return this.f28404c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 2, m34221i(), i11, false);
        AbstractC14106a.m49851t(parcel, 3, this.f28403b, i11, false);
        AbstractC14106a.m49851t(parcel, 4, m34222k(), i11, false);
        AbstractC14106a.m49851t(parcel, 5, this.f28405d, i11, false);
        AbstractC14106a.m49851t(parcel, 6, this.f28406e, i11, false);
        AbstractC14106a.m49851t(parcel, 7, this.f28407f, i11, false);
        AbstractC14106a.m49851t(parcel, 8, this.f28408g, i11, false);
        AbstractC14106a.m49851t(parcel, 9, this.f28409h, i11, false);
        AbstractC14106a.m49851t(parcel, 10, this.f28410i, i11, false);
        AbstractC14106a.m49851t(parcel, 11, this.f28411j, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
