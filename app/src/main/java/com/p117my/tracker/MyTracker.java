package com.p117my.tracker;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.p117my.tracker.ads.AdEvent;
import com.p117my.tracker.miniapps.MiniAppEvent;
import com.p117my.tracker.obfuscated.C12641b0;
import com.p117my.tracker.obfuscated.C12728v0;
import com.p117my.tracker.obfuscated.C12732w0;
import com.p117my.tracker.obfuscated.C12736x0;
import com.p117my.tracker.plugins.MyTrackerPluginConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class MyTracker {
    public static final String VERSION = "3.0.12";

    /* renamed from: a */
    private static final List<MyTrackerPluginConfig> f37836a = Collections.synchronizedList(new ArrayList());

    /* renamed from: b */
    private static volatile C12641b0 f37837b;

    public interface AttributionListener {
        void onReceiveAttribution(MyTrackerAttribution myTrackerAttribution);
    }

    /* renamed from: com.my.tracker.MyTracker$a */
    public static final class C12633a {

        /* renamed from: a */
        static final C12732w0 f37838a;

        /* renamed from: b */
        static final MyTrackerParams f37839b;

        /* renamed from: c */
        static final MyTrackerConfig f37840c;

        static {
            C12732w0 c12732w0M46450t = C12732w0.m46450t();
            f37838a = c12732w0M46450t;
            f37840c = MyTrackerConfig.newConfig(c12732w0M46450t);
            f37839b = c12732w0M46450t.m46479j();
        }
    }

    private MyTracker() {
    }

    public static void applyPlugin(MyTrackerPluginConfig myTrackerPluginConfig) {
        f37836a.add(myTrackerPluginConfig);
    }

    public static void flush() {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45924a();
        }
    }

    public static String getInstanceId(Context context) {
        return C12736x0.m46496a(context);
    }

    public static MyTrackerConfig getTrackerConfig() {
        return C12633a.f37840c;
    }

    public static MyTrackerParams getTrackerParams() {
        return C12633a.f37839b;
    }

    public static String handleDeeplink(Intent intent) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 != null) {
            return c12641b0.m45923a(intent);
        }
        C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        return null;
    }

    public static void initTracker(String str, Application application) {
        if (TextUtils.isEmpty(str)) {
            C12728v0.m46443b("MyTracker initialization failed: id can't be empty");
            return;
        }
        if (f37837b != null) {
            C12728v0.m46445c("MyTracker has already been initialized");
            return;
        }
        synchronized (MyTracker.class) {
            try {
                if (f37837b != null) {
                    C12728v0.m46445c("MyTracker has already been initialized");
                } else {
                    C12732w0 c12732w0 = C12633a.f37838a;
                    ArrayList arrayList = new ArrayList(f37836a);
                    C12641b0 c12641b0M45922a = C12641b0.m45922a(str, c12732w0, application);
                    c12641b0M45922a.m45933a(arrayList);
                    f37837b = c12641b0M45922a;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static boolean isDebugMode() {
        return C12728v0.m46442a();
    }

    public static void onActivityResult(int i11, Intent intent) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45925a(i11, intent);
        }
    }

    public static void onPurchasesUpdated(int i11, List<Object> list) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45926a(i11, list);
        }
    }

    public static void setAttributionListener(AttributionListener attributionListener) {
        setAttributionListener(attributionListener, null);
    }

    public static void setDebugMode(boolean z11) {
        C12728v0.m46441a(z11);
    }

    public static void trackAdEvent(AdEvent adEvent) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45929a(adEvent);
        }
    }

    public static void trackEvent(String str) {
        trackEvent(str, null);
    }

    public static void trackInviteEvent() {
        trackInviteEvent(null);
    }

    public static void trackLaunchManually(Activity activity) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45928a(activity);
        }
    }

    public static void trackLevelEvent() {
        trackLevelEvent(null);
    }

    public static void trackLoginEvent(String str, String str2) {
        trackLoginEvent(str, str2, null);
    }

    public static void trackMiniAppEvent(MiniAppEvent miniAppEvent) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45930a(miniAppEvent);
        }
    }

    public static void trackPurchaseEvent(JSONObject jSONObject, JSONObject jSONObject2, String str) {
        trackPurchaseEvent(jSONObject, jSONObject2, str, null);
    }

    public static void trackRegistrationEvent(String str, String str2) {
        trackRegistrationEvent(str, str2, null);
    }

    public static void setAttributionListener(AttributionListener attributionListener, Handler handler) {
        C12633a.f37838a.m46453a(attributionListener, handler);
    }

    public static void trackEvent(String str, Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45932a(str, map);
        }
    }

    public static void trackInviteEvent(Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45934a(map);
        }
    }

    public static void trackLevelEvent(int i11, Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45927a(i11, map);
        }
    }

    public static void trackLoginEvent(String str, String str2, Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45931a(str, str2, map);
        }
    }

    public static void trackPurchaseEvent(JSONObject jSONObject, JSONObject jSONObject2, String str, Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45935a(jSONObject, jSONObject2, str, map);
        }
    }

    public static void trackRegistrationEvent(String str, String str2, Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45936b(str, str2, map);
        }
    }

    public static void trackLevelEvent(Map<String, String> map) {
        C12641b0 c12641b0 = f37837b;
        if (c12641b0 == null) {
            C12728v0.m46443b("MyTracker hasn't been initialized yet. You should call MyTracker.initTracker() method first");
        } else {
            c12641b0.m45937b(map);
        }
    }
}
