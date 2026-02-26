package com.aliexpress.module.traffic;

import android.os.AsyncTask;
import android.webkit.WebView;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import p317j0.InterfaceC17370c;
import p607sp.AbstractC21585b;

/* renamed from: com.aliexpress.module.traffic.e */
/* loaded from: classes.dex */
public abstract class AbstractC8109e {

    /* renamed from: a */
    public static final String f24955a = "com.aliexpress.module.traffic.e";

    /* renamed from: b */
    public static String f24956b;

    /* renamed from: com.aliexpress.module.traffic.e$a */
    public class a extends AsyncTask {

        /* renamed from: a */
        public final /* synthetic */ ActiveSource f24957a;

        /* renamed from: b */
        public final /* synthetic */ ReferrerSrc f24958b;

        /* renamed from: c */
        public final /* synthetic */ String f24959c;

        /* renamed from: d */
        public final /* synthetic */ String f24960d;

        public a(ActiveSource activeSource, ReferrerSrc referrerSrc, String str, String str2) {
            this.f24957a = activeSource;
            this.f24958b = referrerSrc;
            this.f24959c = str;
            this.f24960d = str2;
        }

        @Override // android.os.AsyncTask
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String doInBackground(String... strArr) {
            try {
                TrackUtil.advertId = C8110f.m30472g().mo30474a();
                String strM17068k = AbstractC4064f.m17068k(AbstractC8160a.m30717b());
                AbstractC4064f.m17072o(AbstractC8160a.m30717b());
                return strM17068k;
            } catch (Exception e11) {
                AbstractC8190i.m30866d(AbstractC8109e.f24955a, e11, new Object[0]);
                return null;
            }
        }

        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(String str) {
            C8108d.m30453f().m30461n(this.f24957a, this.f24958b, this.f24959c, this.f24960d, str);
        }
    }

    /* renamed from: b */
    public static String m30464b(WebView webView) {
        StringBuilder sb2 = new StringBuilder();
        try {
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        if (webView == null) {
            sb2.append(System.getProperty("http.agent") + " AliApp(AE");
            if (AbstractC21585b.c.m69241e()) {
                sb2.append("-PD");
            }
            sb2.append("/");
            sb2.append(AbstractC21585b.b.m69236b());
            sb2.append(")");
            sb2.append(" AE_LANG(");
            sb2.append(C4886a.m20334a().replace("_", "-"));
            sb2.append(")");
            return sb2.toString();
        }
        sb2.append(webView.getSettings().getUserAgentString() + " AliApp(AE");
        if (AbstractC21585b.c.m69241e()) {
            sb2.append("-PD");
        }
        sb2.append("/");
        sb2.append(AbstractC21585b.b.m69236b());
        sb2.append(")");
        sb2.append(" AE_LANG(");
        sb2.append(C4886a.m20334a().replace("_", "-"));
        sb2.append(")");
        String string = sb2.toString();
        f24956b = string;
        return string;
    }

    /* renamed from: c */
    public static String m30465c(InterfaceC17370c interfaceC17370c) {
        StringBuilder sb2 = new StringBuilder();
        try {
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
        if (interfaceC17370c == null) {
            sb2.append(System.getProperty("http.agent") + " AliApp(AE");
            if (AbstractC21585b.c.m69241e()) {
                sb2.append("-PD");
            }
            sb2.append("/");
            sb2.append(AbstractC21585b.b.m69236b());
            sb2.append(")");
            sb2.append(" AE_LANG(");
            sb2.append(C4886a.m20334a().replace("_", "-"));
            sb2.append(")");
            return sb2.toString();
        }
        sb2.append(interfaceC17370c.getUserAgentString() + " AliApp(AE");
        if (AbstractC21585b.c.m69241e()) {
            sb2.append("-PD");
        }
        sb2.append("/");
        sb2.append(AbstractC21585b.b.m69236b());
        sb2.append(")");
        sb2.append(" AE_LANG(");
        sb2.append(C4886a.m20334a().replace("_", "-"));
        sb2.append(")");
        String string = sb2.toString();
        f24956b = string;
        return string;
    }

    /* renamed from: d */
    public static void m30466d(ActiveSource activeSource, String str, ReferrerSrc referrerSrc) {
        String str2 = "";
        try {
            C7039f c7039f = C7039f.f22165a;
            if (c7039f.mo26839a()) {
                str2 = c7039f.m26850i().loginId;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        new a(activeSource, referrerSrc, str, str2).execute(new String[0]);
    }

    /* renamed from: e */
    public static void m30467e(String str) {
        m30466d(null, str, null);
    }
}
