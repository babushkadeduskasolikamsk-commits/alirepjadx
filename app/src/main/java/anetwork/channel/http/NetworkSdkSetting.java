package anetwork.channel.http;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import anet.channel.AbstractC3009b;
import anet.channel.AbstractC3018e;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.p125uc.webview.export.extension.UCCore;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import p148d6.AbstractC13970a;
import p601s5.AbstractC21443p;
import p733x5.AbstractC22916b;
import p770y5.AbstractC23142a;

/* loaded from: classes3.dex */
public class NetworkSdkSetting implements Serializable {
    private static final String TAG = "anet.NetworkSdkSetting";
    private static Context context;
    public static ENV CURRENT_ENV = ENV.ONLINE;
    private static AtomicBoolean isInit = new AtomicBoolean(false);
    private static HashMap<String, Object> initParams = null;

    public static Context getContext() {
        return context;
    }

    public static void init(Context context2) {
        if (context2 == null) {
            return;
        }
        try {
            if (isInit.compareAndSet(false, true)) {
                ALog.m14359e(TAG, "NetworkSdkSetting init", null, new Object[0]);
                context = context2;
                AbstractC3018e.m14191o(System.currentTimeMillis());
                AbstractC3018e.m14188l(context2);
                initTaobaoAdapter();
                AbstractC13970a.m49473a();
                AbstractC22916b.m72605d();
                if (!AbstractC3009b.m14113n()) {
                    AbstractC23142a.m73299e(context2);
                }
                SessionCenter.init(context2);
            }
        } catch (Throwable th2) {
            ALog.m14358d(TAG, "Network SDK initial failed!", null, th2, new Object[0]);
        }
    }

    private static void initTaobaoAdapter() {
        try {
            AbstractC21443p.m68867g("anet.channel.TaobaoNetworkAdapter", UCCore.LEGACY_EVENT_INIT, new Class[]{Context.class, HashMap.class}, context, initParams);
            ALog.m14360f(TAG, "init taobao adapter success", null, new Object[0]);
        } catch (Exception e11) {
            ALog.m14360f(TAG, "initTaobaoAdapter failed. maybe not taobao app", null, e11);
        }
    }

    public static void setTtid(String str) {
        AbstractC3018e.m14193q(str);
    }

    public static void init(Application application, HashMap<String, Object> map) {
        try {
            AbstractC3018e.m14193q((String) map.get("ttid"));
            AbstractC3018e.m14195s((String) map.get("deviceId"));
            String str = (String) map.get("process");
            if (!TextUtils.isEmpty(str)) {
                AbstractC3018e.m14189m(str);
            }
            initParams = new HashMap<>(map);
            init(application.getApplicationContext());
            initParams = null;
        } catch (Exception e11) {
            ALog.m14358d(TAG, "Network SDK initial failed!", null, e11, new Object[0]);
        }
    }
}
