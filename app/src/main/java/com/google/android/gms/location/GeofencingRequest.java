package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3534d0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.util.List;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class GeofencingRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new C3534d0();

    /* renamed from: a */
    public final List f31294a;

    /* renamed from: b */
    public final int f31295b;

    /* renamed from: c */
    public final String f31296c;

    /* renamed from: d */
    public final String f31297d;

    public @interface InitialTrigger {
    }

    public GeofencingRequest(List list, int i11, String str, String str2) {
        this.f31294a = list;
        this.f31295b = i11;
        this.f31296c = str;
        this.f31297d = str2;
    }

    /* renamed from: i */
    public int m36624i() {
        return this.f31295b;
    }

    public String toString() {
        return "GeofencingRequest[geofences=" + this.f31294a + ", initialTrigger=" + this.f31295b + ", tag=" + this.f31296c + ", attributionTag=" + this.f31297d + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, this.f31294a, false);
        AbstractC14106a.m49844m(parcel, 2, m36624i());
        AbstractC14106a.m49853v(parcel, 3, this.f31296c, false);
        AbstractC14106a.m49853v(parcel, 4, this.f31297d, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
