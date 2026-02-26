package p423n4;

import android.content.pm.PackageInfo;
import android.os.Build;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.support_lib_boundary.util.Features;
import p423n4.AbstractC19375a;
import p423n4.AbstractC19380f;

/* renamed from: n4.g */
/* loaded from: classes3.dex */
public abstract class AbstractC19381g {

    /* renamed from: a */
    public static final AbstractC19375a.b f56815a = new AbstractC19375a.b(Features.VISUAL_STATE_CALLBACK, Features.VISUAL_STATE_CALLBACK);

    /* renamed from: b */
    public static final AbstractC19375a.b f56817b = new AbstractC19375a.b(Features.OFF_SCREEN_PRERASTER, Features.OFF_SCREEN_PRERASTER);

    /* renamed from: c */
    public static final AbstractC19375a.e f56819c = new AbstractC19375a.e(Features.SAFE_BROWSING_ENABLE, Features.SAFE_BROWSING_ENABLE);

    /* renamed from: d */
    public static final AbstractC19375a.c f56821d = new AbstractC19375a.c(Features.DISABLED_ACTION_MODE_MENU_ITEMS, Features.DISABLED_ACTION_MODE_MENU_ITEMS);

    /* renamed from: e */
    public static final AbstractC19375a.f f56823e = new AbstractC19375a.f(Features.START_SAFE_BROWSING, Features.START_SAFE_BROWSING);

    /* renamed from: f */
    public static final AbstractC19375a.f f56825f = new AbstractC19375a.f(Features.SAFE_BROWSING_WHITELIST, Features.SAFE_BROWSING_WHITELIST);

    /* renamed from: g */
    public static final AbstractC19375a.f f56827g = new AbstractC19375a.f(Features.SAFE_BROWSING_WHITELIST, Features.SAFE_BROWSING_ALLOWLIST);

    /* renamed from: h */
    public static final AbstractC19375a.f f56829h = new AbstractC19375a.f(Features.SAFE_BROWSING_ALLOWLIST, Features.SAFE_BROWSING_WHITELIST);

    /* renamed from: i */
    public static final AbstractC19375a.f f56831i = new AbstractC19375a.f(Features.SAFE_BROWSING_ALLOWLIST, Features.SAFE_BROWSING_ALLOWLIST);

    /* renamed from: j */
    public static final AbstractC19375a.f f56833j = new AbstractC19375a.f(Features.SAFE_BROWSING_PRIVACY_POLICY_URL, Features.SAFE_BROWSING_PRIVACY_POLICY_URL);

    /* renamed from: k */
    public static final AbstractC19375a.c f56835k = new AbstractC19375a.c(Features.SERVICE_WORKER_BASIC_USAGE, Features.SERVICE_WORKER_BASIC_USAGE);

    /* renamed from: l */
    public static final AbstractC19375a.c f56837l = new AbstractC19375a.c(Features.SERVICE_WORKER_CACHE_MODE, Features.SERVICE_WORKER_CACHE_MODE);

    /* renamed from: m */
    public static final AbstractC19375a.c f56839m = new AbstractC19375a.c(Features.SERVICE_WORKER_CONTENT_ACCESS, Features.SERVICE_WORKER_CONTENT_ACCESS);

    /* renamed from: n */
    public static final AbstractC19375a.c f56841n = new AbstractC19375a.c(Features.SERVICE_WORKER_FILE_ACCESS, Features.SERVICE_WORKER_FILE_ACCESS);

    /* renamed from: o */
    public static final AbstractC19375a.c f56843o = new AbstractC19375a.c(Features.SERVICE_WORKER_BLOCK_NETWORK_LOADS, Features.SERVICE_WORKER_BLOCK_NETWORK_LOADS);

    /* renamed from: p */
    public static final AbstractC19375a.c f56845p = new AbstractC19375a.c(Features.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST, Features.SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST);

    /* renamed from: q */
    public static final AbstractC19375a.b f56847q = new AbstractC19375a.b(Features.RECEIVE_WEB_RESOURCE_ERROR, Features.RECEIVE_WEB_RESOURCE_ERROR);

    /* renamed from: r */
    public static final AbstractC19375a.b f56849r = new AbstractC19375a.b(Features.RECEIVE_HTTP_ERROR, Features.RECEIVE_HTTP_ERROR);

    /* renamed from: s */
    public static final AbstractC19375a.c f56851s = new AbstractC19375a.c(Features.SHOULD_OVERRIDE_WITH_REDIRECTS, Features.SHOULD_OVERRIDE_WITH_REDIRECTS);

    /* renamed from: t */
    public static final AbstractC19375a.f f56853t = new AbstractC19375a.f(Features.SAFE_BROWSING_HIT, Features.SAFE_BROWSING_HIT);

    /* renamed from: u */
    public static final AbstractC19375a.c f56855u = new AbstractC19375a.c(Features.WEB_RESOURCE_REQUEST_IS_REDIRECT, Features.WEB_RESOURCE_REQUEST_IS_REDIRECT);

    /* renamed from: v */
    public static final AbstractC19375a.b f56857v = new AbstractC19375a.b(Features.WEB_RESOURCE_ERROR_GET_DESCRIPTION, Features.WEB_RESOURCE_ERROR_GET_DESCRIPTION);

    /* renamed from: w */
    public static final AbstractC19375a.b f56858w = new AbstractC19375a.b(Features.WEB_RESOURCE_ERROR_GET_CODE, Features.WEB_RESOURCE_ERROR_GET_CODE);

    /* renamed from: x */
    public static final AbstractC19375a.f f56859x = new AbstractC19375a.f(Features.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY, Features.SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY);

    /* renamed from: y */
    public static final AbstractC19375a.f f56860y = new AbstractC19375a.f(Features.SAFE_BROWSING_RESPONSE_PROCEED, Features.SAFE_BROWSING_RESPONSE_PROCEED);

    /* renamed from: z */
    public static final AbstractC19375a.f f56861z = new AbstractC19375a.f(Features.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL, Features.SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL);

    /* renamed from: A */
    public static final AbstractC19375a.b f56789A = new AbstractC19375a.b(Features.WEB_MESSAGE_PORT_POST_MESSAGE, Features.WEB_MESSAGE_PORT_POST_MESSAGE);

    /* renamed from: B */
    public static final AbstractC19375a.b f56790B = new AbstractC19375a.b(Features.WEB_MESSAGE_PORT_CLOSE, Features.WEB_MESSAGE_PORT_CLOSE);

    /* renamed from: C */
    public static final AbstractC19375a.d f56791C = new AbstractC19375a.d(Features.WEB_MESSAGE_ARRAY_BUFFER, Features.WEB_MESSAGE_ARRAY_BUFFER);

    /* renamed from: D */
    public static final AbstractC19375a.b f56792D = new AbstractC19375a.b(Features.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK, Features.WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK);

    /* renamed from: E */
    public static final AbstractC19375a.b f56793E = new AbstractC19375a.b(Features.CREATE_WEB_MESSAGE_CHANNEL, Features.CREATE_WEB_MESSAGE_CHANNEL);

    /* renamed from: F */
    public static final AbstractC19375a.b f56794F = new AbstractC19375a.b(Features.POST_WEB_MESSAGE, Features.POST_WEB_MESSAGE);

    /* renamed from: G */
    public static final AbstractC19375a.b f56795G = new AbstractC19375a.b(Features.WEB_MESSAGE_CALLBACK_ON_MESSAGE, Features.WEB_MESSAGE_CALLBACK_ON_MESSAGE);

    /* renamed from: H */
    public static final AbstractC19375a.e f56796H = new AbstractC19375a.e(Features.GET_WEB_VIEW_CLIENT, Features.GET_WEB_VIEW_CLIENT);

    /* renamed from: I */
    public static final AbstractC19375a.e f56797I = new AbstractC19375a.e(Features.GET_WEB_CHROME_CLIENT, Features.GET_WEB_CHROME_CLIENT);

    /* renamed from: J */
    public static final AbstractC19375a.h f56798J = new AbstractC19375a.h(Features.GET_WEB_VIEW_RENDERER, Features.GET_WEB_VIEW_RENDERER);

    /* renamed from: K */
    public static final AbstractC19375a.h f56799K = new AbstractC19375a.h(Features.WEB_VIEW_RENDERER_TERMINATE, Features.WEB_VIEW_RENDERER_TERMINATE);

    /* renamed from: L */
    public static final AbstractC19375a.g f56800L = new AbstractC19375a.g(Features.TRACING_CONTROLLER_BASIC_USAGE, Features.TRACING_CONTROLLER_BASIC_USAGE);

    /* renamed from: M */
    public static final AbstractC19380f.b f56801M = new AbstractC19380f.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");

    /* renamed from: N */
    public static final AbstractC19380f.a f56802N = new AbstractC19380f.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");

    /* renamed from: O */
    public static final AbstractC19380f.a f56803O = new AbstractC19380f.a("STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES", "STARTUP_FEATURE_CONFIGURE_PARTITIONED_COOKIES");

    /* renamed from: P */
    public static final AbstractC19375a.h f56804P = new AbstractC19375a.h(Features.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE, Features.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE);

    /* renamed from: Q */
    public static final AbstractC19375a.i f56805Q = new a(Features.ALGORITHMIC_DARKENING, Features.ALGORITHMIC_DARKENING);

    /* renamed from: R */
    public static final AbstractC19375a.d f56806R = new AbstractC19375a.d("PROXY_OVERRIDE", Features.PROXY_OVERRIDE);

    /* renamed from: S */
    public static final AbstractC19375a.d f56807S = new AbstractC19375a.d("MULTI_PROCESS", Features.MULTI_PROCESS_QUERY);

    /* renamed from: T */
    public static final AbstractC19375a.h f56808T = new AbstractC19375a.h(Features.FORCE_DARK, Features.FORCE_DARK);

    /* renamed from: U */
    public static final AbstractC19375a.d f56809U = new AbstractC19375a.d("FORCE_DARK_STRATEGY", Features.FORCE_DARK_BEHAVIOR);

    /* renamed from: V */
    public static final AbstractC19375a.d f56810V = new AbstractC19375a.d(Features.WEB_MESSAGE_LISTENER, Features.WEB_MESSAGE_LISTENER);

    /* renamed from: W */
    public static final AbstractC19375a.d f56811W = new AbstractC19375a.d("DOCUMENT_START_SCRIPT", Features.DOCUMENT_START_SCRIPT);

    /* renamed from: X */
    public static final AbstractC19375a.d f56812X = new AbstractC19375a.d(Features.PROXY_OVERRIDE_REVERSE_BYPASS, Features.PROXY_OVERRIDE_REVERSE_BYPASS);

    /* renamed from: Y */
    public static final AbstractC19375a.d f56813Y = new AbstractC19375a.d(Features.GET_VARIATIONS_HEADER, Features.GET_VARIATIONS_HEADER);

    /* renamed from: Z */
    public static final AbstractC19375a.d f56814Z = new AbstractC19375a.d(Features.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY, Features.ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY);

    /* renamed from: a0 */
    public static final AbstractC19375a.d f56816a0 = new AbstractC19375a.d(Features.GET_COOKIE_INFO, Features.GET_COOKIE_INFO);

    /* renamed from: b0 */
    public static final AbstractC19375a.d f56818b0 = new AbstractC19375a.d(Features.REQUESTED_WITH_HEADER_ALLOW_LIST, Features.REQUESTED_WITH_HEADER_ALLOW_LIST);

    /* renamed from: c0 */
    public static final AbstractC19375a.d f56820c0 = new AbstractC19375a.d(Features.USER_AGENT_METADATA, Features.USER_AGENT_METADATA);

    /* renamed from: d0 */
    public static final AbstractC19375a.d f56822d0 = new b(Features.MULTI_PROFILE, Features.MULTI_PROFILE);

    /* renamed from: e0 */
    public static final AbstractC19375a.d f56824e0 = new AbstractC19375a.d("ATTRIBUTION_REGISTRATION_BEHAVIOR", Features.ATTRIBUTION_BEHAVIOR);

    /* renamed from: f0 */
    public static final AbstractC19375a.d f56826f0 = new AbstractC19375a.d("WEBVIEW_MEDIA_INTEGRITY_API_STATUS", Features.WEBVIEW_MEDIA_INTEGRITY_API_STATUS);

    /* renamed from: g0 */
    public static final AbstractC19375a.d f56828g0 = new AbstractC19375a.d(Features.MUTE_AUDIO, Features.MUTE_AUDIO);

    /* renamed from: h0 */
    public static final AbstractC19375a.d f56830h0 = new AbstractC19375a.d(Features.WEB_AUTHENTICATION, Features.WEB_AUTHENTICATION);

    /* renamed from: i0 */
    public static final AbstractC19375a.d f56832i0 = new AbstractC19375a.d("SPECULATIVE_LOADING_STATUS", Features.SPECULATIVE_LOADING);

    /* renamed from: j0 */
    public static final AbstractC19375a.d f56834j0 = new AbstractC19375a.d(Features.BACK_FORWARD_CACHE, Features.BACK_FORWARD_CACHE);

    /* renamed from: k0 */
    public static final AbstractC19375a.d f56836k0 = new AbstractC19375a.d("DELETE_BROWSING_DATA", Features.WEB_STORAGE_DELETE_BROWSING_DATA);

    /* renamed from: l0 */
    public static final AbstractC19375a.d f56838l0 = new c(Features.PREFETCH_WITH_URL, Features.PREFETCH_WITH_URL);

    /* renamed from: m0 */
    public static final AbstractC19375a.d f56840m0 = new AbstractC19375a.d("IMPLEMENTATION_ONLY_FEATURE", Features.ASYNC_WEBVIEW_STARTUP);

    /* renamed from: n0 */
    public static final AbstractC19375a.d f56842n0 = new AbstractC19375a.d(Features.DEFAULT_TRAFFICSTATS_TAGGING, Features.DEFAULT_TRAFFICSTATS_TAGGING);

    /* renamed from: o0 */
    public static final AbstractC19375a.d f56844o0 = new AbstractC19375a.d(Features.PRERENDER_WITH_URL, Features.PRERENDER_WITH_URL);

    /* renamed from: p0 */
    public static final AbstractC19375a.d f56846p0 = new AbstractC19375a.d(Features.SPECULATIVE_LOADING_CONFIG, Features.SPECULATIVE_LOADING_CONFIG);

    /* renamed from: q0 */
    public static final AbstractC19375a.d f56848q0 = new AbstractC19375a.d(Features.SAVE_STATE, Features.SAVE_STATE);

    /* renamed from: r0 */
    public static final AbstractC19375a.d f56850r0 = new AbstractC19375a.d(Features.WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE, Features.WEB_VIEW_NAVIGATION_CLIENT_BASIC_USAGE);

    /* renamed from: s0 */
    public static final AbstractC19375a.d f56852s0 = new AbstractC19375a.d("CACHE_PROVIDER", Features.PROVIDER_WEAKLY_REF_WEBVIEW);

    /* renamed from: t0 */
    public static final AbstractC19375a.d f56854t0 = new AbstractC19375a.d(Features.PAYMENT_REQUEST, Features.PAYMENT_REQUEST);

    /* renamed from: u0 */
    public static final AbstractC19375a.d f56856u0 = new AbstractC19375a.d(Features.WEBVIEW_BUILDER, Features.WEBVIEW_BUILDER);

    /* renamed from: n4.g$a */
    public class a extends AbstractC19375a.i {

        /* renamed from: d */
        public final Pattern f56862d;

        public a(String str, String str2) {
            super(str, str2);
            this.f56862d = Pattern.compile("\\A\\d+");
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: d */
        public boolean mo62108d() {
            boolean zMo62108d = super.mo62108d();
            if (!zMo62108d || Build.VERSION.SDK_INT >= 29) {
                return zMo62108d;
            }
            PackageInfo packageInfoM13559e = WebViewCompat.m13559e();
            if (packageInfoM13559e == null) {
                return false;
            }
            Matcher matcher = this.f56862d.matcher(packageInfoM13559e.versionName);
            return matcher.find() && Integer.parseInt(packageInfoM13559e.versionName.substring(matcher.start(), matcher.end())) >= 105;
        }
    }

    /* renamed from: n4.g$b */
    public class b extends AbstractC19375a.d {
        public b(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: d */
        public boolean mo62108d() {
            if (super.mo62108d() && WebViewFeature.m13567a("MULTI_PROCESS")) {
                return WebViewCompat.m13564j();
            }
            return false;
        }
    }

    /* renamed from: n4.g$c */
    public class c extends AbstractC19375a.d {
        public c(String str, String str2) {
            super(str, str2);
        }

        @Override // p423n4.AbstractC19375a
        /* renamed from: d */
        public boolean mo62108d() {
            if (WebViewFeature.m13567a(Features.MULTI_PROFILE)) {
                return super.mo62108d();
            }
            return false;
        }
    }

    /* renamed from: a */
    public static UnsupportedOperationException m62113a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    /* renamed from: b */
    public static boolean m62114b(String str) {
        return m62115c(str, AbstractC19375a.m62104e());
    }

    /* renamed from: c */
    public static boolean m62115c(String str, Collection collection) {
        HashSet hashSet = new HashSet();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC19378d interfaceC19378d = (InterfaceC19378d) it.next();
            if (interfaceC19378d.mo62106b().equals(str)) {
                hashSet.add(interfaceC19378d);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException("Unknown feature " + str);
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            if (((InterfaceC19378d) it2.next()).mo62105a()) {
                return true;
            }
        }
        return false;
    }
}
