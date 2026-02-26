package com.google.android.gms.internal.auth;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzbb extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzbb> CREATOR = new C9015h();

    /* renamed from: a */
    public final int f28785a = 1;

    /* renamed from: b */
    public final String f28786b;

    /* renamed from: c */
    public final PendingIntent f28787c;

    public zzbb(int i11, String str, PendingIntent pendingIntent) {
        this.f28786b = (String) AbstractC13910m.m49335l(str);
        this.f28787c = (PendingIntent) AbstractC13910m.m49335l(pendingIntent);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28785a);
        AbstractC14106a.m49853v(parcel, 2, this.f28786b, false);
        AbstractC14106a.m49851t(parcel, 3, this.f28787c, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
