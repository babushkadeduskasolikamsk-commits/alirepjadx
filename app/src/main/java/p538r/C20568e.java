package p538r;

import android.taobao.windvane.config.C0301a;
import android.taobao.windvane.config.WVConfigManager;
import android.taobao.windvane.config.WVConfigUpdateCallback;
import android.taobao.windvane.connect.AbstractC0304b;
import android.taobao.windvane.connect.C0303a;
import android.taobao.windvane.connect.C0306d;
import android.taobao.windvane.packageapp.zipapp.data.ZipAppTypeEnum;
import android.text.TextUtils;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;
import p202f.AbstractC14326h;
import p202f.C14319a;
import p235g0.AbstractC14661b;
import p235g0.AbstractC14671l;
import p662v.C22309a;
import p662v.C22311c;
import p662v.C22314f;
import p692w.C22604c;
import p692w.C22606e;
import p764y.C23084h;

/* renamed from: r.e */
/* loaded from: classes3.dex */
public class C20568e {

    /* renamed from: b */
    public static volatile C20568e f60594b;

    /* renamed from: a */
    public String f60595a = "0";
    public int updateCount = 0;
    public boolean preViewMode = false;

    /* renamed from: r.e$a */
    public class a extends AbstractC0304b {

        /* renamed from: a */
        public final /* synthetic */ WVConfigUpdateCallback f60596a;

        public a(WVConfigUpdateCallback wVConfigUpdateCallback) {
            this.f60596a = wVConfigUpdateCallback;
        }

        @Override // android.taobao.windvane.connect.AbstractC0304b
        public void onFinish(C0306d c0306d, int i11) {
            if (c0306d == null || c0306d.m988b() == null) {
                WVConfigUpdateCallback wVConfigUpdateCallback = this.f60596a;
                if (wVConfigUpdateCallback != null) {
                    wVConfigUpdateCallback.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NULL_DATA, 0);
                    return;
                }
                return;
            }
            try {
                String str = new String(c0306d.m988b(), OConstant.UTF_8);
                if ("3".equals(C14319a.f42266x)) {
                    C22314f.getInstance().prefix = str;
                    AbstractC14671l.m51727i("ZCache", "prefix 3.0");
                    this.f60596a.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, 0);
                    return;
                }
                if (C20568e.this.parseConfig(str)) {
                    WVConfigUpdateCallback wVConfigUpdateCallback2 = this.f60596a;
                    if (wVConfigUpdateCallback2 != null) {
                        wVConfigUpdateCallback2.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.SUCCESS, C20568e.this.updateCount);
                    }
                } else {
                    WVConfigUpdateCallback wVConfigUpdateCallback3 = this.f60596a;
                    if (wVConfigUpdateCallback3 != null) {
                        wVConfigUpdateCallback3.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.NO_VERSION, 0);
                    }
                }
                AbstractC14671l.m51727i("WVPackageAppPrefixesConfig", str);
            } catch (UnsupportedEncodingException e11) {
                WVConfigUpdateCallback wVConfigUpdateCallback4 = this.f60596a;
                if (wVConfigUpdateCallback4 != null) {
                    wVConfigUpdateCallback4.mo954b(WVConfigUpdateCallback.CONFIG_UPDATE_STATUS.ENCODING_ERROR, 0);
                }
                AbstractC14671l.m51722d("WVPackageAppPrefixesConfig", "config encoding error. " + e11.getMessage());
            }
        }
    }

    public static C20568e getInstance() {
        if (f60594b == null) {
            synchronized (C20568e.class) {
                try {
                    if (f60594b == null) {
                        f60594b = new C20568e();
                        f60594b.f60595a = AbstractC14661b.m51680j(C22314f.SPNAME, "WVZipPrefixesVersion", "0");
                    }
                } finally {
                }
            }
        }
        return f60594b;
    }

    public boolean parseConfig(String str) {
        C22606e locGlobalConfig;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C22309a.getLocGlobalConfig();
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f60595a = jSONObject.optString(MtopJSBridge.MtopJSParam.f38572V);
            String strOptString = jSONObject.optString("i");
            if (this.f60595a == null) {
                return false;
            }
            String strOptString2 = jSONObject.optString("rules");
            if (!TextUtils.isEmpty(strOptString2)) {
                Hashtable<String, Hashtable<String, String>> prefixes = C23084h.parsePrefixes(strOptString2);
                boolean z11 = strOptString != null && ShareConstants.PARAMS_INVALID.equals(strOptString);
                if (z11 && !this.preViewMode) {
                    C22314f.getInstance().clear();
                }
                if (C22314f.getInstance().mergePrefixes(prefixes)) {
                    AbstractC14661b.m51683m(C22314f.SPNAME, "WVZipPrefixesVersion", this.f60595a);
                }
                if (z11 && (locGlobalConfig = C22309a.getLocGlobalConfig()) != null && locGlobalConfig.isAvailableData()) {
                    Iterator<Map.Entry<String, C22604c>> it = locGlobalConfig.getAppsTable().entrySet().iterator();
                    while (it.hasNext()) {
                        C22604c value = it.next().getValue();
                        if (value != null && value.getAppType() != ZipAppTypeEnum.ZIP_APP_TYPE_ZCACHE && !C22314f.getInstance().isAvailableApp(value.name)) {
                            C22311c.getInstance().unInstall(value);
                            AbstractC14671l.m51722d("WVPackageAppPrefixesConfig", "unInstall not availableApp : " + value.name);
                        }
                    }
                }
            }
            return true;
        } catch (Exception unused) {
            AbstractC14671l.m51722d("WVPackageAppPrefixesConfig", "parse PrefixesInfos error!");
            return false;
        }
    }

    public synchronized void resetConfig() {
        this.f60595a = "0";
        AbstractC14661b.m51683m(C22314f.SPNAME, "WVZipPrefixesVersion", "0");
        C22314f.getInstance().clear();
    }

    public void updatePrefixesInfos(String str, WVConfigUpdateCallback wVConfigUpdateCallback, String str2) throws Throwable {
        this.updateCount = 0;
        long jCurrentTimeMillis = System.currentTimeMillis() - AbstractC14661b.m51677g("wv_main_config", "prefixes_updateTime", 0L);
        if (jCurrentTimeMillis > C0301a.f761b.f42393z || jCurrentTimeMillis < 0) {
            this.f60595a = "0";
            AbstractC14661b.m51682l("wv_main_config", "prefixes_updateTime", System.currentTimeMillis());
            str2 = "0";
        }
        if (TextUtils.isEmpty(str)) {
            if ("3".equals(C14319a.f42266x)) {
                this.f60595a = "0";
            }
            str = WVConfigManager.m939m().m943k("7", this.f60595a, AbstractC14326h.m50537c(), str2);
        }
        C0303a.m971d().m974c(str, new a(wVConfigUpdateCallback));
    }
}
