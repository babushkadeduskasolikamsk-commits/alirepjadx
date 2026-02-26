package com.google.android.gms.fido.fido2.api.common;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21337c0;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class BrowserPublicKeyCredentialRequestOptions extends BrowserRequestOptions {

    @NonNull
    public static final Parcelable.Creator<BrowserPublicKeyCredentialRequestOptions> CREATOR = new C21337c0();

    /* renamed from: a */
    public final PublicKeyCredentialRequestOptions f28436a;

    /* renamed from: b */
    public final Uri f28437b;

    /* renamed from: c */
    public final byte[] f28438c;

    public BrowserPublicKeyCredentialRequestOptions(PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions, Uri uri, byte[] bArr) {
        this.f28436a = (PublicKeyCredentialRequestOptions) AbstractC13910m.m49335l(publicKeyCredentialRequestOptions);
        m34245d0(uri);
        this.f28437b = uri;
        m34246x0(bArr);
        this.f28438c = bArr;
    }

    /* renamed from: d0 */
    private static Uri m34245d0(Uri uri) {
        AbstractC13910m.m49335l(uri);
        AbstractC13910m.m49325b(uri.getScheme() != null, "origin scheme must be non-empty");
        AbstractC13910m.m49325b(uri.getAuthority() != null, "origin authority must be non-empty");
        return uri;
    }

    /* renamed from: x0 */
    private static byte[] m34246x0(byte[] bArr) {
        boolean z11 = true;
        if (bArr != null && bArr.length != 32) {
            z11 = false;
        }
        AbstractC13910m.m49325b(z11, "clientDataHash must be 32 bytes long");
        return bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BrowserPublicKeyCredentialRequestOptions)) {
            return false;
        }
        BrowserPublicKeyCredentialRequestOptions browserPublicKeyCredentialRequestOptions = (BrowserPublicKeyCredentialRequestOptions) obj;
        return AbstractC13904k.m49313a(this.f28436a, browserPublicKeyCredentialRequestOptions.f28436a) && AbstractC13904k.m49313a(this.f28437b, browserPublicKeyCredentialRequestOptions.f28437b);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28436a, this.f28437b);
    }

    /* renamed from: i */
    public byte[] m34247i() {
        return this.f28438c;
    }

    /* renamed from: k */
    public Uri m34248k() {
        return this.f28437b;
    }

    /* renamed from: t */
    public PublicKeyCredentialRequestOptions m34249t() {
        return this.f28436a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 2, m34249t(), i11, false);
        AbstractC14106a.m49851t(parcel, 3, m34248k(), i11, false);
        AbstractC14106a.m49837f(parcel, 4, m34247i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
