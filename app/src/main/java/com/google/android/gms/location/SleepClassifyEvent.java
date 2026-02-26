package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.C3553n;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SleepClassifyEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SleepClassifyEvent> CREATOR = new C3553n();

    /* renamed from: a */
    public final int f31353a;

    /* renamed from: b */
    public final int f31354b;

    /* renamed from: c */
    public final int f31355c;

    /* renamed from: d */
    public final int f31356d;

    /* renamed from: e */
    public final int f31357e;

    /* renamed from: f */
    public final int f31358f;

    /* renamed from: g */
    public final int f31359g;

    /* renamed from: h */
    public final boolean f31360h;

    /* renamed from: i */
    public final int f31361i;

    public SleepClassifyEvent(int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z11, int i18) {
        this.f31353a = i11;
        this.f31354b = i12;
        this.f31355c = i13;
        this.f31356d = i14;
        this.f31357e = i15;
        this.f31358f = i16;
        this.f31359g = i17;
        this.f31360h = z11;
        this.f31361i = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SleepClassifyEvent)) {
            return false;
        }
        SleepClassifyEvent sleepClassifyEvent = (SleepClassifyEvent) obj;
        return this.f31353a == sleepClassifyEvent.f31353a && this.f31354b == sleepClassifyEvent.f31354b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f31353a), Integer.valueOf(this.f31354b));
    }

    /* renamed from: i */
    public int m36666i() {
        return this.f31354b;
    }

    /* renamed from: k */
    public int m36667k() {
        return this.f31356d;
    }

    /* renamed from: t */
    public int m36668t() {
        return this.f31355c;
    }

    public String toString() {
        return this.f31353a + " Conf:" + this.f31354b + " Motion:" + this.f31355c + " Light:" + this.f31356d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        AbstractC13910m.m49335l(parcel);
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f31353a);
        AbstractC14106a.m49844m(parcel, 2, m36666i());
        AbstractC14106a.m49844m(parcel, 3, m36668t());
        AbstractC14106a.m49844m(parcel, 4, m36667k());
        AbstractC14106a.m49844m(parcel, 5, this.f31357e);
        AbstractC14106a.m49844m(parcel, 6, this.f31358f);
        AbstractC14106a.m49844m(parcel, 7, this.f31359g);
        AbstractC14106a.m49834c(parcel, 8, this.f31360h);
        AbstractC14106a.m49844m(parcel, 9, this.f31361i);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
