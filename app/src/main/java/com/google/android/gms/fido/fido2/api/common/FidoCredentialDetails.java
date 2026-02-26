package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Arrays;
import s00.C21347h0;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class FidoCredentialDetails extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FidoCredentialDetails> CREATOR = new C21347h0();

    /* renamed from: a */
    public final String f28441a;

    /* renamed from: b */
    public final String f28442b;

    /* renamed from: c */
    public final byte[] f28443c;

    /* renamed from: d */
    public final byte[] f28444d;

    /* renamed from: e */
    public final boolean f28445e;

    /* renamed from: f */
    public final boolean f28446f;

    public FidoCredentialDetails(String str, String str2, byte[] bArr, byte[] bArr2, boolean z11, boolean z12) {
        this.f28441a = str;
        this.f28442b = str2;
        this.f28443c = bArr;
        this.f28444d = bArr2;
        this.f28445e = z11;
        this.f28446f = z12;
    }

    /* renamed from: Q0 */
    public String m34253Q0() {
        return this.f28441a;
    }

    /* renamed from: d0 */
    public String m34254d0() {
        return this.f28442b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FidoCredentialDetails)) {
            return false;
        }
        FidoCredentialDetails fidoCredentialDetails = (FidoCredentialDetails) obj;
        return AbstractC13904k.m49313a(this.f28441a, fidoCredentialDetails.f28441a) && AbstractC13904k.m49313a(this.f28442b, fidoCredentialDetails.f28442b) && Arrays.equals(this.f28443c, fidoCredentialDetails.f28443c) && Arrays.equals(this.f28444d, fidoCredentialDetails.f28444d) && this.f28445e == fidoCredentialDetails.f28445e && this.f28446f == fidoCredentialDetails.f28446f;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28441a, this.f28442b, this.f28443c, this.f28444d, Boolean.valueOf(this.f28445e), Boolean.valueOf(this.f28446f));
    }

    /* renamed from: i */
    public byte[] m34255i() {
        return this.f28444d;
    }

    /* renamed from: k */
    public boolean m34256k() {
        return this.f28445e;
    }

    /* renamed from: t */
    public boolean m34257t() {
        return this.f28446f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m34253Q0(), false);
        AbstractC14106a.m49853v(parcel, 2, m34254d0(), false);
        AbstractC14106a.m49837f(parcel, 3, m34258x0(), false);
        AbstractC14106a.m49837f(parcel, 4, m34255i(), false);
        AbstractC14106a.m49834c(parcel, 5, m34256k());
        AbstractC14106a.m49834c(parcel, 6, m34257t());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public byte[] m34258x0() {
        return this.f28443c;
    }
}
