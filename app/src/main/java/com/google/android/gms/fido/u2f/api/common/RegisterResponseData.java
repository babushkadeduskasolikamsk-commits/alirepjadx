package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import com.google.android.gms.internal.fido.AbstractC9141h;
import com.google.android.gms.internal.fido.AbstractC9155v;
import com.google.android.gms.internal.fido.C9140g;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Arrays;
import t00.C21664g;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class RegisterResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<RegisterResponseData> CREATOR = new C21664g();

    /* renamed from: a */
    public final byte[] f28540a;

    /* renamed from: b */
    public final ProtocolVersion f28541b;

    /* renamed from: c */
    public final String f28542c;

    public RegisterResponseData(byte[] bArr, String str, String str2) {
        this.f28540a = bArr;
        try {
            this.f28541b = ProtocolVersion.fromString(str);
            this.f28542c = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RegisterResponseData)) {
            return false;
        }
        RegisterResponseData registerResponseData = (RegisterResponseData) obj;
        return AbstractC13904k.m49313a(this.f28541b, registerResponseData.f28541b) && Arrays.equals(this.f28540a, registerResponseData.f28540a) && AbstractC13904k.m49313a(this.f28542c, registerResponseData.f28542c);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28541b, Integer.valueOf(Arrays.hashCode(this.f28540a)), this.f28542c);
    }

    /* renamed from: i */
    public String m34319i() {
        return this.f28542c;
    }

    /* renamed from: k */
    public byte[] m34320k() {
        return this.f28540a;
    }

    public String toString() {
        C9140g c9140gM34643a = AbstractC9141h.m34643a(this);
        c9140gM34643a.m34642b("protocolVersion", this.f28541b);
        AbstractC9155v abstractC9155vM34660c = AbstractC9155v.m34660c();
        byte[] bArr = this.f28540a;
        c9140gM34643a.m34642b("registerData", abstractC9155vM34660c.m34661d(bArr, 0, bArr.length));
        String str = this.f28542c;
        if (str != null) {
            c9140gM34643a.m34642b("clientDataString", str);
        }
        return c9140gM34643a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49837f(parcel, 2, m34320k(), false);
        AbstractC14106a.m49853v(parcel, 3, this.f28541b.toString(), false);
        AbstractC14106a.m49853v(parcel, 4, m34319i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
