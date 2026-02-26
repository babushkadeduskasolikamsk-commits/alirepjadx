package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.List;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzon extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzon> CREATOR = new C10615pd();

    /* renamed from: a */
    public final List f32566a;

    public zzon(List list) {
        this.f32566a = list;
    }

    /* renamed from: i */
    public static zzon m37711i(zzlr... zzlrVarArr) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Integer.valueOf(zzlrVarArr[0].zza()));
        return new zzon(arrayList);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        List list = this.f32566a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49846o(parcel, 1, list, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
