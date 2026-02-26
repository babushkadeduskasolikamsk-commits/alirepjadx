package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3552m0;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Arrays;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class LocationAvailability extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: a */
    public final int f31305a;

    /* renamed from: b */
    public final int f31306b;

    /* renamed from: c */
    public final long f31307c;

    /* renamed from: d */
    public int f31308d;

    /* renamed from: e */
    public final zzac[] f31309e;

    /* renamed from: f */
    public static final LocationAvailability f31303f = new LocationAvailability(0, 1, 1, 0, null, true);

    /* renamed from: g */
    public static final LocationAvailability f31304g = new LocationAvailability(1000, 1, 1, 0, null, false);

    @NonNull
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new C3552m0();

    public LocationAvailability(int i11, int i12, int i13, long j11, zzac[] zzacVarArr, boolean z11) {
        this.f31308d = i11 < 1000 ? 0 : 1000;
        this.f31305a = i12;
        this.f31306b = i13;
        this.f31307c = j11;
        this.f31309e = zzacVarArr;
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.f31305a == locationAvailability.f31305a && this.f31306b == locationAvailability.f31306b && this.f31307c == locationAvailability.f31307c && this.f31308d == locationAvailability.f31308d && Arrays.equals(this.f31309e, locationAvailability.f31309e)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31308d));
    }

    /* renamed from: i */
    public boolean m36627i() {
        return this.f31308d < 1000;
    }

    public String toString() {
        return "LocationAvailability[" + m36627i() + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f31305a);
        AbstractC14106a.m49844m(parcel, 2, this.f31306b);
        AbstractC14106a.m49848q(parcel, 3, this.f31307c);
        AbstractC14106a.m49844m(parcel, 4, this.f31308d);
        AbstractC14106a.m49856y(parcel, 5, this.f31309e, i11, false);
        AbstractC14106a.m49834c(parcel, 6, m36627i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
