package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;
import q00.InterfaceC20340a;

/* renamed from: com.google.android.gms.internal.measurement.u1 */
/* loaded from: classes5.dex */
public interface InterfaceC9551u1 extends IInterface {
    void beginAdUnitExposure(String str, long j11);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j11);

    void endAdUnitExposure(String str, long j11);

    void generateEventId(InterfaceC9599x1 interfaceC9599x1);

    void getAppInstanceId(InterfaceC9599x1 interfaceC9599x1);

    void getCachedAppInstanceId(InterfaceC9599x1 interfaceC9599x1);

    void getConditionalUserProperties(String str, String str2, InterfaceC9599x1 interfaceC9599x1);

    void getCurrentScreenClass(InterfaceC9599x1 interfaceC9599x1);

    void getCurrentScreenName(InterfaceC9599x1 interfaceC9599x1);

    void getGmpAppId(InterfaceC9599x1 interfaceC9599x1);

    void getMaxUserProperties(String str, InterfaceC9599x1 interfaceC9599x1);

    void getSessionId(InterfaceC9599x1 interfaceC9599x1);

    void getTestFlag(InterfaceC9599x1 interfaceC9599x1, int i11);

    void getUserProperties(String str, String str2, boolean z11, InterfaceC9599x1 interfaceC9599x1);

    void initForTests(Map map);

    void initialize(InterfaceC20340a interfaceC20340a, zzdd zzddVar, long j11);

    void isDataCollectionEnabled(InterfaceC9599x1 interfaceC9599x1);

    void logEvent(String str, String str2, Bundle bundle, boolean z11, boolean z12, long j11);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC9599x1 interfaceC9599x1, long j11);

    void logHealthData(int i11, String str, InterfaceC20340a interfaceC20340a, InterfaceC20340a interfaceC20340a2, InterfaceC20340a interfaceC20340a3);

    void onActivityCreated(InterfaceC20340a interfaceC20340a, Bundle bundle, long j11);

    void onActivityCreatedByScionActivityInfo(zzdf zzdfVar, Bundle bundle, long j11);

    void onActivityDestroyed(InterfaceC20340a interfaceC20340a, long j11);

    void onActivityDestroyedByScionActivityInfo(zzdf zzdfVar, long j11);

    void onActivityPaused(InterfaceC20340a interfaceC20340a, long j11);

    void onActivityPausedByScionActivityInfo(zzdf zzdfVar, long j11);

    void onActivityResumed(InterfaceC20340a interfaceC20340a, long j11);

    void onActivityResumedByScionActivityInfo(zzdf zzdfVar, long j11);

    void onActivitySaveInstanceState(InterfaceC20340a interfaceC20340a, InterfaceC9599x1 interfaceC9599x1, long j11);

    void onActivitySaveInstanceStateByScionActivityInfo(zzdf zzdfVar, InterfaceC9599x1 interfaceC9599x1, long j11);

    void onActivityStarted(InterfaceC20340a interfaceC20340a, long j11);

    void onActivityStartedByScionActivityInfo(zzdf zzdfVar, long j11);

    void onActivityStopped(InterfaceC20340a interfaceC20340a, long j11);

    void onActivityStoppedByScionActivityInfo(zzdf zzdfVar, long j11);

    void performAction(Bundle bundle, InterfaceC9599x1 interfaceC9599x1, long j11);

    void registerOnMeasurementEventListener(InterfaceC9264d2 interfaceC9264d2);

    void resetAnalyticsData(long j11);

    void retrieveAndUploadBatches(InterfaceC9213a2 interfaceC9213a2);

    void setConditionalUserProperty(Bundle bundle, long j11);

    void setConsent(Bundle bundle, long j11);

    void setConsentThirdParty(Bundle bundle, long j11);

    void setCurrentScreen(InterfaceC20340a interfaceC20340a, String str, String str2, long j11);

    void setCurrentScreenByScionActivityInfo(zzdf zzdfVar, String str, String str2, long j11);

    void setDataCollectionEnabled(boolean z11);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC9264d2 interfaceC9264d2);

    void setInstanceIdProvider(InterfaceC9298f2 interfaceC9298f2);

    void setMeasurementEnabled(boolean z11, long j11);

    void setMinimumSessionDuration(long j11);

    void setSessionTimeoutDuration(long j11);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j11);

    void setUserProperty(String str, String str2, InterfaceC20340a interfaceC20340a, boolean z11, long j11);

    void unregisterOnMeasurementEventListener(InterfaceC9264d2 interfaceC9264d2);
}
