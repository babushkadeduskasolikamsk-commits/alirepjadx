package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import tz.C21958e;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class GetSignInIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new C21958e();

    /* renamed from: a */
    public final String f27994a;

    /* renamed from: b */
    public final String f27995b;

    /* renamed from: c */
    public final String f27996c;

    /* renamed from: d */
    public final String f27997d;

    /* renamed from: e */
    public final boolean f27998e;

    /* renamed from: f */
    public final int f27999f;

    public GetSignInIntentRequest(String str, String str2, String str3, String str4, boolean z11, int i11) {
        AbstractC13910m.m49335l(str);
        this.f27994a = str;
        this.f27995b = str2;
        this.f27996c = str3;
        this.f27997d = str4;
        this.f27998e = z11;
        this.f27999f = i11;
    }

    /* renamed from: d0 */
    public boolean m33906d0() {
        return this.f27998e;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return AbstractC13904k.m49313a(this.f27994a, getSignInIntentRequest.f27994a) && AbstractC13904k.m49313a(this.f27997d, getSignInIntentRequest.f27997d) && AbstractC13904k.m49313a(this.f27995b, getSignInIntentRequest.f27995b) && AbstractC13904k.m49313a(Boolean.valueOf(this.f27998e), Boolean.valueOf(getSignInIntentRequest.f27998e)) && this.f27999f == getSignInIntentRequest.f27999f;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f27994a, this.f27995b, this.f27997d, Boolean.valueOf(this.f27998e), Integer.valueOf(this.f27999f));
    }

    /* renamed from: i */
    public String m33907i() {
        return this.f27995b;
    }

    /* renamed from: k */
    public String m33908k() {
        return this.f27997d;
    }

    /* renamed from: t */
    public String m33909t() {
        return this.f27994a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m33909t(), false);
        AbstractC14106a.m49853v(parcel, 2, m33907i(), false);
        AbstractC14106a.m49853v(parcel, 3, this.f27996c, false);
        AbstractC14106a.m49853v(parcel, 4, m33908k(), false);
        AbstractC14106a.m49834c(parcel, 5, m33906d0());
        AbstractC14106a.m49844m(parcel, 6, this.f27999f);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
