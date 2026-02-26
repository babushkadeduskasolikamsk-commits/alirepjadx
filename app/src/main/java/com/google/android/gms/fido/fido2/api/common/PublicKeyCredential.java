package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21346h;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class PublicKeyCredential extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredential> CREATOR = new C21346h();

    /* renamed from: a */
    public final String f28448a;

    /* renamed from: b */
    public final String f28449b;

    /* renamed from: c */
    public final byte[] f28450c;

    /* renamed from: d */
    public final AuthenticatorAttestationResponse f28451d;

    /* renamed from: e */
    public final AuthenticatorAssertionResponse f28452e;

    /* renamed from: f */
    public final AuthenticatorErrorResponse f28453f;

    /* renamed from: g */
    public final AuthenticationExtensionsClientOutputs f28454g;

    /* renamed from: h */
    public final String f28455h;

    public PublicKeyCredential(String str, String str2, byte[] bArr, AuthenticatorAttestationResponse authenticatorAttestationResponse, AuthenticatorAssertionResponse authenticatorAssertionResponse, AuthenticatorErrorResponse authenticatorErrorResponse, AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs, String str3) {
        boolean z11 = true;
        if ((authenticatorAttestationResponse == null || authenticatorAssertionResponse != null || authenticatorErrorResponse != null) && ((authenticatorAttestationResponse != null || authenticatorAssertionResponse == null || authenticatorErrorResponse != null) && (authenticatorAttestationResponse != null || authenticatorAssertionResponse != null || authenticatorErrorResponse == null))) {
            z11 = false;
        }
        AbstractC13910m.m49324a(z11);
        this.f28448a = str;
        this.f28449b = str2;
        this.f28450c = bArr;
        this.f28451d = authenticatorAttestationResponse;
        this.f28452e = authenticatorAssertionResponse;
        this.f28453f = authenticatorErrorResponse;
        this.f28454g = authenticationExtensionsClientOutputs;
        this.f28455h = str3;
    }

    /* renamed from: d0 */
    public byte[] m34260d0() {
        return this.f28450c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredential)) {
            return false;
        }
        PublicKeyCredential publicKeyCredential = (PublicKeyCredential) obj;
        return AbstractC13904k.m49313a(this.f28448a, publicKeyCredential.f28448a) && AbstractC13904k.m49313a(this.f28449b, publicKeyCredential.f28449b) && Arrays.equals(this.f28450c, publicKeyCredential.f28450c) && AbstractC13904k.m49313a(this.f28451d, publicKeyCredential.f28451d) && AbstractC13904k.m49313a(this.f28452e, publicKeyCredential.f28452e) && AbstractC13904k.m49313a(this.f28453f, publicKeyCredential.f28453f) && AbstractC13904k.m49313a(this.f28454g, publicKeyCredential.f28454g) && AbstractC13904k.m49313a(this.f28455h, publicKeyCredential.f28455h);
    }

    public String getType() {
        return this.f28449b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28448a, this.f28449b, this.f28450c, this.f28452e, this.f28451d, this.f28453f, this.f28454g, this.f28455h);
    }

    /* renamed from: i */
    public String m34261i() {
        return this.f28455h;
    }

    /* renamed from: k */
    public AuthenticationExtensionsClientOutputs m34262k() {
        return this.f28454g;
    }

    /* renamed from: t */
    public String m34263t() {
        return this.f28448a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m34263t(), false);
        AbstractC14106a.m49853v(parcel, 2, getType(), false);
        AbstractC14106a.m49837f(parcel, 3, m34260d0(), false);
        AbstractC14106a.m49851t(parcel, 4, this.f28451d, i11, false);
        AbstractC14106a.m49851t(parcel, 5, this.f28452e, i11, false);
        AbstractC14106a.m49851t(parcel, 6, this.f28453f, i11, false);
        AbstractC14106a.m49851t(parcel, 7, m34262k(), i11, false);
        AbstractC14106a.m49853v(parcel, 8, m34261i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
