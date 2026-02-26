package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import java.util.Iterator;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class zzbe extends AbstractSafeParcelable implements Iterable<String> {
    public static final Parcelable.Creator<zzbe> CREATOR = new C10394c0();

    /* renamed from: a */
    public final Bundle f32551a;

    public zzbe(Bundle bundle) {
        this.f32551a = bundle;
    }

    /* renamed from: Q0 */
    public final Bundle m37704Q0() {
        return new Bundle(this.f32551a);
    }

    /* renamed from: Y0 */
    public final /* synthetic */ Bundle m37705Y0() {
        return this.f32551a;
    }

    /* renamed from: d0 */
    public final String m37706d0(String str) {
        return this.f32551a.getString(str);
    }

    /* renamed from: i */
    public final Object m37707i(String str) {
        return this.f32551a.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator<String> iterator() {
        return new C10378b0(this);
    }

    /* renamed from: k */
    public final Long m37708k(String str) {
        return Long.valueOf(this.f32551a.getLong(str));
    }

    /* renamed from: t */
    public final Double m37709t(String str) {
        return Double.valueOf(this.f32551a.getDouble("value"));
    }

    public final String toString() {
        return this.f32551a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49836e(parcel, 2, m37704Q0(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public final int m37710x0() {
        return this.f32551a.size();
    }
}
