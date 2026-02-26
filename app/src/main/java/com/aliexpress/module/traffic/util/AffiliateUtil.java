package com.aliexpress.module.traffic.util;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.gundam.netengine.Method;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.module.traffic.AbstractC8109e;
import com.aliexpress.module.traffic.AbstractC8131w;
import com.aliexpress.module.traffic.service.DeepLink;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import dk.C14059a;
import java.net.URLEncoder;
import java.util.HashMap;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;
import p035b7.AbstractC3313d;
import p035b7.C3314e;
import p035b7.C3316g;
import p163dq.C14074a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;
import p546r7.AbstractC20679a;

/* loaded from: classes.dex */
public abstract class AffiliateUtil {

    /* loaded from: classes4.dex */
    public enum Scene {
        firstTimeOpen,
        normalOpen
    }

    /* renamed from: com.aliexpress.module.traffic.util.AffiliateUtil$a */
    public class RunnableC8127a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (TextUtils.isEmpty(C14059a.m49704b().m49710g("version_code", ""))) {
                C14059a.m49704b().m49714k("version_code", AbstractC8182a.m30838q(AbstractC8160a.m30717b()) + "");
            }
        }
    }

    /* renamed from: com.aliexpress.module.traffic.util.AffiliateUtil$b */
    /* loaded from: classes4.dex */
    public class C8128b implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ String f25023a;

        public C8128b(String str) {
            this.f25023a = str;
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public String mo552a(AbstractC20524f.b bVar) {
            try {
                AbstractC8190i.m30867e("toAffUrl", this.f25023a, new Object[0]);
                C3316g c3316gM14993a = AbstractC3313d.m14993a(new C3314e.a().m15021q(this.f25023a).m15019o(Method.GET).m15012h("User-Agent", AffiliateUtil.m30582b()).m15017m(1).m15014j());
                return c3316gM14993a.m15025c() ? c3316gM14993a.f11775h : "";
            } catch (Exception e11) {
                AbstractC8190i.m30866d("sendDataToAff exception ", e11, new Object[0]);
                return "";
            }
        }
    }

    /* renamed from: a */
    public static void m30581a(Context context, String str) {
        AbstractC8109e.m30467e(str);
    }

    /* renamed from: b */
    public static String m30582b() {
        return AbstractC8109e.m30464b(null);
    }

    /* renamed from: c */
    public static void m30583c(Context context, DeepLink.OnGetDeepLinkUrlCallback onGetDeepLinkUrlCallback) {
        AbstractC8190i.m30867e("AffiliateUtil", "initAffInfo", new Object[0]);
        new Handler().postDelayed(new RunnableC8127a(), DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
    }

    /* renamed from: d */
    public static void m30584d(Context context, String str) {
        if (AbstractC8194m.m30885f(str) || !str.contains("aff_platform")) {
            return;
        }
        try {
            String str2 = "https://a.aliexpress.com/app_deep_link.htm" + str.substring(str.indexOf(WVUtils.URL_DATA_CHAR));
            String strM66169c = AbstractC20679a.m66169c(context);
            C7039f c7039f = C7039f.f22165a;
            String str3 = String.format("did=%s&ms=%s&os_name=%s&os_version=%s&adid=%s", strM66169c, c7039f.mo26839a() ? String.valueOf(c7039f.m26850i().memberSeq) : "", "Android", Build.VERSION.SDK, C14074a.m49734c().get("advertId"));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("content=");
            sb2.append(URLEncoder.encode(str3, Constants.ENCODING));
            AbstractC20523e.m65574b().mo65567b(new C8128b(str2 + "&" + ((Object) sb2)), new C8129c(), true);
            HashMap map = new HashMap();
            map.put("universallink", "false");
            AbstractC8131w.m30590a(map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("sendDataToAff exception ", e11, new Object[0]);
        }
    }

    /* renamed from: com.aliexpress.module.traffic.util.AffiliateUtil$c */
    /* loaded from: classes4.dex */
    public class C8129c implements InterfaceC20520b {
        @Override // p532qu.InterfaceC20520b
        /* renamed from: b */
        public void mo29985b(InterfaceC20519a interfaceC20519a) {
            AbstractC8190i.m30867e("aff request result ", (String) interfaceC20519a.get(), new Object[0]);
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: a */
        public void mo29984a(InterfaceC20519a interfaceC20519a) {
        }
    }
}
