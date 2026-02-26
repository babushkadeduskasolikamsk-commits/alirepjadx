package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3567y;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new C3567y();

    /* renamed from: a */
    public final List f31281a;

    /* renamed from: b */
    public Bundle f31282b;

    public ActivityTransitionResult(List list) {
        this.f31282b = null;
        AbstractC13910m.m49336m(list, "transitionEvents list can't be null.");
        if (!list.isEmpty()) {
            for (int i11 = 1; i11 < list.size(); i11++) {
                AbstractC13910m.m49324a(((ActivityTransitionEvent) list.get(i11)).m36616k() >= ((ActivityTransitionEvent) list.get(i11 + (-1))).m36616k());
            }
        }
        this.f31281a = Collections.unmodifiableList(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f31281a.equals(((ActivityTransitionResult) obj).f31281a);
    }

    public int hashCode() {
        return this.f31281a.hashCode();
    }

    /* renamed from: i */
    public List m36618i() {
        return this.f31281a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, m36618i(), false);
        AbstractC14106a.m49836e(parcel, 2, this.f31282b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public ActivityTransitionResult(List list, Bundle bundle) {
        this(list);
        this.f31282b = bundle;
    }
}
