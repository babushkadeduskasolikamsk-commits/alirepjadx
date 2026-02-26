package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.List;
import p501pz.C20306d;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class AccountChangeEventsResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEventsResponse> CREATOR = new C20306d();

    /* renamed from: a */
    public final int f27878a;

    /* renamed from: b */
    public final List f27879b;

    public AccountChangeEventsResponse(int i11, List list) {
        this.f27878a = i11;
        this.f27879b = (List) AbstractC13910m.m49335l(list);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27878a);
        AbstractC14106a.m49857z(parcel, 2, this.f27879b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
