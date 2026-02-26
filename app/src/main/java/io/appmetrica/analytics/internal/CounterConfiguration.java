package io.appmetrica.analytics.internal;

import android.content.ContentValues;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.aliexpress.module.share.service.ShareConstants;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.LocationUtils;
import io.appmetrica.analytics.impl.AbstractC16391kn;
import io.appmetrica.analytics.impl.EnumC15906R5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class CounterConfiguration implements Parcelable {
    public static final Parcelable.Creator<CounterConfiguration> CREATOR = new C16768b();
    public static final String ORIGINAL_CLASS_PATH = "io.appmetrica.analytics.internal.CounterConfiguration";

    /* renamed from: a */
    private final ContentValues f48946a;

    public /* synthetic */ CounterConfiguration(ContentValues contentValues, int i11) {
        this(contentValues);
    }

    /* renamed from: a */
    private void m55629a(String str) {
        if (AbstractC16391kn.m55072a((Object) str)) {
            setApiKey(str);
        }
    }

    /* renamed from: b */
    private void m55633b(String str) {
        if ("20799a27-fa80-4b36-b2db-0f8141f24180".equals(str)) {
            setReporterType(EnumC15906R5.f46765d);
        } else {
            setReporterType(EnumC15906R5.f46764c);
        }
    }

    /* renamed from: c */
    private void m55634c(AppMetricaConfig appMetricaConfig) {
        if (AbstractC16391kn.m55072a((Object) appMetricaConfig.deviceType)) {
            setDeviceType(appMetricaConfig.deviceType);
        }
    }

    /* renamed from: d */
    private void m55638d(Integer num) {
        if (AbstractC16391kn.m55072a(num)) {
            setSessionTimeout(num.intValue());
        }
    }

    /* renamed from: e */
    private void m55639e(AppMetricaConfig appMetricaConfig) {
        if (AbstractC16391kn.m55072a(appMetricaConfig.locationTracking)) {
            setLocationTracking(appMetricaConfig.locationTracking.booleanValue());
        }
    }

    /* renamed from: f */
    private void m55640f(AppMetricaConfig appMetricaConfig) {
        if (AbstractC16391kn.m55072a(appMetricaConfig.location)) {
            setManualLocation(appMetricaConfig.location);
        }
    }

    public static CounterConfiguration fromBundle(Bundle bundle) {
        CounterConfiguration counterConfiguration = null;
        if (bundle != null) {
            try {
                counterConfiguration = (CounterConfiguration) bundle.getParcelable("COUNTER_CFG_OBJ");
            } catch (Throwable unused) {
                return null;
            }
        }
        if (counterConfiguration == null) {
            counterConfiguration = new CounterConfiguration();
        }
        counterConfiguration.overlapByBundle(bundle);
        return counterConfiguration;
    }

    /* renamed from: g */
    private void m55641g(AppMetricaConfig appMetricaConfig) {
        if (AbstractC16391kn.m55072a(appMetricaConfig.revenueAutoTrackingEnabled)) {
            setRevenueAutoTrackingEnabled(appMetricaConfig.revenueAutoTrackingEnabled.booleanValue());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getApiKey() {
        return this.f48946a.getAsString("CFG_API_KEY");
    }

    public String getAppBuildNumber() {
        return this.f48946a.getAsString("CFG_APP_VERSION_CODE");
    }

    public String getAppVersion() {
        return this.f48946a.getAsString("CFG_APP_VERSION");
    }

    public Boolean getDataSendingEnabled() {
        return this.f48946a.getAsBoolean("CFG_DATA_SENDING_ENABLED");
    }

    @Nullable
    public String getDeviceType() {
        return this.f48946a.getAsString("CFG_DEVICE_SIZE_TYPE");
    }

    @Nullable
    public Integer getDispatchPeriod() {
        return this.f48946a.getAsInteger("CFG_DISPATCH_PERIOD");
    }

    public Location getManualLocation() {
        if (this.f48946a.containsKey("CFG_MANUAL_LOCATION")) {
            return LocationUtils.bytesToLocation(this.f48946a.getAsByteArray("CFG_MANUAL_LOCATION"));
        }
        return null;
    }

    @Nullable
    public Integer getMaxReportsCount() {
        return this.f48946a.getAsInteger("CFG_MAX_REPORTS_COUNT");
    }

    @Nullable
    public Integer getMaxReportsInDbCount() {
        return this.f48946a.getAsInteger("MAX_REPORTS_IN_DB_COUNT");
    }

    @Nullable
    public Boolean getReportNativeCrashesEnabled() {
        return this.f48946a.getAsBoolean("CFG_NATIVE_CRASHES_ENABLED");
    }

    @NonNull
    public EnumC15906R5 getReporterType() {
        EnumC15906R5 enumC15906R5;
        String asString = this.f48946a.getAsString("CFG_REPORTER_TYPE");
        EnumC15906R5[] enumC15906R5ArrValues = EnumC15906R5.values();
        int length = enumC15906R5ArrValues.length;
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                enumC15906R5 = null;
                break;
            }
            enumC15906R5 = enumC15906R5ArrValues[i11];
            if (Intrinsics.areEqual(enumC15906R5.f46771a, asString)) {
                break;
            }
            i11++;
        }
        return enumC15906R5 == null ? EnumC15906R5.f46763b : enumC15906R5;
    }

    @Nullable
    public Integer getSessionTimeout() {
        return this.f48946a.getAsInteger("CFG_SESSION_TIMEOUT");
    }

    public String getUuid() {
        return this.f48946a.getAsString("CFG_UUID");
    }

    @Nullable
    public Boolean isFirstActivationAsUpdate() {
        return this.f48946a.getAsBoolean("CFG_IS_FIRST_ACTIVATION_AS_UPDATE");
    }

    @Nullable
    public Boolean isLocationTrackingEnabled() {
        return this.f48946a.getAsBoolean("CFG_LOCATION_TRACKING");
    }

    @Nullable
    public Boolean isLogEnabled() {
        return this.f48946a.getAsBoolean("CFG_IS_LOG_ENABLED");
    }

    @Nullable
    public synchronized Boolean isRevenueAutoTrackingEnabled() {
        return this.f48946a.getAsBoolean("CFG_REVENUE_AUTO_TRACKING_ENABLED");
    }

    public synchronized void overlapByBundle(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        try {
            if (bundle.getInt("CFG_DISPATCH_PERIOD") != 0) {
                setDispatchPeriod(bundle.getInt("CFG_DISPATCH_PERIOD"));
            }
            if (bundle.getInt("CFG_SESSION_TIMEOUT") != 0) {
                setSessionTimeout(bundle.getInt("CFG_SESSION_TIMEOUT"));
            }
            if (bundle.getInt("CFG_MAX_REPORTS_COUNT") != 0) {
                setMaxReportsCount(bundle.getInt("CFG_MAX_REPORTS_COUNT"));
            }
            String string = bundle.getString("CFG_API_KEY");
            if (string != null && !ShareConstants.PARAMS_INVALID.equals(string)) {
                setApiKey(bundle.getString("CFG_API_KEY"));
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @VisibleForTesting
    public synchronized void setApiKey(String str) {
        this.f48946a.put("CFG_API_KEY", str);
    }

    public synchronized void setAppBuildNumber(int i11) {
        this.f48946a.put("CFG_APP_VERSION_CODE", String.valueOf(i11));
    }

    public final synchronized void setCustomAppVersion(String str) {
        this.f48946a.put("CFG_APP_VERSION", str);
    }

    public final synchronized void setDataSendingEnabled(boolean z11) {
        this.f48946a.put("CFG_DATA_SENDING_ENABLED", Boolean.valueOf(z11));
    }

    public final synchronized void setDeviceType(@Nullable String str) {
        ContentValues contentValues = this.f48946a;
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        contentValues.put("CFG_DEVICE_SIZE_TYPE", str);
    }

    @VisibleForTesting
    public synchronized void setDispatchPeriod(int i11) {
        this.f48946a.put("CFG_DISPATCH_PERIOD", Integer.valueOf(i11));
    }

    public final synchronized void setFirstActivationAsUpdate(boolean z11) {
        this.f48946a.put("CFG_IS_FIRST_ACTIVATION_AS_UPDATE", Boolean.valueOf(z11));
    }

    public synchronized void setLocationTracking(boolean z11) {
        this.f48946a.put("CFG_LOCATION_TRACKING", Boolean.valueOf(z11));
    }

    public synchronized void setLogEnabled(boolean z11) {
        this.f48946a.put("CFG_IS_LOG_ENABLED", Boolean.valueOf(z11));
    }

    public final synchronized void setManualLocation(@Nullable Location location) {
        this.f48946a.put("CFG_MANUAL_LOCATION", LocationUtils.locationToBytes(location));
    }

    @VisibleForTesting
    public synchronized void setMaxReportsCount(int i11) {
        ContentValues contentValues = this.f48946a;
        if (i11 <= 0) {
            i11 = Integer.MAX_VALUE;
        }
        contentValues.put("CFG_MAX_REPORTS_COUNT", Integer.valueOf(i11));
    }

    @VisibleForTesting
    public void setMaxReportsInDbCount(int i11) {
        this.f48946a.put("MAX_REPORTS_IN_DB_COUNT", Integer.valueOf(i11));
    }

    public synchronized void setReporterType(@NonNull EnumC15906R5 enumC15906R5) {
        this.f48946a.put("CFG_REPORTER_TYPE", enumC15906R5.f46771a);
    }

    public synchronized void setRevenueAutoTrackingEnabled(boolean z11) {
        this.f48946a.put("CFG_REVENUE_AUTO_TRACKING_ENABLED", Boolean.valueOf(z11));
    }

    @VisibleForTesting
    public synchronized void setSessionTimeout(int i11) {
        this.f48946a.put("CFG_SESSION_TIMEOUT", Integer.valueOf(i11));
    }

    public synchronized void setUuid(String str) {
        this.f48946a.put("CFG_UUID", str);
    }

    public synchronized void toBundle(Bundle bundle) {
        bundle.putParcelable("COUNTER_CFG_OBJ", this);
    }

    public synchronized String toString() {
        return "CounterConfiguration{mParamsMapping=" + this.f48946a + '}';
    }

    @Override // android.os.Parcelable
    public synchronized void writeToParcel(Parcel parcel, int i11) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("io.appmetrica.analytics.internal.CounterConfiguration.data", this.f48946a);
        parcel.writeBundle(bundle);
    }

    public CounterConfiguration(@NonNull CounterConfiguration counterConfiguration) {
        synchronized (counterConfiguration) {
            this.f48946a = new ContentValues(counterConfiguration.f48946a);
        }
    }

    /* renamed from: a */
    private void m55628a(Integer num) {
        if (AbstractC16391kn.m55072a(num)) {
            setDispatchPeriod(num.intValue());
        }
    }

    /* renamed from: c */
    private void m55636c(Integer num) {
        if (AbstractC16391kn.m55072a(num)) {
            this.f48946a.put("MAX_REPORTS_IN_DB_COUNT", num);
        }
    }

    /* renamed from: d */
    private void m55637d(AppMetricaConfig appMetricaConfig) {
        if (AbstractC16391kn.m55072a(appMetricaConfig.firstActivationAsUpdate)) {
            setFirstActivationAsUpdate(appMetricaConfig.firstActivationAsUpdate.booleanValue());
        }
    }

    /* renamed from: b */
    private void m55632b(Integer num) {
        if (AbstractC16391kn.m55072a(num)) {
            setMaxReportsCount(num.intValue());
        }
    }

    /* renamed from: a */
    private void m55626a(AppMetricaConfig appMetricaConfig) {
        if (AbstractC16391kn.m55072a(appMetricaConfig.appBuildNumber)) {
            setAppBuildNumber(appMetricaConfig.appBuildNumber.intValue());
        }
    }

    /* renamed from: c */
    private void m55635c(Boolean bool) {
        if (AbstractC16391kn.m55072a(bool)) {
            this.f48946a.put("CFG_NATIVE_CRASHES_ENABLED", bool);
        }
    }

    /* renamed from: b */
    private void m55631b(Boolean bool) {
        if (AbstractC16391kn.m55072a(bool)) {
            setLogEnabled(bool.booleanValue());
        }
    }

    public CounterConfiguration() {
        this.f48946a = new ContentValues();
    }

    /* renamed from: a */
    private void m55627a(Boolean bool) {
        if (AbstractC16391kn.m55072a(bool)) {
            setDataSendingEnabled(bool.booleanValue());
        }
    }

    /* renamed from: b */
    private void m55630b(AppMetricaConfig appMetricaConfig) {
        if (TextUtils.isEmpty(appMetricaConfig.appVersion)) {
            return;
        }
        setCustomAppVersion(appMetricaConfig.appVersion);
    }

    public CounterConfiguration(@NonNull String str) {
        this();
        synchronized (this) {
            setApiKey(str);
        }
    }

    public CounterConfiguration(AppMetricaConfig appMetricaConfig, @NonNull EnumC15906R5 enumC15906R5) {
        this();
        synchronized (this) {
            m55629a(appMetricaConfig.apiKey);
            m55638d(appMetricaConfig.sessionTimeout);
            m55640f(appMetricaConfig);
            m55639e(appMetricaConfig);
            m55634c(appMetricaConfig);
            m55628a(appMetricaConfig.dispatchPeriodSeconds);
            m55632b(appMetricaConfig.maxReportsCount);
            m55631b(appMetricaConfig.logs);
            m55630b(appMetricaConfig);
            m55626a(appMetricaConfig);
            m55637d(appMetricaConfig);
            m55627a(appMetricaConfig.dataSendingEnabled);
            m55636c(appMetricaConfig.maxReportsInDatabaseCount);
            m55635c(appMetricaConfig.nativeCrashReporting);
            m55641g(appMetricaConfig);
            setReporterType(enumC15906R5);
        }
    }

    public CounterConfiguration(@NonNull ReporterConfig reporterConfig) {
        this();
        synchronized (this) {
            m55629a(reporterConfig.apiKey);
            m55638d(reporterConfig.sessionTimeout);
            m55628a(reporterConfig.dispatchPeriodSeconds);
            m55632b(reporterConfig.maxReportsCount);
            m55631b(reporterConfig.logs);
            m55627a(reporterConfig.dataSendingEnabled);
            m55636c(reporterConfig.maxReportsInDatabaseCount);
            m55633b(reporterConfig.apiKey);
        }
    }

    private CounterConfiguration(ContentValues contentValues) {
        this.f48946a = contentValues;
    }
}
