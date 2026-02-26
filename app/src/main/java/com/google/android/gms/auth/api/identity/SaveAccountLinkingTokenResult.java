package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import tz.C21960g;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SaveAccountLinkingTokenResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenResult> CREATOR = new C21960g();

    /* renamed from: a */
    public final PendingIntent f28006a;

    public SaveAccountLinkingTokenResult(PendingIntent pendingIntent) {
        this.f28006a = pendingIntent;
    }

    public boolean equals(Object obj) {
        if (obj instanceof SaveAccountLinkingTokenResult) {
            return AbstractC13904k.m49313a(this.f28006a, ((SaveAccountLinkingTokenResult) obj).f28006a);
        }
        return false;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28006a);
    }

    /* renamed from: i */
    public PendingIntent m33914i() {
        return this.f28006a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33914i(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
