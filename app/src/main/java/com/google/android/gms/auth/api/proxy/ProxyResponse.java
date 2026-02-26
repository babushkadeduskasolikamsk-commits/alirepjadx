package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import p691vz.C22601c;

@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new C22601c();

    /* renamed from: a */
    public final int f28037a;

    /* renamed from: b */
    public final PendingIntent f28038b;

    /* renamed from: c */
    public final int f28039c;

    /* renamed from: d */
    public final byte[] f28040d;

    /* renamed from: e */
    public final int f28041e;

    /* renamed from: f */
    public final Bundle f28042f;

    public ProxyResponse(int i11, int i12, PendingIntent pendingIntent, int i13, Bundle bundle, byte[] bArr) {
        this.f28041e = i11;
        this.f28037a = i12;
        this.f28039c = i13;
        this.f28042f = bundle;
        this.f28040d = bArr;
        this.f28038b = pendingIntent;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f28037a);
        AbstractC14106a.m49851t(parcel, 2, this.f28038b, i11, false);
        AbstractC14106a.m49844m(parcel, 3, this.f28039c);
        AbstractC14106a.m49836e(parcel, 4, this.f28042f, false);
        AbstractC14106a.m49837f(parcel, 5, this.f28040d, false);
        AbstractC14106a.m49844m(parcel, 1000, this.f28041e);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
