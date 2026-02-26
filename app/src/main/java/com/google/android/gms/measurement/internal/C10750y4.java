package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.internal.measurement.AbstractC9448o0;
import com.google.android.gms.internal.measurement.AbstractC9482q0;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.google.android.gms.measurement.internal.y4 */
/* loaded from: classes.dex */
public final class C10750y4 extends AbstractC9448o0 implements InterfaceC10383b5 {
    public C10750y4(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: B1 */
    public final void mo36718B1(zzpk zzpkVar, zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzpkVar);
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(2, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: J0 */
    public final String mo36719J0(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        Parcel parcelM35273u = m35273u(11, parcelM35270B2);
        String string = parcelM35273u.readString();
        parcelM35273u.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: J1 */
    public final void mo36720J1(zzr zzrVar, zzaf zzafVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        AbstractC9482q0.m35416c(parcelM35270B2, zzafVar);
        m35271C2(30, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: O */
    public final List mo36721O(String str, String str2, String str3) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(null);
        parcelM35270B2.writeString(str2);
        parcelM35270B2.writeString(str3);
        Parcel parcelM35273u = m35273u(17, parcelM35270B2);
        ArrayList arrayListCreateTypedArrayList = parcelM35273u.createTypedArrayList(zzah.CREATOR);
        parcelM35273u.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: T */
    public final void mo36723T(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(25, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: W1 */
    public final zzao mo36725W1(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        Parcel parcelM35273u = m35273u(21, parcelM35270B2);
        zzao zzaoVar = (zzao) AbstractC9482q0.m35415b(parcelM35273u, zzao.CREATOR);
        parcelM35273u.recycle();
        return zzaoVar;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: Y */
    public final void mo36726Y(zzbg zzbgVar, zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzbgVar);
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(1, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: Z */
    public final void mo36728Z(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(6, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: a2 */
    public final void mo36729a2(Bundle bundle, zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(19, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: b0 */
    public final void mo36730b0(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(26, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: d1 */
    public final void mo36731d1(long j11, String str, String str2, String str3) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeLong(j11);
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        parcelM35270B2.writeString(str3);
        m35271C2(10, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: e0 */
    public final byte[] mo36732e0(zzbg zzbgVar, String str) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzbgVar);
        parcelM35270B2.writeString(str);
        Parcel parcelM35273u = m35273u(9, parcelM35270B2);
        byte[] bArrCreateByteArray = parcelM35273u.createByteArray();
        parcelM35273u.recycle();
        return bArrCreateByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: e1 */
    public final void mo36733e1(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(18, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: i2 */
    public final void mo36735i2(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(4, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: j2 */
    public final void mo36736j2(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(27, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: l2 */
    public final List mo36737l2(String str, String str2, boolean z11, zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        ClassLoader classLoader = AbstractC9482q0.f29270a;
        parcelM35270B2.writeInt(z11 ? 1 : 0);
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        Parcel parcelM35273u = m35273u(14, parcelM35270B2);
        ArrayList arrayListCreateTypedArrayList = parcelM35273u.createTypedArrayList(zzpk.CREATOR);
        parcelM35273u.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: n */
    public final List mo36738n(String str, String str2, String str3, boolean z11) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(null);
        parcelM35270B2.writeString(str2);
        parcelM35270B2.writeString(str3);
        ClassLoader classLoader = AbstractC9482q0.f29270a;
        parcelM35270B2.writeInt(z11 ? 1 : 0);
        Parcel parcelM35273u = m35273u(15, parcelM35270B2);
        ArrayList arrayListCreateTypedArrayList = parcelM35273u.createTypedArrayList(zzpk.CREATOR);
        parcelM35273u.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: q */
    public final void mo36739q(zzah zzahVar, zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzahVar);
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(12, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: q2 */
    public final List mo36740q2(String str, String str2, zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        Parcel parcelM35273u = m35273u(16, parcelM35270B2);
        ArrayList arrayListCreateTypedArrayList = parcelM35273u.createTypedArrayList(zzah.CREATOR);
        parcelM35273u.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: t1 */
    public final void mo36741t1(zzr zzrVar, Bundle bundle, InterfaceC10431e5 interfaceC10431e5) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC10431e5);
        m35271C2(31, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: x2 */
    public final void mo36742x2(zzr zzrVar) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        m35271C2(20, parcelM35270B2);
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC10383b5
    /* renamed from: z0 */
    public final void mo36743z0(zzr zzrVar, zzon zzonVar, InterfaceC10479h5 interfaceC10479h5) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzrVar);
        AbstractC9482q0.m35416c(parcelM35270B2, zzonVar);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC10479h5);
        m35271C2(29, parcelM35270B2);
    }
}
