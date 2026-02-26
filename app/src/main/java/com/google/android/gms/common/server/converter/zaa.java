package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import e00.AbstractC14106a;
import k00.C17626a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zaa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zaa> CREATOR = new C17626a();

    /* renamed from: a */
    public final int f28315a;

    /* renamed from: b */
    public final StringToIntConverter f28316b;

    public zaa(int i11, StringToIntConverter stringToIntConverter) {
        this.f28315a = i11;
        this.f28316b = stringToIntConverter;
    }

    /* renamed from: i */
    public static zaa m34171i(FastJsonResponse.InterfaceC8932a interfaceC8932a) {
        if (interfaceC8932a instanceof StringToIntConverter) {
            return new zaa((StringToIntConverter) interfaceC8932a);
        }
        throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
    }

    /* renamed from: k */
    public final FastJsonResponse.InterfaceC8932a m34172k() {
        StringToIntConverter stringToIntConverter = this.f28316b;
        if (stringToIntConverter != null) {
            return stringToIntConverter;
        }
        throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28315a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49851t(parcel, 2, this.f28316b, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zaa(StringToIntConverter stringToIntConverter) {
        this.f28315a = 1;
        this.f28316b = stringToIntConverter;
    }
}
