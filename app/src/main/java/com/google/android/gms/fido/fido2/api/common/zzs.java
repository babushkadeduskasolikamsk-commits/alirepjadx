package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.HashSet;
import java.util.List;
import s00.C21341e0;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzs extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzs> CREATOR = new C21341e0();

    /* renamed from: a */
    public final List f28510a;

    public zzs(List list) {
        this.f28510a = (List) AbstractC13910m.m49335l(list);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzs)) {
            return false;
        }
        zzs zzsVar = (zzs) obj;
        return this.f28510a.containsAll(zzsVar.f28510a) && zzsVar.f28510a.containsAll(this.f28510a);
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(new HashSet(this.f28510a));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, this.f28510a, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
