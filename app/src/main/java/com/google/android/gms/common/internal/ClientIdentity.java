package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.C13927s;
import e00.AbstractC14106a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

@KeepForSdk
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class ClientIdentity extends AbstractSafeParcelable {

    @NonNull
    @KeepForSdk
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new C13927s();

    /* renamed from: a */
    public final int f28231a;

    /* renamed from: b */
    public final String f28232b;

    public ClientIdentity(int i11, String str) {
        this.f28231a = i11;
        this.f28232b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f28231a == this.f28231a && AbstractC13904k.m49313a(clientIdentity.f28232b, this.f28232b);
    }

    public final int hashCode() {
        return this.f28231a;
    }

    public final String toString() {
        int i11 = this.f28231a;
        int length = String.valueOf(i11).length();
        String str = this.f28232b;
        StringBuilder sb2 = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb2.append(i11);
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append(str);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28231a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, this.f28232b, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
