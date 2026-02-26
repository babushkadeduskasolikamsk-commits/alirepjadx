package com.aliexpress.framework.inject.traffic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import com.google.firebase.messaging.Constants;
import er.InterfaceC14288a;
import fr.C14536b;
import fr.InterfaceC14535a;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p317j0.InterfaceC17370c;
import p548r9.AbstractC20694c;

@Metadata(m57990d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\u0007\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0012H&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\rJ\u0017\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\tH&¢\u0006\u0004\b\u001f\u0010\nJ\u001f\u0010#\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020\"H&¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b&\u0010'J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001bH&¢\u0006\u0004\b(\u0010'J\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\tH'¢\u0006\u0004\b,\u0010\nJ\u001f\u0010.\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\tH'¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0006H&¢\u0006\u0004\b0\u0010\u0003J!\u00103\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\b\u00102\u001a\u0004\u0018\u000101H'¢\u0006\u0004\b3\u00104J!\u00105\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\b\u00102\u001a\u0004\u0018\u000101H'¢\u0006\u0004\b5\u00104J\u0017\u00107\u001a\u0002062\u0006\u0010\u0017\u001a\u00020\tH'¢\u0006\u0004\b7\u00108J/\u0010<\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u00010\t2\b\u0010:\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010;\u001a\u0004\u0018\u00010\tH&¢\u0006\u0004\b<\u0010=J\u0019\u0010#\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\tH'¢\u0006\u0004\b#\u0010\rJ\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\"H'¢\u0006\u0004\b#\u0010>J\u0017\u0010?\u001a\u0002062\u0006\u0010\u0017\u001a\u00020\tH'¢\u0006\u0004\b?\u00108J\u0017\u0010@\u001a\u00020\u00062\u0006\u00102\u001a\u000201H&¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\t2\u0006\u0010C\u001a\u00020\tH&¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u0002062\u0006\u0010\u0017\u001a\u00020\tH'¢\u0006\u0004\bF\u00108J\u001f\u0010G\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\"H'¢\u0006\u0004\bG\u0010>¨\u0006H"}, m57991d2 = {"Lcom/aliexpress/framework/inject/traffic/TrafficService;", "Lr9/c;", "<init>", "()V", "Ler/a;", "callback", "", "getAdId", "(Ler/a;)V", "", "()Ljava/lang/String;", "event", "trackEvent", "(Ljava/lang/String;)V", "Landroid/webkit/WebView;", "view", "getUA", "(Landroid/webkit/WebView;)Ljava/lang/String;", "Lj0/c;", "getUA2", "(Lj0/c;)Ljava/lang/String;", "Landroid/content/Context;", "context", "url", "trackAffUrl", "(Landroid/content/Context;Ljava/lang/String;)V", "setDeepLinkUrl", "Landroid/app/Activity;", "activity", "getActivityReferrer", "(Landroid/app/Activity;)Ljava/lang/String;", "getInstallReferrer", "Lfr/b;", "params", "Lfr/a;", "trafficRedirect", "(Lfr/b;Lfr/a;)V", "sourceUrl", "trackTrafficEnterHttpEvent", "(Ljava/lang/String;Landroid/app/Activity;)V", "trackTrafficEnterAliEvent", "", "getActivityNum", "()I", "getOutsideSrcApp", "shortUrl", "reportShortUrl", "(Landroid/app/Activity;Ljava/lang/String;)V", "trackActiveEvent", "Landroid/content/Intent;", "intent", "handleInitialIntent", "(Landroid/app/Activity;Landroid/content/Intent;)V", "handleActivityIntent", "", "isAffiliateHomeUrl", "(Ljava/lang/String;)Z", "sellerId", "productId", "sourceId", "trackStoreAndProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Lfr/a;)V", "mustHandleWithAffiliate", "handleCPSItemClick", "(Landroid/content/Intent;)V", Constants.ScionAnalytics.PARAM_CAMPAIGN, "creative", "trackInstallInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "shouldHandleAffiliateRedirect", "handleAffiliateRedirect", "ae-kernel_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class TrafficService extends AbstractC20694c {
    public static /* synthetic */ void trackStoreAndProduct$default(TrafficService trafficService, String str, String str2, String str3, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackStoreAndProduct");
        }
        if ((i11 & 4) != 0) {
            str3 = null;
        }
        trafficService.trackStoreAndProduct(str, str2, str3);
    }

    public abstract int getActivityNum();

    @NotNull
    public abstract String getActivityReferrer(@NotNull Activity activity);

    @NotNull
    public abstract String getAdId();

    public abstract void getAdId(@NotNull InterfaceC14288a callback);

    @NotNull
    public abstract String getInstallReferrer();

    @Deprecated(message = "Not used")
    @Nullable
    public abstract String getOutsideSrcApp();

    @NotNull
    public abstract String getUA(@Nullable WebView view);

    @NotNull
    public abstract String getUA2(@Nullable InterfaceC17370c view);

    @Deprecated(message = "Moved to ExternalUrlActivityCallbacks")
    public abstract void handleActivityIntent(@NotNull Activity activity, @Nullable Intent intent);

    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public abstract void handleAffiliateRedirect(@NotNull String url, @NotNull InterfaceC14535a callback);

    public abstract void handleCPSItemClick(@NotNull Intent intent);

    @Deprecated(message = "Moved to ExternalUrlActivityCallbacks")
    public abstract void handleInitialIntent(@NotNull Activity activity, @Nullable Intent intent);

    @Deprecated(message = "Not used")
    public abstract boolean isAffiliateHomeUrl(@NotNull String url);

    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public abstract boolean mustHandleWithAffiliate(@NotNull String url);

    @Deprecated(message = "Not used")
    public abstract void reportShortUrl(@NotNull Activity activity, @NotNull String shortUrl);

    public abstract void setDeepLinkUrl(@NotNull String url);

    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public abstract boolean shouldHandleAffiliateRedirect(@NotNull String url);

    public abstract void trackActiveEvent();

    public abstract void trackAffUrl(@NotNull Context context, @NotNull String url);

    public abstract void trackEvent(@NotNull String event);

    public abstract void trackInstallInfo(@NotNull String campaign, @NotNull String creative);

    public abstract void trackStoreAndProduct(@Nullable String sellerId, @Nullable String productId, @Nullable String sourceId);

    public abstract void trackTrafficEnterAliEvent(@NotNull String sourceUrl, @NotNull Activity activity);

    public abstract void trackTrafficEnterHttpEvent(@NotNull String sourceUrl, @NotNull Activity activity);

    public abstract void trafficRedirect(@NotNull C14536b params, @NotNull InterfaceC14535a callback);

    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public abstract void trafficRedirect(@Nullable String url);

    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public abstract void trafficRedirect(@NotNull String url, @NotNull InterfaceC14535a callback);
}
