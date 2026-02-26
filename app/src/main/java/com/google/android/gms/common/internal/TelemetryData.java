package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13931u;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.List;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class TelemetryData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<TelemetryData> CREATOR = new C13931u();

    /* renamed from: a */
    public final int f28271a;

    /* renamed from: b */
    public List f28272b;

    public TelemetryData(int i11, List list) {
        this.f28271a = i11;
        this.f28272b = list;
    }

    /* renamed from: i */
    public final int m34111i() {
        return this.f28271a;
    }

    /* renamed from: k */
    public final List m34112k() {
        return this.f28272b;
    }

    /* renamed from: t */
    public final void m34113t(MethodInvocation methodInvocation) {
        if (this.f28272b == null) {
            this.f28272b = new ArrayList();
        }
        this.f28272b.add(methodInvocation);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28271a);
        AbstractC14106a.m49857z(parcel, 2, this.f28272b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
