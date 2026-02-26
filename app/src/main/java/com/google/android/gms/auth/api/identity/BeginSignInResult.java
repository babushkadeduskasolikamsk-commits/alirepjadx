package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import tz.C21956c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class BeginSignInResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInResult> CREATOR = new C21956c();

    /* renamed from: a */
    public final PendingIntent f27992a;

    public BeginSignInResult(PendingIntent pendingIntent) {
        this.f27992a = (PendingIntent) AbstractC13910m.m49335l(pendingIntent);
    }

    /* renamed from: i */
    public PendingIntent m33905i() {
        return this.f27992a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33905i(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
