package p202f;

import android.taobao.windvane.config.WVConfigManager;
import android.text.TextUtils;
import com.taobao.orange.OrangeConfig;
import com.taobao.orange.OrangeConfigListenerV1;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;

/* renamed from: f.i */
/* loaded from: classes.dex */
public class C14327i implements InterfaceC14320b {

    /* renamed from: c */
    public static volatile C14327i f42399c;

    /* renamed from: a */
    public AtomicBoolean f42400a = new AtomicBoolean(false);

    /* renamed from: b */
    public String f42401b = "";

    /* renamed from: f.i$a */
    public class a implements OrangeConfigListenerV1 {
        public a() {
        }

        @Override // com.taobao.orange.OrangeConfigListenerV1
        public void onConfigUpdate(String str, boolean z11) throws JSONException {
            Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
            if (configs.size() == 0) {
                WVConfigManager.m939m().m951t(str, "");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, String> entry : configs.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
                jSONObject.put("appVersion", C14319a.m50505e().m50509c());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            WVConfigManager.m939m().m951t(str, jSONObject.toString());
            AbstractC14671l.m51727i("WVConfig", "receive name=[" + str + "]; config=[" + jSONObject.toString() + "]");
        }
    }

    /* renamed from: b */
    public static C14327i m50539b() {
        if (f42399c == null) {
            synchronized (C14327i.class) {
                try {
                    if (f42399c == null) {
                        f42399c = new C14327i();
                    }
                } finally {
                }
            }
        }
        return f42399c;
    }

    @Override // p202f.InterfaceC14320b
    /* renamed from: a */
    public void mo50523a(String str) {
        AbstractC14671l.m51727i("WVCookieConfig", "receive cookie config = [" + str + "]");
        m50541d(str);
        AbstractC14661b.m51683m("wv_main_config", "cookie_black_list", str);
    }

    /* renamed from: c */
    public void m50540c() {
        if (this.f42400a.compareAndSet(false, true)) {
            String strM51679i = AbstractC14661b.m51679i("wv_main_config", "cookie_black_list");
            AbstractC14671l.m51727i("WVCookieConfig", "get cookie config local = [" + strM51679i + "]");
            m50541d(strM51679i);
            try {
                OrangeConfig.getInstance().registerListener(new String[]{"cookie_black_list"}, new a());
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: d */
    public final void m50541d(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
            jSONObject = null;
        }
        if (jSONObject != null) {
            this.f42401b = jSONObject.optString("cookieBlackList", this.f42401b);
        }
    }
}
