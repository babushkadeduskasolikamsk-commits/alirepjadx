package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3555o;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class SleepSegmentEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentEvent> CREATOR = new C3555o();

    /* renamed from: a */
    public final long f31362a;

    /* renamed from: b */
    public final long f31363b;

    /* renamed from: c */
    public final int f31364c;

    /* renamed from: d */
    public final int f31365d;

    /* renamed from: e */
    public final int f31366e;

    public SleepSegmentEvent(long j11, long j12, int i11, int i12, int i13) {
        AbstractC13910m.m49325b(j11 <= j12, "endTimeMillis must be greater than or equal to startTimeMillis");
        this.f31362a = j11;
        this.f31363b = j12;
        this.f31364c = i11;
        this.f31365d = i12;
        this.f31366e = i13;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SleepSegmentEvent) {
            SleepSegmentEvent sleepSegmentEvent = (SleepSegmentEvent) obj;
            if (this.f31362a == sleepSegmentEvent.m36670k() && this.f31363b == sleepSegmentEvent.m36669i() && this.f31364c == sleepSegmentEvent.m36671t() && this.f31365d == sleepSegmentEvent.f31365d && this.f31366e == sleepSegmentEvent.f31366e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Long.valueOf(this.f31362a), Long.valueOf(this.f31363b), Integer.valueOf(this.f31364c));
    }

    /* renamed from: i */
    public long m36669i() {
        return this.f31363b;
    }

    /* renamed from: k */
    public long m36670k() {
        return this.f31362a;
    }

    /* renamed from: t */
    public int m36671t() {
        return this.f31364c;
    }

    public String toString() {
        return "startMillis=" + this.f31362a + ", endMillis=" + this.f31363b + ", status=" + this.f31364c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, m36670k());
        AbstractC14106a.m49848q(parcel, 2, m36669i());
        AbstractC14106a.m49844m(parcel, 3, m36671t());
        AbstractC14106a.m49844m(parcel, 4, this.f31365d);
        AbstractC14106a.m49844m(parcel, 5, this.f31366e);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
