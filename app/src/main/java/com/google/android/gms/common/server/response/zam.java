package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import e00.AbstractC14106a;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zam extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zam> CREATOR = new C8934b();

    /* renamed from: a */
    public final int f28341a;

    /* renamed from: b */
    public final String f28342b;

    /* renamed from: c */
    public final FastJsonResponse.Field f28343c;

    public zam(int i11, String str, FastJsonResponse.Field field) {
        this.f28341a = i11;
        this.f28342b = str;
        this.f28343c = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28341a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, this.f28342b, false);
        AbstractC14106a.m49851t(parcel, 3, this.f28343c, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zam(String str, FastJsonResponse.Field field) {
        this.f28341a = 1;
        this.f28342b = str;
        this.f28343c = field;
    }
}
