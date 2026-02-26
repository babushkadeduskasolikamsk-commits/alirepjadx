package io.appmetrica.analytics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.impl.AbstractC15485A0;
import io.appmetrica.analytics.impl.AbstractC16469o1;
import io.appmetrica.analytics.impl.C16444n1;
import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class AppMetrica {
    public static void activate(@NonNull Context context, @NonNull AppMetricaConfig appMetricaConfig) {
        AbstractC16469o1.f48250a.m55118a(context, appMetricaConfig);
    }

    public static void activateReporter(@NonNull Context context, @NonNull ReporterConfig reporterConfig) {
        AbstractC16469o1.f48250a.m55119a(context, reporterConfig);
    }

    public static void clearAppEnvironment() {
        AbstractC16469o1.f48250a.m55115a();
    }

    public static void enableActivityAutoTracking(@NonNull Application application) {
        AbstractC16469o1.f48250a.m55117a(application);
    }

    @Nullable
    public static String getDeviceId(@NonNull Context context) {
        return AbstractC16469o1.f48250a.m55139b();
    }

    public static int getLibraryApiLevel() {
        return 113;
    }

    @NonNull
    public static String getLibraryVersion() {
        return "6.3.0";
    }

    @NonNull
    public static AppMetricaPlugins getPluginExtension() {
        return AbstractC15485A0.f45854a;
    }

    @NonNull
    public static IReporter getReporter(@NonNull Context context, @NonNull String str) {
        return AbstractC16469o1.f48250a.m55113a(context, str);
    }

    @Nullable
    public static String getUuid(@NonNull Context context) {
        return AbstractC16469o1.f48250a.m55114a(context).f48947id;
    }

    @MainThread
    public static void initWebViewReporting(@NonNull WebView webView) {
        AbstractC16469o1.f48250a.m55123a(webView);
    }

    public static void pauseSession(@Nullable Activity activity) {
        AbstractC16469o1.f48250a.m55116a(activity);
    }

    public static void putAppEnvironmentValue(@NonNull String str, @Nullable String str2) {
        AbstractC16469o1.f48250a.m55133a(str, str2);
    }

    public static void putErrorEnvironmentValue(@NonNull String str, @Nullable String str2) {
        AbstractC16469o1.f48250a.m55142b(str, str2);
    }

    public static void registerAnrListener(@NonNull AnrListener anrListener) {
        AbstractC16469o1.f48250a.m55125a(anrListener);
    }

    public static void reportAdRevenue(@NonNull AdRevenue adRevenue) {
        AbstractC16469o1.f48250a.m55124a(adRevenue);
    }

    public static void reportAppOpen(@NonNull Activity activity) {
        AbstractC16469o1.f48250a.m55140b(activity);
    }

    public static void reportECommerce(@NonNull ECommerceEvent eCommerceEvent) {
        AbstractC16469o1.f48250a.m55130a(eCommerceEvent);
    }

    public static void reportError(@NonNull String str, @Nullable String str2) {
        AbstractC16469o1.f48250a.m55134a(str, str2, (Throwable) null);
    }

    public static void reportEvent(@NonNull String str) {
        AbstractC16469o1.f48250a.m55141b(str);
    }

    public static void reportExternalAttribution(@NonNull ExternalAttribution externalAttribution) {
        AbstractC16469o1.f48250a.m55128a(externalAttribution);
    }

    public static void reportReferralUrl(@NonNull String str) {
        AbstractC16469o1.f48250a.m55149d(str);
    }

    public static void reportRevenue(@NonNull Revenue revenue) {
        AbstractC16469o1.f48250a.m55129a(revenue);
    }

    public static void reportUnhandledException(@NonNull Throwable th2) {
        AbstractC16469o1.f48250a.m55137a(th2);
    }

    public static void reportUserProfile(@NonNull UserProfile userProfile) {
        AbstractC16469o1.f48250a.m55131a(userProfile);
    }

    public static void requestDeferredDeeplink(@NonNull DeferredDeeplinkListener deferredDeeplinkListener) {
        AbstractC16469o1.f48250a.m55126a(deferredDeeplinkListener);
    }

    public static void requestDeferredDeeplinkParameters(@NonNull DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        AbstractC16469o1.f48250a.m55127a(deferredDeeplinkParametersListener);
    }

    public static void requestStartupParams(@NonNull Context context, @NonNull StartupParamsCallback startupParamsCallback, @NonNull List<String> list) {
        C16444n1 c16444n1 = AbstractC16469o1.f48250a;
        if (list.isEmpty()) {
            list = Arrays.asList(StartupParamsCallback.APPMETRICA_UUID, StartupParamsCallback.APPMETRICA_DEVICE_ID, StartupParamsCallback.APPMETRICA_DEVICE_ID_HASH);
        }
        c16444n1.m55120a(context, startupParamsCallback, list);
    }

    public static void resumeSession(@Nullable Activity activity) {
        AbstractC16469o1.f48250a.m55145c(activity);
    }

    public static void sendEventsBuffer() {
        AbstractC16469o1.f48250a.m55148d();
    }

    public static void setDataSendingEnabled(boolean z11) {
        AbstractC16469o1.f48250a.m55138a(z11);
    }

    public static void setLocation(@Nullable Location location) {
        AbstractC16469o1.f48250a.m55122a(location);
    }

    public static void setLocationTracking(boolean z11) {
        AbstractC16469o1.f48250a.m55143b(z11);
    }

    public static void setUserProfileID(@Nullable String str) {
        AbstractC16469o1.f48250a.m55151e(str);
    }

    public static void reportAppOpen(@NonNull Intent intent) {
        AbstractC16469o1.f48250a.m55121a(intent);
    }

    public static void reportError(@NonNull String str, @Nullable String str2, @Nullable Throwable th2) {
        AbstractC16469o1.f48250a.m55134a(str, str2, th2);
    }

    public static void reportEvent(@NonNull String str, @Nullable String str2) {
        AbstractC16469o1.f48250a.m55147c(str, str2);
    }

    public static void reportAppOpen(@NonNull String str) {
        AbstractC16469o1.f48250a.m55132a(str);
    }

    public static void reportError(@NonNull String str, @Nullable Throwable th2) {
        AbstractC16469o1.f48250a.m55135a(str, th2);
    }

    public static void reportEvent(@NonNull String str, @Nullable Map<String, Object> map) {
        AbstractC16469o1.f48250a.m55136a(str, map);
    }
}
