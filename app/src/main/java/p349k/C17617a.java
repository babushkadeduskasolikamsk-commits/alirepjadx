package p349k;

import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.extension.UCCore;
import com.taobao.orange.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p202f.C14319a;
import p202f.C14321c;
import p235g0.AbstractC14671l;

/* renamed from: k.a */
/* loaded from: classes3.dex */
public class C17617a implements ValueCallback {

    /* renamed from: b */
    public static boolean f50806b = false;

    /* renamed from: c */
    public static String f50807c = "";

    /* renamed from: d */
    public static boolean f50808d = true;

    /* renamed from: a */
    public StringBuilder f50809a = new StringBuilder();

    /* renamed from: b */
    public final String m57474b(C14321c.a aVar) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cver", 1);
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("u4_collect_url_query", aVar.f42298a);
            jSONObject3.put("u4_collect_url_query", aVar.f42299b);
            jSONObject3.put("u4_bkpg_sampling_rate", aVar.f42300c);
            jSONObject3.put("u4_t1t3detail_sampling_rate", aVar.f42301d);
            jSONObject3.put("u4_resloadfail_sampling_rate", aVar.f42302e);
            jSONObject3.put("u4_xhr_sampling_rate", aVar.f42303f);
            jSONObject3.put("u4_jserr_sampling_rate", aVar.f42304g);
            jSONObject3.put("u4_har_sampling_rate", aVar.f42305h);
            jSONObject2.put("common", jSONObject3);
            jSONObject.put("config", jSONObject2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: c */
    public final void m57475c() {
        HashMap map = new HashMap();
        map.put("log_upload_callback", this);
        UCCore.notifyCoreEvent(14, map);
    }

    /* renamed from: d */
    public void m57476d(C14321c c14321c) {
        if (f50806b) {
            return;
        }
        f50806b = true;
        if (TextUtils.isEmpty(c14321c.f42290a)) {
            return;
        }
        AbstractC14671l.m51719a("UCHA", "initHAParam " + c14321c.f42290a);
        HashMap map = new HashMap();
        map.put("context", C14319a.f42267y.getApplicationContext());
        map.put("appid", c14321c.f42290a);
        map.put("app_secret", c14321c.f42291b);
        map.put("log_upload_mode", Integer.valueOf(c14321c.f42293d));
        map.put("config_update_mode", Integer.valueOf(c14321c.f42294e));
        map.put(BuildConfig.BUILD_TYPE, Boolean.valueOf(c14321c.f42292c));
        Integer num = c14321c.f42295f;
        if (num != null) {
            map.put("record_accumulation_time", num);
        }
        String str = c14321c.f42296g;
        if (str != null) {
            map.put("gate_way", str);
        }
        Boolean bool = c14321c.f42297h;
        if (bool != null) {
            map.put("gate_way_https", bool);
        }
        UCCore.notifyCoreEvent(13, map);
        if (c14321c.f42293d == 1) {
            m57475c();
        }
        if (c14321c.f42294e == 1) {
            m57478f();
        }
    }

    @Override // android.webkit.ValueCallback
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onReceiveValue(Pair pair) {
        Map map = (Map) ((Message) pair.first).obj;
        String str = (String) map.get("log_type");
        String str2 = (String) map.get("log_data");
        String str3 = (String) map.get("link_key");
        String str4 = (String) map.get("link_id");
        if (TextUtils.equals("pvuv", str)) {
            return;
        }
        if (TextUtils.isEmpty(f50807c)) {
            f50807c = str4;
        }
        boolean z11 = !f50808d || TextUtils.equals(str3, "bkpg");
        if (!TextUtils.equals(str4, f50807c)) {
            m57473a();
            StringBuilder sb2 = this.f50809a;
            sb2.delete(0, sb2.length());
            if (z11) {
                f50807c = str4;
                this.f50809a.append(str2);
            }
        } else if (z11) {
            StringBuilder sb3 = this.f50809a;
            sb3.append(str2);
            sb3.append("\n");
        }
        if (TextUtils.equals("bkpg", str3)) {
            AbstractC14671l.m51722d("UCHA", "linkID:[" + str4 + "];logData:[" + str2 + "]");
            return;
        }
        AbstractC14671l.m51727i("UCHA", "linkID:[" + str4 + "];logData:[" + str2 + "]");
    }

    /* renamed from: f */
    public final void m57478f() {
        HashMap map = new HashMap();
        map.put("bver", C14319a.m50505e().m50509c());
        UCCore.notifyCoreEvent(15, map);
        try {
            UCCore.notifyCoreEvent(16, new JSONObject(m57474b(C14319a.m50505e().m50510d())));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: a */
    public void m57473a() {
    }
}
