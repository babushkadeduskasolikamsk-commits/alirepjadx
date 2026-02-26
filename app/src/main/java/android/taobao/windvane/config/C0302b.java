package android.taobao.windvane.config;

import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;
import p202f.AbstractC14326h;
import p202f.AbstractC14329k;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;

/* renamed from: android.taobao.windvane.config.b */
/* loaded from: classes.dex */
public class C0302b {

    /* renamed from: b */
    public static volatile C0302b f767b;

    /* renamed from: a */
    public String f768a = "";

    /* renamed from: android.taobao.windvane.config.b$a */
    public class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f769a;

        /* renamed from: b */
        public final /* synthetic */ String f770b;

        public a(WVConfigUpdateCallback wVConfigUpdateCallback, String str) {
            this.f769a = wVConfigUpdateCallback;
            this.f770b = str;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            WVConfigUpdateCallback wVConfigUpdateCallback = this.f769a;
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo953a(this.f770b, str);
                this.f769a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
            }
            AbstractC14671l.m51719a("WVDomainConfig", "update domain failed! : " + str);
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (this.f769a == null) {
                return;
            }
            if (c0306d == null || c0306d.m988b() == null) {
                this.f769a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                if (!C0302b.this.m965e(str)) {
                    this.f769a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
                } else {
                    AbstractC14661b.m51683m("wv_main_config", "domainwv-data", str);
                    this.f769a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 1);
                }
            } catch (UnsupportedEncodingException e11) {
                this.f769a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
                AbstractC14671l.m51722d("WVDomainConfig", "config encoding error. " + e11.getMessage());
            }
        }
    }

    /* renamed from: c */
    public static C0302b m962c() {
        if (f767b == null) {
            synchronized (C0302b.class) {
                try {
                    if (f767b == null) {
                        f767b = new C0302b();
                    }
                } finally {
                }
            }
        }
        return f767b;
    }

    /* renamed from: b */
    public String m963b() {
        return this.f768a;
    }

    /* renamed from: d */
    public void m964d() {
        m965e(AbstractC14661b.m51679i("wv_main_config", "domainwv-data"));
    }

    /* renamed from: e */
    public final boolean m965e(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
        if (TextUtils.isEmpty(strOptString)) {
            return false;
        }
        String strOptString2 = jSONObject.optString("aliDomain", "");
        String strOptString3 = jSONObject.optString("thirdPartyDomain", "");
        String strOptString4 = jSONObject.optString("supportDownloadDomain", "");
        String strOptString5 = jSONObject.optString("forbiddenDomain", "");
        String strOptString6 = jSONObject.optString("allowAccessDomain", "");
        this.f768a = jSONObject.optString("forbiddenDomainRedirectURL", "");
        if (!TextUtils.isEmpty(strOptString2)) {
            AbstractC14329k.f42412e = strOptString2;
            AbstractC14329k.f42413f = null;
        }
        if (!TextUtils.isEmpty(strOptString3)) {
            AbstractC14329k.f42416i = strOptString3;
            AbstractC14329k.f42417j = null;
        }
        if (!TextUtils.isEmpty(strOptString4)) {
            AbstractC14329k.f42418k = strOptString4;
            AbstractC14329k.f42419l = null;
        }
        if (!TextUtils.isEmpty(strOptString6)) {
            AbstractC14329k.f42420m = strOptString6;
            AbstractC14329k.f42421n = null;
        }
        if (!TextUtils.isEmpty(strOptString5)) {
            AbstractC14329k.f42414g = strOptString5;
            AbstractC14329k.f42415h = null;
            if (!TextUtils.isEmpty(this.f768a) && AbstractC14329k.m50547b(this.f768a)) {
                this.f768a = "";
            }
        }
        AbstractC14329k.f42422o = strOptString;
        return true;
    }

    /* renamed from: f */
    public void m966f(WVConfigUpdateCallback wVConfigUpdateCallback, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = WVConfigManager.m939m().m943k("2", AbstractC14329k.f42422o, AbstractC14326h.m50537c(), str2);
        }
        C0303a.m971d().m974c(str, new a(wVConfigUpdateCallback, str));
    }
}
