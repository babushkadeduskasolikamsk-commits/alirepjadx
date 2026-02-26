package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21335b0;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class BrowserPublicKeyCredentialCreationOptions extends BrowserRequestOptions {

    @NonNull
    public static final Parcelable.Creator<BrowserPublicKeyCredentialCreationOptions> CREATOR = new C21335b0();

    /* renamed from: a */
    public final PublicKeyCredentialCreationOptions f28433a;

    /* renamed from: b */
    public final Uri f28434b;

    /* renamed from: c */
    public final byte[] f28435c;

    public BrowserPublicKeyCredentialCreationOptions(PublicKeyCredentialCreationOptions publicKeyCredentialCreationOptions, Uri uri, byte[] bArr) {
        this.f28433a = (PublicKeyCredentialCreationOptions) AbstractC13910m.m49335l(publicKeyCredentialCreationOptions);
        m34240d0(uri);
        this.f28434b = uri;
        m34241x0(bArr);
        this.f28435c = bArr;
    }

    /* renamed from: d0 */
    public static Uri m34240d0(Uri uri) {
        AbstractC13910m.m49335l(uri);
        AbstractC13910m.m49325b(uri.getScheme() != null, "origin scheme must be non-empty");
        AbstractC13910m.m49325b(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    /* renamed from: x0 */
    public static byte[] m34241x0(byte[] bArr) {
        boolean z11 = true;
        if (bArr != null && bArr.length != 32) {
            z11 = false;
        }
        AbstractC13910m.m49325b(z11, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialCreationOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialCreationOptions browserPublicKeyCredentialCreationOptions = (BrowserPublicKeyCredentialCreationOptions) obj;
        return AbstractC13904k.m49313a(this.f28433a, browserPublicKeyCredentialCreationOptions.f28433a) && AbstractC13904k.m49313a(this.f28434b, browserPublicKeyCredentialCreationOptions.f28434b);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28433a, this.f28434b);
    }

    /* renamed from: i */
    public byte[] m34242i() {
        return this.f28435c;
    }

    /* renamed from: k */
    public Uri m34243k() {
        return this.f28434b;
    }

    /* renamed from: t */
    public PublicKeyCredentialCreationOptions m34244t() {
        return this.f28433a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 2, m34244t(), i11, false);
        AbstractC14106a.m49851t(parcel, 3, m34243k(), i11, false);
        AbstractC14106a.m49837f(parcel, 4, m34242i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
