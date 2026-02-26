package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3563u;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class ActivityTransition extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new C3563u();

    /* renamed from: a */
    public final int f31271a;

    /* renamed from: b */
    public final int f31272b;

    @Retention(RetentionPolicy.SOURCE)
    public @interface SupportedActivityTransition {
    }

    public ActivityTransition(int i11, int i12) {
        this.f31271a = i11;
        this.f31272b = i12;
    }

    /* renamed from: t */
    public static void m36612t(int i11) {
        boolean z11 = false;
        if (i11 >= 0 && i11 <= 1) {
            z11 = true;
        }
        AbstractC13910m.m49325b(z11, "Transition type " + i11 + " is not valid.");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.f31271a == activityTransition.f31271a && this.f31272b == activityTransition.f31272b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31271a), Integer.valueOf(this.f31272b));
    }

    /* renamed from: i */
    public int m36613i() {
        return this.f31271a;
    }

    /* renamed from: k */
    public int m36614k() {
        return this.f31272b;
    }

    public String toString() {
        return "ActivityTransition [mActivityType=" + this.f31271a + ", mTransitionType=" + this.f31272b + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m36613i());
        AbstractC14106a.m49844m(parcel, 2, m36614k());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
