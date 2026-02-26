package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import sz.C21652f;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public final class IdToken extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<IdToken> CREATOR = new C21652f();

    /* renamed from: a */
    public final String f27951a;

    /* renamed from: b */
    public final String f27952b;

    public IdToken(String str, String str2) {
        AbstractC13910m.m49325b(!TextUtils.isEmpty(str), "account type string cannot be null or empty");
        AbstractC13910m.m49325b(!TextUtils.isEmpty(str2), "id token string cannot be null or empty");
        this.f27951a = str;
        this.f27952b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IdToken)) {
            return false;
        }
        IdToken idToken = (IdToken) obj;
        return AbstractC13904k.m49313a(this.f27951a, idToken.f27951a) && AbstractC13904k.m49313a(this.f27952b, idToken.f27952b);
    }

    /* renamed from: i */
    public String m33868i() {
        return this.f27951a;
    }

    /* renamed from: k */
    public String m33869k() {
        return this.f27952b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m33868i(), false);
        AbstractC14106a.m49853v(parcel, 2, m33869k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
