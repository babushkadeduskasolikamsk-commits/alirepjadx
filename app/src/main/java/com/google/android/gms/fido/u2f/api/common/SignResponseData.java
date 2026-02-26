package com.google.android.gms.fido.u2f.api.common;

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
import t00.C21667j;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class SignResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<SignResponseData> CREATOR = new C21667j();

    /* renamed from: a */
    public final byte[] f28554a;

    /* renamed from: b */
    public final String f28555b;

    /* renamed from: c */
    public final byte[] f28556c;

    /* renamed from: d */
    public final byte[] f28557d;

    public SignResponseData(byte[] bArr, String str, byte[] bArr2, byte[] bArr3) {
        this.f28554a = (byte[]) AbstractC13910m.m49335l(bArr);
        this.f28555b = (String) AbstractC13910m.m49335l(str);
        this.f28556c = (byte[]) AbstractC13910m.m49335l(bArr2);
        this.f28557d = (byte[]) AbstractC13910m.m49335l(bArr3);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SignResponseData)) {
            return false;
        }
        SignResponseData signResponseData = (SignResponseData) obj;
        return Arrays.equals(this.f28554a, signResponseData.f28554a) && AbstractC13904k.m49313a(this.f28555b, signResponseData.f28555b) && Arrays.equals(this.f28556c, signResponseData.f28556c) && Arrays.equals(this.f28557d, signResponseData.f28557d);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(Arrays.hashCode(this.f28554a)), this.f28555b, Integer.valueOf(Arrays.hashCode(this.f28556c)), Integer.valueOf(Arrays.hashCode(this.f28557d)));
    }

    /* renamed from: i */
    public String m34331i() {
        return this.f28555b;
    }

    /* renamed from: k */
    public byte[] m34332k() {
        return this.f28554a;
    }

    /* renamed from: t */
    public byte[] m34333t() {
        return this.f28556c;
    }

    public String toString() {
        C9140g c9140gM34643a = AbstractC9141h.m34643a(this);
        AbstractC9155v abstractC9155vM34660c = AbstractC9155v.m34660c();
        byte[] bArr = this.f28554a;
        c9140gM34643a.m34642b("keyHandle", abstractC9155vM34660c.m34661d(bArr, 0, bArr.length));
        c9140gM34643a.m34642b("clientDataString", this.f28555b);
        AbstractC9155v abstractC9155vM34660c2 = AbstractC9155v.m34660c();
        byte[] bArr2 = this.f28556c;
        c9140gM34643a.m34642b("signatureData", abstractC9155vM34660c2.m34661d(bArr2, 0, bArr2.length));
        AbstractC9155v abstractC9155vM34660c3 = AbstractC9155v.m34660c();
        byte[] bArr3 = this.f28557d;
        c9140gM34643a.m34642b("application", abstractC9155vM34660c3.m34661d(bArr3, 0, bArr3.length));
        return c9140gM34643a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 2, m34332k(), false);
        AbstractC14106a.m49853v(parcel, 3, m34331i(), false);
        AbstractC14106a.m49837f(parcel, 4, m34333t(), false);
        AbstractC14106a.m49837f(parcel, 5, this.f28557d, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
