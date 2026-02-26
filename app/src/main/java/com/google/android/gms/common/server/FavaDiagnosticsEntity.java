package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import j00.C17379a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new C17379a();

    /* renamed from: a */
    public final int f28309a;

    /* renamed from: b */
    public final String f28310b;

    /* renamed from: c */
    public final int f28311c;

    public FavaDiagnosticsEntity(int i11, String str, int i12) {
        this.f28309a = i11;
        this.f28310b = str;
        this.f28311c = i12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28309a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, this.f28310b, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28311c);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
