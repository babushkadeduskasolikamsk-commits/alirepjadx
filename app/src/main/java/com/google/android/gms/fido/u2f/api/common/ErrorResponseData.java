package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.fido.AbstractC9141h;
import com.google.android.gms.internal.fido.C9140g;
import com.taobao.process.interaction.utils.MonitorContants;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import t00.C21660c;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class ErrorResponseData extends ResponseData {

    @NonNull
    public static final Parcelable.Creator<ErrorResponseData> CREATOR = new C21660c();

    /* renamed from: a */
    public final ErrorCode f28520a;

    /* renamed from: b */
    public final String f28521b;

    public ErrorResponseData(int i11, String str) {
        this.f28520a = ErrorCode.toErrorCode(i11);
        this.f28521b = str;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErrorResponseData)) {
            return false;
        }
        ErrorResponseData errorResponseData = (ErrorResponseData) obj;
        return AbstractC13904k.m49313a(this.f28520a, errorResponseData.f28520a) && AbstractC13904k.m49313a(this.f28521b, errorResponseData.f28521b);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28520a, this.f28521b);
    }

    /* renamed from: i */
    public int m34303i() {
        return this.f28520a.getCode();
    }

    /* renamed from: k */
    public String m34304k() {
        return this.f28521b;
    }

    public String toString() {
        C9140g c9140gM34643a = AbstractC9141h.m34643a(this);
        c9140gM34643a.m34641a("errorCode", this.f28520a.getCode());
        String str = this.f28521b;
        if (str != null) {
            c9140gM34643a.m34642b(MonitorContants.IpcErrorMessage, str);
        }
        return c9140gM34643a.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 2, m34303i());
        AbstractC14106a.m49853v(parcel, 3, m34304k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
