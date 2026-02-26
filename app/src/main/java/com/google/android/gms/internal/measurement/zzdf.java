package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p315j$.util.Objects;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class zzdf extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdf> CREATOR = new C9332h2();

    /* renamed from: a */
    public final int f29499a;

    /* renamed from: b */
    public final String f29500b;

    /* renamed from: c */
    public final Intent f29501c;

    public zzdf(int i11, String str, Intent intent) {
        this.f29499a = i11;
        this.f29500b = str;
        this.f29501c = intent;
    }

    /* renamed from: i */
    public static zzdf m36251i(Activity activity) {
        return new zzdf(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdf)) {
            return false;
        }
        zzdf zzdfVar = (zzdf) obj;
        return this.f29499a == zzdfVar.f29499a && Objects.equals(this.f29500b, zzdfVar.f29500b) && Objects.equals(this.f29501c, zzdfVar.f29501c);
    }

    public final int hashCode() {
        return this.f29499a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f29499a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, this.f29500b, false);
        AbstractC14106a.m49851t(parcel, 3, this.f29501c, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
