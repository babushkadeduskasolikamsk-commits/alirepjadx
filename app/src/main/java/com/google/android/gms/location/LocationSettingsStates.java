package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3547k;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public final class LocationSettingsStates extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationSettingsStates> CREATOR = new C3547k();

    /* renamed from: a */
    public final boolean f31347a;

    /* renamed from: b */
    public final boolean f31348b;

    /* renamed from: c */
    public final boolean f31349c;

    /* renamed from: d */
    public final boolean f31350d;

    /* renamed from: e */
    public final boolean f31351e;

    /* renamed from: f */
    public final boolean f31352f;

    public LocationSettingsStates(boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
        this.f31347a = z11;
        this.f31348b = z12;
        this.f31349c = z13;
        this.f31350d = z14;
        this.f31351e = z15;
        this.f31352f = z16;
    }

    /* renamed from: Q0 */
    public boolean m36660Q0() {
        return this.f31348b;
    }

    /* renamed from: d0 */
    public boolean m36661d0() {
        return this.f31347a;
    }

    /* renamed from: i */
    public boolean m36662i() {
        return this.f31352f;
    }

    /* renamed from: k */
    public boolean m36663k() {
        return this.f31349c;
    }

    /* renamed from: t */
    public boolean m36664t() {
        return this.f31350d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, m36661d0());
        AbstractC14106a.m49834c(parcel, 2, m36660Q0());
        AbstractC14106a.m49834c(parcel, 3, m36663k());
        AbstractC14106a.m49834c(parcel, 4, m36664t());
        AbstractC14106a.m49834c(parcel, 5, m36665x0());
        AbstractC14106a.m49834c(parcel, 6, m36662i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m36665x0() {
        return this.f31351e;
    }
}
