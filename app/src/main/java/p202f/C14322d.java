package p202f;

import android.app.Application;
import android.os.Environment;
import android.text.TextUtils;
import com.p125uc.webview.export.CDParamKeys;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.File;
import org.json.JSONObject;
import p235g0.AbstractC14671l;

/* renamed from: f.d */
/* loaded from: classes.dex */
public class C14322d {

    /* renamed from: l */
    public static final String[] f42306l = {"com.taobao.taobao", "com.youku.phone"};

    /* renamed from: m */
    public static final String[] f42307m = {"com.taobao.taobao"};

    /* renamed from: n */
    public static final String[] f42308n = {"com.tmall.wireless", "com.youku.phone", "com.huawei.hwvplayer.youku", "cn.damai"};

    /* renamed from: a */
    public String f42309a;

    /* renamed from: b */
    public String f42310b;

    /* renamed from: c */
    public String f42311c;

    /* renamed from: d */
    public String f42312d;

    /* renamed from: e */
    public String f42313e;

    /* renamed from: f */
    public String f42314f;

    /* renamed from: g */
    public String f42315g;

    /* renamed from: h */
    public String f42316h;

    /* renamed from: i */
    public String f42317i = "";

    /* renamed from: j */
    public String f42318j = "0^^*,map,video,camera,ai-camera,canvas";

    /* renamed from: k */
    public String f42319k = "20000";

    public C14322d(String str) {
        m50532i(str);
    }

    /* renamed from: a */
    public static boolean m50524a() {
        Application application = C14319a.f42267y;
        if (application != null) {
            return m50528f(application.getPackageName(), f42308n);
        }
        return false;
    }

    /* renamed from: b */
    public static String m50525b() {
        m50526d();
        return "";
    }

    /* renamed from: d */
    public static boolean m50526d() {
        Application application = C14319a.f42267y;
        if (application != null) {
            return m50528f(application.getPackageName(), f42307m);
        }
        return false;
    }

    /* renamed from: e */
    public static boolean m50527e() {
        Application application = C14319a.f42267y;
        if (application != null) {
            return m50528f(application.getPackageName(), f42306l);
        }
        return false;
    }

    /* renamed from: f */
    public static boolean m50528f(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: g */
    public static boolean m50529g() {
        return m50524a() || m50526d();
    }

    /* renamed from: c */
    public final String m50530c(String str) {
        return new File(Environment.getExternalStorageDirectory().getAbsolutePath(), str).getAbsolutePath();
    }

    /* renamed from: h */
    public final boolean m50531h(String str) {
        return !TextUtils.isEmpty(str);
    }

    /* renamed from: i */
    public void m50532i(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            AbstractC14671l.m51719a("UCParamData", str);
            JSONObject jSONObject = new JSONObject(str);
            this.f42309a = m50530c(jSONObject.optString("sdCopyPathCd", "/alipay/com.eg.android.AlipayGphone/"));
            this.f42310b = jSONObject.optString("hostUcmVersionsCd", "");
            this.f42311c = jSONObject.optString("scLoadPolicyCd", m50529g() ? CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE : "");
            this.f42312d = jSONObject.optString("scCopyToSdcardCd", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.f42313e = jSONObject.optString("thirtyUcmVersionsCd", m50525b());
            this.f42314f = jSONObject.optString("scPkgNames", "com.eg.android.AlipayGphone^^com.taobao.taobao");
            this.f42315g = jSONObject.optString("scStillUpd", MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES);
            this.f42316h = jSONObject.optString("scWaitMilts", m50529g() ? "1" : "600000");
            this.f42317i = jSONObject.optString("u4FocusAutoPopupInputHostList", this.f42317i);
            this.f42319k = jSONObject.optString("ucPageTimerCount", this.f42319k);
        } catch (Throwable unused) {
            AbstractC14671l.m51741w("UCParamData", "failed to parse uc params", str);
        }
    }

    /* renamed from: j */
    public boolean m50533j() {
        return m50531h(this.f42309a) && m50531h(this.f42313e) && m50531h(this.f42314f) && CDParamKeys.CD_VALUE_LOAD_POLICY_SHARE_CORE.equals(this.f42311c);
    }

    /* renamed from: k */
    public boolean m50534k() {
        return m50531h(this.f42312d) && m50531h(this.f42309a) && m50531h(this.f42310b);
    }
}
