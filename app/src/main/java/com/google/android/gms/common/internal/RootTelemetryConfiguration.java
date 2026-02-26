package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13932u0;
import e00.AbstractC14106a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class RootTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<RootTelemetryConfiguration> CREATOR = new C13932u0();

    /* renamed from: a */
    public final int f28266a;

    /* renamed from: b */
    public final boolean f28267b;

    /* renamed from: c */
    public final boolean f28268c;

    /* renamed from: d */
    public final int f28269d;

    /* renamed from: e */
    public final int f28270e;

    public RootTelemetryConfiguration(int i11, boolean z11, boolean z12, int i12, int i13) {
        this.f28266a = i11;
        this.f28267b = z11;
        this.f28268c = z12;
        this.f28269d = i12;
        this.f28270e = i13;
    }

    /* renamed from: d0 */
    public boolean m34107d0() {
        return this.f28268c;
    }

    public int getVersion() {
        return this.f28266a;
    }

    /* renamed from: i */
    public int m34108i() {
        return this.f28269d;
    }

    /* renamed from: k */
    public int m34109k() {
        return this.f28270e;
    }

    /* renamed from: t */
    public boolean m34110t() {
        return this.f28267b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, getVersion());
        AbstractC14106a.m49834c(parcel, 2, m34110t());
        AbstractC14106a.m49834c(parcel, 3, m34107d0());
        AbstractC14106a.m49844m(parcel, 4, m34108i());
        AbstractC14106a.m49844m(parcel, 5, m34109k());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
