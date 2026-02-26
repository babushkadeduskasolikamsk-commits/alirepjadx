package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.COSEAlgorithmIdentifier;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21349j;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class PublicKeyCredentialParameters extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialParameters> CREATOR = new C21349j();

    /* renamed from: a */
    public final PublicKeyCredentialType f28471a;

    /* renamed from: b */
    public final COSEAlgorithmIdentifier f28472b;

    public PublicKeyCredentialParameters(String str, int i11) {
        AbstractC13910m.m49335l(str);
        try {
            this.f28471a = PublicKeyCredentialType.fromString(str);
            AbstractC13910m.m49335l(Integer.valueOf(i11));
            try {
                this.f28472b = COSEAlgorithmIdentifier.m34250a(i11);
            } catch (COSEAlgorithmIdentifier.UnsupportedAlgorithmIdentifierException e11) {
                throw new IllegalArgumentException(e11);
            }
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e12) {
            throw new IllegalArgumentException(e12);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialParameters)) {
            return false;
        }
        PublicKeyCredentialParameters publicKeyCredentialParameters = (PublicKeyCredentialParameters) obj;
        return this.f28471a.equals(publicKeyCredentialParameters.f28471a) && this.f28472b.equals(publicKeyCredentialParameters.f28472b);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28471a, this.f28472b);
    }

    /* renamed from: i */
    public int m34278i() {
        return this.f28472b.m34251b();
    }

    /* renamed from: k */
    public String m34279k() {
        return this.f28471a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m34279k(), false);
        AbstractC14106a.m49847p(parcel, 3, Integer.valueOf(m34278i()), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
