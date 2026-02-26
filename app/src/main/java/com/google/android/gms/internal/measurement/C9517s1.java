package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import q00.InterfaceC20340a;

/* renamed from: com.google.android.gms.internal.measurement.s1 */
/* loaded from: classes.dex */
public final class C9517s1 extends AbstractC9448o0 implements InterfaceC9551u1 {
    public C9517s1(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void beginAdUnitExposure(String str, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeLong(j11);
        m35271C2(23, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        m35271C2(9, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void endAdUnitExposure(String str, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeLong(j11);
        m35271C2(24, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void generateEventId(InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(22, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getAppInstanceId(InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(20, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getCachedAppInstanceId(InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(19, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getConditionalUserProperties(String str, String str2, InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(10, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getCurrentScreenClass(InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(17, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getCurrentScreenName(InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(16, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getGmpAppId(InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(21, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getMaxUserProperties(String str, InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(6, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void getUserProperties(String str, String str2, boolean z11, InterfaceC9599x1 interfaceC9599x1) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        ClassLoader classLoader = AbstractC9482q0.f29270a;
        parcelM35270B2.writeInt(z11 ? 1 : 0);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        m35271C2(5, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void initialize(InterfaceC20340a interfaceC20340a, zzdd zzddVar, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC20340a);
        AbstractC9482q0.m35416c(parcelM35270B2, zzddVar);
        parcelM35270B2.writeLong(j11);
        m35271C2(1, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void logEvent(String str, String str2, Bundle bundle, boolean z11, boolean z12, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        parcelM35270B2.writeInt(z11 ? 1 : 0);
        parcelM35270B2.writeInt(z12 ? 1 : 0);
        parcelM35270B2.writeLong(j11);
        m35271C2(2, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void logHealthData(int i11, String str, InterfaceC20340a interfaceC20340a, InterfaceC20340a interfaceC20340a2, InterfaceC20340a interfaceC20340a3) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeInt(5);
        parcelM35270B2.writeString(str);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC20340a);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC20340a2);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC20340a3);
        m35271C2(33, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivityCreatedByScionActivityInfo(zzdf zzdfVar, Bundle bundle, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        parcelM35270B2.writeLong(j11);
        m35271C2(53, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivityDestroyedByScionActivityInfo(zzdf zzdfVar, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        parcelM35270B2.writeLong(j11);
        m35271C2(54, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivityPausedByScionActivityInfo(zzdf zzdfVar, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        parcelM35270B2.writeLong(j11);
        m35271C2(55, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivityResumedByScionActivityInfo(zzdf zzdfVar, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        parcelM35270B2.writeLong(j11);
        m35271C2(56, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivitySaveInstanceStateByScionActivityInfo(zzdf zzdfVar, InterfaceC9599x1 interfaceC9599x1, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9599x1);
        parcelM35270B2.writeLong(j11);
        m35271C2(57, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivityStartedByScionActivityInfo(zzdf zzdfVar, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        parcelM35270B2.writeLong(j11);
        m35271C2(51, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void onActivityStoppedByScionActivityInfo(zzdf zzdfVar, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        parcelM35270B2.writeLong(j11);
        m35271C2(52, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void registerOnMeasurementEventListener(InterfaceC9264d2 interfaceC9264d2) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9264d2);
        m35271C2(35, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void retrieveAndUploadBatches(InterfaceC9213a2 interfaceC9213a2) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC9213a2);
        m35271C2(58, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void setConditionalUserProperty(Bundle bundle, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, bundle);
        parcelM35270B2.writeLong(j11);
        m35271C2(8, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void setCurrentScreenByScionActivityInfo(zzdf zzdfVar, String str, String str2, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, zzdfVar);
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        parcelM35270B2.writeLong(j11);
        m35271C2(50, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void setDataCollectionEnabled(boolean z11) {
        Parcel parcelM35270B2 = m35270B2();
        ClassLoader classLoader = AbstractC9482q0.f29270a;
        parcelM35270B2.writeInt(z11 ? 1 : 0);
        m35271C2(39, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void setSgtmDebugInfo(Intent intent) {
        Parcel parcelM35270B2 = m35270B2();
        AbstractC9482q0.m35416c(parcelM35270B2, intent);
        m35271C2(48, parcelM35270B2);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9551u1
    public final void setUserProperty(String str, String str2, InterfaceC20340a interfaceC20340a, boolean z11, long j11) {
        Parcel parcelM35270B2 = m35270B2();
        parcelM35270B2.writeString(str);
        parcelM35270B2.writeString(str2);
        AbstractC9482q0.m35417d(parcelM35270B2, interfaceC20340a);
        parcelM35270B2.writeInt(z11 ? 1 : 0);
        parcelM35270B2.writeLong(j11);
        m35271C2(4, parcelM35270B2);
    }
}
