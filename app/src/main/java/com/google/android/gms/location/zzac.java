package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import c10.C3549l;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;

@ShowFirstParty
@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new C3549l();

    /* renamed from: a */
    public final int f31369a;

    /* renamed from: b */
    public final int f31370b;

    /* renamed from: c */
    public final long f31371c;

    /* renamed from: d */
    public final long f31372d;

    public zzac(int i11, int i12, long j11, long j12) {
        this.f31369a = i11;
        this.f31370b = i12;
        this.f31371c = j11;
        this.f31372d = j12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzac) {
            zzac zzacVar = (zzac) obj;
            if (this.f31369a == zzacVar.f31369a && this.f31370b == zzacVar.f31370b && this.f31371c == zzacVar.f31371c && this.f31372d == zzacVar.f31372d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31370b), Integer.valueOf(this.f31369a), Long.valueOf(this.f31372d), Long.valueOf(this.f31371c));
    }

    public final String toString() {
        return "NetworkLocationStatus: Wifi status: " + this.f31369a + " Cell status: " + this.f31370b + " elapsed time NS: " + this.f31372d + " system time ms: " + this.f31371c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f31369a);
        AbstractC14106a.m49844m(parcel, 2, this.f31370b);
        AbstractC14106a.m49848q(parcel, 3, this.f31371c);
        AbstractC14106a.m49848q(parcel, 4, this.f31372d);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
