package android.taobao.windvane.config;

import android.os.Build;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p142d0.C13871d;
import p202f.AbstractC14326h;
import p202f.C14319a;
import p202f.C14322d;
import p202f.C14324f;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.config.a */
/* loaded from: classes.dex */
public class C0301a {

    /* renamed from: b */
    public static final C14324f f761b = new C14324f();

    /* renamed from: c */
    public static volatile C0301a f762c = null;

    /* renamed from: a */
    public String f763a = "{}";

    /* renamed from: android.taobao.windvane.config.a$a */
    public class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f764a;

        /* renamed from: b */
        public final /* synthetic */ String f765b;

        public a(WVConfigUpdateCallback wVConfigUpdateCallback, String str) {
            this.f764a = wVConfigUpdateCallback;
            this.f765b = str;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            WVConfigUpdateCallback wVConfigUpdateCallback = this.f764a;
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo953a(this.f765b, str);
                this.f764a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
            }
            AbstractC14671l.m51719a("WVCommonConfig", "update common failed! : " + str);
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (this.f764a == null) {
                return;
            }
            if (c0306d == null || c0306d.m988b() == null) {
                this.f764a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                if ("3".equals(C14319a.f42266x)) {
                    C0301a.this.f763a = str;
                }
                int iM958d = C0301a.this.m958d(str);
                if (iM958d <= 0) {
                    this.f764a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
                } else {
                    AbstractC14661b.m51683m("wv_main_config", "commonwv-data", str);
                    this.f764a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, iM958d);
                }
            } catch (UnsupportedEncodingException e11) {
                this.f764a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
                AbstractC14671l.m51722d("WVCommonConfig", "config encoding error. " + e11.getMessage());
            }
        }
    }

    /* renamed from: b */
    public static C0301a m956b() {
        if (f762c == null) {
            synchronized (C0301a.class) {
                try {
                    if (f762c == null) {
                        f762c = new C0301a();
                    }
                } finally {
                }
            }
        }
        return f762c;
    }

    /* renamed from: c */
    public void m957c() {
        m958d(AbstractC14661b.m51679i("wv_main_config", "commonwv-data"));
    }

    /* renamed from: d */
    public final int m958d(String str) {
        JSONObject jSONObject;
        C14322d c14322d;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return 0;
        }
        String strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
        if (TextUtils.isEmpty(strOptString)) {
            return 0;
        }
        C14324f c14324f = f761b;
        c14324f.f42367a = strOptString;
        long jOptLong = jSONObject.optLong("configUpdateInterval", 0L);
        if (jOptLong >= 0) {
            c14324f.f42370c = jOptLong;
            WVConfigManager.m939m().m948q(jOptLong);
        }
        c14324f.f42369b = jSONObject.optDouble("packagePriorityWeight", 0.1d);
        c14324f.f42371d = jSONObject.optInt("packageAppStatus", 2);
        c14324f.f42372e = jSONObject.optInt("monitorStatus", 2);
        c14324f.f42373f = jSONObject.optInt("urlRuleStatus", 2);
        c14324f.f42349I = jSONObject.optInt("packageMaxAppCount", 100);
        c14324f.f42374g = jSONObject.optString("urlScheme", OConstant.HTTP).replace(StringUtils.PROCESS_POSTFIX_DELIMITER, "");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("verifySampleRate");
        if (jSONObjectOptJSONObject != null) {
            c14324f.f42375h = jSONObjectOptJSONObject.toString();
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("monitoredApps");
        if (jSONArrayOptJSONArray != null) {
            String[] strArr = new String[jSONArrayOptJSONArray.length()];
            for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                try {
                    strArr[i11] = jSONArrayOptJSONArray.getString(i11);
                } catch (JSONException e11) {
                    AbstractC14671l.m51724f("WVCommonConfig", "obtain monitoredApp error ==>", e11.getMessage());
                }
            }
            f761b.f42376i = strArr;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("aliNetworkDegradeDomains");
        if (jSONArrayOptJSONArray2 != null) {
            String[] strArr2 = new String[jSONArrayOptJSONArray2.length()];
            for (int i12 = 0; i12 < jSONArrayOptJSONArray2.length(); i12++) {
                try {
                    strArr2[i12] = jSONArrayOptJSONArray2.getString(i12);
                } catch (JSONException e12) {
                    AbstractC14671l.m51724f("WVCommonConfig", "obtain needDegradeDomains error ==>", e12.getMessage());
                }
            }
            f761b.f42377j = strArr2;
        }
        String strOptString2 = jSONObject.optString("disableInstallPeriod");
        if (!TextUtils.isEmpty(strOptString2)) {
            String[] strArrSplit = strOptString2.trim().split("-");
            if (strArrSplit.length == 2) {
                if (strArrSplit[0].matches("^[0-9]*$")) {
                    f761b.f42378k = Long.parseLong(strArrSplit[0]);
                }
                if (strArrSplit[1].matches("^[0-9]*$")) {
                    f761b.f42379l = Long.parseLong(strArrSplit[1]);
                }
            }
        }
        String strOptString3 = jSONObject.optString("ucParam", "");
        if (!TextUtils.isEmpty(strOptString3) && (c14322d = f761b.f42387t) != null) {
            c14322d.m50532i(strOptString3);
        }
        C14324f c14324f2 = f761b;
        c14324f2.f42388u = jSONObject.optBoolean("enableUCShareCore", true);
        c14324f2.f42382o = jSONObject.optBoolean("useSystemWebView", false);
        c14324f2.f42380m = jSONObject.optDouble("ucsdk_alinetwork_rate", 1.0d);
        c14324f2.f42381n = jSONObject.optDouble("ucsdk_image_strategy_rate", 1.0d);
        c14324f2.f42383p = jSONObject.optString("cookieUrlRule", "");
        c14324f2.f42384q = jSONObject.optString("ucCoreUrl", "");
        c14324f2.f42389v = jSONObject.optString("shareBlankList", "");
        c14324f2.f42348H = jSONObject.optString("excludeUCVersions", "1.12.11.0, 1.15.15.0, 1.14.13.0, 1.13.12.0");
        c14324f2.f42385r = jSONObject.optBoolean("isOpenCombo", false);
        c14324f2.f42386s = jSONObject.optBoolean("isCheckCleanup", true);
        c14324f2.f42345E = jSONObject.optBoolean("isAutoRegisterApp", false);
        c14324f2.f42346F = jSONObject.optBoolean("isUseTBDownloader", true);
        c14324f2.f42347G = jSONObject.optBoolean("isUseAliNetworkDelegate", true);
        c14324f2.f42390w = jSONObject.optInt("packageDownloadLimit", 30);
        c14324f2.f42391x = jSONObject.optInt("packageAccessInterval", SecExceptionCode.SEC_ERROR_ORANGE);
        c14324f2.f42392y = jSONObject.optInt("packageRemoveInterval", 432000000);
        c14324f2.f42393z = jSONObject.optInt("recoveryInterval", 432000000);
        c14324f2.f42342B = jSONObject.optInt("customsComboLimit", 1);
        c14324f2.f42341A = jSONObject.optInt("customsDirectQueryLimit", 10);
        c14324f2.f42343C = jSONObject.optString("packageZipPrefix", "");
        c14324f2.f42344D = jSONObject.optString("packageZipPreviewPrefix", "");
        c14324f2.f42353M = jSONObject.optBoolean("ucSkipOldKernel", true);
        c14324f2.f42352L = jSONObject.optBoolean("useUCPlayer", false);
        c14324f2.f42354N = jSONObject.optBoolean("enableUCPrecache", false);
        c14324f2.f42355O = jSONObject.optString("precachePackageName", "");
        c14324f2.f42356P = jSONObject.optBoolean("enableUCPrecacheDoc", false);
        c14324f2.f42357Q = jSONObject.optInt("initUCCorePolicy", c14324f2.f42357Q);
        c14324f2.f42358R = jSONObject.optInt("initWebPolicy", 19);
        c14324f2.f42363W = jSONObject.optString("initOldCoreVersions", "3.*");
        c14324f2.f42359S = jSONObject.optInt("webMultiPolicy", c14324f2.f42359S);
        c14324f2.f42360T = jSONObject.optInt("gpuMultiPolicy", c14324f2.f42360T);
        c14324f2.f42361U = jSONObject.optInt("ucMultiTimeOut", 8000);
        c14324f2.f42362V = jSONObject.optBoolean("ucMultiServiceSpeedUp", false);
        c14324f2.f42365Y = jSONObject.optInt("downloadCoreType", c14324f2.f42365Y);
        c14324f2.f42366Z = jSONObject.optBoolean("openLog", false);
        m959e(jSONObject);
        C13871d.m49175c().m49178d(6012);
        return jSONObject.length();
    }

    /* renamed from: e */
    public final void m959e(JSONObject jSONObject) {
        String[] strArrSplit;
        try {
            C14324f c14324f = f761b;
            c14324f.f42350J = jSONObject.optInt("zipDegradeMode", 0);
            c14324f.f42351K = jSONObject.optString("zipDegradeList", "");
            String str = Build.BRAND + "@" + Build.VERSION.RELEASE;
            String str2 = c14324f.f42351K;
            if (TextUtils.isEmpty(str2) || (strArrSplit = str2.split(",")) == null) {
                return;
            }
            for (String str3 : strArrSplit) {
                if (str.equalsIgnoreCase(str3)) {
                    AbstractC14671l.m51722d("WVCommonConfig", "Degrade unzip: " + str);
                    C14324f c14324f2 = f761b;
                    c14324f2.f42368a0 = true;
                    if (c14324f2.f42350J == 2) {
                        c14324f2.f42371d = 0;
                        AbstractC14671l.m51739u("WVCommonConfig", "Disable package app");
                        return;
                    }
                    return;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: f */
    public void m960f(WVConfigUpdateCallback wVConfigUpdateCallback, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = WVConfigManager.m939m().m943k("1", f761b.f42367a, AbstractC14326h.m50537c(), str2);
            if ("3".equals(C14319a.f42266x)) {
                str = WVConfigManager.m939m().m943k("1", "0", AbstractC14326h.m50537c(), str2);
            }
        }
        C0303a.m971d().m974c(str, new a(wVConfigUpdateCallback, str));
    }
}
