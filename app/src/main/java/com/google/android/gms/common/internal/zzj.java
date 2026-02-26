package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13888e1;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzj> CREATOR = new C13888e1();

    /* renamed from: a */
    public Bundle f28287a;

    /* renamed from: b */
    public Feature[] f28288b;

    /* renamed from: c */
    public int f28289c;

    /* renamed from: d */
    public ConnectionTelemetryConfiguration f28290d;

    public zzj() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49836e(parcel, 1, this.f28287a, false);
        AbstractC14106a.m49856y(parcel, 2, this.f28288b, i11, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28289c);
        AbstractC14106a.m49851t(parcel, 4, this.f28290d, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzj(Bundle bundle, Feature[] featureArr, int i11, ConnectionTelemetryConfiguration connectionTelemetryConfiguration) {
        this.f28287a = bundle;
        this.f28288b = featureArr;
        this.f28289c = i11;
        this.f28290d = connectionTelemetryConfiguration;
    }
}
