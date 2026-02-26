package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: com.google.android.gms.common.api.j */
/* loaded from: classes5.dex */
public final class C8918j implements Parcelable.Creator {

    /* renamed from: b */
    public static final C8918j f28201b = new C8918j(new C8919k());

    /* renamed from: a */
    public final Parcelable.Creator f28202a;

    public C8918j(Parcelable.Creator creator) {
        this.f28202a = creator;
    }

    /* renamed from: a */
    public static C8918j m34091a() {
        return f28201b;
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iDataPosition = parcel.dataPosition();
        if (parcel.readInt() == -204102970) {
            return C8919k.m34092a(parcel);
        }
        parcel.setDataPosition(iDataPosition - 4);
        return ApiMetadata.m33993i();
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i11) {
        return new ApiMetadata[i11];
    }
}
