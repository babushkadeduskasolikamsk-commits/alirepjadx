package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.fido.AbstractC9141h;
import com.google.android.gms.internal.fido.AbstractC9155v;
import com.google.android.gms.internal.fido.C9140g;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21364y;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class AuthenticatorAttestationResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAttestationResponse> CREATOR = new C21364y();

    /* renamed from: a */
    public final byte[] f28422a;

    /* renamed from: b */
    public final byte[] f28423b;

    /* renamed from: c */
    public final byte[] f28424c;

    /* renamed from: d */
    public final String[] f28425d;

    public AuthenticatorAttestationResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, String[] strArr) {
        this.f28422a = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28423b = (byte[]) AbstractC13910m.m49335l(bArr2);
        this.f28424c = (byte[]) AbstractC13910m.m49335l(bArr3);
        this.f28425d = (String[]) AbstractC13910m.m49335l(strArr);
    }

    /* renamed from: d0 */
    public String[] m34231d0() {
        return this.f28425d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAttestationResponse)) {
            return false;
        }
        AuthenticatorAttestationResponse authenticatorAttestationResponse = (AuthenticatorAttestationResponse) obj;
        return Arrays.equals(this.f28422a, authenticatorAttestationResponse.f28422a) && Arrays.equals(this.f28423b, authenticatorAttestationResponse.f28423b) && Arrays.equals(this.f28424c, authenticatorAttestationResponse.f28424c);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(Arrays.hashCode(this.f28422a)), Integer.valueOf(Arrays.hashCode(this.f28423b)), Integer.valueOf(Arrays.hashCode(this.f28424c)));
    }

    /* renamed from: i */
    public byte[] m34232i() {
        return this.f28424c;
    }

    /* renamed from: k */
    public byte[] m34233k() {
        return this.f28423b;
    }

    /* renamed from: t */
    public byte[] m34234t() {
        return this.f28422a;
    }

    public String toString() {
        C9140g c9140gM34643a = AbstractC9141h.m34643a(this);
        AbstractC9155v abstractC9155vM34660c = AbstractC9155v.m34660c();
        byte[] bArr = this.f28422a;
        c9140gM34643a.m34642b("keyHandle", abstractC9155vM34660c.m34661d(bArr, 0, bArr.length));
        AbstractC9155v abstractC9155vM34660c2 = AbstractC9155v.m34660c();
        byte[] bArr2 = this.f28423b;
        c9140gM34643a.m34642b("clientDataJSON", abstractC9155vM34660c2.m34661d(bArr2, 0, bArr2.length));
        AbstractC9155v abstractC9155vM34660c3 = AbstractC9155v.m34660c();
        byte[] bArr3 = this.f28424c;
        c9140gM34643a.m34642b("attestationObject", abstractC9155vM34660c3.m34661d(bArr3, 0, bArr3.length));
        c9140gM34643a.m34642b("transports", Arrays.toString(this.f28425d));
        return c9140gM34643a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 2, m34234t(), false);
        AbstractC14106a.m49837f(parcel, 3, m34233k(), false);
        AbstractC14106a.m49837f(parcel, 4, m34232i(), false);
        AbstractC14106a.m49854w(parcel, 5, m34231d0(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
