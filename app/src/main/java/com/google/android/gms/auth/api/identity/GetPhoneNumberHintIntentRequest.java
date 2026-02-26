package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import tz.C21957d;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class GetPhoneNumberHintIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetPhoneNumberHintIntentRequest> CREATOR = new C21957d();

    /* renamed from: a */
    public final int f27993a;

    public GetPhoneNumberHintIntentRequest(int i11) {
        this.f27993a = i11;
    }

    public boolean equals(Object obj) {
        if (obj instanceof GetPhoneNumberHintIntentRequest) {
            return AbstractC13904k.m49313a(Integer.valueOf(this.f27993a), Integer.valueOf(((GetPhoneNumberHintIntentRequest) obj).f27993a));
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f27993a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27993a);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
