package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import s00.C21340e;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzag extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzag> CREATOR = new C21340e();

    /* renamed from: a */
    public final String f28500a;

    public zzag(String str) {
        this.f28500a = (String) AbstractC13910m.m49335l(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzag) {
            return this.f28500a.equals(((zzag) obj).f28500a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(this.f28500a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, this.f28500a, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
