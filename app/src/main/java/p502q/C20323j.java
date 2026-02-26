package p502q;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.text.TextUtils;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p142d0.C13868a;
import p142d0.C13870c;
import p142d0.C13871d;
import p142d0.InterfaceC13869b;
import p202f.AbstractC14325g;
import p202f.AbstractC14326h;
import p234g.C14658b;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;

/* renamed from: q.j */
/* loaded from: classes.dex */
public class C20323j {

    /* renamed from: a */
    public static final String f59797a = C20328o.class.getSimpleName();

    /* renamed from: b */
    public static volatile C20323j f59798b = null;
    public C20322i config = new C20322i();

    /* renamed from: q.j$a */
    public class a extends AbstractC14325g {
        public a() {
        }

        @Override // p202f.AbstractC14325g
        public void update(String str, WVConfigUpdateCallback wVConfigUpdateCallback) {
            C20323j.this.m65017d(wVConfigUpdateCallback, str, getSnapshotN());
        }
    }

    /* renamed from: q.j$b */
    public class b extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f59800a;

        /* renamed from: b */
        public final /* synthetic */ String f59801b;

        public b(WVConfigUpdateCallback wVConfigUpdateCallback, String str) {
            this.f59800a = wVConfigUpdateCallback;
            this.f59801b = str;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onError(int i11, String str) {
            WVConfigUpdateCallback wVConfigUpdateCallback = this.f59800a;
            if (wVConfigUpdateCallback != null) {
                wVConfigUpdateCallback.mo953a(this.f59801b, str);
                this.f59800a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UNKNOWN_ERROR, 0);
            }
            AbstractC14671l.m51719a(C20323j.f59797a, "update moniter failed! : " + str);
            super.onError(i11, str);
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (this.f59800a == null) {
                return;
            }
            if (c0306d == null || c0306d.m988b() == null) {
                this.f59800a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                if (!C20323j.this.m65016c(str)) {
                    this.f59800a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
                } else {
                    AbstractC14661b.m51683m("wv_main_config", "monitorwv-data", str);
                    this.f59800a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 1);
                }
            } catch (UnsupportedEncodingException unused) {
                this.f59800a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
            }
        }
    }

    /* renamed from: q.j$c */
    public static class c implements InterfaceC13869b {
        public c() {
        }

        @Override // p142d0.InterfaceC13869b
        public C13870c onEvent(int i11, C13868a c13868a, Object... objArr) {
            if (i11 != 1002) {
                return null;
            }
            try {
                double d11 = C20323j.getInstance().config.perfCheckSampleRate;
                String str = C20323j.getInstance().config.perfCheckURL;
                if (TextUtils.isEmpty("scriptUrl") || d11 <= Math.random()) {
                    return null;
                }
                c13868a.f41215a.evaluateJavascript(String.format("(function(d){var s = d.createElement('script');s.src='%s';d.head.appendChild(s);})(document)", str));
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        public /* synthetic */ c(a aVar) {
            this();
        }
    }

    public static C20323j getInstance() {
        if (f59798b == null) {
            synchronized (C20323j.class) {
                try {
                    if (f59798b == null) {
                        f59798b = new C20323j();
                    }
                } finally {
                }
            }
        }
        return f59798b;
    }

    /* renamed from: c */
    public boolean m65016c(String str) {
        C20322i rule;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C14658b c14658b = new C14658b();
        JSONObject jSONObject = c14658b.m51661a(str).f43529a ? c14658b.f43530b : null;
        if (jSONObject == null || (rule = parseRule(jSONObject.toString())) == null) {
            return false;
        }
        this.config = rule;
        return true;
    }

    /* renamed from: d */
    public final void m65017d(WVConfigUpdateCallback wVConfigUpdateCallback, String str, String str2) {
        if (C0301a.f761b.f42372e != 2) {
            wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.UPDATE_DISABLED, 0);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = WVConfigManager.m939m().m943k("3", this.config.f59794v, AbstractC14326h.m50537c(), str2);
        }
        C0303a.m971d().m974c(str, new b(wVConfigUpdateCallback, str));
    }

    public void init() {
        try {
            String strM51680j = AbstractC14661b.m51680j("wv_main_config", "monitorwv-data", "");
            if (!TextUtils.isEmpty(strM51680j)) {
                this.config = parseRule(strM51680j);
            }
        } catch (Exception unused) {
        }
        WVConfigManager.m939m().m946o("monitor", new a());
        C13871d.m49175c().m49176a(new c(null));
    }

    public C20322i parseRule(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            C20322i c20322i = new C20322i();
            String strOptString = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V, "");
            c20322i.f59794v = strOptString;
            if (TextUtils.isEmpty(strOptString)) {
                return null;
            }
            c20322i.stat.onLoad = jSONObject.optLong("minLoadTime", 0L);
            c20322i.stat.onDomLoad = jSONObject.optLong("minDomLoadTime", 0L);
            c20322i.stat.resTime = jSONObject.optLong("minResTime", 0L);
            c20322i.stat.netstat = jSONObject.optBoolean("reportNetStat", false);
            c20322i.stat.resSample = jSONObject.optInt("resSample", 100);
            c20322i.isErrorBlacklist = jSONObject.optString("errorType", "b").equals("b");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("errorRule");
            if (jSONArrayOptJSONArray != null) {
                for (int i11 = 0; i11 < jSONArrayOptJSONArray.length(); i11++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                    if (jSONObjectOptJSONObject != null) {
                        c20322i.errorRule.add(c20322i.newErrorRuleInstance(jSONObjectOptJSONObject.optString("url", ""), jSONObjectOptJSONObject.optString("msg", ""), jSONObjectOptJSONObject.optString("code", "")));
                    }
                }
            }
            c20322i.perfCheckSampleRate = jSONObject.optDouble("perfCheckSampleRate", 0.0d);
            c20322i.perfCheckURL = jSONObject.optString("perfCheckURL", "");
            return c20322i;
        } catch (JSONException unused) {
            AbstractC14671l.m51722d(f59797a, "parseRule error. content=" + str);
            return null;
        }
    }
}
