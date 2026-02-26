package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21334b;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzab extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzab> CREATOR = new C21334b();

    /* renamed from: a */
    public final long f28498a;

    public zzab(long j11) {
        this.f28498a = ((Long) AbstractC13910m.m49335l(Long.valueOf(j11))).longValue();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzab) && this.f28498a == ((zzab) obj).f28498a;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Long.valueOf(this.f28498a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, this.f28498a);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
