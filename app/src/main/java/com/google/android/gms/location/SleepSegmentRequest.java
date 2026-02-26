package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3557p;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class SleepSegmentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepSegmentRequest> CREATOR = new C3557p();

    /* renamed from: a */
    public final List f31367a;

    /* renamed from: b */
    public final int f31368b;

    public SleepSegmentRequest(List list, int i11) {
        this.f31367a = list;
        this.f31368b = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepSegmentRequest)) {
            return false;
        }
        SleepSegmentRequest sleepSegmentRequest = (SleepSegmentRequest) obj;
        return AbstractC13904k.m49313a(this.f31367a, sleepSegmentRequest.f31367a) && this.f31368b == sleepSegmentRequest.f31368b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f31367a, Integer.valueOf(this.f31368b));
    }

    /* renamed from: i */
    public int m36672i() {
        return this.f31368b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, this.f31367a, false);
        AbstractC14106a.m49844m(parcel, 2, m36672i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
