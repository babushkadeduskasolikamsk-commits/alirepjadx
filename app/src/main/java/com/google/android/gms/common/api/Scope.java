package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class Scope extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Scope> CREATOR = new C8921m();

    /* renamed from: a */
    public final int f28130a;

    /* renamed from: b */
    public final String f28131b;

    public Scope(int i11, String str) {
        AbstractC13910m.m49330g(str, "scopeUri must not be null or empty");
        this.f28130a = i11;
        this.f28131b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f28131b.equals(((Scope) obj).f28131b);
        }
        return false;
    }

    public int hashCode() {
        return this.f28131b.hashCode();
    }

    /* renamed from: i */
    public String m34006i() {
        return this.f28131b;
    }

    public String toString() {
        return this.f28131b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28130a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, m34006i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public Scope(String str) {
        this(1, str);
    }
}
