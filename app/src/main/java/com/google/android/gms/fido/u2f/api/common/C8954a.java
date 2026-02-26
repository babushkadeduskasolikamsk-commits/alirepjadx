package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.fido.u2f.api.common.ChannelIdValue;

/* renamed from: com.google.android.gms.fido.u2f.api.common.a */
/* loaded from: classes5.dex */
public final class C8954a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        try {
            return ChannelIdValue.m34299d0(parcel.readInt());
        } catch (ChannelIdValue.UnsupportedChannelIdValueTypeException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i11) {
        return new ChannelIdValue.ChannelIdValueType[i11];
    }
}
