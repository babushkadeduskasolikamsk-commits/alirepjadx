package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21345g0;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class FidoAppIdExtension extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<FidoAppIdExtension> CREATOR = new C21345g0();

    /* renamed from: a */
    public final String f28440a;

    public FidoAppIdExtension(String str) {
        this.f28440a = (String) AbstractC13910m.m49335l(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FidoAppIdExtension) {
            return this.f28440a.equals(((FidoAppIdExtension) obj).f28440a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28440a);
    }

    /* renamed from: i */
    public String m34252i() {
        return this.f28440a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m34252i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
