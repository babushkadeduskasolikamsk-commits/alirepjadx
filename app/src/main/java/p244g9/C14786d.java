package p244g9;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.sync.C4243b;
import com.alibaba.analytics.core.sync.C4244c;
import com.alibaba.appmonitor.event.EventType;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.aliexpress.module.share.service.ShareConstants;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p129ut.mini.core.sign.IUTRequestAuthentication;
import com.p129ut.mini.core.sign.UTBaseRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecuritySDKRequestAuthentication;
import com.p129ut.mini.core.sign.UTSecurityThridRequestAuthentication;
import com.taobao.tao.log.TLogInitializer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import p293i9.AbstractC15337g;
import p293i9.AbstractC15340j;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17461k;
import p326j9.C17475y;
import p359k9.C17707a;
import p489p9.C20107b;
import p773y8.C23156d;
import p808z8.C23353d;
import p808z8.C23359j;
import p808z8.C23364o;

/* renamed from: g9.d */
/* loaded from: classes4.dex */
public class C14786d implements C23353d.a {

    /* renamed from: a */
    public static C14786d f43704a = new C14786d();

    /* renamed from: g9.d$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f43705a;

        /* renamed from: b */
        public final /* synthetic */ String f43706b;

        public a(String str, String str2) {
            this.f43705a = str;
            this.f43706b = str2;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, IOException {
            C14786d.this.m51954b(this.f43705a, this.f43706b);
        }
    }

    /* renamed from: c */
    public static C14786d m51953c() {
        return f43704a;
    }

    @Override // p808z8.C23353d.a
    /* renamed from: a */
    public void mo49524a(String str, String str2) {
        AbstractC17461k.m57052i("SelfChecker", ExperimentGroupDO.COLUMN_KEY, str, "value", str2);
        C17475y.m57107c().m57108d(null, new a(str, str2), 5000L);
    }

    /* renamed from: b */
    public String m51954b(String str, String str2) throws JSONException, IOException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("current_time", "" + System.currentTimeMillis());
            jSONObject.put("is_init", "" + C23156d.m73331o().m73341J());
            jSONObject.put("sdk_version", "" + C17707a.m57663b().m57664a());
            jSONObject.put("appkey", "" + C23156d.m73331o().m73367h());
            jSONObject.put("secret", "" + C23156d.m73331o().m73393w());
            IUTRequestAuthentication iUTRequestAuthenticationM73392v = C23156d.m73331o().m73392v();
            if (iUTRequestAuthenticationM73392v == null) {
                jSONObject.put("security_mode", ShareConstants.PARAMS_INVALID);
            } else if (iUTRequestAuthenticationM73392v instanceof UTBaseRequestAuthentication) {
                jSONObject.put("security_mode", "1");
            } else if (iUTRequestAuthenticationM73392v instanceof UTSecuritySDKRequestAuthentication) {
                jSONObject.put("security_mode", "2");
            } else if (iUTRequestAuthenticationM73392v instanceof UTSecurityThridRequestAuthentication) {
                jSONObject.put("security_mode", "3");
            }
            jSONObject.put("run_process", AbstractC17449a.m56992d(C23156d.m73331o().m73373k()));
            jSONObject.put("ut_realtime_debug_switch", C23156d.m73331o().m73342L());
            jSONObject.put("ap_realtime_debug_switch", C23156d.m73331o().m73337F());
            jSONObject.put("ap_sampling_seed", C20107b.m64478h().m64486i());
            jSONObject.put("upload_interval", C4244c.m17898s().m17906r());
            m51957f(jSONObject, str2);
            boolean zM17881l = C4243b.m17873h().m17881l();
            jSONObject.put("upload_success", zM17881l);
            jSONObject.put("upload_mode", C4244c.m17898s().m17905q() + "");
            boolean zM73340I = C23156d.m73331o().m73340I();
            jSONObject.put("tnet_degrade", zM73340I);
            if (zM73340I) {
                jSONObject.put("tnet_error_code", AbstractC15337g.f45380b);
            }
            if (!zM17881l) {
                jSONObject.put("http_error_code", AbstractC15340j.f45397a);
            }
            List listM15070i = C23156d.m73331o().m73375l().m15070i(C23359j.class, null, null, -1);
            if (listM15070i != null) {
                for (int i11 = 0; i11 < listM15070i.size(); i11++) {
                    C23359j c23359j = (C23359j) listM15070i.get(i11);
                    jSONObject.put("entity.getGroupname()" + c23359j.m73941d(), c23359j.m73939a());
                }
            }
        } catch (Throwable th2) {
            try {
                jSONObject.put("resport_error", th2.getLocalizedMessage() + "");
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        String string = jSONObject.toString();
        m51956e(string);
        return string;
    }

    /* renamed from: d */
    public void m51955d() {
        C23353d.m73898h().m73905k("selfcheck", this);
    }

    /* renamed from: e */
    public void m51956e(String str) throws IOException {
        File externalFilesDir;
        Context contextM73373k = C23156d.m73331o().m73373k();
        if (contextM73373k == null || (externalFilesDir = contextM73373k.getExternalFilesDir(TLogInitializer.DEFAULT_DIR)) == null) {
            return;
        }
        File file = new File(externalFilesDir.getAbsolutePath() + File.separator + "analytics.log");
        if (file.exists()) {
            file.delete();
        } else {
            try {
                if (!externalFilesDir.exists()) {
                    file.getParentFile().mkdirs();
                }
                file.createNewFile();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (Throwable unused) {
            AbstractC17461k.m57050g();
        }
    }

    /* renamed from: f */
    public final void m51957f(JSONObject jSONObject, String str) {
        String str2;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(IWaStat.KEY_CHECK_PARAM);
            String str3 = null;
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("ap");
                if (jSONObjectOptJSONObject2 != null) {
                    strOptString4 = jSONObjectOptJSONObject2.optString("type");
                    strOptString3 = jSONObjectOptJSONObject2.optString("module");
                    strOptString = jSONObjectOptJSONObject2.optString("point");
                } else {
                    strOptString = null;
                    strOptString4 = null;
                    strOptString3 = null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("ut");
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString5 = jSONObjectOptJSONObject3.optString("eventId");
                    String str4 = strOptString4;
                    strOptString2 = jSONObjectOptJSONObject3.optString("arg1");
                    str2 = strOptString5;
                    str3 = str4;
                } else {
                    str2 = null;
                    str3 = strOptString4;
                    strOptString2 = null;
                }
            } else {
                str2 = null;
                strOptString = null;
                strOptString2 = null;
                strOptString3 = null;
            }
            if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString)) {
                jSONObject.put("ap_sampling_result", C20107b.m64478h().m64484f(EventType.getEventTypeByNameSpace(str3), strOptString3, strOptString));
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            HashMap map = new HashMap();
            map.put(LogField.EVENTID.toString(), str2);
            if (!TextUtils.isEmpty(strOptString2)) {
                map.put(LogField.ARG1.toString(), strOptString2);
            }
            jSONObject.put("ut_sampling_result", C23364o.m73964e().m73967g(map));
        } catch (Throwable unused) {
        }
    }
}
