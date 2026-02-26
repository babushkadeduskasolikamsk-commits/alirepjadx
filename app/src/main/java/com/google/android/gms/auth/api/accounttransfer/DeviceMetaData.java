package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p594rz.C21323e;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class DeviceMetaData extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DeviceMetaData> CREATOR = new C21323e();

    /* renamed from: a */
    public final int f27887a;

    /* renamed from: b */
    public boolean f27888b;

    /* renamed from: c */
    public long f27889c;

    /* renamed from: d */
    public final boolean f27890d;

    public DeviceMetaData(int i11, boolean z11, long j11, boolean z12) {
        this.f27887a = i11;
        this.f27888b = z11;
        this.f27889c = j11;
        this.f27890d = z12;
    }

    /* renamed from: i */
    public long m33838i() {
        return this.f27889c;
    }

    /* renamed from: k */
    public boolean m33839k() {
        return this.f27890d;
    }

    /* renamed from: t */
    public boolean m33840t() {
        return this.f27888b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27887a);
        AbstractC14106a.m49834c(parcel, 2, m33840t());
        AbstractC14106a.m49848q(parcel, 3, m33838i());
        AbstractC14106a.m49834c(parcel, 4, m33839k());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
