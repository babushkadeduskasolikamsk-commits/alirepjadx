package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class ApiMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiMetadata> CREATOR = C8918j.m34091a();

    /* renamed from: c */
    public static final ApiMetadata f28114c = m33994k().m33996a();

    /* renamed from: d */
    public static final ApiMetadata f28115d;

    /* renamed from: a */
    public final ComplianceOptions f28116a;

    /* renamed from: b */
    public boolean f28117b;

    /* renamed from: com.google.android.gms.common.api.ApiMetadata$a */
    public static final class C8905a {

        /* renamed from: a */
        public ComplianceOptions f28118a;

        /* renamed from: b */
        public boolean f28119b;

        /* renamed from: a */
        public ApiMetadata m33996a() {
            ApiMetadata apiMetadata = new ApiMetadata(this.f28118a);
            apiMetadata.m33995t(this.f28119b);
            return apiMetadata;
        }

        /* renamed from: b */
        public final /* synthetic */ C8905a m33997b(boolean z11) {
            this.f28119b = true;
            return this;
        }
    }

    static {
        C8905a c8905aM33994k = m33994k();
        c8905aM33994k.m33997b(true);
        f28115d = c8905aM33994k.m33996a();
    }

    public ApiMetadata(ComplianceOptions complianceOptions) {
        this.f28116a = complianceOptions;
    }

    /* renamed from: i */
    public static final ApiMetadata m33993i() {
        return f28114c;
    }

    /* renamed from: k */
    public static C8905a m33994k() {
        return new C8905a();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return AbstractC13904k.m49313a(this.f28116a, apiMetadata.f28116a) && this.f28117b == apiMetadata.f28117b;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f28116a, Boolean.valueOf(this.f28117b));
    }

    /* renamed from: t */
    public final /* synthetic */ void m33995t(boolean z11) {
        this.f28117b = z11;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f28116a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31);
        sb2.append("ApiMetadata(complianceOptions=");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        if (this.f28117b) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
        } else {
            parcel.writeInt(-204102970);
            int iM49832a = AbstractC14106a.m49832a(parcel);
            AbstractC14106a.m49851t(parcel, 1, this.f28116a, i11, false);
            AbstractC14106a.m49833b(parcel, iM49832a);
        }
    }
}
