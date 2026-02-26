package io.appmetrica.analytics;

import android.location.Location;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.tao.log.TLogInitializer;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.impl.AbstractC16055Xa;
import io.appmetrica.analytics.impl.AbstractC16272g4;
import io.appmetrica.analytics.impl.AbstractC16391kn;
import io.appmetrica.analytics.impl.C15582Dm;
import io.appmetrica.analytics.impl.C16168c0;
import io.appmetrica.analytics.impl.C16598t5;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class AppMetricaConfig {

    @NonNull
    public final Map<String, Object> additionalConfig;

    @Nullable
    public final Boolean anrMonitoring;

    @Nullable
    public final Integer anrMonitoringTimeout;

    @NonNull
    public final String apiKey;

    @Nullable
    public final Integer appBuildNumber;

    @Nullable
    public final Map<String, String> appEnvironment;

    @Nullable
    public final Boolean appOpenTrackingEnabled;

    @Nullable
    public final String appVersion;

    @Nullable
    public final Boolean crashReporting;

    @Nullable
    public final ICrashTransformer crashTransformer;

    @Nullable
    public final List<String> customHosts;

    @Nullable
    public final Boolean dataSendingEnabled;

    @Nullable
    public final String deviceType;

    @Nullable
    public final Integer dispatchPeriodSeconds;

    @Nullable
    public final Map<String, String> errorEnvironment;

    @Nullable
    public final Boolean firstActivationAsUpdate;

    @Nullable
    public final Location location;

    @Nullable
    public final Boolean locationTracking;

    @Nullable
    public final Boolean logs;

    @Nullable
    public final Integer maxReportsCount;

    @Nullable
    public final Integer maxReportsInDatabaseCount;

    @Nullable
    public final Boolean nativeCrashReporting;

    @Nullable
    public final PreloadInfo preloadInfo;

    @Nullable
    public final Boolean revenueAutoTrackingEnabled;

    @Nullable
    public final Integer sessionTimeout;

    @Nullable
    public final Boolean sessionsAutoTrackingEnabled;

    @Nullable
    public final String userProfileID;

    public static class Builder {

        /* renamed from: C */
        private static final C15582Dm f45528C = new C15582Dm(new C16168c0());

        /* renamed from: A */
        private List f45529A;

        /* renamed from: B */
        private final HashMap f45530B;

        /* renamed from: a */
        private final C16598t5 f45531a;

        /* renamed from: b */
        private final String f45532b;

        /* renamed from: c */
        private String f45533c;

        /* renamed from: d */
        private Integer f45534d;

        /* renamed from: e */
        private Boolean f45535e;

        /* renamed from: f */
        private Boolean f45536f;

        /* renamed from: g */
        private Location f45537g;

        /* renamed from: h */
        private Boolean f45538h;

        /* renamed from: i */
        private Boolean f45539i;

        /* renamed from: j */
        private PreloadInfo f45540j;

        /* renamed from: k */
        private Boolean f45541k;

        /* renamed from: l */
        private Boolean f45542l;

        /* renamed from: m */
        private Integer f45543m;

        /* renamed from: n */
        private final LinkedHashMap f45544n;

        /* renamed from: o */
        private String f45545o;

        /* renamed from: p */
        private Boolean f45546p;

        /* renamed from: q */
        private Boolean f45547q;

        /* renamed from: r */
        private Boolean f45548r;

        /* renamed from: s */
        private String f45549s;

        /* renamed from: t */
        private Integer f45550t;

        /* renamed from: u */
        private Integer f45551u;

        /* renamed from: v */
        private Integer f45552v;

        /* renamed from: w */
        private final LinkedHashMap f45553w;

        /* renamed from: x */
        private ICrashTransformer f45554x;

        /* renamed from: y */
        private Boolean f45555y;

        /* renamed from: z */
        private Integer f45556z;

        public /* synthetic */ Builder(String str, int i11) {
            this(str);
        }

        @NonNull
        public AppMetricaConfig build() {
            return new AppMetricaConfig(this, 0);
        }

        @NonNull
        public Builder handleFirstActivationAsUpdate(boolean z11) {
            this.f45541k = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withAdditionalConfig(@NonNull String str, @Nullable Object obj) {
            this.f45530B.put(str, obj);
            return this;
        }

        @NonNull
        public Builder withAnrMonitoring(boolean z11) {
            this.f45555y = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withAnrMonitoringTimeout(int i11) {
            this.f45556z = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withAppBuildNumber(int i11) {
            if (i11 < 0) {
                throw new IllegalArgumentException(String.format(Locale.US, "Invalid %1$s. %1$s should be positive.", "App Build Number"));
            }
            this.f45550t = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
            this.f45553w.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withAppOpenTrackingEnabled(boolean z11) {
            this.f45548r = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withAppVersion(@Nullable String str) {
            this.f45533c = str;
            return this;
        }

        @NonNull
        public Builder withCrashReporting(boolean z11) {
            this.f45535e = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withCrashTransformer(@Nullable ICrashTransformer iCrashTransformer) {
            this.f45554x = iCrashTransformer;
            return this;
        }

        @NonNull
        public Builder withCustomHosts(@NonNull List<String> list) {
            this.f45529A = CollectionUtils.unmodifiableListCopy(list);
            return this;
        }

        @NonNull
        public Builder withDataSendingEnabled(boolean z11) {
            this.f45542l = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withDeviceType(@Nullable String str) {
            this.f45549s = str;
            return this;
        }

        @NonNull
        public Builder withDispatchPeriodSeconds(int i11) {
            this.f45551u = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
            this.f45544n.put(str, str2);
            return this;
        }

        @NonNull
        public Builder withLocation(@Nullable Location location) {
            this.f45537g = location;
            return this;
        }

        @NonNull
        public Builder withLocationTracking(boolean z11) {
            this.f45538h = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withLogs() {
            this.f45539i = Boolean.TRUE;
            return this;
        }

        @NonNull
        public Builder withMaxReportsCount(int i11) {
            this.f45552v = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withMaxReportsInDatabaseCount(int i11) {
            this.f45543m = Integer.valueOf(this.f45531a.m55423a(i11));
            return this;
        }

        @NonNull
        public Builder withNativeCrashReporting(boolean z11) {
            this.f45536f = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withPreloadInfo(@Nullable PreloadInfo preloadInfo) {
            this.f45540j = preloadInfo;
            return this;
        }

        @NonNull
        public Builder withRevenueAutoTrackingEnabled(boolean z11) {
            this.f45546p = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withSessionTimeout(int i11) {
            this.f45534d = Integer.valueOf(i11);
            return this;
        }

        @NonNull
        public Builder withSessionsAutoTrackingEnabled(boolean z11) {
            this.f45547q = Boolean.valueOf(z11);
            return this;
        }

        @NonNull
        public Builder withUserProfileID(@Nullable String str) {
            this.f45545o = str;
            return this;
        }

        private Builder(String str) {
            this.f45544n = new LinkedHashMap();
            this.f45553w = new LinkedHashMap();
            this.f45530B = new HashMap();
            f45528C.mo53754a(str);
            this.f45531a = new C16598t5(str);
            this.f45532b = str;
        }
    }

    public /* synthetic */ AppMetricaConfig(Builder builder, int i11) {
        this(builder);
    }

    public static AppMetricaConfig fromJson(String str) {
        HashMap mapM54439c;
        HashMap mapM54439c2;
        HashMap mapM54439c3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            Builder builderNewConfigBuilder = newConfigBuilder(jSONObject.getString("apikey"));
            if (jSONObject.has(Config.PROPERTY_APP_VERSION)) {
                builderNewConfigBuilder.withAppVersion(jSONObject.optString(Config.PROPERTY_APP_VERSION));
            }
            if (jSONObject.has("session_timeout")) {
                builderNewConfigBuilder.withSessionTimeout(jSONObject.getInt("session_timeout"));
            }
            builderNewConfigBuilder.withLocation(AbstractC16272g4.m54838a(jSONObject.optString("location")));
            builderNewConfigBuilder.withPreloadInfo(AbstractC16272g4.m54840b(jSONObject.optString("preload_info")));
            if (jSONObject.has(TLogInitializer.DEFAULT_DIR) && jSONObject.optBoolean(TLogInitializer.DEFAULT_DIR)) {
                builderNewConfigBuilder.withLogs();
            }
            if (jSONObject.has("crash_enabled")) {
                builderNewConfigBuilder.withCrashReporting(jSONObject.optBoolean("crash_enabled"));
            }
            if (jSONObject.has("crash_native_enabled")) {
                builderNewConfigBuilder.withNativeCrashReporting(jSONObject.optBoolean("crash_native_enabled"));
            }
            if (jSONObject.has("location_enabled")) {
                builderNewConfigBuilder.withLocationTracking(jSONObject.optBoolean("location_enabled"));
            }
            if (jSONObject.has("max_reports_in_db_count")) {
                builderNewConfigBuilder.withMaxReportsInDatabaseCount(jSONObject.optInt("max_reports_in_db_count"));
            }
            if (jSONObject.has("error_environment") && (mapM54439c3 = AbstractC16055Xa.m54439c(jSONObject.optString("error_environment"))) != null) {
                for (Map.Entry entry : mapM54439c3.entrySet()) {
                    builderNewConfigBuilder.withErrorEnvironmentValue((String) entry.getKey(), (String) entry.getValue());
                }
            }
            if (jSONObject.has("first_activation_as_update")) {
                builderNewConfigBuilder.handleFirstActivationAsUpdate(jSONObject.optBoolean("first_activation_as_update"));
            }
            if (jSONObject.has("data_sending_enabled")) {
                builderNewConfigBuilder.withDataSendingEnabled(jSONObject.optBoolean("data_sending_enabled"));
            }
            if (jSONObject.has("user_profile_id")) {
                builderNewConfigBuilder.withUserProfileID(jSONObject.optString("user_profile_id", null));
            }
            if (jSONObject.has("revenue_auto_tracking_enabled")) {
                builderNewConfigBuilder.withRevenueAutoTrackingEnabled(jSONObject.optBoolean("revenue_auto_tracking_enabled"));
            }
            if (jSONObject.has("sessions_auto_tracking_enabled")) {
                builderNewConfigBuilder.withSessionsAutoTrackingEnabled(jSONObject.optBoolean("sessions_auto_tracking_enabled"));
            }
            if (jSONObject.has("app_open_tracking_enabled")) {
                builderNewConfigBuilder.withAppOpenTrackingEnabled(jSONObject.optBoolean("app_open_tracking_enabled"));
            }
            if (jSONObject.has(CommonUrlParts.DEVICE_TYPE)) {
                builderNewConfigBuilder.withDeviceType(jSONObject.optString(CommonUrlParts.DEVICE_TYPE));
            }
            if (jSONObject.has(CommonUrlParts.APP_VERSION_CODE)) {
                builderNewConfigBuilder.withAppBuildNumber(jSONObject.optInt(CommonUrlParts.APP_VERSION_CODE));
            }
            if (jSONObject.has("dispatch_period_seconds")) {
                builderNewConfigBuilder.withDispatchPeriodSeconds(jSONObject.optInt("dispatch_period_seconds"));
            }
            if (jSONObject.has("max_reports_count")) {
                builderNewConfigBuilder.withMaxReportsCount(jSONObject.optInt("max_reports_count"));
            }
            if (jSONObject.has("app_environment") && (mapM54439c2 = AbstractC16055Xa.m54439c(jSONObject.optString("app_environment"))) != null) {
                for (Map.Entry entry2 : mapM54439c2.entrySet()) {
                    builderNewConfigBuilder.withAppEnvironmentValue((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
            if (jSONObject.has("anr_monitoring")) {
                builderNewConfigBuilder.withAnrMonitoring(jSONObject.optBoolean("anr_monitoring"));
            }
            if (jSONObject.has("anr_monitoring_timeout")) {
                builderNewConfigBuilder.withAnrMonitoringTimeout(jSONObject.optInt("anr_monitoring_timeout"));
            }
            if (jSONObject.has("customHosts")) {
                builderNewConfigBuilder.withCustomHosts(AbstractC16055Xa.m54432a(jSONObject.optJSONArray("customHosts")));
            }
            if (jSONObject.has("additional_config") && (mapM54439c = AbstractC16055Xa.m54439c(jSONObject.optString("additional_config"))) != null) {
                for (Map.Entry entry3 : mapM54439c.entrySet()) {
                    builderNewConfigBuilder.withAdditionalConfig((String) entry3.getKey(), entry3.getValue());
                }
            }
            return builderNewConfigBuilder.build();
        } catch (Throwable unused) {
            return null;
        }
    }

    @NonNull
    public static Builder newConfigBuilder(@NonNull String str) {
        return new Builder(str, 0);
    }

    public String toJson() {
        JSONObject jSONObject;
        String string;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        try {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("apikey", this.apiKey);
            jSONObject4.put(Config.PROPERTY_APP_VERSION, this.appVersion);
            jSONObject4.put("session_timeout", this.sessionTimeout);
            jSONObject4.put("location", AbstractC16272g4.m54839a(this.location));
            PreloadInfo preloadInfo = this.preloadInfo;
            JSONObject jSONObject5 = null;
            if (preloadInfo == null) {
                string = null;
            } else {
                try {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("trackid", preloadInfo.getTrackingId());
                    Map<String, String> additionalParams = preloadInfo.getAdditionalParams();
                    if (AbstractC16391kn.m55075a((Map) additionalParams)) {
                        jSONObject = null;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry<String, String> entry : additionalParams.entrySet()) {
                            String string2 = entry.getKey().toString();
                            if (string2 != null) {
                                linkedHashMap.put(string2, AbstractC16055Xa.m54428a((Object) entry.getValue()));
                            }
                        }
                        jSONObject = new JSONObject(linkedHashMap);
                    }
                    jSONObject6.put("params", jSONObject);
                    string = jSONObject6.toString();
                } catch (Throwable unused) {
                }
            }
            jSONObject4.put("preload_info", string);
            jSONObject4.put(TLogInitializer.DEFAULT_DIR, this.logs);
            jSONObject4.put("crash_enabled", this.crashReporting);
            jSONObject4.put("crash_native_enabled", this.nativeCrashReporting);
            jSONObject4.put("location_enabled", this.locationTracking);
            jSONObject4.put("max_reports_in_db_count", this.maxReportsInDatabaseCount);
            Map<String, String> map = this.errorEnvironment;
            if (AbstractC16391kn.m55075a((Map) map)) {
                jSONObject2 = null;
            } else {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    String string3 = entry2.getKey().toString();
                    if (string3 != null) {
                        linkedHashMap2.put(string3, AbstractC16055Xa.m54428a((Object) entry2.getValue()));
                    }
                }
                jSONObject2 = new JSONObject(linkedHashMap2);
            }
            jSONObject4.put("error_environment", jSONObject2);
            jSONObject4.put("first_activation_as_update", this.firstActivationAsUpdate);
            jSONObject4.put("data_sending_enabled", this.dataSendingEnabled);
            jSONObject4.put("user_profile_id", this.userProfileID);
            jSONObject4.put("revenue_auto_tracking_enabled", this.revenueAutoTrackingEnabled);
            jSONObject4.put("sessions_auto_tracking_enabled", this.sessionsAutoTrackingEnabled);
            jSONObject4.put("app_open_tracking_enabled", this.appOpenTrackingEnabled);
            jSONObject4.put(CommonUrlParts.DEVICE_TYPE, this.deviceType);
            jSONObject4.put(CommonUrlParts.APP_VERSION_CODE, this.appBuildNumber);
            jSONObject4.put("dispatch_period_seconds", this.dispatchPeriodSeconds);
            jSONObject4.put("max_reports_count", this.maxReportsCount);
            Map<String, String> map2 = this.appEnvironment;
            if (AbstractC16391kn.m55075a((Map) map2)) {
                jSONObject3 = null;
            } else {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry<String, String> entry3 : map2.entrySet()) {
                    String string4 = entry3.getKey().toString();
                    if (string4 != null) {
                        linkedHashMap3.put(string4, AbstractC16055Xa.m54428a((Object) entry3.getValue()));
                    }
                }
                jSONObject3 = new JSONObject(linkedHashMap3);
            }
            jSONObject4.put("app_environment", jSONObject3);
            jSONObject4.put("anr_monitoring", this.anrMonitoring);
            jSONObject4.put("anr_monitoring_timeout", this.anrMonitoringTimeout);
            List<String> list = this.customHosts;
            if (list != null) {
                jSONObject4.put("customHosts", AbstractC16055Xa.m54435a((List) list));
            }
            Map<String, Object> map3 = this.additionalConfig;
            if (!AbstractC16391kn.m55075a((Map) map3)) {
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry<String, Object> entry4 : map3.entrySet()) {
                    String string5 = entry4.getKey().toString();
                    if (string5 != null) {
                        linkedHashMap4.put(string5, AbstractC16055Xa.m54428a(entry4.getValue()));
                    }
                }
                jSONObject5 = new JSONObject(linkedHashMap4);
            }
            jSONObject4.put("additional_config", jSONObject5);
            return jSONObject4.toString();
        } catch (Throwable unused2) {
            return "";
        }
    }

    private AppMetricaConfig(Builder builder) {
        this.apiKey = builder.f45532b;
        this.appVersion = builder.f45533c;
        this.sessionTimeout = builder.f45534d;
        this.crashReporting = builder.f45535e;
        this.nativeCrashReporting = builder.f45536f;
        this.location = builder.f45537g;
        this.locationTracking = builder.f45538h;
        this.logs = builder.f45539i;
        this.preloadInfo = builder.f45540j;
        this.firstActivationAsUpdate = builder.f45541k;
        this.dataSendingEnabled = builder.f45542l;
        this.maxReportsInDatabaseCount = builder.f45543m;
        this.errorEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f45544n);
        this.userProfileID = builder.f45545o;
        this.revenueAutoTrackingEnabled = builder.f45546p;
        this.sessionsAutoTrackingEnabled = builder.f45547q;
        this.appOpenTrackingEnabled = builder.f45548r;
        this.deviceType = builder.f45549s;
        this.appBuildNumber = builder.f45550t;
        this.dispatchPeriodSeconds = builder.f45551u;
        this.maxReportsCount = builder.f45552v;
        this.appEnvironment = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f45553w);
        this.crashTransformer = builder.f45554x;
        this.anrMonitoring = builder.f45555y;
        this.anrMonitoringTimeout = builder.f45556z;
        this.customHosts = builder.f45529A;
        this.additionalConfig = CollectionUtils.unmodifiableSameOrderMapCopy(builder.f45530B);
    }

    public AppMetricaConfig(@NonNull AppMetricaConfig appMetricaConfig) {
        this.apiKey = appMetricaConfig.apiKey;
        this.appVersion = appMetricaConfig.appVersion;
        this.sessionTimeout = appMetricaConfig.sessionTimeout;
        this.crashReporting = appMetricaConfig.crashReporting;
        this.nativeCrashReporting = appMetricaConfig.nativeCrashReporting;
        this.location = appMetricaConfig.location;
        this.locationTracking = appMetricaConfig.locationTracking;
        this.logs = appMetricaConfig.logs;
        this.preloadInfo = appMetricaConfig.preloadInfo;
        this.firstActivationAsUpdate = appMetricaConfig.firstActivationAsUpdate;
        this.dataSendingEnabled = appMetricaConfig.dataSendingEnabled;
        this.maxReportsInDatabaseCount = appMetricaConfig.maxReportsInDatabaseCount;
        this.errorEnvironment = appMetricaConfig.errorEnvironment;
        this.userProfileID = appMetricaConfig.userProfileID;
        this.revenueAutoTrackingEnabled = appMetricaConfig.revenueAutoTrackingEnabled;
        this.sessionsAutoTrackingEnabled = appMetricaConfig.sessionsAutoTrackingEnabled;
        this.appOpenTrackingEnabled = appMetricaConfig.appOpenTrackingEnabled;
        this.deviceType = appMetricaConfig.deviceType;
        this.appBuildNumber = appMetricaConfig.appBuildNumber;
        this.dispatchPeriodSeconds = appMetricaConfig.dispatchPeriodSeconds;
        this.maxReportsCount = appMetricaConfig.maxReportsCount;
        this.appEnvironment = appMetricaConfig.appEnvironment;
        this.crashTransformer = appMetricaConfig.crashTransformer;
        this.anrMonitoring = appMetricaConfig.anrMonitoring;
        this.anrMonitoringTimeout = appMetricaConfig.anrMonitoringTimeout;
        this.customHosts = appMetricaConfig.customHosts;
        this.additionalConfig = appMetricaConfig.additionalConfig;
    }
}
