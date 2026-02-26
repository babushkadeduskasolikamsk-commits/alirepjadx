package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3528a0;
import c10.C3530b0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Comparator;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class DetectedActivity extends AbstractSafeParcelable {
    public static final int IN_VEHICLE = 0;
    public static final int ON_BICYCLE = 1;
    public static final int ON_FOOT = 2;
    public static final int RUNNING = 8;
    public static final int STILL = 3;
    public static final int TILTING = 5;
    public static final int UNKNOWN = 4;
    public static final int WALKING = 7;

    /* renamed from: a */
    public int f31292a;

    /* renamed from: b */
    public int f31293b;

    @NonNull
    public static final Comparator zza = new C3528a0();

    @NonNull
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new C3530b0();

    public DetectedActivity(int i11, int i12) {
        this.f31292a = i11;
        this.f31293b = i12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f31292a == detectedActivity.f31292a && this.f31293b == detectedActivity.f31293b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31292a), Integer.valueOf(this.f31293b));
    }

    /* renamed from: i */
    public int m36622i() {
        return this.f31293b;
    }

    /* renamed from: k */
    public int m36623k() {
        int i11 = this.f31292a;
        if (i11 > 22 || i11 < 0) {
            return 4;
        }
        return i11;
    }

    public String toString() {
        int iM36623k = m36623k();
        return "DetectedActivity [type=" + (iM36623k != 0 ? iM36623k != 1 ? iM36623k != 2 ? iM36623k != 3 ? iM36623k != 4 ? iM36623k != 5 ? iM36623k != 7 ? iM36623k != 8 ? iM36623k != 16 ? iM36623k != 17 ? Integer.toString(iM36623k) : "IN_RAIL_VEHICLE" : "IN_ROAD_VEHICLE" : "RUNNING" : "WALKING" : "TILTING" : "UNKNOWN" : "STILL" : "ON_FOOT" : "ON_BICYCLE" : "IN_VEHICLE") + ", confidence=" + this.f31293b + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f31292a);
        AbstractC14106a.m49844m(parcel, 2, this.f31293b);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
