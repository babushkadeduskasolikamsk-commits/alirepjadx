package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.u2f.api.common.ProtocolVersion;
import e00.AbstractC14106a;
import java.util.Arrays;
import t00.C21662e;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public class RegisterRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisterRequest> CREATOR = new C21662e();

    /* renamed from: a */
    public final int f28528a;

    /* renamed from: b */
    public final ProtocolVersion f28529b;

    /* renamed from: c */
    public final byte[] f28530c;

    /* renamed from: d */
    public final String f28531d;

    public RegisterRequest(int i11, String str, byte[] bArr, String str2) {
        this.f28528a = i11;
        try {
            this.f28529b = ProtocolVersion.fromString(str);
            this.f28530c = bArr;
            this.f28531d = str2;
        } catch (ProtocolVersion.UnsupportedProtocolException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisterRequest)) {
            return false;
        }
        RegisterRequest registerRequest = (RegisterRequest) obj;
        if (!Arrays.equals(this.f28530c, registerRequest.f28530c) || this.f28529b != registerRequest.f28529b) {
            return false;
        }
        String str = this.f28531d;
        if (str == null) {
            if (registerRequest.f28531d != null) {
                return false;
            }
        } else if (!str.equals(registerRequest.f28531d)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((Arrays.hashCode(this.f28530c) + 31) * 31) + this.f28529b.hashCode();
        String str = this.f28531d;
        return (iHashCode * 31) + (str == null ? 0 : str.hashCode());
    }

    /* renamed from: i */
    public String m34309i() {
        return this.f28531d;
    }

    /* renamed from: k */
    public byte[] m34310k() {
        return this.f28530c;
    }

    /* renamed from: t */
    public int m34311t() {
        return this.f28528a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m34311t());
        AbstractC14106a.m49853v(parcel, 2, this.f28529b.toString(), false);
        AbstractC14106a.m49837f(parcel, 3, m34310k(), false);
        AbstractC14106a.m49853v(parcel, 4, m34309i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
