package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3564v;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new C3564v();

    /* renamed from: a */
    public final int f31273a;

    /* renamed from: b */
    public final int f31274b;

    /* renamed from: c */
    public final long f31275c;

    public ActivityTransitionEvent(int i11, int i12, long j11) {
        ActivityTransition.m36612t(i12);
        this.f31273a = i11;
        this.f31274b = i12;
        this.f31275c = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f31273a == activityTransitionEvent.f31273a && this.f31274b == activityTransitionEvent.f31274b && this.f31275c == activityTransitionEvent.f31275c;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31273a), Integer.valueOf(this.f31274b), Long.valueOf(this.f31275c));
    }

    /* renamed from: i */
    public int m36615i() {
        return this.f31273a;
    }

    /* renamed from: k */
    public long m36616k() {
        return this.f31275c;
    }

    /* renamed from: t */
    public int m36617t() {
        return this.f31274b;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ActivityType " + this.f31273a);
        sb2.append(" ");
        sb2.append("TransitionType " + this.f31274b);
        sb2.append(" ");
        sb2.append("ElapsedRealTimeNanos " + this.f31275c);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m36615i());
        AbstractC14106a.m49844m(parcel, 2, m36617t());
        AbstractC14106a.m49848q(parcel, 3, m36616k());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
