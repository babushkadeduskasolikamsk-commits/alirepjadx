package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.InterfaceC8914h;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import g10.C14685g;
import java.util.List;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zag extends AbstractSafeParcelable implements InterfaceC8914h {
    public static final Parcelable.Creator<zag> CREATOR = new C14685g();

    /* renamed from: a */
    public final List f32610a;

    /* renamed from: b */
    public final String f32611b;

    public zag(List list, String str) {
        this.f32610a = list;
        this.f32611b = str;
    }

    @Override // com.google.android.gms.common.api.InterfaceC8914h
    public final Status getStatus() {
        return this.f32611b != null ? Status.f28133f : Status.f28137j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        List list = this.f32610a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49855x(parcel, 1, list, false);
        AbstractC14106a.m49853v(parcel, 2, this.f32611b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
