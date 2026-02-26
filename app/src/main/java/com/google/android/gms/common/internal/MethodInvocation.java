package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13890f0;
import e00.AbstractC14106a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new C13890f0();

    /* renamed from: a */
    public final int f28257a;

    /* renamed from: b */
    public final int f28258b;

    /* renamed from: c */
    public final int f28259c;

    /* renamed from: d */
    public final long f28260d;

    /* renamed from: e */
    public final long f28261e;

    /* renamed from: f */
    public final String f28262f;

    /* renamed from: g */
    public final String f28263g;

    /* renamed from: h */
    public final int f28264h;

    /* renamed from: i */
    public final int f28265i;

    public MethodInvocation(int i11, int i12, int i13, long j11, long j12, String str, String str2, int i14, int i15) {
        this.f28257a = i11;
        this.f28258b = i12;
        this.f28259c = i13;
        this.f28260d = j11;
        this.f28261e = j12;
        this.f28262f = str;
        this.f28263g = str2;
        this.f28264h = i14;
        this.f28265i = i15;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28257a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49844m(parcel, 2, this.f28258b);
        AbstractC14106a.m49844m(parcel, 3, this.f28259c);
        AbstractC14106a.m49848q(parcel, 4, this.f28260d);
        AbstractC14106a.m49848q(parcel, 5, this.f28261e);
        AbstractC14106a.m49853v(parcel, 6, this.f28262f, false);
        AbstractC14106a.m49853v(parcel, 7, this.f28263g, false);
        AbstractC14106a.m49844m(parcel, 8, this.f28264h);
        AbstractC14106a.m49844m(parcel, 9, this.f28265i);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
