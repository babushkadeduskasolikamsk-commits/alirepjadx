package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import java.util.List;
import s00.C21350k;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new C21350k();

    /* renamed from: a */
    public final byte[] f28473a;

    /* renamed from: b */
    public final Double f28474b;

    /* renamed from: c */
    public final String f28475c;

    /* renamed from: d */
    public final List f28476d;

    /* renamed from: e */
    public final Integer f28477e;

    /* renamed from: f */
    public final TokenBinding f28478f;

    /* renamed from: g */
    public final zzay f28479g;

    /* renamed from: h */
    public final AuthenticationExtensions f28480h;

    /* renamed from: i */
    public final Long f28481i;

    public PublicKeyCredentialRequestOptions(byte[] bArr, Double d11, String str, List list, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l11) {
        this.f28473a = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28474b = d11;
        this.f28475c = (String) AbstractC13910m.m49335l(str);
        this.f28476d = list;
        this.f28477e = num;
        this.f28478f = tokenBinding;
        this.f28481i = l11;
        if (str2 != null) {
            try {
                this.f28479g = zzay.zza(str2);
            } catch (zzax e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            this.f28479g = null;
        }
        this.f28480h = authenticationExtensions;
    }

    /* renamed from: Q0 */
    public Double m34280Q0() {
        return this.f28474b;
    }

    /* renamed from: Y0 */
    public TokenBinding m34281Y0() {
        return this.f28478f;
    }

    /* renamed from: d0 */
    public Integer m34282d0() {
        return this.f28477e;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        return Arrays.equals(this.f28473a, publicKeyCredentialRequestOptions.f28473a) && AbstractC13904k.m49313a(this.f28474b, publicKeyCredentialRequestOptions.f28474b) && AbstractC13904k.m49313a(this.f28475c, publicKeyCredentialRequestOptions.f28475c) && (((list = this.f28476d) == null && publicKeyCredentialRequestOptions.f28476d == null) || (list != null && (list2 = publicKeyCredentialRequestOptions.f28476d) != null && list.containsAll(list2) && publicKeyCredentialRequestOptions.f28476d.containsAll(this.f28476d))) && AbstractC13904k.m49313a(this.f28477e, publicKeyCredentialRequestOptions.f28477e) && AbstractC13904k.m49313a(this.f28478f, publicKeyCredentialRequestOptions.f28478f) && AbstractC13904k.m49313a(this.f28479g, publicKeyCredentialRequestOptions.f28479g) && AbstractC13904k.m49313a(this.f28480h, publicKeyCredentialRequestOptions.f28480h) && AbstractC13904k.m49313a(this.f28481i, publicKeyCredentialRequestOptions.f28481i);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(Arrays.hashCode(this.f28473a)), this.f28474b, this.f28475c, this.f28476d, this.f28477e, this.f28478f, this.f28479g, this.f28480h, this.f28481i);
    }

    /* renamed from: i */
    public List m34283i() {
        return this.f28476d;
    }

    /* renamed from: k */
    public AuthenticationExtensions m34284k() {
        return this.f28480h;
    }

    /* renamed from: t */
    public byte[] m34285t() {
        return this.f28473a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 2, m34285t(), false);
        AbstractC14106a.m49840i(parcel, 3, m34280Q0(), false);
        AbstractC14106a.m49853v(parcel, 4, m34286x0(), false);
        AbstractC14106a.m49857z(parcel, 5, m34283i(), false);
        AbstractC14106a.m49847p(parcel, 6, m34282d0(), false);
        AbstractC14106a.m49851t(parcel, 7, m34281Y0(), i11, false);
        zzay zzayVar = this.f28479g;
        AbstractC14106a.m49853v(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        AbstractC14106a.m49851t(parcel, 9, m34284k(), i11, false);
        AbstractC14106a.m49849r(parcel, 10, this.f28481i, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public String m34286x0() {
        return this.f28475c;
    }
}
