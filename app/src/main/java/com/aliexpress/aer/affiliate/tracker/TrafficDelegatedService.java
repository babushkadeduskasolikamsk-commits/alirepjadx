package com.aliexpress.aer.affiliate.tracker;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.webkit.WebView;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.affiliate.tracker.TrafficDelegatedService;
import com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4616a;
import com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4618c;
import com.aliexpress.aer.affiliate.tracker.repository.TrafficRedirectProcessor;
import com.aliexpress.aer.affiliate.tracker.repository.pojo.TrafficRedirectResponse;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.traffic.AbstractC8109e;
import com.aliexpress.module.traffic.C8110f;
import com.aliexpress.module.traffic.C8123s;
import com.aliexpress.module.traffic.service.ITrafficService;
import com.aliexpress.module.traffic.service.constants.TrafficConstants;
import com.aliexpress.module.traffic.service.constants.TrafficTrackEventId;
import com.aliexpress.service.nav.Nav;
import com.google.firebase.messaging.Constants;
import com.p125uc.webview.export.extension.UCCore;
import dk.C14059a;
import er.InterfaceC14288a;
import fr.C14536b;
import fr.InterfaceC14535a;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.C18527z0;
import np.C19493a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p266hd.C15100b;
import p266hd.C15101c;
import p266hd.C15103e;
import p317j0.InterfaceC17370c;
import p548r9.AbstractC20694c;
import s30.C21415i;

@Metadata(m57990d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010!\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010\u001bJ\u0017\u0010'\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0019J\u001f\u0010,\u001a\u00020\t2\u0006\u0010+\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010,\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b,\u0010\u001bJ\u001f\u0010,\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\b,\u0010\u000bJ\u001f\u0010.\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010/J\u000f\u00102\u001a\u000201H\u0016¢\u0006\u0004\b2\u00103J\u0011\u00104\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\b4\u0010\u0019J\u001f\u00106\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u00105\u001a\u00020\u0005H\u0017¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\tH\u0016¢\u0006\u0004\b8\u0010\u0004J!\u0010;\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010:\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010:\u001a\u0004\u0018\u000109H\u0017¢\u0006\u0004\b=\u0010<J\u0017\u0010?\u001a\u00020>2\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b?\u0010@J-\u0010D\u001a\u00020\t2\b\u0010A\u001a\u0004\u0018\u00010\u00052\b\u0010B\u001a\u0004\u0018\u00010\u00052\b\u0010C\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005H\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020>2\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\bJ\u0010@J\u0017\u0010K\u001a\u00020\t2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020>2\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\bM\u0010@J\u001f\u0010N\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0017¢\u0006\u0004\bN\u0010\u000bR#\u0010U\u001a\n P*\u0004\u0018\u00010O0O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR \u0010X\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020W0V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u001b\u0010^\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010R\u001a\u0004\b\\\u0010]¨\u0006_"}, m57991d2 = {"Lcom/aliexpress/aer/affiliate/tracker/TrafficDelegatedService;", "Lcom/aliexpress/framework/inject/traffic/TrafficService;", "", "<init>", "()V", "", "url", "Lfr/a;", "callback", "", "handleTrafficRedirect", "(Ljava/lang/String;Lfr/a;)V", "event", "sourceUrl", "Landroid/app/Activity;", "activity", "trackTrafficEnterEvent", "(Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;)V", "Landroid/app/Application;", "context", UCCore.LEGACY_EVENT_INIT, "(Landroid/app/Application;)V", "Ler/a;", "getAdId", "(Ler/a;)V", "()Ljava/lang/String;", "trackEvent", "(Ljava/lang/String;)V", "Landroid/webkit/WebView;", "view", "getUA", "(Landroid/webkit/WebView;)Ljava/lang/String;", "Lj0/c;", "getUA2", "(Lj0/c;)Ljava/lang/String;", "Landroid/content/Context;", "trackAffUrl", "(Landroid/content/Context;Ljava/lang/String;)V", "setDeepLinkUrl", "getActivityReferrer", "(Landroid/app/Activity;)Ljava/lang/String;", "getInstallReferrer", "Lfr/b;", "params", "trafficRedirect", "(Lfr/b;Lfr/a;)V", "trackTrafficEnterAliEvent", "(Ljava/lang/String;Landroid/app/Activity;)V", "trackTrafficEnterHttpEvent", "", "getActivityNum", "()I", "getOutsideSrcApp", "shortUrl", "reportShortUrl", "(Landroid/app/Activity;Ljava/lang/String;)V", "trackActiveEvent", "Landroid/content/Intent;", "intent", "handleInitialIntent", "(Landroid/app/Activity;Landroid/content/Intent;)V", "handleActivityIntent", "", "isAffiliateHomeUrl", "(Ljava/lang/String;)Z", "sellerId", "productId", "sourceId", "trackStoreAndProduct", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", Constants.ScionAnalytics.PARAM_CAMPAIGN, "creative", "trackInstallInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "mustHandleWithAffiliate", "handleCPSItemClick", "(Landroid/content/Intent;)V", "shouldHandleAffiliateRedirect", "handleAffiliateRedirect", "Lcom/aliexpress/module/traffic/service/ITrafficService;", "kotlin.jvm.PlatformType", "delegate$delegate", "Lkotlin/Lazy;", "getDelegate", "()Lcom/aliexpress/module/traffic/service/ITrafficService;", "delegate", "", "Lhd/e;", "legacyHandlersCache", "Ljava/util/Map;", "Lcom/aliexpress/aer/affiliate/tracker/repository/TrafficRedirectProcessor;", "redirectProcessor$delegate", "getRedirectProcessor", "()Lcom/aliexpress/aer/affiliate/tracker/repository/TrafficRedirectProcessor;", "redirectProcessor", "module-affiliate-tracker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class TrafficDelegatedService extends TrafficService {

    /* renamed from: delegate$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy delegate = LazyKt.lazy(new Function0() { // from class: id.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrafficDelegatedService.delegate_delegate$lambda$0();
        }
    });

    @NotNull
    private final Map<Integer, C15103e> legacyHandlersCache = new LinkedHashMap();

    /* renamed from: redirectProcessor$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy redirectProcessor = LazyKt.lazy(new Function0() { // from class: id.d
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TrafficDelegatedService.redirectProcessor_delegate$lambda$1();
        }
    });

    /* renamed from: com.aliexpress.aer.affiliate.tracker.TrafficDelegatedService$a */
    public static final class C4607a implements InterfaceC4618c {
        @Override // com.aliexpress.aer.affiliate.tracker.repository.InterfaceC4618c
        /* renamed from: a */
        public void mo19311a(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            C21415i.m68740b().m68743e(throwable);
        }
    }

    /* renamed from: com.aliexpress.aer.affiliate.tracker.TrafficDelegatedService$b */
    /* loaded from: classes4.dex */
    public static final class C4608b implements InterfaceC14535a {

        /* renamed from: a */
        public final WeakReference f16774a;

        /* renamed from: b */
        public final /* synthetic */ TrafficDelegatedService f16775b;

        /* renamed from: c */
        public final /* synthetic */ C14536b f16776c;

        public C4608b(InterfaceC14535a interfaceC14535a, TrafficDelegatedService trafficDelegatedService, C14536b c14536b) {
            this.f16775b = trafficDelegatedService;
            this.f16776c = c14536b;
            this.f16774a = new WeakReference(interfaceC14535a);
        }

        @Override // fr.InterfaceC14535a
        /* renamed from: a */
        public void mo19312a(String uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f16775b.legacyHandlersCache.remove(Integer.valueOf(this.f16776c.m51099b()));
            InterfaceC14535a interfaceC14535a = (InterfaceC14535a) this.f16774a.get();
            if (interfaceC14535a != null) {
                interfaceC14535a.mo19312a(uri);
            }
        }

        @Override // fr.InterfaceC14535a
        public void onError() {
            this.f16775b.legacyHandlersCache.remove(Integer.valueOf(this.f16776c.m51099b()));
            InterfaceC14535a interfaceC14535a = (InterfaceC14535a) this.f16774a.get();
            if (interfaceC14535a != null) {
                interfaceC14535a.onError();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ITrafficService delegate_delegate$lambda$0() {
        return (ITrafficService) AbstractC20694c.getServiceInstance(ITrafficService.class);
    }

    private final ITrafficService getDelegate() {
        return (ITrafficService) this.delegate.getValue();
    }

    private final TrafficRedirectProcessor getRedirectProcessor() {
        return (TrafficRedirectProcessor) this.redirectProcessor.getValue();
    }

    private final void handleTrafficRedirect(String url, InterfaceC14535a callback) {
        new C15100b(getRedirectProcessor()).m52782b(url, callback);
    }

    public static /* synthetic */ void handleTrafficRedirect$default(TrafficDelegatedService trafficDelegatedService, String str, InterfaceC14535a interfaceC14535a, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            interfaceC14535a = null;
        }
        trafficDelegatedService.handleTrafficRedirect(str, interfaceC14535a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TrafficRedirectProcessor redirectProcessor_delegate$lambda$1() {
        return new TrafficRedirectProcessor(InterfaceC4616a.f16806a.m19338a(), C18527z0.m59437b(), new C4607a(), null, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reportShortUrl$lambda$3(Activity activity, TrafficRedirectResponse trafficRedirectResponse) {
        String targetUrl;
        if (trafficRedirectResponse == null || (targetUrl = trafficRedirectResponse.getTargetUrl()) == null) {
            return Unit.INSTANCE;
        }
        Nav.m30740h(activity).m30750D(targetUrl);
        return Unit.INSTANCE;
    }

    private final void trackTrafficEnterEvent(String event, String sourceUrl, Activity activity) {
        String activityReferrer = getActivityReferrer(activity);
        C14059a.m49705c(activity).m49714k(TrafficConstants.KEY_SOURCE_APP, activityReferrer);
        TrackUtil.onCommitEvent(event, MapsKt.mapOf(TuplesKt.m57998to("url", sourceUrl), TuplesKt.m57998to("srcApp", activityReferrer)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trafficRedirect$lambda$2(C15103e c15103e, TrafficDelegatedService trafficDelegatedService, String str) {
        Intrinsics.checkNotNull(str);
        c15103e.m52794c(str, trafficDelegatedService.getInstallReferrer());
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public int getActivityNum() {
        return getDelegate().getActivityNum();
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @NotNull
    public String getActivityReferrer(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String activityReferrer = getDelegate().getActivityReferrer(activity);
        Intrinsics.checkNotNullExpressionValue(activityReferrer, "getActivityReferrer(...)");
        return activityReferrer;
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void getAdId(@NotNull InterfaceC14288a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getDelegate().getAdid(callback);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @NotNull
    public String getInstallReferrer() {
        String installReferrer = getDelegate().getInstallReferrer();
        Intrinsics.checkNotNullExpressionValue(installReferrer, "getInstallReferrer(...)");
        return installReferrer;
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Not used")
    @Nullable
    public String getOutsideSrcApp() {
        return getDelegate().getOutsideSrcApp();
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @NotNull
    public String getUA(@Nullable WebView view) {
        String strM30464b = AbstractC8109e.m30464b(view);
        Intrinsics.checkNotNullExpressionValue(strM30464b, "getUA(...)");
        return strM30464b;
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @NotNull
    public String getUA2(@Nullable InterfaceC17370c view) {
        String strM30465c = AbstractC8109e.m30465c(view);
        Intrinsics.checkNotNullExpressionValue(strM30465c, "getUA2(...)");
        return strM30465c;
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to ExternalUrlActivityCallbacks")
    public void handleActivityIntent(@NotNull Activity activity, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        new C15101c(this, getRedirectProcessor()).m52784b(activity, intent);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public void handleAffiliateRedirect(@NotNull String url, @NotNull InterfaceC14535a callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        getRedirectProcessor().m19321c(url, callback);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void handleCPSItemClick(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        String strM62454a = C19493a.f57157a.m62454a(intent);
        getRedirectProcessor().m19330m(intent.getStringExtra("productId"), strM62454a);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to ExternalUrlActivityCallbacks")
    public void handleInitialIntent(@NotNull Activity activity, @Nullable Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        new C15101c(this, getRedirectProcessor()).m52786d(activity, intent);
    }

    @Override // p548r9.AbstractC20694c
    public void init(@Nullable Application context) {
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Not used")
    public boolean isAffiliateHomeUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return getDelegate().isAffiHomeUrl(url);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public boolean mustHandleWithAffiliate(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return getRedirectProcessor().m19327j(url);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Not used")
    public void reportShortUrl(@NotNull final Activity activity, @NotNull String shortUrl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortUrl, "shortUrl");
        getRedirectProcessor().m19331n(shortUrl, getInstallReferrer(), getActivityReferrer(activity), new Function1() { // from class: id.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrafficDelegatedService.reportShortUrl$lambda$3(activity, (TrafficRedirectResponse) obj);
            }
        });
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void setDeepLinkUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        getDelegate().setDeepLinkUrl(url);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public boolean shouldHandleAffiliateRedirect(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return getRedirectProcessor().m19322d(url);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackActiveEvent() {
        C8123s.m30564c().m30574k();
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackAffUrl(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        getDelegate().trackAffUrl(context, url);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackEvent(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getDelegate().trackEvent(event);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackInstallInfo(@NotNull String campaign, @NotNull String creative) {
        Intrinsics.checkNotNullParameter(campaign, "campaign");
        Intrinsics.checkNotNullParameter(creative, "creative");
        getRedirectProcessor().m19328k(campaign, creative);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackStoreAndProduct(@Nullable String sellerId, @Nullable String productId, @Nullable String sourceId) {
        getRedirectProcessor().m19329l(productId, sourceId);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackTrafficEnterAliEvent(@NotNull String sourceUrl, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(activity, "activity");
        trackTrafficEnterEvent(TrafficTrackEventId.TRAFFIC_ENTRANCE_ALIEXPRESS_PROTOCOL, sourceUrl, activity);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trackTrafficEnterHttpEvent(@NotNull String sourceUrl, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(activity, "activity");
        trackTrafficEnterEvent(TrafficTrackEventId.TRAFFIC_ENTRANCE_HTTP_DISPATCH, sourceUrl, activity);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    public void trafficRedirect(@NotNull C14536b params, @NotNull InterfaceC14535a callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final C15103e c15103e = new C15103e(getRedirectProcessor(), params, new C4608b(callback, this, params));
        this.legacyHandlersCache.put(Integer.valueOf(params.m51099b()), c15103e);
        getAdId(new InterfaceC14288a() { // from class: id.e
            @Override // er.InterfaceC14288a
            public final void onResult(String str) {
                TrafficDelegatedService.trafficRedirect$lambda$2(c15103e, this, str);
            }
        });
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @NotNull
    public String getAdId() {
        String strMo30474a = C8110f.m30473h(null).mo30474a();
        Intrinsics.checkNotNullExpressionValue(strMo30474a, "getAdid(...)");
        return strMo30474a;
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public void trafficRedirect(@Nullable String url) {
        if (url == null) {
            return;
        }
        handleTrafficRedirect$default(this, url, null, 2, null);
    }

    @Override // com.aliexpress.framework.inject.traffic.TrafficService
    @Deprecated(message = "Moved to NetworkRedirectViewModel")
    public void trafficRedirect(@NotNull String url, @NotNull InterfaceC14535a callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        handleTrafficRedirect(url, callback);
    }
}
