package com.aliexpress.module.navigation;

import android.app.Activity;
import android.os.Bundle;
import com.adjust.sdk.Constants;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.utils.AbstractC8190i;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import ss.AbstractC21591c;

/* loaded from: classes4.dex */
public class GoogleDeepLinkDispatcher {

    /* renamed from: a */
    public static final Map f24729a;

    public enum Order {
        bestMatch("MAIN"),
        priceLowToHigh("PP_A"),
        priceHighToLow("PP_D"),
        numOfOrders("TC_D"),
        sellerRating("SC_D"),
        dateAdded("PT_D");

        String value;

        Order(String str) {
            this.value = str;
        }

        public String getValue() {
            return this.value;
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$a */
    public static class C8012a extends GoogleDeepLinkDispatcher {
        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher
        /* renamed from: c */
        public void mo30157c(Activity activity, C8015d c8015d) {
            Bundle bundle = new Bundle();
            C8016e c8016e = (C8016e) c8015d;
            bundle.putString("productId", c8016e.f24733d);
            bundle.putString("pageFrom", "html");
            String str = MessageFormat.format("https://m.aliexpress.com/s/item/{0}.html", c8016e.f24733d);
            if (activity != null) {
                Nav.m30740h(activity).m30755I(bundle).m30750D(str);
            }
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$b */
    public static class C8013b extends GoogleDeepLinkDispatcher {
        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher
        /* renamed from: c */
        public void mo30157c(Activity activity, C8015d c8015d) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("skipSplash", true);
            if (activity != null) {
                Nav.m30740h(activity).m30755I(bundle).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
            }
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$c */
    public static class C8014c extends GoogleDeepLinkDispatcher {
        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher
        /* renamed from: c */
        public void mo30157c(Activity activity, C8015d c8015d) {
            Bundle bundle = new Bundle();
            C8018g c8018g = (C8018g) c8015d;
            bundle.putString("keyword", c8018g.m30163d());
            bundle.putString("sort", c8018g.f24735e);
            bundle.putString("query", c8018g.m30163d());
            if (activity != null) {
                Nav.m30740h(activity).m30755I(bundle).m30750D("https://m.aliexpress.com/search.htm");
            }
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$d */
    public static class C8015d {

        /* renamed from: a */
        public String f24730a;

        /* renamed from: b */
        public String f24731b;

        /* renamed from: c */
        public String f24732c;

        /* renamed from: a */
        public String mo30160a() {
            return "";
        }

        /* renamed from: b */
        public String mo30161b() {
            return Constants.DEEPLINK;
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$e */
    public static class C8016e extends C8015d {

        /* renamed from: d */
        public String f24733d;

        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher.C8015d
        /* renamed from: a */
        public String mo30160a() {
            return this.f24733d;
        }

        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher.C8015d
        /* renamed from: b */
        public String mo30161b() {
            return "detail";
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$f */
    public static class C8017f extends C8015d {
        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher.C8015d
        /* renamed from: b */
        public String mo30161b() {
            return "home";
        }
    }

    /* renamed from: com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$g */
    public static class C8018g extends C8015d {

        /* renamed from: d */
        public String f24734d;

        /* renamed from: e */
        public String f24735e;

        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher.C8015d
        /* renamed from: a */
        public String mo30160a() {
            return this.f24734d + "--" + this.f24735e;
        }

        @Override // com.aliexpress.module.navigation.GoogleDeepLinkDispatcher.C8015d
        /* renamed from: b */
        public String mo30161b() {
            return "list";
        }

        /* renamed from: d */
        public String m30163d() {
            String str = this.f24734d;
            return str != null ? str.replace("-", " ") : str;
        }
    }

    static {
        HashMap map = new HashMap();
        f24729a = map;
        map.put("home", new C8013b());
        map.put("detail", new C8012a());
        map.put("list", new C8014c());
    }

    /* renamed from: a */
    public static void m30155a(Activity activity, String str) {
        C8015d c8015dM30156b = m30156b(str);
        GoogleDeepLinkDispatcher googleDeepLinkDispatcher = (GoogleDeepLinkDispatcher) f24729a.get(c8015dM30156b.mo30161b());
        if (googleDeepLinkDispatcher == null) {
            new GoogleDeepLinkDispatcher().mo30157c(activity, c8015dM30156b);
            return;
        }
        googleDeepLinkDispatcher.m30159e(activity, c8015dM30156b);
        googleDeepLinkDispatcher.mo30157c(activity, c8015dM30156b);
        googleDeepLinkDispatcher.m30158d(activity, c8015dM30156b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16, types: [com.aliexpress.module.navigation.GoogleDeepLinkDispatcher$f] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* renamed from: b */
    public static C8015d m30156b(String str) {
        C8015d c8015d = new C8015d();
        ?? Replace = str.replace("aliexpress://deeplink/", "");
        try {
            String[] strArrSplit = Replace.split("/");
            if (Replace.startsWith("home")) {
                Replace = new C8017f();
            } else {
                try {
                    if (!Replace.startsWith("detail")) {
                        if (Replace.startsWith("list")) {
                            C8018g c8018g = new C8018g();
                            c8018g.f24734d = strArrSplit[3];
                            c8018g.f24735e = strArrSplit[4];
                            Replace = c8018g;
                        }
                        c8015d.f24730a = strArrSplit[0];
                        c8015d.f24732c = strArrSplit[1];
                        c8015d.f24731b = strArrSplit[2];
                        return c8015d;
                    }
                    C8016e c8016e = new C8016e();
                    c8016e.f24733d = strArrSplit[3];
                    Replace = c8016e;
                } catch (Exception e11) {
                    c8015d = Replace;
                    e = e11;
                    AbstractC8190i.m30864b("GoogleDeepLinkDispatcher", "parseFromUrl error", e, new Object[0]);
                    return c8015d;
                }
            }
            c8015d = Replace;
            c8015d.f24730a = strArrSplit[0];
            c8015d.f24732c = strArrSplit[1];
            c8015d.f24731b = strArrSplit[2];
            return c8015d;
        } catch (Exception e12) {
            e = e12;
        }
    }

    /* renamed from: c */
    public void mo30157c(Activity activity, C8015d c8015d) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("skipSplash", true);
        if (activity != null) {
            Nav.m30740h(activity).m30755I(bundle).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
        }
    }

    /* renamed from: d */
    public void m30158d(Activity activity, C8015d c8015d) {
        AbstractC21591c.m69255e(c8015d, activity.getIntent().getStringExtra("android.intent.extra.REFERRER_NAME"));
    }

    /* renamed from: e */
    public void m30159e(Activity activity, C8015d c8015d) {
    }
}
