package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p763xz.C23055c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new C23055c();

    /* renamed from: a */
    public final int f28087a;

    /* renamed from: b */
    public int f28088b;

    /* renamed from: c */
    public Bundle f28089c;

    public GoogleSignInOptionsExtensionParcelable(int i11, int i12, Bundle bundle) {
        this.f28087a = i11;
        this.f28088b = i12;
        this.f28089c = bundle;
    }

    /* renamed from: i */
    public int m33968i() {
        return this.f28088b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28087a);
        AbstractC14106a.m49844m(parcel, 2, m33968i());
        AbstractC14106a.m49836e(parcel, 3, this.f28089c, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
