package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import tz.C21961h;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SavePasswordRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new C21961h();

    /* renamed from: a */
    public final SignInPassword f28007a;

    /* renamed from: b */
    public final String f28008b;

    /* renamed from: c */
    public final int f28009c;

    public SavePasswordRequest(SignInPassword signInPassword, String str, int i11) {
        this.f28007a = (SignInPassword) AbstractC13910m.m49335l(signInPassword);
        this.f28008b = str;
        this.f28009c = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return AbstractC13904k.m49313a(this.f28007a, savePasswordRequest.f28007a) && AbstractC13904k.m49313a(this.f28008b, savePasswordRequest.f28008b) && this.f28009c == savePasswordRequest.f28009c;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28007a, this.f28008b);
    }

    /* renamed from: i */
    public SignInPassword m33915i() {
        return this.f28007a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33915i(), i11, false);
        AbstractC14106a.m49853v(parcel, 2, this.f28008b, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28009c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
