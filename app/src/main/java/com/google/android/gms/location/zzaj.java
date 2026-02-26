package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c10.C3560r;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@ShowFirstParty
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new C3560r();

    /* renamed from: a */
    public final int f31373a;

    /* renamed from: b */
    public final int f31374b;

    /* renamed from: c */
    public final int f31375c;

    /* renamed from: d */
    public final int f31376d;

    public zzaj(int i11, int i12, int i13, int i14) {
        AbstractC13910m.m49340q(i11 >= 0 && i11 <= 23, "Start hour must be in range [0, 23].");
        AbstractC13910m.m49340q(i12 >= 0 && i12 <= 59, "Start minute must be in range [0, 59].");
        AbstractC13910m.m49340q(i13 >= 0 && i13 <= 23, "End hour must be in range [0, 23].");
        AbstractC13910m.m49340q(i14 >= 0 && i14 <= 59, "End minute must be in range [0, 59].");
        AbstractC13910m.m49340q(((i11 + i12) + i13) + i14 > 0, "Parameters can't be all 0.");
        this.f31373a = i11;
        this.f31374b = i12;
        this.f31375c = i13;
        this.f31376d = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaj)) {
            return false;
        }
        zzaj zzajVar = (zzaj) obj;
        return this.f31373a == zzajVar.f31373a && this.f31374b == zzajVar.f31374b && this.f31375c == zzajVar.f31375c && this.f31376d == zzajVar.f31376d;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31373a), Integer.valueOf(this.f31374b), Integer.valueOf(this.f31375c), Integer.valueOf(this.f31376d));
    }

    public final String toString() {
        return "UserPreferredSleepWindow [startHour=" + this.f31373a + ", startMinute=" + this.f31374b + ", endHour=" + this.f31375c + ", endMinute=" + this.f31376d + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f31373a);
        AbstractC14106a.m49844m(parcel, 2, this.f31374b);
        AbstractC14106a.m49844m(parcel, 3, this.f31375c);
        AbstractC14106a.m49844m(parcel, 4, this.f31376d);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
