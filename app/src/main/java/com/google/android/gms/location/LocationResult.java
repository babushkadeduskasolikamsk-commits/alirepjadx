package com.google.android.gms.location;

import android.location.Location;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3556o0;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class LocationResult extends AbstractSafeParcelable implements ReflectedParcelable {

    /* renamed from: a */
    public final List f31341a;

    /* renamed from: b */
    public static final List f31340b = Collections.EMPTY_LIST;

    @NonNull
    public static final Parcelable.Creator<LocationResult> CREATOR = new C3556o0();

    public LocationResult(List list) {
        this.f31341a = list;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LocationResult)) {
            return false;
        }
        LocationResult locationResult = (LocationResult) obj;
        if (Build.VERSION.SDK_INT >= 31) {
            return this.f31341a.equals(locationResult.f31341a);
        }
        if (this.f31341a.size() != locationResult.f31341a.size()) {
            return false;
        }
        Iterator it = locationResult.f31341a.iterator();
        for (Location location : this.f31341a) {
            Location location2 = (Location) it.next();
            if (Double.compare(location.getLatitude(), location2.getLatitude()) != 0 || Double.compare(location.getLongitude(), location2.getLongitude()) != 0 || location.getTime() != location2.getTime() || location.getElapsedRealtimeNanos() != location2.getElapsedRealtimeNanos() || !AbstractC13904k.m49313a(location.getProvider(), location2.getProvider())) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f31341a);
    }

    /* renamed from: i */
    public Location m36657i() {
        int size = this.f31341a.size();
        if (size == 0) {
            return null;
        }
        return (Location) this.f31341a.get(size - 1);
    }

    /* renamed from: k */
    public List m36658k() {
        return this.f31341a;
    }

    public String toString() {
        return "LocationResult".concat(String.valueOf(this.f31341a));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, m36658k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
