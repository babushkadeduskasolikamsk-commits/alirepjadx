package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p691vz.C22600b;

@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ProxyRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new C22600b();

    /* renamed from: g */
    public static final int f28022g = 0;

    /* renamed from: h */
    public static final int f28023h = 1;

    /* renamed from: i */
    public static final int f28024i = 2;

    /* renamed from: j */
    public static final int f28025j = 3;

    /* renamed from: k */
    public static final int f28026k = 4;

    /* renamed from: l */
    public static final int f28027l = 5;

    /* renamed from: m */
    public static final int f28028m = 6;

    /* renamed from: n */
    public static final int f28029n = 7;

    /* renamed from: o */
    public static final int f28030o = 7;

    /* renamed from: a */
    public final String f28031a;

    /* renamed from: b */
    public final int f28032b;

    /* renamed from: c */
    public final long f28033c;

    /* renamed from: d */
    public final byte[] f28034d;

    /* renamed from: e */
    public final int f28035e;

    /* renamed from: f */
    public Bundle f28036f;

    public ProxyRequest(int i11, String str, int i12, long j11, byte[] bArr, Bundle bundle) {
        this.f28035e = i11;
        this.f28031a = str;
        this.f28032b = i12;
        this.f28033c = j11;
        this.f28034d = bArr;
        this.f28036f = bundle;
    }

    public String toString() {
        return "ProxyRequest[ url: " + this.f28031a + ", method: " + this.f28032b + " ]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, this.f28031a, false);
        AbstractC14106a.m49844m(parcel, 2, this.f28032b);
        AbstractC14106a.m49848q(parcel, 3, this.f28033c);
        AbstractC14106a.m49837f(parcel, 4, this.f28034d, false);
        AbstractC14106a.m49836e(parcel, 5, this.f28036f, false);
        AbstractC14106a.m49844m(parcel, 1000, this.f28035e);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
