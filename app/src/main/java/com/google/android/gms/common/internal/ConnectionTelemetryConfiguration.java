package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13891f1;
import e00.AbstractC14106a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class ConnectionTelemetryConfiguration extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<ConnectionTelemetryConfiguration> CREATOR = new C13891f1();

    /* renamed from: a */
    public final RootTelemetryConfiguration f28233a;

    /* renamed from: b */
    public final boolean f28234b;

    /* renamed from: c */
    public final boolean f28235c;

    /* renamed from: d */
    public final int[] f28236d;

    /* renamed from: e */
    public final int f28237e;

    /* renamed from: f */
    public final int[] f28238f;

    public ConnectionTelemetryConfiguration(RootTelemetryConfiguration rootTelemetryConfiguration, boolean z11, boolean z12, int[] iArr, int i11, int[] iArr2) {
        this.f28233a = rootTelemetryConfiguration;
        this.f28234b = z11;
        this.f28235c = z12;
        this.f28236d = iArr;
        this.f28237e = i11;
        this.f28238f = iArr2;
    }

    /* renamed from: Q0 */
    public final RootTelemetryConfiguration m34100Q0() {
        return this.f28233a;
    }

    /* renamed from: d0 */
    public boolean m34101d0() {
        return this.f28234b;
    }

    /* renamed from: i */
    public int m34102i() {
        return this.f28237e;
    }

    /* renamed from: k */
    public int[] m34103k() {
        return this.f28236d;
    }

    /* renamed from: t */
    public int[] m34104t() {
        return this.f28238f;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, this.f28233a, i11, false);
        AbstractC14106a.m49834c(parcel, 2, m34101d0());
        AbstractC14106a.m49834c(parcel, 3, m34105x0());
        AbstractC14106a.m49845n(parcel, 4, m34103k(), false);
        AbstractC14106a.m49844m(parcel, 5, m34102i());
        AbstractC14106a.m49845n(parcel, 6, m34104t(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m34105x0() {
        return this.f28235c;
    }
}
