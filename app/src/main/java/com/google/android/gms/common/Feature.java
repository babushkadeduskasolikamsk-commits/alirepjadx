package com.google.android.gms.common;

import a00.C0027m;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new C0027m();

    /* renamed from: a */
    public final String f28107a;

    /* renamed from: b */
    public final int f28108b;

    /* renamed from: c */
    public final long f28109c;

    public Feature(String str, int i11, long j11) {
        this.f28107a = str;
        this.f28108b = i11;
        this.f28109c = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (((getName() != null && getName().equals(feature.getName())) || (getName() == null && feature.getName() == null)) && m33990i() == feature.m33990i()) {
                return true;
            }
        }
        return false;
    }

    public String getName() {
        return this.f28107a;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(getName(), Long.valueOf(m33990i()));
    }

    /* renamed from: i */
    public long m33990i() {
        long j11 = this.f28109c;
        return j11 == -1 ? this.f28108b : j11;
    }

    public final String toString() {
        AbstractC13904k.a aVarM49315c = AbstractC13904k.m49315c(this);
        aVarM49315c.m49316a("name", getName());
        aVarM49315c.m49316a("version", Long.valueOf(m33990i()));
        return aVarM49315c.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, getName(), false);
        AbstractC14106a.m49844m(parcel, 2, this.f28108b);
        AbstractC14106a.m49848q(parcel, 3, m33990i());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public Feature(String str, long j11) {
        this.f28107a = str;
        this.f28109c = j11;
        this.f28108b = -1;
    }
}
