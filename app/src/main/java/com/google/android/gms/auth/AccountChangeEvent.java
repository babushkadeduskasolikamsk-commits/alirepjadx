package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import p501pz.C20304b;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new C20304b();

    /* renamed from: a */
    public final int f27868a;

    /* renamed from: b */
    public final long f27869b;

    /* renamed from: c */
    public final String f27870c;

    /* renamed from: d */
    public final int f27871d;

    /* renamed from: e */
    public final int f27872e;

    /* renamed from: f */
    public final String f27873f;

    public AccountChangeEvent(int i11, long j11, String str, int i12, int i13, String str2) {
        this.f27868a = i11;
        this.f27869b = j11;
        this.f27870c = (String) AbstractC13910m.m49335l(str);
        this.f27871d = i12;
        this.f27872e = i13;
        this.f27873f = str2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.f27868a == accountChangeEvent.f27868a && this.f27869b == accountChangeEvent.f27869b && AbstractC13904k.m49313a(this.f27870c, accountChangeEvent.f27870c) && this.f27871d == accountChangeEvent.f27871d && this.f27872e == accountChangeEvent.f27872e && AbstractC13904k.m49313a(this.f27873f, accountChangeEvent.f27873f);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f27868a), Long.valueOf(this.f27869b), this.f27870c, Integer.valueOf(this.f27871d), Integer.valueOf(this.f27872e), this.f27873f);
    }

    public String toString() {
        int i11 = this.f27871d;
        String str = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "UNKNOWN" : "RENAMED_TO" : "RENAMED_FROM" : "REMOVED" : "ADDED";
        return "AccountChangeEvent {accountName = " + this.f27870c + ", changeType = " + str + ", changeData = " + this.f27873f + ", eventIndex = " + this.f27872e + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27868a);
        AbstractC14106a.m49848q(parcel, 2, this.f27869b);
        AbstractC14106a.m49853v(parcel, 3, this.f27870c, false);
        AbstractC14106a.m49844m(parcel, 4, this.f27871d);
        AbstractC14106a.m49844m(parcel, 5, this.f27872e);
        AbstractC14106a.m49853v(parcel, 6, this.f27873f, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
