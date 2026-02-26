package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import tz.C21962i;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SavePasswordResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordResult> CREATOR = new C21962i();

    /* renamed from: a */
    public final PendingIntent f28010a;

    public SavePasswordResult(PendingIntent pendingIntent) {
        this.f28010a = (PendingIntent) AbstractC13910m.m49335l(pendingIntent);
    }

    public boolean equals(Object obj) {
        if (obj instanceof SavePasswordResult) {
            return AbstractC13904k.m49313a(this.f28010a, ((SavePasswordResult) obj).f28010a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28010a);
    }

    /* renamed from: i */
    public PendingIntent m33916i() {
        return this.f28010a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33916i(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
