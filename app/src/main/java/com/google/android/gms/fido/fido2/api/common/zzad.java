package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21336c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzad extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzad> CREATOR = new C21336c();

    /* renamed from: a */
    public final boolean f28499a;

    public zzad(boolean z11) {
        this.f28499a = ((Boolean) AbstractC13910m.m49335l(Boolean.valueOf(z11))).booleanValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzad) && this.f28499a == ((zzad) obj).f28499a;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Boolean.valueOf(this.f28499a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, this.f28499a);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
