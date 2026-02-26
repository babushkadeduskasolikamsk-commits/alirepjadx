package com.google.android.gms.internal.location;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.WorkSource;
import com.google.android.gms.common.internal.ClientIdentity;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.location.LocationRequest;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;
import n00.AbstractC19285s;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = new C9163b0();

    /* renamed from: a */
    public LocationRequest f28912a;

    public zzdd(LocationRequest locationRequest, List list, boolean z11, boolean z12, String str, boolean z13, boolean z14, String str2, long j11) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WorkSource workSource;
        LocationRequest.C10360a c10360a = new LocationRequest.C10360a(locationRequest);
        if (list != null) {
            if (list.isEmpty()) {
                workSource = null;
            } else {
                workSource = new WorkSource();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ClientIdentity clientIdentity = (ClientIdentity) it.next();
                    AbstractC19285s.m61947a(workSource, clientIdentity.f28231a, clientIdentity.f28232b);
                }
            }
            c10360a.m36656h(workSource);
        }
        if (z11) {
            c10360a.m36650b(1);
        }
        if (z12) {
            c10360a.m36655g(2);
        }
        if (str != null) {
            c10360a.m36654f(str);
        } else if (str2 != null) {
            c10360a.m36654f(str2);
        }
        if (z13) {
            c10360a.m36653e(true);
        }
        if (z14) {
            c10360a.m36652d(true);
        }
        if (j11 != LongCompanionObject.MAX_VALUE) {
            c10360a.m36651c(j11);
        }
        this.f28912a = c10360a.m36649a();
    }

    /* renamed from: i */
    public static zzdd m34699i(String str, LocationRequest locationRequest) {
        return new zzdd(locationRequest, null, false, false, null, false, false, null, LongCompanionObject.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzdd) {
            return AbstractC13904k.m49313a(this.f28912a, ((zzdd) obj).f28912a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28912a.hashCode();
    }

    public final String toString() {
        return this.f28912a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, this.f28912a, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
