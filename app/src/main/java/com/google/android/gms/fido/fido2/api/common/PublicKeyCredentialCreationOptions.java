package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import java.util.List;
import s00.C21344g;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class PublicKeyCredentialCreationOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialCreationOptions> CREATOR = new C21344g();

    /* renamed from: a */
    public final PublicKeyCredentialRpEntity f28456a;

    /* renamed from: b */
    public final PublicKeyCredentialUserEntity f28457b;

    /* renamed from: c */
    public final byte[] f28458c;

    /* renamed from: d */
    public final List f28459d;

    /* renamed from: e */
    public final Double f28460e;

    /* renamed from: f */
    public final List f28461f;

    /* renamed from: g */
    public final AuthenticatorSelectionCriteria f28462g;

    /* renamed from: h */
    public final Integer f28463h;

    /* renamed from: i */
    public final TokenBinding f28464i;

    /* renamed from: j */
    public final AttestationConveyancePreference f28465j;

    /* renamed from: k */
    public final AuthenticationExtensions f28466k;

    public PublicKeyCredentialCreationOptions(PublicKeyCredentialRpEntity publicKeyCredentialRpEntity, PublicKeyCredentialUserEntity publicKeyCredentialUserEntity, byte[] bArr, List list, Double d11, List list2, AuthenticatorSelectionCriteria authenticatorSelectionCriteria, Integer num, TokenBinding tokenBinding, String str, AuthenticationExtensions authenticationExtensions) {
        this.f28456a = (PublicKeyCredentialRpEntity) AbstractC13910m.m49335l(publicKeyCredentialRpEntity);
        this.f28457b = (PublicKeyCredentialUserEntity) AbstractC13910m.m49335l(publicKeyCredentialUserEntity);
        this.f28458c = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28459d = (List) AbstractC13910m.m49335l(list);
        this.f28460e = d11;
        this.f28461f = list2;
        this.f28462g = authenticatorSelectionCriteria;
        this.f28463h = num;
        this.f28464i = tokenBinding;
        if (str != null) {
            try {
                this.f28465j = AttestationConveyancePreference.fromString(str);
            } catch (AttestationConveyancePreference.UnsupportedAttestationConveyancePreferenceException e11) {
                throw new IllegalArgumentException(e11);
            }
        } else {
            this.f28465j = null;
        }
        this.f28466k = authenticationExtensions;
    }

    /* renamed from: B1 */
    public Double m34264B1() {
        return this.f28460e;
    }

    /* renamed from: Q0 */
    public List m34265Q0() {
        return this.f28459d;
    }

    /* renamed from: Y0 */
    public Integer m34266Y0() {
        return this.f28463h;
    }

    /* renamed from: Y1 */
    public TokenBinding m34267Y1() {
        return this.f28464i;
    }

    /* renamed from: d0 */
    public byte[] m34268d0() {
        return this.f28458c;
    }

    /* renamed from: e2 */
    public PublicKeyCredentialUserEntity m34269e2() {
        return this.f28457b;
    }

    public boolean equals(Object obj) {
        List list;
        List list2;
        if (!(obj instanceof PublicKeyCredentialCreationOptions)) {
            return false;
        }
        PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions = (PublicKeyCredentialCreationOptions) obj;
        return AbstractC13904k.m49313a(this.f28456a, publicKeyCredentialCreationOptions.f28456a) && AbstractC13904k.m49313a(this.f28457b, publicKeyCredentialCreationOptions.f28457b) && Arrays.equals(this.f28458c, publicKeyCredentialCreationOptions.f28458c) && AbstractC13904k.m49313a(this.f28460e, publicKeyCredentialCreationOptions.f28460e) && this.f28459d.containsAll(publicKeyCredentialCreationOptions.f28459d) && publicKeyCredentialCreationOptions.f28459d.containsAll(this.f28459d) && (((list = this.f28461f) == null && publicKeyCredentialCreationOptions.f28461f == null) || (list != null && (list2 = publicKeyCredentialCreationOptions.f28461f) != null && list.containsAll(list2) && publicKeyCredentialCreationOptions.f28461f.containsAll(this.f28461f))) && AbstractC13904k.m49313a(this.f28462g, publicKeyCredentialCreationOptions.f28462g) && AbstractC13904k.m49313a(this.f28463h, publicKeyCredentialCreationOptions.f28463h) && AbstractC13904k.m49313a(this.f28464i, publicKeyCredentialCreationOptions.f28464i) && AbstractC13904k.m49313a(this.f28465j, publicKeyCredentialCreationOptions.f28465j) && AbstractC13904k.m49313a(this.f28466k, publicKeyCredentialCreationOptions.f28466k);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28456a, this.f28457b, Integer.valueOf(Arrays.hashCode(this.f28458c)), this.f28459d, this.f28460e, this.f28461f, this.f28462g, this.f28463h, this.f28464i, this.f28465j, this.f28466k);
    }

    /* renamed from: i */
    public String m34270i() {
        AttestationConveyancePreference attestationConveyancePreference = this.f28465j;
        if (attestationConveyancePreference == null) {
            return null;
        }
        return attestationConveyancePreference.toString();
    }

    /* renamed from: k */
    public AuthenticationExtensions m34271k() {
        return this.f28466k;
    }

    /* renamed from: t */
    public AuthenticatorSelectionCriteria m34272t() {
        return this.f28462g;
    }

    /* renamed from: u1 */
    public PublicKeyCredentialRpEntity m34273u1() {
        return this.f28456a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 2, m34273u1(), i11, false);
        AbstractC14106a.m49851t(parcel, 3, m34269e2(), i11, false);
        AbstractC14106a.m49837f(parcel, 4, m34268d0(), false);
        AbstractC14106a.m49857z(parcel, 5, m34265Q0(), false);
        AbstractC14106a.m49840i(parcel, 6, m34264B1(), false);
        AbstractC14106a.m49857z(parcel, 7, m34274x0(), false);
        AbstractC14106a.m49851t(parcel, 8, m34272t(), i11, false);
        AbstractC14106a.m49847p(parcel, 9, m34266Y0(), false);
        AbstractC14106a.m49851t(parcel, 10, m34267Y1(), i11, false);
        AbstractC14106a.m49853v(parcel, 11, m34270i(), false);
        AbstractC14106a.m49851t(parcel, 12, m34271k(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public List m34274x0() {
        return this.f28461f;
    }
}
