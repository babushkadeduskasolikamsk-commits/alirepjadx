package io.appmetrica.analytics.impl;

import android.location.Location;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.AppMetricaConfig;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.D7 */
/* loaded from: classes6.dex */
public final class C15567D7 implements InterfaceC16580sc {

    /* renamed from: a */
    public Location f45988a;

    /* renamed from: b */
    public Boolean f45989b;

    /* renamed from: c */
    public Boolean f45990c;

    /* renamed from: d */
    public final LinkedHashMap f45991d = new LinkedHashMap();

    /* renamed from: e */
    public final LinkedHashMap f45992e = new LinkedHashMap();

    /* renamed from: f */
    public boolean f45993f;

    /* renamed from: g */
    public String f45994g;

    /* renamed from: h */
    public boolean f45995h;

    /* renamed from: i */
    public C15990Uh f45996i;

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53672a(boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        this.f45989b = boolValueOf;
        C15990Uh c15990Uh = this.f45996i;
        if (c15990Uh != null) {
            Boolean bool = this.f45990c;
            if (AbstractC16391kn.m55072a(boolValueOf)) {
                c15990Uh.f46936a.f47799b.setLocationTracking(z11);
            }
            if (AbstractC16391kn.m55072a(bool)) {
                c15990Uh.f46936a.f47799b.setDataSendingEnabled(bool.booleanValue());
            }
            C15954T5 c15954t5M54247a = C15954T5.m54247a();
            C16025W4 c16025w4 = c15990Uh.f46936a;
            c15990Uh.m54322a(C15990Uh.m54321a(c15954t5M54247a, c16025w4), c16025w4, 1, null);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void clearAppEnvironment() {
        this.f45993f = true;
        this.f45991d.clear();
    }

    /* renamed from: i */
    public final Location m53731i() {
        return this.f45988a;
    }

    /* renamed from: j */
    public final Boolean m53732j() {
        return this.f45990c;
    }

    /* renamed from: k */
    public final Boolean m53733k() {
        return this.f45989b;
    }

    /* renamed from: l */
    public final boolean m53734l() {
        return this.f45993f;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void putAppEnvironmentValue(String str, String str2) {
        this.f45991d.put(str, str2);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void setDataSendingEnabled(boolean z11) {
        Boolean boolValueOf = Boolean.valueOf(z11);
        this.f45990c = boolValueOf;
        C15990Uh c15990Uh = this.f45996i;
        if (c15990Uh != null) {
            Boolean bool = this.f45989b;
            if (AbstractC16391kn.m55072a(bool)) {
                c15990Uh.f46936a.f47799b.setLocationTracking(bool.booleanValue());
            }
            if (AbstractC16391kn.m55072a(boolValueOf)) {
                c15990Uh.f46936a.f47799b.setDataSendingEnabled(z11);
            }
            C15954T5 c15954t5M54247a = C15954T5.m54247a();
            C16025W4 c16025w4 = c15990Uh.f46936a;
            c15990Uh.m54322a(C15990Uh.m54321a(c15954t5M54247a, c16025w4), c16025w4, 1, null);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    public final void setUserProfileID(@Nullable String str) {
        this.f45994g = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53664a(@Nullable Location location) {
        this.f45988a = location;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16580sc
    /* renamed from: a */
    public final void mo53670a(String str, String str2) {
        this.f45992e.put(str, str2);
    }

    /* renamed from: a */
    public final AppMetricaConfig m53729a(AppMetricaConfig appMetricaConfig) {
        if (this.f45995h) {
            return appMetricaConfig;
        }
        AppMetricaConfig.Builder builderNewConfigBuilder = AppMetricaConfig.newConfigBuilder(appMetricaConfig.apiKey);
        builderNewConfigBuilder.withDeviceType(appMetricaConfig.deviceType);
        builderNewConfigBuilder.withPreloadInfo(appMetricaConfig.preloadInfo);
        builderNewConfigBuilder.withLocation(appMetricaConfig.location);
        if (AbstractC16391kn.m55072a((Object) appMetricaConfig.appVersion)) {
            builderNewConfigBuilder.withAppVersion(appMetricaConfig.appVersion);
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.dispatchPeriodSeconds)) {
            builderNewConfigBuilder.withDispatchPeriodSeconds(appMetricaConfig.dispatchPeriodSeconds.intValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.appBuildNumber)) {
            builderNewConfigBuilder.withAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.maxReportsCount)) {
            builderNewConfigBuilder.withMaxReportsCount(appMetricaConfig.maxReportsCount.intValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.logs) && appMetricaConfig.logs.booleanValue()) {
            builderNewConfigBuilder.withLogs();
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.sessionTimeout)) {
            builderNewConfigBuilder.withSessionTimeout(appMetricaConfig.sessionTimeout.intValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.crashReporting)) {
            builderNewConfigBuilder.withCrashReporting(appMetricaConfig.crashReporting.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.nativeCrashReporting)) {
            builderNewConfigBuilder.withNativeCrashReporting(appMetricaConfig.nativeCrashReporting.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.locationTracking)) {
            builderNewConfigBuilder.withLocationTracking(appMetricaConfig.locationTracking.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.firstActivationAsUpdate)) {
            builderNewConfigBuilder.handleFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.dataSendingEnabled)) {
            builderNewConfigBuilder.withDataSendingEnabled(appMetricaConfig.dataSendingEnabled.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.anrMonitoring)) {
            builderNewConfigBuilder.withAnrMonitoring(appMetricaConfig.anrMonitoring.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.anrMonitoringTimeout)) {
            builderNewConfigBuilder.withAnrMonitoringTimeout(appMetricaConfig.anrMonitoringTimeout.intValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.maxReportsInDatabaseCount)) {
            builderNewConfigBuilder.withMaxReportsInDatabaseCount(appMetricaConfig.maxReportsInDatabaseCount.intValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.crashTransformer)) {
            builderNewConfigBuilder.withCrashTransformer(appMetricaConfig.crashTransformer);
        }
        if (AbstractC16391kn.m55072a((Object) appMetricaConfig.userProfileID)) {
            builderNewConfigBuilder.withUserProfileID(appMetricaConfig.userProfileID);
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.revenueAutoTrackingEnabled)) {
            builderNewConfigBuilder.withRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
        }
        if (AbstractC16391kn.m55072a(appMetricaConfig.appOpenTrackingEnabled)) {
            builderNewConfigBuilder.withAppOpenTrackingEnabled(appMetricaConfig.appOpenTrackingEnabled.booleanValue());
        }
        if (AbstractC16391kn.m55072a((Object) appMetricaConfig.customHosts)) {
            builderNewConfigBuilder.withCustomHosts(appMetricaConfig.customHosts);
        }
        LinkedHashMap linkedHashMap = this.f45991d;
        if (!AbstractC16391kn.m55075a((Map) linkedHashMap)) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                builderNewConfigBuilder.withAppEnvironmentValue((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map<String, String> map = appMetricaConfig.appEnvironment;
        if (!AbstractC16391kn.m55075a((Map) map)) {
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                builderNewConfigBuilder.withAppEnvironmentValue(entry2.getKey(), entry2.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = this.f45992e;
        if (!AbstractC16391kn.m55075a((Map) linkedHashMap2)) {
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                builderNewConfigBuilder.withErrorEnvironmentValue((String) entry3.getKey(), (String) entry3.getValue());
            }
        }
        Map<String, String> map2 = appMetricaConfig.errorEnvironment;
        if (!AbstractC16391kn.m55075a((Map) map2)) {
            for (Map.Entry<String, String> entry4 : map2.entrySet()) {
                builderNewConfigBuilder.withErrorEnvironmentValue(entry4.getKey(), entry4.getValue());
            }
        }
        Map<String, Object> map3 = appMetricaConfig.additionalConfig;
        if (!AbstractC16391kn.m55075a((Map) map3)) {
            for (Map.Entry<String, Object> entry5 : map3.entrySet()) {
                builderNewConfigBuilder.withAdditionalConfig(entry5.getKey(), entry5.getValue());
            }
        }
        Boolean bool = this.f45989b;
        if (appMetricaConfig.locationTracking == null && AbstractC16391kn.m55072a(bool)) {
            builderNewConfigBuilder.withLocationTracking(bool.booleanValue());
        }
        Location location = this.f45988a;
        if (appMetricaConfig.location == null && AbstractC16391kn.m55072a(location)) {
            builderNewConfigBuilder.withLocation(location);
        }
        Boolean bool2 = this.f45990c;
        if (appMetricaConfig.dataSendingEnabled == null && AbstractC16391kn.m55072a(bool2)) {
            builderNewConfigBuilder.withDataSendingEnabled(bool2.booleanValue());
        }
        if (!AbstractC16391kn.m55072a((Object) appMetricaConfig.userProfileID) && AbstractC16391kn.m55072a((Object) this.f45994g)) {
            builderNewConfigBuilder.withUserProfileID(this.f45994g);
        }
        this.f45995h = true;
        this.f45988a = null;
        this.f45989b = null;
        this.f45990c = null;
        this.f45991d.clear();
        this.f45992e.clear();
        this.f45993f = false;
        this.f45994g = null;
        return builderNewConfigBuilder.build();
    }

    /* renamed from: a */
    public final void m53730a(C15990Uh c15990Uh) {
        this.f45996i = c15990Uh;
    }
}
