package p538r;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.packageapp.zipapp.data.ZipUpdateInfoEnum;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p202f.AbstractC14326h;
import p202f.C14319a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p662v.C22309a;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23082f;

/* renamed from: r.a */
/* loaded from: classes3.dex */
public class C20564a {

    /* renamed from: d */
    public static volatile C20564a f60560d;

    /* renamed from: a */
    public String f60561a = "0";

    /* renamed from: b */
    public int f60562b = 0;

    /* renamed from: c */
    public int f60563c = 0;
    public String customConfig = "{}";

    /* renamed from: r.a$a */
    public class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f60564a;

        /* renamed from: b */
        public final /* synthetic */ List f60565b;

        /* renamed from: c */
        public final /* synthetic */ String f60566c;

        public a(WVConfigUpdateCallback wVConfigUpdateCallback, List list, String str) {
            this.f60564a = wVConfigUpdateCallback;
            this.f60565b = list;
            this.f60566c = str;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            C20564a.m65750b(C20564a.this);
            if (this.f60564a != null && C20564a.this.f60562b == 0) {
                this.f60564a.mo953a(this.f60566c, str);
                this.f60564a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
            }
            AbstractC14671l.m51719a("WVCustomPackageAppConfig", "update custom package failed! : " + str);
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            C20564a.m65750b(C20564a.this);
            if (c0306d == null || c0306d.m988b() == null) {
                if (this.f60564a == null || C20564a.this.f60562b != 0) {
                    return;
                }
                this.f60564a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
                return;
            }
            try {
                if (C20564a.this.m65755g(new String(c0306d.m988b(), OConstant.UTF_8), this.f60565b)) {
                    if (this.f60564a == null || C20564a.this.f60562b != 0) {
                        return;
                    }
                    this.f60564a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, C20564a.this.f60563c);
                    return;
                }
                if (this.f60564a == null || C20564a.this.f60562b != 0) {
                    return;
                }
                this.f60564a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
            } catch (Exception e11) {
                if (this.f60564a != null && C20564a.this.f60562b == 0) {
                    this.f60564a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
                }
                AbstractC14671l.m51722d("WVCustomPackageAppConfig", "config encoding error. " + e11.getMessage());
            }
        }
    }

    /* renamed from: r.a$b */
    public class b extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f60568a;

        /* renamed from: b */
        public final /* synthetic */ List f60569b;

        /* renamed from: c */
        public final /* synthetic */ String f60570c;

        /* renamed from: d */
        public final /* synthetic */ String f60571d;

        public b(WVConfigUpdateCallback wVConfigUpdateCallback, List list, String str, String str2) {
            this.f60568a = wVConfigUpdateCallback;
            this.f60569b = list;
            this.f60570c = str;
            this.f60571d = str2;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            WVConfigUpdateCallback wVConfigUpdateCallback = this.f60568a;
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo953a(this.f60571d, str);
                this.f60568a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
            }
            AbstractC14671l.m51719a("WVCustomPackageAppConfig", "update custom package failed! : " + str);
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (c0306d == null || c0306d.m988b() == null) {
                WVConfigUpdateCallback wVConfigUpdateCallback = this.f60568a;
                if (wVConfigUpdateCallback != null) {
                    wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
                    return;
                }
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                if ("3".equals(C14319a.f42266x)) {
                    AbstractC14671l.m51727i("ZCache", "custom 3.0");
                    C20564a.this.customConfig = str;
                    this.f60568a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 0);
                    return;
                }
                if (!C20564a.this.m65756h(str, this.f60569b)) {
                    WVConfigUpdateCallback wVConfigUpdateCallback2 = this.f60568a;
                    if (wVConfigUpdateCallback2 != null) {
                        wVConfigUpdateCallback2.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
                        return;
                    }
                    return;
                }
                List list = this.f60569b;
                if (list != null && list.size() > 0) {
                    C20564a.this.m65757i(this.f60569b, this.f60568a, this.f60570c);
                    return;
                }
                WVConfigUpdateCallback wVConfigUpdateCallback3 = this.f60568a;
                if (wVConfigUpdateCallback3 != null) {
                    wVConfigUpdateCallback3.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 0);
                }
            } catch (UnsupportedEncodingException e11) {
                WVConfigUpdateCallback wVConfigUpdateCallback4 = this.f60568a;
                if (wVConfigUpdateCallback4 != null) {
                    wVConfigUpdateCallback4.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
                }
                AbstractC14671l.m51722d("WVCustomPackageAppConfig", "config encoding error. " + e11.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static /* synthetic */ int m65750b(C20564a c20564a) {
        int i11 = c20564a.f60562b - 1;
        c20564a.f60562b = i11;
        return i11;
    }

    public static C20564a getInstance() {
        if (f60560d == null) {
            synchronized (C20564a.class) {
                try {
                    if (f60560d == null) {
                        f60560d = new C20564a();
                    }
                } finally {
                }
            }
        }
        return f60560d;
    }

    /* renamed from: g */
    public final boolean m65755g(String str, List list) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\\n\\\n")) == null || strArrSplit.length == 0 || strArrSplit.length != list.size()) {
            return false;
        }
        C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
        Iterator it = list.iterator();
        for (String str2 : strArrSplit) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                if (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String str3 = (String) it.next();
                    if (next.equals("i") && jSONObject.optInt(next, -1) == -1) {
                        C22604c appInfo = locGlobalConfig.getAppInfo(str3);
                        if (appInfo == null) {
                            appInfo = new C22604c();
                        }
                        appInfo.name = str3;
                        appInfo.isOptional = true;
                        appInfo.status = C23082f.ZIP_REMOVED;
                        appInfo.f67215f |= 4096;
                    } else {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                C22604c appInfo2 = locGlobalConfig.getAppInfo(next);
                                if (appInfo2 == null) {
                                    appInfo2 = new C22604c();
                                }
                                appInfo2.f67218v = strOptString;
                                appInfo2.name = next;
                                appInfo2.f67216s = jSONObjectOptJSONObject.optLong("s", 0L);
                                appInfo2.f67215f = jSONObjectOptJSONObject.optLong("f", 5L);
                                appInfo2.f67217t = jSONObjectOptJSONObject.optLong("t", 0L);
                                appInfo2.f67219z = jSONObjectOptJSONObject.optString("z", "");
                                appInfo2.isOptional = true;
                            }
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        AbstractC14671l.m51737s("WVCustomPackageAppConfig", "解析成功 combo 一次");
        C22309a.saveGlobalConfigToloc(locGlobalConfig);
        return true;
    }

    public String getConfigUrl(List<String> list, String str) {
        Iterator<String> it = list.iterator();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(WVConfigManager.m939m().m941i());
        sb2.append("/appconfig/");
        sb2.append(str);
        sb2.append("/");
        String str2 = "a";
        String strM51680j = AbstractC14661b.m51680j("wv_main_config", "abt", "a");
        char cCharAt = strM51680j.charAt(0);
        if ('a' <= cCharAt && cCharAt <= 'c') {
            str2 = strM51680j;
        }
        sb2.append(str2);
        sb2.append("/");
        if (list.size() > 1) {
            sb2.append("??");
        }
        for (int i11 = 0; i11 < C0301a.f761b.f42342B && it.hasNext(); i11++) {
            if (i11 != 0) {
                sb2.append(",");
            }
            sb2.append(it.next());
            sb2.append("/app.json");
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public final boolean m65756h(String str, List list) {
        JSONObject jSONObject;
        String strOptString;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
        try {
            jSONObject = new JSONObject(str);
            strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "0");
            this.f60561a = strOptString;
        } catch (JSONException unused) {
        }
        if ("0".equals(strOptString)) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("apps");
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            long jOptLong = jSONObjectOptJSONObject.optLong(next, 0L);
            if (jOptLong != 0) {
                new C22604c();
                C22604c appInfo = locGlobalConfig.getAppInfo(next);
                if (appInfo != null) {
                    if (jOptLong <= appInfo.f67216s) {
                        list.remove(next);
                    }
                    appInfo.f67216s = jOptLong;
                }
            }
        }
        C22309a.saveGlobalConfigToloc(locGlobalConfig);
        return true;
    }

    /* renamed from: i */
    public final void m65757i(List list, WVConfigUpdateCallback wVConfigUpdateCallback, String str) {
        Iterator it = list.iterator();
        this.f60562b = 0;
        while (it.hasNext()) {
            this.f60562b++;
            List arrayList = new ArrayList();
            for (int i11 = 0; i11 < C0301a.f761b.f42342B && it.hasNext(); i11++) {
                arrayList.add(it.next());
            }
            m65758j(getConfigUrl(arrayList, str), wVConfigUpdateCallback, arrayList, str);
        }
    }

    /* renamed from: j */
    public final void m65758j(String str, WVConfigUpdateCallback wVConfigUpdateCallback, List list, String str2) {
        C0303a.m971d().m972a(str, new a(wVConfigUpdateCallback, list, str));
    }

    /* renamed from: k */
    public final void m65759k(String str, WVConfigUpdateCallback wVConfigUpdateCallback, List list, String str2) {
        C0303a.m971d().m974c(str, new b(wVConfigUpdateCallback, list, str2, str));
    }

    public synchronized void resetConfig() {
        this.f60561a = "0";
        AbstractC14661b.m51683m("wv_main_config", "customs", "0");
    }

    public void updateCustomConfig(WVConfigUpdateCallback wVConfigUpdateCallback, String str, String str2) {
        if (C0301a.f761b.f42371d != 2) {
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UPDATE_DISABLED, 0);
                return;
            }
            return;
        }
        if ("3".equals(C14319a.f42266x)) {
            m65759k(WVConfigManager.m939m().m943k("6", "0", AbstractC14326h.m50537c(), str2), wVConfigUpdateCallback, null, str2);
            return;
        }
        C22606e locGlobalConfig = C22309a.getLocGlobalConfig();
        ArrayList arrayList = new ArrayList();
        this.f60563c = 0;
        Iterator<Map.Entry<String, C22604c>> it = locGlobalConfig.getAppsTable().entrySet().iterator();
        while (it.hasNext()) {
            C22604c value = it.next().getValue();
            boolean z11 = value.getInfo() == ZipUpdateInfoEnum.ZIP_UPDATE_INFO_DELETE || value.status == C23082f.ZIP_REMOVED;
            if (value.isOptional && !z11) {
                arrayList.add(value.name);
            }
        }
        if (arrayList.isEmpty()) {
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 0);
                return;
            }
            return;
        }
        this.f60563c = arrayList.size();
        Collections.sort(arrayList, Collator.getInstance(Locale.ENGLISH));
        if (C0301a.f761b.f42341A > arrayList.size()) {
            m65757i(arrayList, wVConfigUpdateCallback, str2);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = WVConfigManager.m939m().m943k("6", "0", AbstractC14326h.m50537c(), str2);
        }
        m65759k(str, wVConfigUpdateCallback, arrayList, str2);
    }
}
