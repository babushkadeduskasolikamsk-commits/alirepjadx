package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.InterfaceC8929b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.C13894g1;

@KeepForSdk
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public class GetServiceRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetServiceRequest> CREATOR = new C13894g1();

    /* renamed from: o */
    public static final Scope[] f28241o = new Scope[0];

    /* renamed from: p */
    public static final Feature[] f28242p = new Feature[0];

    /* renamed from: a */
    public final int f28243a;

    /* renamed from: b */
    public final int f28244b;

    /* renamed from: c */
    public final int f28245c;

    /* renamed from: d */
    public String f28246d;

    /* renamed from: e */
    public IBinder f28247e;

    /* renamed from: f */
    public Scope[] f28248f;

    /* renamed from: g */
    public Bundle f28249g;

    /* renamed from: h */
    public Account f28250h;

    /* renamed from: i */
    public Feature[] f28251i;

    /* renamed from: j */
    public Feature[] f28252j;

    /* renamed from: k */
    public final boolean f28253k;

    /* renamed from: l */
    public final int f28254l;

    /* renamed from: m */
    public boolean f28255m;

    /* renamed from: n */
    public final String f28256n;

    public GetServiceRequest(int i11, int i12, int i13, String str, IBinder iBinder, Scope[] scopeArr, Bundle bundle, Account account, Feature[] featureArr, Feature[] featureArr2, boolean z11, int i14, boolean z12, String str2) {
        scopeArr = scopeArr == null ? f28241o : scopeArr;
        bundle = bundle == null ? new Bundle() : bundle;
        featureArr = featureArr == null ? f28242p : featureArr;
        featureArr2 = featureArr2 == null ? f28242p : featureArr2;
        this.f28243a = i11;
        this.f28244b = i12;
        this.f28245c = i13;
        if ("com.google.android.gms".equals(str)) {
            this.f28246d = "com.google.android.gms";
        } else {
            this.f28246d = str;
        }
        if (i11 < 2) {
            this.f28250h = iBinder != null ? AbstractBinderC8928a.m34114C2(InterfaceC8929b.a.m34115B2(iBinder)) : null;
        } else {
            this.f28247e = iBinder;
            this.f28250h = account;
        }
        this.f28248f = scopeArr;
        this.f28249g = bundle;
        this.f28251i = featureArr;
        this.f28252j = featureArr2;
        this.f28253k = z11;
        this.f28254l = i14;
        this.f28255m = z12;
        this.f28256n = str2;
    }

    /* renamed from: i */
    public String m34106i() {
        return this.f28256n;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        C13894g1.m49291a(this, parcel, i11);
    }
}
