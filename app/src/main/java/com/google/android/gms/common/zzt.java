package com.google.android.gms.common;

import a00.AbstractBinderC0035u;
import a00.BinderC0036v;
import a00.C0012c0;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractBinderC13918o1;
import e00.AbstractC14106a;
import q00.BinderC20341b;
import q00.InterfaceC20340a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzt extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzt> CREATOR = new C0012c0();

    /* renamed from: a */
    public final String f28374a;

    /* renamed from: b */
    public final AbstractBinderC0035u f28375b;

    /* renamed from: c */
    public final boolean f28376c;

    /* renamed from: d */
    public final boolean f28377d;

    public zzt(String str, AbstractBinderC0035u abstractBinderC0035u, boolean z11, boolean z12) {
        this.f28374a = str;
        this.f28375b = abstractBinderC0035u;
        this.f28376c = z11;
        this.f28377d = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        String str = this.f28374a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, str, false);
        AbstractBinderC0035u abstractBinderC0035u = this.f28375b;
        if (abstractBinderC0035u == null) {
            abstractBinderC0035u = null;
        }
        AbstractC14106a.m49843l(parcel, 2, abstractBinderC0035u, false);
        AbstractC14106a.m49834c(parcel, 3, this.f28376c);
        AbstractC14106a.m49834c(parcel, 4, this.f28377d);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzt(String str, IBinder iBinder, boolean z11, boolean z12) {
        this.f28374a = str;
        BinderC0036v binderC0036v = null;
        if (iBinder != null) {
            try {
                InterfaceC20340a interfaceC20340aMo80d = AbstractBinderC13918o1.m49351B2(iBinder).mo80d();
                byte[] bArr = interfaceC20340aMo80d == null ? null : (byte[]) BinderC20341b.m65072C2(interfaceC20340aMo80d);
                if (bArr != null) {
                    binderC0036v = new BinderC0036v(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e11) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e11);
            }
        }
        this.f28375b = binderC0036v;
        this.f28376c = z11;
        this.f28377d = z12;
    }
}
