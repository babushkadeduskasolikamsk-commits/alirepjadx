package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import com.google.android.gms.internal.fido.AbstractC9141h;
import com.google.android.gms.internal.fido.C9140g;
import com.taobao.process.interaction.utils.MonitorContants;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21365z;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class AuthenticatorErrorResponse extends AuthenticatorResponse {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorErrorResponse> CREATOR = new C21365z();

    /* renamed from: a */
    public final ErrorCode f28426a;

    /* renamed from: b */
    public final String f28427b;

    /* renamed from: c */
    public final int f28428c;

    public AuthenticatorErrorResponse(int i11, String str, int i12) {
        try {
            this.f28426a = ErrorCode.toErrorCode(i11);
            this.f28427b = str;
            this.f28428c = i12;
        } catch (ErrorCode.UnsupportedErrorCodeException e11) {
            throw new IllegalArgumentException(e11);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorErrorResponse)) {
            return false;
        }
        AuthenticatorErrorResponse authenticatorErrorResponse = (AuthenticatorErrorResponse) obj;
        return AbstractC13904k.m49313a(this.f28426a, authenticatorErrorResponse.f28426a) && AbstractC13904k.m49313a(this.f28427b, authenticatorErrorResponse.f28427b) && AbstractC13904k.m49313a(Integer.valueOf(this.f28428c), Integer.valueOf(authenticatorErrorResponse.f28428c));
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28426a, this.f28427b, Integer.valueOf(this.f28428c));
    }

    /* renamed from: i */
    public int m34235i() {
        return this.f28426a.getCode();
    }

    /* renamed from: k */
    public String m34236k() {
        return this.f28427b;
    }

    public String toString() {
        C9140g c9140gM34643a = AbstractC9141h.m34643a(this);
        c9140gM34643a.m34641a("errorCode", this.f28426a.getCode());
        String str = this.f28427b;
        if (str != null) {
            c9140gM34643a.m34642b(MonitorContants.IpcErrorMessage, str);
        }
        return c9140gM34643a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 2, m34235i());
        AbstractC14106a.m49853v(parcel, 3, m34236k(), false);
        AbstractC14106a.m49844m(parcel, 4, this.f28428c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
