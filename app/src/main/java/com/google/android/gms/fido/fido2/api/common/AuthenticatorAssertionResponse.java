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
import s00.C21363x;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class AuthenticatorAssertionResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorAssertionResponse> CREATOR = new C21363x();

    /* renamed from: a */
    public final byte[] f28417a;

    /* renamed from: b */
    public final byte[] f28418b;

    /* renamed from: c */
    public final byte[] f28419c;

    /* renamed from: d */
    public final byte[] f28420d;

    /* renamed from: e */
    public final byte[] f28421e;

    public AuthenticatorAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        this.f28417a = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28418b = (byte[]) AbstractC13910m.m49335l(bArr2);
        this.f28419c = (byte[]) AbstractC13910m.m49335l(bArr3);
        this.f28420d = (byte[]) AbstractC13910m.m49335l(bArr4);
        this.f28421e = bArr5;
    }

    /* renamed from: d0 */
    public byte[] m34226d0() {
        return this.f28420d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorAssertionResponse)) {
            return false;
        }
        AuthenticatorAssertionResponse authenticatorAssertionResponse = (AuthenticatorAssertionResponse) obj;
        return Arrays.equals(this.f28417a, authenticatorAssertionResponse.f28417a) && Arrays.equals(this.f28418b, authenticatorAssertionResponse.f28418b) && Arrays.equals(this.f28419c, authenticatorAssertionResponse.f28419c) && Arrays.equals(this.f28420d, authenticatorAssertionResponse.f28420d) && Arrays.equals(this.f28421e, authenticatorAssertionResponse.f28421e);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(Arrays.hashCode(this.f28417a)), Integer.valueOf(Arrays.hashCode(this.f28418b)), Integer.valueOf(Arrays.hashCode(this.f28419c)), Integer.valueOf(Arrays.hashCode(this.f28420d)), Integer.valueOf(Arrays.hashCode(this.f28421e)));
    }

    /* renamed from: i */
    public byte[] m34227i() {
        return this.f28419c;
    }

    /* renamed from: k */
    public byte[] m34228k() {
        return this.f28418b;
    }

    /* renamed from: t */
    public byte[] m34229t() {
        return this.f28417a;
    }

    public String toString() {
        C9140g c9140gM34643a = AbstractC9141h.m34643a(this);
        AbstractC9155v abstractC9155vM34660c = AbstractC9155v.m34660c();
        byte[] bArr = this.f28417a;
        c9140gM34643a.m34642b("keyHandle", abstractC9155vM34660c.m34661d(bArr, 0, bArr.length));
        AbstractC9155v abstractC9155vM34660c2 = AbstractC9155v.m34660c();
        byte[] bArr2 = this.f28418b;
        c9140gM34643a.m34642b("clientDataJSON", abstractC9155vM34660c2.m34661d(bArr2, 0, bArr2.length));
        AbstractC9155v abstractC9155vM34660c3 = AbstractC9155v.m34660c();
        byte[] bArr3 = this.f28419c;
        c9140gM34643a.m34642b("authenticatorData", abstractC9155vM34660c3.m34661d(bArr3, 0, bArr3.length));
        AbstractC9155v abstractC9155vM34660c4 = AbstractC9155v.m34660c();
        byte[] bArr4 = this.f28420d;
        c9140gM34643a.m34642b("signature", abstractC9155vM34660c4.m34661d(bArr4, 0, bArr4.length));
        byte[] bArr5 = this.f28421e;
        if (bArr5 != null) {
            c9140gM34643a.m34642b("userHandle", AbstractC9155v.m34660c().m34661d(bArr5, 0, bArr5.length));
        }
        return c9140gM34643a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 2, m34229t(), false);
        AbstractC14106a.m49837f(parcel, 3, m34228k(), false);
        AbstractC14106a.m49837f(parcel, 4, m34227i(), false);
        AbstractC14106a.m49837f(parcel, 5, m34226d0(), false);
        AbstractC14106a.m49837f(parcel, 6, m34230x0(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public byte[] m34230x0() {
        return this.f28421e;
    }
}
