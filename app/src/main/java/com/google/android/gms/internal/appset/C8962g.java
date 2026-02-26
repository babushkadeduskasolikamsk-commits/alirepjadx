package com.google.android.gms.internal.appset;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.appset.zza;

/* renamed from: com.google.android.gms.internal.appset.g */
/* loaded from: classes.dex */
public final class C8962g extends AbstractC8956a implements IInterface {
    public C8962g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.appset.internal.IAppSetService");
    }

    /* renamed from: C2 */
    public final void m34347C2(zza zzaVar, InterfaceC8961f interfaceC8961f) {
        Parcel parcelM34335u = m34335u();
        AbstractC8958c.m34338b(parcelM34335u, zzaVar);
        AbstractC8958c.m34339c(parcelM34335u, interfaceC8961f);
        m34334B2(1, parcelM34335u);
    }
}
