package com.google.mlkit.vision.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import q50.C20370c;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class VisionImageMetadataParcel extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<VisionImageMetadataParcel> CREATOR = new C20370c();

    /* renamed from: a */
    public final int f37470a;

    /* renamed from: b */
    public final int f37471b;

    /* renamed from: c */
    public final long f37472c;

    /* renamed from: d */
    public final int f37473d;

    /* renamed from: e */
    public final int f37474e;

    public VisionImageMetadataParcel(int i11, int i12, int i13, long j11, int i14) {
        this.f37470a = i11;
        this.f37471b = i12;
        this.f37474e = i13;
        this.f37472c = j11;
        this.f37473d = i14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f37470a);
        AbstractC14106a.m49844m(parcel, 2, this.f37471b);
        AbstractC14106a.m49844m(parcel, 3, this.f37474e);
        AbstractC14106a.m49848q(parcel, 4, this.f37472c);
        AbstractC14106a.m49844m(parcel, 5, this.f37473d);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
